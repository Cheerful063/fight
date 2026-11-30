package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmPurchaseSupplier;
import com.neu.carbon.scm.service.IScmPurchaseSupplierService;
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
 * 供应商审核Controller
 *
 * @author neuedu
 * @date 2026-11-26
 */
@Api(tags = {"供应商审核"})
@RestController
@RequestMapping("/purchase/supplierAudit")
public class ScmPurchaseSupplierController extends BaseController {
    @Autowired
    private IScmPurchaseSupplierService scmPurchaseSupplierService;
    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询供应商审核列表
     */
    @GetMapping("/list")
    @ApiOperation("查询供应商审核列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmPurchaseSupplier.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmPurchaseSupplier scmPurchaseSupplier) {
        startPage();
        List<ScmPurchaseSupplier> list = scmPurchaseSupplierService.selectScmPurchaseSupplierList(scmPurchaseSupplier);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<ScmPurchaseSupplier> list) {
        List<SysUser> users = sysUserService.selectUserList(new SysUser());

        for (ScmPurchaseSupplier scmPurchaseSupplier : list) {
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(scmPurchaseSupplier.getApplyUser())) {
                    scmPurchaseSupplier.setApplyUserName(u.getNickName());
                }
                if (u.getUserId().toString().equals(scmPurchaseSupplier.getAuditUser())) {
                    scmPurchaseSupplier.setAuditUserName(u.getNickName());
                }
            }
        }
    }

    /**
     * 导出供应商审核列表
     */
    @ApiOperation("导出供应商审核列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:export')")
    @Log(title = "供应商审核", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmPurchaseSupplier scmPurchaseSupplier) {
        List<ScmPurchaseSupplier> list = scmPurchaseSupplierService.selectScmPurchaseSupplierList(scmPurchaseSupplier);
        ExcelUtil<ScmPurchaseSupplier> util = new ExcelUtil<ScmPurchaseSupplier>(ScmPurchaseSupplier.class);
        return util.exportExcel(list, "supplierAudit");
    }

    /**
     * 获取供应商审核详细信息
     */
    @ApiOperation("获取供应商审核详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmPurchaseSupplier.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(scmPurchaseSupplierService.selectScmPurchaseSupplierById(id));
        ScmPurchaseSupplier scmPurchaseSupplier = scmPurchaseSupplierService.selectScmPurchaseSupplierById(id);
        translate(Collections.singletonList(scmPurchaseSupplier));
        return AjaxResult.success(scmPurchaseSupplier);
    }

    /**
     * 新增供应商审核
     */
    @ApiOperation("新增供应商审核")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:add')")
    @Log(title = "供应商审核", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmPurchaseSupplier scmPurchaseSupplier) {
        return toAjax(scmPurchaseSupplierService.insertScmPurchaseSupplier(scmPurchaseSupplier));
    }

    /**
     * 修改供应商审核
     */
    @ApiOperation("修改供应商审核")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:edit')")
    @Log(title = "供应商审核", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmPurchaseSupplier scmPurchaseSupplier) {
        return toAjax(scmPurchaseSupplierService.updateScmPurchaseSupplier(scmPurchaseSupplier));
    }

    /**
     * 删除供应商审核
     */
    @ApiOperation("删除供应商审核")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:supplierAudit:remove')")
    @Log(title = "供应商审核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(scmPurchaseSupplierService.deleteScmPurchaseSupplierByIds(ids));
    }
}
