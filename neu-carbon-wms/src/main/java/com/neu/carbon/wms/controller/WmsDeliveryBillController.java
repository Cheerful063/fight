package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.wms.domain.*;
import com.neu.carbon.wms.service.*;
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
 * 配送单Controller
 *
 * @author neuedu
 * @date 2026-12-09
 */
@Api(tags = {"配送单"})
@RestController
@RequestMapping("/transportApply/deliveryBill")
public class WmsDeliveryBillController extends BaseController {
    @Autowired
    private IWmsDeliveryBillService wmsDeliveryBillService;
    @Autowired
    private IWmsMaterialInfoService materialInfoService;
    @Autowired
    private IWmsWarehouseService warehouseService;
    @Autowired
    private IWmsWarehouseRegionService regionService;
    @Autowired
    private IWmsWarehouseLocationService locationService;
    @Autowired
    private IScmSaleCustomerService customerService;

    /**
     * 查询配送单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询配送单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsDeliveryBill.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsDeliveryBill wmsDeliveryBill) {
        startPage();
        List<WmsDeliveryBill> list = wmsDeliveryBillService.selectWmsDeliveryBillList(wmsDeliveryBill);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<WmsDeliveryBill> list) {
        List<WmsMaterialInfo> materials = materialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        List<ScmSaleCustomer> customers = customerService.selectScmSaleCustomerList(new ScmSaleCustomer());
        List<WmsWarehouse> wmsWarehouses = warehouseService.selectWmsWarehouseList(new WmsWarehouse());
        List<WmsWarehouseRegion> wmsWarehouseRegions = regionService.selectWmsWarehouseRegionList(new WmsWarehouseRegion());
        List<WmsWarehouseLocation> locations = locationService.selectWmsWarehouseLocationList(new WmsWarehouseLocation());

        for (WmsDeliveryBill wmsDeliveryBill : list) {
            for (WmsDeliveryBill deliveryBill : list) {
                for (ScmSaleCustomer c : customers) {
                    if(c.getId().equals(deliveryBill.getCustomerId())){
                        deliveryBill.setCustomerName(c.getName());
                    }
                }
            }



            if (wmsDeliveryBill.getWmsDeliveryBillDetailList() != null) {
                for (WmsDeliveryBillDetail wmsDeliveryBillDetail : wmsDeliveryBill.getWmsDeliveryBillDetailList()) {
                    for (WmsMaterialInfo m : materials) {
                        if (m.getId().equals(wmsDeliveryBillDetail.getMaterialId())) {
                            wmsDeliveryBillDetail.setMaterialName(m.getName());
                        }
                    }
                    for (WmsWarehouse wmsWarehouse : wmsWarehouses) {
                        if (wmsWarehouse.getId().equals(wmsDeliveryBillDetail.getWarehouseId())) {
                            wmsDeliveryBillDetail.setWarehouseName(wmsWarehouse.getName());
                        }
                    }
                    for (WmsWarehouseRegion wmsWarehouseRegion : wmsWarehouseRegions) {
                        if (wmsWarehouseRegion.getId().equals(wmsDeliveryBillDetail.getWhRegionId())) {
                            wmsDeliveryBillDetail.setWhRegionName(wmsWarehouseRegion.getName());
                        }
                    }
                    for (WmsWarehouseLocation location : locations) {
                        if (location.getId().equals(wmsDeliveryBillDetail.getWhLocationId())) {
                            wmsDeliveryBillDetail.setWhLocationName(location.getName());
                        }
                    }


                }
            }
        }

    }

    /**
     * 导出配送单列表
     */
    @ApiOperation("导出配送单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:deliveryBill:export')")
    @Log(title = "配送单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsDeliveryBill wmsDeliveryBill) {
        List<WmsDeliveryBill> list = wmsDeliveryBillService.selectWmsDeliveryBillList(wmsDeliveryBill);
        ExcelUtil<WmsDeliveryBill> util = new ExcelUtil<WmsDeliveryBill>(WmsDeliveryBill.class);
        return util.exportExcel(list, "deliveryBill");
    }

    /**
     * 获取配送单详细信息
     */
    @ApiOperation("获取配送单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsDeliveryBill.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(wmsDeliveryBillService.selectWmsDeliveryBillById(id));
        WmsDeliveryBill wmsDeliveryBill = wmsDeliveryBillService.selectWmsDeliveryBillById(id);
        translate(Collections.singletonList(wmsDeliveryBill));
        return AjaxResult.success(wmsDeliveryBill);
    }

    /**
     * 新增配送单
     */
    @ApiOperation("新增配送单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:deliveryBill:add')")
    @Log(title = "配送单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsDeliveryBill wmsDeliveryBill) {
        return toAjax(wmsDeliveryBillService.insertWmsDeliveryBill(wmsDeliveryBill));
    }

    /**
     * 修改配送单
     */
    @ApiOperation("修改配送单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:deliveryBill:edit')")
    @Log(title = "配送单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsDeliveryBill wmsDeliveryBill) {
        return toAjax(wmsDeliveryBillService.updateWmsDeliveryBill(wmsDeliveryBill));
    }

    /**
     * 删除配送单
     */
    @ApiOperation("删除配送单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:deliveryBill:remove')")
    @Log(title = "配送单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wmsDeliveryBillService.deleteWmsDeliveryBillByIds(ids));
    }
}
