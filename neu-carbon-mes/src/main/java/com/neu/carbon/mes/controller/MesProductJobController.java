package com.neu.carbon.mes.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.mes.domain.MesProductJob;
import com.neu.carbon.mes.domain.MesProductJobMaterial;
import com.neu.carbon.mes.domain.MesProductPlan;
import com.neu.carbon.mes.domain.MesProductSchedule;
import com.neu.carbon.mes.service.IMesProductJobService;
import com.neu.carbon.mes.service.IMesProductPlanService;
import com.neu.carbon.mes.service.IMesProductScheduleService;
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
 * 生产作业Controller
 * 
 * @author neuedu
 * @date 2026-11-16
 */
@Api(tags = {"生产作业"})
@RestController
@RequestMapping("/mesProduct/productJob")
public class MesProductJobController extends BaseController
{
    @Autowired
    private IMesProductJobService mesProductJobService;
    @Autowired
    private IWmsMaterialInfoService wmsMaterialInfoService;
    @Autowired
    private IMesProductScheduleService scheduleService;
    @Autowired
    private IMesProductPlanService planService;

    /**
     * 查询生产作业列表
     */
    @GetMapping("/list")
    @ApiOperation("查询生产作业列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = MesProductJob.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(MesProductJob mesProductJob)
    {
        startPage();
        List<MesProductJob> list = mesProductJobService.selectMesProductJobList(mesProductJob);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<MesProductJob> list){
        List<MesProductSchedule> schedules = scheduleService.selectMesProductScheduleList(new MesProductSchedule());
        List<MesProductPlan> plans = planService.selectMesProductPlanList(new MesProductPlan());
        List<WmsMaterialInfo> materials = wmsMaterialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());

        for (MesProductJob job : list) {
            for (MesProductPlan p : plans) {
                if(p.getId().equals(job.getPlanId())){
                    job.setPlanNo(p.getSerialNo());
                }
            }
            for (MesProductSchedule s : schedules) {
                if(s.getId().equals(job.getScheduleId())){
                    job.setScheduleNo(s.getSerialNo());
                }
            }
            for (WmsMaterialInfo m : materials) {
                if(m.getId().equals(job.getProductId())){
                    job.setProductName(m.getName());
                    job.setProductModel(m.getModel());
                    job.setProductSpec(m.getSpecification());
                    job.setProductUnit(m.getUnit());
                }
                if(job.getMesProductJobMaterialList() != null){
                    for (MesProductJobMaterial d : job.getMesProductJobMaterialList()) {
                        if(m.getId().equals(d.getMaterialId())){
                            d.setMaterialName(m.getName());
                            d.setMaterialModel(m.getModel());
                            d.setMaterialUnit(m.getUnit());
                            d.setMaterialSPec(m.getSpecification());
                        }
                    }
                }
            }

        }
    }

    /**
     * 导出生产作业列表
     */
    @ApiOperation("导出生产作业列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:export')")
    @Log(title = "生产作业", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(MesProductJob mesProductJob)
    {
        List<MesProductJob> list = mesProductJobService.selectMesProductJobList(mesProductJob);
        ExcelUtil<MesProductJob> util = new ExcelUtil<MesProductJob>(MesProductJob.class);
        return util.exportExcel(list, "productJob");
    }

    /**
     * 获取生产作业详细信息
     */
    @ApiOperation("获取生产作业详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = MesProductJob.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
//        return AjaxResult.success(mesProductJobService.selectMesProductJobById(id));
        MesProductJob job = mesProductJobService.selectMesProductJobById(id);
        translate(Collections.singletonList(job));
        return  AjaxResult.success(job);
    }

    /**
     * 新增生产作业
     */
    @ApiOperation("新增生产作业")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:add')")
    @Log(title = "生产作业", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesProductJob mesProductJob)
    {
        return toAjax(mesProductJobService.insertMesProductJob(mesProductJob));
    }

    /**
     * 修改生产作业
     */
    @ApiOperation("修改生产作业")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:edit')")
    @Log(title = "生产作业", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesProductJob mesProductJob)
    {
        return toAjax(mesProductJobService.updateMesProductJob(mesProductJob));
    }

    /**
     * 删除生产作业
     */
    @ApiOperation("删除生产作业")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('mesProduct:productJob:remove')")
    @Log(title = "生产作业", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesProductJobService.deleteMesProductJobByIds(ids));
    }
}
