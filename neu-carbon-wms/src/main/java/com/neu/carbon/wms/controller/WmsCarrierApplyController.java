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
 * 产品承运申请Controller
 *
 * @author neuedu
 * @date 2026-12-01
 */
@Api(tags = {"产品承运申请"})
@RestController
@RequestMapping("/transportApply/carrierApply")
public class WmsCarrierApplyController extends BaseController {
    @Autowired
    private IWmsCarrierApplyService wmsCarrierApplyService;
    @Autowired
    private IScmSaleCustomerService customerService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWmsMaterialInfoService materialInfoService;
    @Autowired
    private IWmsWarehouseService warehouseService;
    @Autowired
    private IWmsWarehouseRegionService regionService;
    @Autowired
    private IWmsWarehouseLocationService locationService;

    /**
     * 查询产品承运申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询产品承运申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsCarrierApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsCarrierApply wmsCarrierApply) {
        startPage();
        List<WmsCarrierApply> list = wmsCarrierApplyService.selectWmsCarrierApplyList(wmsCarrierApply);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<WmsCarrierApply> list) {
        List<ScmSaleCustomer> customers = customerService.selectScmSaleCustomerList(new ScmSaleCustomer());
        List<SysUser> users = userService.selectUserList(new SysUser());
        List<WmsMaterialInfo> materials = materialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        List<WmsWarehouse> wmsWarehouses = warehouseService.selectWmsWarehouseList(new WmsWarehouse());
        List<WmsWarehouseRegion> regions = regionService.selectWmsWarehouseRegionList(new WmsWarehouseRegion());
        List<WmsWarehouseLocation> locations = locationService.selectWmsWarehouseLocationList(new WmsWarehouseLocation());

        for (WmsCarrierApply wmsCarrierApply : list) {
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(wmsCarrierApply.getApplyUser())) {
                    wmsCarrierApply.setApplyUserName(u.getNickName());
                }
                if (u.getUserId().toString().equals(wmsCarrierApply.getAuditUser())) {
                    wmsCarrierApply.setAuditUserName(u.getNickName());
                }
                if(u.getUserId().toString().equals(wmsCarrierApply.getCarrierUser())){
                    wmsCarrierApply.setCarrierUserName(u.getNickName());
                }
            }

            for (ScmSaleCustomer c : customers) {
                if (c.getId().equals(wmsCarrierApply.getCustomerId())) {
                    wmsCarrierApply.setCustomerName(c.getName());
                }
            }
            if(wmsCarrierApply.getWmsCarrierApplyDetailList() != null){
                for (WmsCarrierApplyDetail w : wmsCarrierApply.getWmsCarrierApplyDetailList()) {
                    for (WmsMaterialInfo m : materials) {
                        if(m.getId().equals(w.getMaterialId())){
                            w.setMaterialName(m.getName());
                            w.setMaterialUnit(m.getUnit());
                            w.setMaterialSpec(m.getSpecification());
                            w.setMaterialModel(m.getModel());
                        }
                    }
                    for (WmsWarehouse h : wmsWarehouses) {
                        if(h.getId().equals(w.getWarehouseId())){
                            w.setWarehouseName(h.getName());
                        }
                    }
                    for (WmsWarehouseRegion r : regions) {
                        if(r.getId().equals(w.getWhRegionId())){
                            w.setRegionName(r.getName());
                        }
                    }
                    for (WmsWarehouseLocation l : locations) {
                        if(l.getId().equals(w.getWhLocationId())){
                            w.setLocationName(l.getName());
                        }
                    }


                }
            }
        }
    }

    /**
     * 导出产品承运申请列表
     */
    @ApiOperation("导出产品承运申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApply:export')")
    @Log(title = "产品承运申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsCarrierApply wmsCarrierApply) {
        List<WmsCarrierApply> list = wmsCarrierApplyService.selectWmsCarrierApplyList(wmsCarrierApply);
        ExcelUtil<WmsCarrierApply> util = new ExcelUtil<WmsCarrierApply>(WmsCarrierApply.class);
        return util.exportExcel(list, "carrierApply");
    }

    /**
     * 获取产品承运申请详细信息
     */
    @ApiOperation("获取产品承运申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsCarrierApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(wmsCarrierApplyService.selectWmsCarrierApplyById(id));
        WmsCarrierApply wmsCarrierApply = wmsCarrierApplyService.selectWmsCarrierApplyById(id);
        translate(Collections.singletonList(wmsCarrierApply));
        return AjaxResult.success(wmsCarrierApply);
    }

    /**
     * 新增产品承运申请
     */
    @ApiOperation("新增产品承运申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApply:add')")
    @Log(title = "产品承运申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsCarrierApply wmsCarrierApply) {
        return toAjax(wmsCarrierApplyService.insertWmsCarrierApply(wmsCarrierApply));
    }

    /**
     * 修改产品承运申请
     */
    @ApiOperation("修改产品承运申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApply:edit')")
    @Log(title = "产品承运申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsCarrierApply wmsCarrierApply) {
        return toAjax(wmsCarrierApplyService.updateWmsCarrierApply(wmsCarrierApply));
    }

    /**
     * 删除产品承运申请
     */
    @ApiOperation("删除产品承运申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:carrierApply:remove')")
    @Log(title = "产品承运申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wmsCarrierApplyService.deleteWmsCarrierApplyByIds(ids));
    }
}
