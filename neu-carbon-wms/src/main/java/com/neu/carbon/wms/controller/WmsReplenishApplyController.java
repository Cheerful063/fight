package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.wms.domain.*;
import com.neu.carbon.wms.service.*;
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
 * 补货申请Controller
 * 
 * @author neuedu
 * @date 2026-11-24
 */
@Api(tags = {"补货申请"})
@RestController
@RequestMapping(path = {"/wmsApply/replenishApplyAudit","/wmsApply/replenishApply"})
public class WmsReplenishApplyController extends BaseController
{
    @Autowired
    private IWmsReplenishApplyService wmsReplenishApplyService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWmsMaterialInfoService materialInfoService;
    @Autowired
    private IWmsWarehouseService warehouseService;
    @Autowired
    private IWmsWarehouseLocationService locationService;
    @Autowired
    private IWmsWarehouseRegionService regionService;
    /**
     * 查询补货申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询补货申请列表")
    @DynamicResponseParameters(properties = {
	        @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsReplenishApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsReplenishApply wmsReplenishApply)
    {
        startPage();
        List<WmsReplenishApply> list = wmsReplenishApplyService.selectWmsReplenishApplyList(wmsReplenishApply);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<WmsReplenishApply> list){
        List<SysUser> users = userService.selectUserList(new SysUser());
        List<WmsMaterialInfo> materials = materialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        List<WmsWarehouse> wmsWarehouses = warehouseService.selectWmsWarehouseList(new WmsWarehouse());
        List<WmsWarehouseRegion> wmsWarehouseRegions = regionService.selectWmsWarehouseRegionList(new WmsWarehouseRegion());
        List<WmsWarehouseLocation> locations = locationService.selectWmsWarehouseLocationList(new WmsWarehouseLocation());
        for (WmsReplenishApply wmsReplenishApply : list) {
            for (SysUser u : users) {
                if(u.getUserId().toString().equals(wmsReplenishApply.getAuditUser())){
                    wmsReplenishApply.setAuditUserName(u.getNickName());

                }
                if(u.getUserId().toString().equals(wmsReplenishApply.getApplyUser())){
                    wmsReplenishApply.setApplyUserName(u.getNickName());
                }
            }

            if(wmsReplenishApply.getWmsReplenishApplyDetailList() != null){
                for (WmsReplenishApplyDetail w : wmsReplenishApply.getWmsReplenishApplyDetailList()) {
                    for (WmsMaterialInfo m : materials) {
                        if(m.getId().equals(w.getMaterialId())){
                            w.setMaterialName(m.getName());
                        }
                    }

                    for (WmsWarehouse house : wmsWarehouses) {
                        if(house.getId().equals(w.getWarehouseId())){
                            w.setWarehouseName(house.getName());
                        }
                    }

                    for (WmsWarehouseRegion region : wmsWarehouseRegions) {
                        if(region.getId().equals(w.getWhRegionId())){
                            w.setWhRegionName(region.getName());
                        }
                    }

                    for (WmsWarehouseLocation location : locations) {
                        if(location.getId().equals(w.getWhLocationId())){
                            w.setWhLocationName(location.getName());
                        }
                    }
                }
            }

        }
    }

    /**
     * 导出补货申请列表
     */
    @ApiOperation("导出补货申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:export')")
    @Log(title = "补货申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsReplenishApply wmsReplenishApply)
    {
        List<WmsReplenishApply> list = wmsReplenishApplyService.selectWmsReplenishApplyList(wmsReplenishApply);
        ExcelUtil<WmsReplenishApply> util = new ExcelUtil<WmsReplenishApply>(WmsReplenishApply.class);
        return util.exportExcel(list, "replenishApplyAudit");
    }

    /**
     * 获取补货申请详细信息
     */
    @ApiOperation("获取补货申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsReplenishApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
//        return AjaxResult.success(wmsReplenishApplyService.selectWmsReplenishApplyById(id));
        WmsReplenishApply wmsReplenishApply = wmsReplenishApplyService.selectWmsReplenishApplyById(id);
        translate(Collections.singletonList(wmsReplenishApply));
        return  AjaxResult.success(wmsReplenishApply);
    }

    /**
     * 新增补货申请
     */
    @ApiOperation("新增补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:add')")
    @Log(title = "补货申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsReplenishApply wmsReplenishApply)
    {
        return toAjax(wmsReplenishApplyService.insertWmsReplenishApply(wmsReplenishApply));
    }

    /**
     * 修改补货申请
     */
    @ApiOperation("修改补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:edit')")
    @Log(title = "补货申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsReplenishApply wmsReplenishApply)
    {
        return toAjax(wmsReplenishApplyService.updateWmsReplenishApply(wmsReplenishApply));
    }

    /**
     * 删除补货申请
     */
    @ApiOperation("删除补货申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:replenishApplyAudit:remove')")
    @Log(title = "补货申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wmsReplenishApplyService.deleteWmsReplenishApplyByIds(ids));
    }
}
