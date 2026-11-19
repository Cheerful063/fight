package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesMaterialRequisition;
import com.neu.carbon.mes.domain.MesMaterialRequisitionDetail;
import com.neu.carbon.mes.domain.MesProductPlan;
import com.neu.carbon.mes.domain.MesProductSchedule;
import com.neu.carbon.mes.service.IMesMaterialRequisitionService;
import com.neu.carbon.mes.service.IMesProductPlanService;
import com.neu.carbon.mes.service.IMesProductScheduleService;
import com.neu.carbon.wms.domain.WmsMaterialInfo;
import com.neu.carbon.wms.service.IWmsMaterialInfoService;
import com.neu.common.annotation.Log;
import com.neu.common.core.controller.BaseController;
import com.neu.common.core.domain.AjaxResult;
import com.neu.common.core.domain.entity.SysUser;
import com.neu.common.core.page.TableDataInfo;
import com.neu.common.enums.BusinessType;
import com.neu.common.utils.poi.ExcelUtil;
import com.neu.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

/**
 * 领料单Controller
 * 
 * @author neuedu
 * @date 2026-11-18
 */
@Api(tags = {"领料单"})
@RestController
@RequestMapping("/mesProduct/requisitionApply")
public class MesMaterialRequisitionController extends BaseController
{
    @Autowired
    private IMesMaterialRequisitionService mesMaterialRequisitionService;
    @Autowired
    private IMesProductPlanService  planService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    private IMesProductScheduleService scheduleService;
    @Autowired
    private ISysUserService userService;


    /**
     * 查询领料单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询领料单列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesMaterialRequisition.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesMaterialRequisition mesMaterialRequisition)
    {
        startPage();
        List<MesMaterialRequisition> list = mesMaterialRequisitionService.selectMesMaterialRequisitionList(mesMaterialRequisition);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<MesMaterialRequisition> list){
        List<MesProductPlan> plans = planService.selectMesProductPlanList(new MesProductPlan());
        List<MesProductSchedule> schedules = scheduleService.selectMesProductScheduleList(new MesProductSchedule());
        List<WmsMaterialInfo> materials = wmsMaterialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        List<SysUser> users = userService.selectUserList(new SysUser());


        for (MesMaterialRequisition r : list) {
            //申请人、审核人（库里存的是用户ID，翻译成姓名）
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(r.getApplyUser())) {
                    r.setApplyUserName(u.getNickName());
                }
                if (u.getUserId().toString().equals(r.getAuditUser())) {
                    r.setAuditUserName(u.getNickName());
                }
            }
            for (MesProductPlan p : plans) {
                if(p.getId().equals(r.getPlanId())){
                    r.setPlanNo(p.getSerialNo());
                }
            }
            for (MesProductSchedule s : schedules) {
                if(s.getId().equals(r.getScheduleId())){
                    r.setScheduleNo(s.getSerialNo());
                    //待产数量
                    r.setRequireQuantity(s.getRequireQuantity());
                    //生产日期
                    r.setProductDate(s.getProductDate());
                }
            }
            for (WmsMaterialInfo m : materials) {
                if(m.getId().equals(r.getProductId())){
                    r.setProductName(m.getName());
                    r.setProductSpec(m.getSpecification());
                    r.setProductModel(m.getModel());
                    r.setProductUnit(m.getUnit());
                }
                if(r.getMesMaterialRequisitionDetailList() != null){
                    for (MesMaterialRequisitionDetail d : r.getMesMaterialRequisitionDetailList()) {
                        if(m.getId().equals(d.getMaterialId())){
                            d.setMaterialName(m.getName());
                            d.setMaterialModel(m.getModel());
                            d.setMaterialSpec(m.getSpecification());
                            d.setMaterialUnit(m.getUnit());
                        }
                    }
                }
            }


        }

    }

    /**
     * 导出领料单列表
     */
    @ApiOperation("导出领料单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:export')")
    @Log(title = "领料单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesMaterialRequisition mesMaterialRequisition)
    {
        List<MesMaterialRequisition> list = mesMaterialRequisitionService.selectMesMaterialRequisitionList(mesMaterialRequisition);
        ExcelUtil<MesMaterialRequisition> util = new ExcelUtil<MesMaterialRequisition>(MesMaterialRequisition.class);
        return util.exportExcel(list, "requisitionApply");
    }

    /**
     * 获取领料单详细信息
     */
    @ApiOperation("获取领料单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesMaterialRequisition.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
//        return AjaxResult.success(mesMaterialRequisitionService.selectMesMaterialRequisitionById(id));
        MesMaterialRequisition r = mesMaterialRequisitionService.selectMesMaterialRequisitionById(id);
        translate(Collections.singletonList(r));
        return  AjaxResult.success(r);
    }

    /**
     * 新增领料单
     */
    @ApiOperation("新增领料单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:add')")
    @Log(title = "领料单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesMaterialRequisition mesMaterialRequisition)
    {
        return toAjax(mesMaterialRequisitionService.insertMesMaterialRequisition(mesMaterialRequisition));
    }

    /**
     * 修改领料单
     */
    @ApiOperation("修改领料单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:edit')")
    @Log(title = "领料单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesMaterialRequisition mesMaterialRequisition)
    {
        return toAjax(mesMaterialRequisitionService.updateMesMaterialRequisition(mesMaterialRequisition));
    }

    /**
     * 删除领料单
     */
    @ApiOperation("删除领料单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:requisitionApply:remove')")
    @Log(title = "领料单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesMaterialRequisitionService.deleteMesMaterialRequisitionByIds(ids));
    }
}
