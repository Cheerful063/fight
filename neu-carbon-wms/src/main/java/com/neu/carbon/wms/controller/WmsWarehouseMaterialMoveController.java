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
 * 移库记录Controller
 *
 * @author neuedu
 * @date 2026-12-10
 */
@Api(tags = {"移库记录"})
@RestController
@RequestMapping("/warehouse/warehouseMove")
public class WmsWarehouseMaterialMoveController extends BaseController {
    @Autowired
    private IWmsWarehouseMaterialMoveService wmsWarehouseMaterialMoveService;
    @Autowired
    private IWmsMaterialInfoService materialInfoService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWmsWarehouseLocationService warehouseLocationService;
    @Autowired
    private IWmsWarehouseRegionService regionService;
    @Autowired
    private IWmsWarehouseService warehouseService;

    /**
     * 查询移库记录列表
     */
    @GetMapping("/list")
    @ApiOperation("查询移库记录列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsWarehouseMaterialMove.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsWarehouseMaterialMove wmsWarehouseMaterialMove) {
        startPage();
        List<WmsWarehouseMaterialMove> list = wmsWarehouseMaterialMoveService.selectWmsWarehouseMaterialMoveList(wmsWarehouseMaterialMove);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<WmsWarehouseMaterialMove> list) {
        List<WmsMaterialInfo> materials = materialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        List<SysUser> users = userService.selectUserList(new SysUser());
        List<WmsWarehouseLocation> locations = warehouseLocationService.selectWmsWarehouseLocationList(new WmsWarehouseLocation());
        List<WmsWarehouseRegion> wmsWarehouseRegions = regionService.selectWmsWarehouseRegionList(new WmsWarehouseRegion());
        List<WmsWarehouse> wmsWarehouses = warehouseService.selectWmsWarehouseList(new WmsWarehouse());

        for (WmsWarehouseMaterialMove w : list) {
            for (WmsMaterialInfo material : materials) {
                if (material.getId().equals(w.getMaterialId())) {
                    w.setMaterialName(material.getName());
                }
            }
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(w.getOperateUser())) {
                    w.setOperateUserName(u.getNickName());
                }
            }
            for (WmsWarehouseLocation l : locations) {
                if (l.getId().equals(w.getSourceLocationId())) {
                    w.setSourceLocationName(l.getName());
                }
                if (l.getId().equals(w.getTargetLocationId())) {
                    w.setTargetLocationName(l.getName());
                }
            }
            for (WmsWarehouseRegion r : wmsWarehouseRegions) {
                if (r.getId().equals(w.getSourceRegionId())) {
                    w.setSourceRegionName(r.getName());
                }
                if (r.getId().equals(w.getTargetRegionId())) {
                    w.setTargetRegionName(r.getName());
                }
            }
            for (WmsWarehouse h : wmsWarehouses) {
                if (h.getId().equals(w.getSourceWarehouseId())) {
                    w.setSourceWarehouseName(h.getName());
                }
                if (h.getId().equals(w.getTargetWarehouseId())) {
                    w.setTargetWarehouseName(h.getName());
                }
            }


        }
    }

    /**
     * 导出移库记录列表
     */
    @ApiOperation("导出移库记录列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseMove:export')")
    @Log(title = "移库记录", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsWarehouseMaterialMove wmsWarehouseMaterialMove) {
        List<WmsWarehouseMaterialMove> list = wmsWarehouseMaterialMoveService.selectWmsWarehouseMaterialMoveList(wmsWarehouseMaterialMove);
        ExcelUtil<WmsWarehouseMaterialMove> util = new ExcelUtil<WmsWarehouseMaterialMove>(WmsWarehouseMaterialMove.class);
        return util.exportExcel(list, "warehouseMove");
    }

    /**
     * 获取移库记录详细信息
     */
    @ApiOperation("获取移库记录详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsWarehouseMaterialMove.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(wmsWarehouseMaterialMoveService.selectWmsWarehouseMaterialMoveById(id));
        WmsWarehouseMaterialMove wmsWarehouseMaterialMove = wmsWarehouseMaterialMoveService.selectWmsWarehouseMaterialMoveById(id);
        translate(Collections.singletonList(wmsWarehouseMaterialMove));
        return AjaxResult.success(wmsWarehouseMaterialMove);
    }

    /**
     * 新增移库记录
     */
    @ApiOperation("新增移库记录")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseMove:add')")
    @Log(title = "移库记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsWarehouseMaterialMove wmsWarehouseMaterialMove) {
        return toAjax(wmsWarehouseMaterialMoveService.insertWmsWarehouseMaterialMove(wmsWarehouseMaterialMove));
    }

    /**
     * 修改移库记录
     */
    @ApiOperation("修改移库记录")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseMove:edit')")
    @Log(title = "移库记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsWarehouseMaterialMove wmsWarehouseMaterialMove) {
        return toAjax(wmsWarehouseMaterialMoveService.updateWmsWarehouseMaterialMove(wmsWarehouseMaterialMove));
    }

    /**
     * 删除移库记录
     */
    @ApiOperation("删除移库记录")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('warehouse:warehouseMove:remove')")
    @Log(title = "移库记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wmsWarehouseMaterialMoveService.deleteWmsWarehouseMaterialMoveByIds(ids));
    }
}
