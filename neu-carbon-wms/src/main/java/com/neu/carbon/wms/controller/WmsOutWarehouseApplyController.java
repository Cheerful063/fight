package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleContract;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleDelivery;
import com.neu.carbon.scm.service.IScmSaleContractService;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleDeliveryService;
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
 * 出库申请Controller
 *
 * @author neuedu
 * @date 2026-11-27
 */
@Api(tags = {"出库申请"})
@RestController
@RequestMapping(path = {"/wmsApply/outWarehouseApplyAudit","/wmsApply/outWarehouseApply"})
public class WmsOutWarehouseApplyController extends BaseController {
    @Autowired
    private IWmsOutWarehouseApplyService wmsOutWarehouseApplyService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IScmSaleCustomerService customerService;
    @Autowired
    private IScmSaleContractService contractService;
    @Autowired
    private IWmsMaterialInfoService materialInfoService;
    @Autowired
    private IWmsWarehouseService warehouseService;
    @Autowired
    private IWmsWarehouseLocationService warehouseLocationService;
    @Autowired
    private IWmsWarehouseRegionService warehouseRegionService;
    @Autowired
    private IScmSaleDeliveryService deliveryService;
    /**
     * 查询出库申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询出库申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsOutWarehouseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsOutWarehouseApply wmsOutWarehouseApply) {
        startPage();
        List<WmsOutWarehouseApply> list = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyList(wmsOutWarehouseApply);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<WmsOutWarehouseApply> list) {
        List<SysUser> users = userService.selectUserList(new SysUser());
        List<ScmSaleCustomer> customers = customerService.selectScmSaleCustomerList(new ScmSaleCustomer());
        List<ScmSaleContract> scmSaleContracts = contractService.selectScmSaleContractList(new ScmSaleContract());
        List<WmsMaterialInfo> materials = materialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        List<WmsWarehouse> wmsWarehouses = warehouseService.selectWmsWarehouseList(new WmsWarehouse());
        List<WmsWarehouseLocation> locations = warehouseLocationService.selectWmsWarehouseLocationList(new WmsWarehouseLocation());
        List<WmsWarehouseRegion> wmsWarehouseRegions = warehouseRegionService.selectWmsWarehouseRegionList(new WmsWarehouseRegion());
        List<ScmSaleDelivery> scmSaleDeliveries = deliveryService.selectScmSaleDeliveryList(new ScmSaleDelivery());

        for (WmsOutWarehouseApply wmsOutWarehouseApply : list) {
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(wmsOutWarehouseApply.getApplyUser())) {
                    wmsOutWarehouseApply.setApplyUserName(u.getNickName());
                }
                if (u.getUserId().toString().equals(wmsOutWarehouseApply.getAuditUser())) {
                    wmsOutWarehouseApply.setAuditUserName(u.getNickName());
                }

            }

            for (ScmSaleCustomer c : customers) {
                if(c.getId().equals(wmsOutWarehouseApply.getCustomerId())) {
                    wmsOutWarehouseApply.setCustomerName(c.getName());
                }
            }

            for (ScmSaleDelivery d : scmSaleDeliveries) {
                if(d.getId().equals(wmsOutWarehouseApply.getBizBillId())){
                    wmsOutWarehouseApply.setBizBillNo(d.getDeliveryNo());
                }
            }

            for (ScmSaleContract scmSaleContract : scmSaleContracts) {
                if(scmSaleContract.getId().equals(wmsOutWarehouseApply.getContractId())){
                    wmsOutWarehouseApply.setContractNo(scmSaleContract.getContractNo());
                }
            }

            if(wmsOutWarehouseApply.getWmsOutWarehouseApplyDetailList() != null){
                for (WmsOutWarehouseApplyDetail w : wmsOutWarehouseApply.getWmsOutWarehouseApplyDetailList()) {
                    for (WmsMaterialInfo m : materials) {
                        if(m.getId().equals(w.getMaterialId())){
                            w.setMaterialName(m.getName());
                        }
                    }
                    for (WmsWarehouse wmsWarehouse : wmsWarehouses) {
                        if(wmsWarehouse.getId().equals(w.getWarehouseId())){
                            w.setWarehouseName(wmsWarehouse.getName());
                        }
                    }
                    for (WmsWarehouseLocation location : locations) {
                        if(location.getId().equals(w.getWhLocationId())){
                            w.setWhLocationName(location.getName());
                        }
                    }
                    for (WmsWarehouseRegion wmsWarehouseRegion : wmsWarehouseRegions) {
                        if(wmsWarehouseRegion.getId().equals(w.getWhRegionId())){
                            w.setWhRegionName(wmsWarehouseRegion.getName());
                        }
                    }
                }
            }


        }
    }

    /**
     * 导出出库申请列表
     */
    @ApiOperation("导出出库申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:export')")
    @Log(title = "出库申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsOutWarehouseApply wmsOutWarehouseApply) {
        List<WmsOutWarehouseApply> list = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyList(wmsOutWarehouseApply);
        ExcelUtil<WmsOutWarehouseApply> util = new ExcelUtil<WmsOutWarehouseApply>(WmsOutWarehouseApply.class);
        return util.exportExcel(list, "outWarehouseApplyAudit");
    }

    /**
     * 获取出库申请详细信息
     */
    @ApiOperation("获取出库申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsOutWarehouseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyById(id));
        WmsOutWarehouseApply wmsOutWarehouseApply = wmsOutWarehouseApplyService.selectWmsOutWarehouseApplyById(id);
        translate(Collections.singletonList(wmsOutWarehouseApply));
        return AjaxResult.success(wmsOutWarehouseApply);
    }

    /**
     * 新增出库申请
     */
    @ApiOperation("新增出库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:add')")
    @Log(title = "出库申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsOutWarehouseApply wmsOutWarehouseApply) {
        return toAjax(wmsOutWarehouseApplyService.insertWmsOutWarehouseApply(wmsOutWarehouseApply));
    }

    /**
     * 修改出库申请
     */
    @ApiOperation("修改出库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:edit')")
    @Log(title = "出库申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsOutWarehouseApply wmsOutWarehouseApply) {
        return toAjax(wmsOutWarehouseApplyService.updateWmsOutWarehouseApply(wmsOutWarehouseApply));
    }

    /**
     * 删除出库申请
     */
    @ApiOperation("删除出库申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('wmsApply:outWarehouseApplyAudit:remove')")
    @Log(title = "出库申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wmsOutWarehouseApplyService.deleteWmsOutWarehouseApplyByIds(ids));
    }
}
