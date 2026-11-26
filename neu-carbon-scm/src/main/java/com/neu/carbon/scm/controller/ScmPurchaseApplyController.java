package com.neu.carbon.scm.controller;

import com.github.xiaoymin.knife4j.annotations.DynamicParameter;
import com.github.xiaoymin.knife4j.annotations.DynamicResponseParameters;
import com.neu.carbon.scm.domain.ScmPurchaseApply;
import com.neu.carbon.scm.service.IScmPurchaseApplyService;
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
 * 采购申请Controller
 *
 * @author neuedu
 * @date 2026-11-25
 */
@Api(tags = {"采购申请"})
@RestController
@RequestMapping("/purchase/applyAudit")
public class ScmPurchaseApplyController extends BaseController {
    @Autowired
    private IScmPurchaseApplyService scmPurchaseApplyService;
    @Autowired
    private ISysUserService userService;

    /**
     * 查询采购申请列表
     */
    @GetMapping("/list")
    @ApiOperation("查询采购申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "total", value = "总记录数"),
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "rows", value = "返回业务数据（数组类型）", dataTypeClass = ScmPurchaseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    public TableDataInfo list(ScmPurchaseApply scmPurchaseApply) {
        startPage();
        List<ScmPurchaseApply> list = scmPurchaseApplyService.selectScmPurchaseApplyList(scmPurchaseApply);
        translate(list);
        return getDataTable(list);
    }

    public void translate(List<ScmPurchaseApply> list) {
        List<SysUser> users = userService.selectUserList(new SysUser());

        for (ScmPurchaseApply scmPurchaseApply : list) {
            for (SysUser u : users) {
                if (u.getUserId().toString().equals(scmPurchaseApply.getAuditUser())) {
                    scmPurchaseApply.setAuditUserName(u.getUserName());
                }
                if (u.getUserId().toString().equals(scmPurchaseApply.getApplyUser())) {
                    scmPurchaseApply.setApplyUserName(u.getUserName());
                }
            }
        }
    }

    /**
     * 导出采购申请列表
     */
    @ApiOperation("导出采购申请列表")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "文件名")
    })
    @PreAuthorize("@ss.hasPermi('purchase:applyAudit:export')")
    @Log(title = "采购申请", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(ScmPurchaseApply scmPurchaseApply) {
        List<ScmPurchaseApply> list = scmPurchaseApplyService.selectScmPurchaseApplyList(scmPurchaseApply);
        ExcelUtil<ScmPurchaseApply> util = new ExcelUtil<ScmPurchaseApply>(ScmPurchaseApply.class);
        return util.exportExcel(list, "applyAudit");
    }

    /**
     * 获取采购申请详细信息
     */
    @ApiOperation("获取采购申请详细信息")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "data", value = "返回业务数据", dataTypeClass = ScmPurchaseApply.class),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
//        return AjaxResult.success(scmPurchaseApplyService.selectScmPurchaseApplyById(id));
        ScmPurchaseApply scmPurchaseApply = scmPurchaseApplyService.selectScmPurchaseApplyById(id);
        translate(Collections.singletonList(scmPurchaseApply));
        return AjaxResult.success(scmPurchaseApply);
    }

    /**
     * 新增采购申请
     */
    @ApiOperation("新增采购申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:applyAudit:add')")
    @Log(title = "采购申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ScmPurchaseApply scmPurchaseApply) {
        return toAjax(scmPurchaseApplyService.insertScmPurchaseApply(scmPurchaseApply));
    }

    /**
     * 修改采购申请
     */
    @ApiOperation("修改采购申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:applyAudit:edit')")
    @Log(title = "采购申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ScmPurchaseApply scmPurchaseApply) {
        return toAjax(scmPurchaseApplyService.updateScmPurchaseApply(scmPurchaseApply));
    }

    /**
     * 删除采购申请
     */
    @ApiOperation("删除采购申请")
    @DynamicResponseParameters(properties = {
            @DynamicParameter(name = "code", value = "状态码，200正确，其他错误"),
            @DynamicParameter(name = "msg", value = "返回消息内容")
    })
    @PreAuthorize("@ss.hasPermi('purchase:applyAudit:remove')")
    @Log(title = "采购申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(scmPurchaseApplyService.deleteScmPurchaseApplyByIds(ids));
    }
}
