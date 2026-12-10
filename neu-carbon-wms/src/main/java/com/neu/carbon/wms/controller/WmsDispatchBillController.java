package com.neu.carbon.wms.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.wms.domain.WmsCarrierApply;
import com.neu.carbon.wms.domain.WmsDispatchBill;
import com.neu.carbon.wms.service.IWmsCarrierApplyService;
import com.neu.carbon.wms.service.IWmsDispatchBillService;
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
 * 车辆调度单Controller
 *
 * @author neuedu
 * @date 2026-12-10
 */
@Api(tags = {"车辆调度单"})
@RestController
@RequestMapping("/transportApply/dispatchBill")
public class WmsDispatchBillController extends BaseController {
    @Autowired
    private IWmsDispatchBillService wmsDispatchBillService;
    @Autowired
    private IScmSaleCustomerService customerService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWmsCarrierApplyService carrierApplyService;

    /**
     * 查询车辆调度单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询车辆调度单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = WmsDispatchBill.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(WmsDispatchBill wmsDispatchBill) {
        startPage();
        List<WmsDispatchBill> list = wmsDispatchBillService.selectWmsDispatchBillList(wmsDispatchBill);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<WmsDispatchBill> list) {
        List<ScmSaleCustomer> customers = customerService.selectScmSaleCustomerList(new ScmSaleCustomer());
        List<SysUser> users = userService.selectUserList(new SysUser());
        List<WmsCarrierApply> wmsCarrierApplies = carrierApplyService.selectWmsCarrierApplyList(new WmsCarrierApply());

        for (WmsDispatchBill wmsDispatchBill : list) {

            for (WmsCarrierApply a : wmsCarrierApplies) {
                if (a.getId().equals(wmsDispatchBill.getCarrierApplyId())) {
                    wmsDispatchBill.setCarrierNo(a.getSerialNo());
                    wmsDispatchBill.setCustomerId(a.getCustomerId());
                    wmsDispatchBill.setDeliveryDate(a.getDeliveryDate());
                    wmsDispatchBill.setAddress(a.getShippingAddress());
                    wmsDispatchBill.setContact(a.getContact());
                    wmsDispatchBill.setContactTel(a.getContactTel());
                    wmsDispatchBill.setDistance(a.getDistance());
                    wmsDispatchBill.setCarrierUser(a.getCarrierUser());
                    wmsDispatchBill.setOutWarehouseNo(a.getOutWarehouseNo());

                }
            }
            for (ScmSaleCustomer c : customers) {
                if (c.getId().equals(wmsDispatchBill.getCustomerId())) {
                    wmsDispatchBill.setCustomerName(c.getName());
                }

            }
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(wmsDispatchBill.getCarrierUser())) {
                    wmsDispatchBill.setCarrierUserName(u.getNickName());
                }
            }
        }
    }

    /**
     * 导出车辆调度单列表
     */
    @ApiOperation("导出车辆调度单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:dispatchBill:export')")
    @Log(title = "车辆调度单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(WmsDispatchBill wmsDispatchBill) {
        List<WmsDispatchBill> list = wmsDispatchBillService.selectWmsDispatchBillList(wmsDispatchBill);
        ExcelUtil<WmsDispatchBill> util = new ExcelUtil<WmsDispatchBill>(WmsDispatchBill.class);
        return util.exportExcel(list, "dispatchBill");
    }

    /**
     * 获取车辆调度单详细信息
     */
    @ApiOperation("获取车辆调度单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = WmsDispatchBill.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(wmsDispatchBillService.selectWmsDispatchBillById(id));
        WmsDispatchBill wmsDispatchBill = wmsDispatchBillService.selectWmsDispatchBillById(id);
        translate(Collections.singletonList(wmsDispatchBill));
        return AjaxResult.success(wmsDispatchBill);
    }

    /**
     * 新增车辆调度单
     */
    @ApiOperation("新增车辆调度单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:dispatchBill:add')")
    @Log(title = "车辆调度单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WmsDispatchBill wmsDispatchBill) {
        return toAjax(wmsDispatchBillService.insertWmsDispatchBill(wmsDispatchBill));
    }

    /**
     * 修改车辆调度单
     */
    @ApiOperation("修改车辆调度单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:dispatchBill:edit')")
    @Log(title = "车辆调度单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WmsDispatchBill wmsDispatchBill) {
        return toAjax(wmsDispatchBillService.updateWmsDispatchBill(wmsDispatchBill));
    }

    /**
     * 删除车辆调度单
     */
    @ApiOperation("删除车辆调度单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('transportApply:dispatchBill:remove')")
    @Log(title = "车辆调度单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wmsDispatchBillService.deleteWmsDispatchBillByIds(ids));
    }
}
