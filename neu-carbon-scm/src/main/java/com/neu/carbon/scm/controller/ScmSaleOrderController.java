package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmSaleCustomer;
import com.neu.carbon.scm.domain.ScmSaleOrder;
import com.neu.carbon.scm.domain.ScmSaleOrderDetail;
import com.neu.carbon.scm.service.IScmSaleCustomerService;
import com.neu.carbon.scm.service.IScmSaleOrderService;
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
 * 销售订单Controller
 *
 * @author neuedu
 * @date 2026-11-25
 */
@Api(tags = {"销售订单"})
@RestController
@RequestMapping(path = {"/sale/saleOrder","/sale/order"})
public class ScmSaleOrderController extends BaseController {
    @Autowired
    private IScmSaleOrderService scmSaleOrderService;
    @Autowired
    private IScmSaleCustomerService customerService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWmsMaterialInfoService materialInfoService;


    /**
     * 查询销售订单列表
     */
    @GetMapping("/list")
    @ApiOperation("查询销售订单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmSaleOrder.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmSaleOrder scmSaleOrder) {
        startPage();
        List<ScmSaleOrder> list = scmSaleOrderService.selectScmSaleOrderList(scmSaleOrder);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<ScmSaleOrder> list) {
        List<ScmSaleCustomer> customers = customerService.selectScmSaleCustomerList(new ScmSaleCustomer());
        List<SysUser> users = userService.selectUserList(new SysUser());
        List<WmsMaterialInfo> materials = materialInfoService.selectWmsMaterialInfoList(new WmsMaterialInfo());
        for (ScmSaleOrder scmSaleOrder : list) {
            for (ScmSaleCustomer c : customers) {
                if (c.getId().equals(scmSaleOrder.getCustomerId())) {
                    scmSaleOrder.setCustomerName(c.getName());
                    scmSaleOrder.setContact(c.getContact());
                    scmSaleOrder.setContactTel(c.getContactTel());
                }
            }
            for (SysUser u : users) {
                if(u.getUserId().toString().equals(scmSaleOrder.getApplyUser())){
                    scmSaleOrder.setApplyUserName(u.getNickName());
                }
                if(u.getUserId().toString().equals(scmSaleOrder.getAuditUser())){
                    scmSaleOrder.setAuditUserName(u.getNickName());
                }
            }

            if(scmSaleOrder.getScmSaleOrderDetailList() != null){
                for (ScmSaleOrderDetail scmSaleOrderDetail : scmSaleOrder.getScmSaleOrderDetailList()) {
                    for (WmsMaterialInfo material : materials) {
                        if(material.getId().equals(scmSaleOrderDetail.getMaterialId())) {
                            scmSaleOrderDetail.setMaterialName(material.getName());
                            scmSaleOrderDetail.setMaterialModel(material.getModel());
                            scmSaleOrderDetail.setMaterialSpec(material.getSpecification());
                            scmSaleOrderDetail.setMaterialUnit(material.getUnit());
                        }
                    }
                }
            }
        }
    }

    /**
     * 导出销售订单列表
     */
    @ApiOperation("导出销售订单列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('sale:saleOrder:export')")
    @Log(title = "销售订单", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmSaleOrder scmSaleOrder) {
        List<ScmSaleOrder> list = scmSaleOrderService.selectScmSaleOrderList(scmSaleOrder);
        ExcelUtil<ScmSaleOrder> util = new ExcelUtil<ScmSaleOrder>(ScmSaleOrder.class);
        return util.exportExcel(list, "saleOrder");
    }

    /**
     * 获取销售订单详细信息
     */
    @ApiOperation("获取销售订单详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmSaleOrder.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(scmSaleOrderService.selectScmSaleOrderById(id));
        ScmSaleOrder scmSaleOrder = scmSaleOrderService.selectScmSaleOrderById(id);
        translate(Collections.singletonList(scmSaleOrder));
        return AjaxResult.success(scmSaleOrder);
    }

    /**
     * 新增销售订单
     */
    @ApiOperation("新增销售订单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:saleOrder:add')")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmSaleOrder scmSaleOrder) {
        return toAjax(scmSaleOrderService.insertScmSaleOrder(scmSaleOrder));
    }

    /**
     * 修改销售订单
     */
    @ApiOperation("修改销售订单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:saleOrder:edit')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmSaleOrder scmSaleOrder) {
        return toAjax(scmSaleOrderService.updateScmSaleOrder(scmSaleOrder));
    }

    /**
     * 删除销售订单
     */
    @ApiOperation("删除销售订单")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('sale:saleOrder:remove')")
    @Log(title = "销售订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(scmSaleOrderService.deleteScmSaleOrderByIds(ids));
    }
}
