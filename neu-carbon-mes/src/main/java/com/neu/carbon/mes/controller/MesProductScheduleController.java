package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.*;
import com.neu.carbon.mes.service.*;
import com.neu.carbon.wms.domain.WmsMaterialInfo;
import com.neu.carbon.wms.service.IWmsMaterialInfoService;
import com.neu.common.annotation.Log;
import com.neu.common.core.controller.BaseController;
import com.neu.common.core.domain.AjaxResult;
import com.neu.common.core.page.TableDataInfo;
import com.neu.common.enums.BusinessType;
import com.neu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

/**
 * 计划排产Controller
 * 
 * @author neuedu
 * @date 2026-11-17
 */
@Api(tags = {"计划排产"})
@RestController
@RequestMapping("/mesPlan/productSchedule")
public class MesProductScheduleController extends BaseController
{
    @Autowired
    private IMesProductScheduleService mesProductScheduleService;
    @Autowired
    private IMesProductPlanService planService;
    @Autowired
    private IMesProductBomService bomService;
    @Autowired
    private IMesFactoryModelService factoryModelService;
    @Autowired
    private IMesProcessModelService processModelService;
    @Autowired
    private IMesProjectService projectService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;

    /**
     * 查询计划排产列表
     */
    @GetMapping("/list")
    @ApiOperation("查询计划排产列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductSchedule.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductSchedule mesProductSchedule)
    {
        startPage();
        List<MesProductSchedule> list = mesProductScheduleService.selectMesProductScheduleList(mesProductSchedule);
        translate(list);
        return getDataTable(list);
    }

    private void translate(List<MesProductSchedule> schedules){
        //查6张表
        List<MesProductPlan> plans = planService.selectMesProductPlanList(new MesProductPlan());
        List<MesProductBom> boms = bomService.selectMesProductBomList(new MesProductBom());
        List<MesFactoryModel> lines = factoryModelService.selectMesFactoryModelList(new MesFactoryModel());
        List<MesProcessModel> process = processModelService.selectMesProcessModelList(new MesProcessModel());
        List<MesProject> projects = projectService.selectMesProjectList(new MesProject());
        List<WmsMaterialInfo> materials = wmsMaterialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());


        for (MesProductSchedule s : schedules) {
            //计划号
            for (MesProductPlan p : plans) {
                if(p.getId().equals(s.getPlanId())){
                    s.setPlanNo(p.getSerialNo());
                }
            }
            //BOM名
            for (MesProductBom b : boms) {
                if(b.getId().equals(s.getBomId())){
                    s.setBomName(b.getName());
                }
            }
            //生产线
            for (MesFactoryModel l : lines) {
                if(l.getId().equals(s.getProductLineId())){
                    s.setProductLineName(l.getProductLineName());
                }
            }
            //工艺
            for (MesProcessModel pm : process) {
                if(pm.getId().equals(s.getProcessId())){
                    s.setProcessName(pm.getProcessName());
                }
            }
            //项目
            for (MesProject pj : projects) {
                if(pj.getId().equals(s.getProjectId())){
                    s.setProjectName(pj.getName());
                }
            }
            //产品 型号 规格 单位
            for (WmsMaterialInfo w : materials) {
                if(w.getId().equals(s.getMaterialId())){
                    s.setProductName(w.getName());
                    s.setProductModel(w.getModel());
                    s.setProductSpec(w.getSpecification());
                    s.setProductUnit(w.getUnit());
                    s.setMaterialName(w.getName());
                    s.setMaterialModel(w.getModel());
                    s.setMaterialSpec(w.getSpecification());
                    s.setMaterialUnit(w.getUnit());
                }
                if(s.getMesProductScheduleMaterialList() != null){
                    for (MesProductScheduleMaterial m : s.getMesProductScheduleMaterialList()) {
                        if(w.getId().equals(m.getMaterialId())){

                            m.setMaterialModel(m.getMaterialModel());
                            m.setMaterialSpec(m.getMaterialSpec());
                            m.setMaterialUnit(m.getMaterialUnit());
                        }
                    }
                }
            }
        }
    }

    /**
     * 导出计划排产列表
     */
    @ApiOperation("导出计划排产列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:export')")
    @Log(title = "计划排产", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductSchedule mesProductSchedule)
    {
        List<MesProductSchedule> list = mesProductScheduleService.selectMesProductScheduleList(mesProductSchedule);
        ExcelUtil<MesProductSchedule> util = new ExcelUtil<MesProductSchedule>(MesProductSchedule.class);
        return util.exportExcel(list, "productSchedule");
    }

    /**
     * 获取计划排产详细信息
     */
    @ApiOperation("获取计划排产详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductSchedule.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
//        return AjaxResult.success(mesProductScheduleService.selectMesProductScheduleById(id));
        MesProductSchedule s = mesProductScheduleService.selectMesProductScheduleById(id);
        translate(Collections.singletonList(s));
        List<WmsMaterialInfo> materials = wmsMaterialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        if(s.getMesProductScheduleMaterialList() != null){
            for (MesProductScheduleMaterial m : s.getMesProductScheduleMaterialList()) {
                for (WmsMaterialInfo w : materials) {
                    if(w.getId().equals(m.getMaterialId())){
                        m.setMaterialName(w.getName());

                        m.setMaterialUnit(w.getUnit());
                        m.setMaterialSpec(w.getSpecification());
                        m.setMaterialModel(w.getModel());
                    }
                }
            }
        }

        return AjaxResult.success(s);
    }

    /**
     * 新增计划排产
     */
    @ApiOperation("新增计划排产")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:add')")
    @Log(title = "计划排产", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductSchedule mesProductSchedule)
    {
        return toAjax(mesProductScheduleService.insertMesProductSchedule(mesProductSchedule));
    }

    /**
     * 修改计划排产
     */
    @ApiOperation("修改计划排产")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:edit')")
    @Log(title = "计划排产", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductSchedule mesProductSchedule)
    {
        return toAjax(mesProductScheduleService.updateMesProductSchedule(mesProductSchedule));
    }

    /**
     * 删除计划排产
     */
    @ApiOperation("删除计划排产")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesPlan:productSchedule:remove')")
    @Log(title = "计划排产", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesProductScheduleService.deleteMesProductScheduleByIds(ids));
    }

    //获取下拉选项
    @GetMapping("/options")
    public AjaxResult options()
    {
        AjaxResult ajax = AjaxResult.success();
        ajax.put("plans", planService.selectMesProductPlanList(new MesProductPlan()));
        ajax.put("boms", bomService.selectMesProductBomList(new MesProductBom()));
        ajax.put("lines", factoryModelService.selectMesFactoryModelList(new MesFactoryModel()));
        ajax.put("processes", processModelService.selectMesProcessModelList(new MesProcessModel()));
        ajax.put("projects", projectService.selectMesProjectList(new MesProject()));
        return ajax;
    }
}
