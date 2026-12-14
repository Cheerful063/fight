package com.neu.carbon.report.controller;

import com.neu.carbon.scm.domain.VScmSaleContractDetail;
import com.neu.carbon.scm.service.IVScmSaleContractDetailService;
import com.neu.common.annotation.Log;
import com.neu.common.core.controller.BaseController;
import com.neu.common.core.domain.AjaxResult;
import com.neu.common.core.page.TableDataInfo;
import com.neu.common.enums.BusinessType;
import com.neu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 销售合同报表Controller
 *
 * @author neuedu
 * @date 2022-07-28
 */
@Api(tags = {"销售台账"})
@RestController
@RequestMapping("/saleReport/saleBookReport")
public class VScmSaleBookController extends BaseController {

    @Autowired
    private IVScmSaleContractDetailService saleContractDetailService;


    @GetMapping("/list")
    public TableDataInfo list(VScmSaleContractDetail vScmSaleContractDetail) {
        startPage();
        List<VScmSaleContractDetail> list = saleContractDetailService.selectSaleBookReport(vScmSaleContractDetail);
        return getDataTable(list);
    }

    /**
     * 导出销售合同报表列表
     */

    @Log(title = "销售台账", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(VScmSaleContractDetail vScmSaleContractDetail) {
        List<VScmSaleContractDetail> list = saleContractDetailService.selectSaleBookReport(vScmSaleContractDetail);
        ExcelUtil<VScmSaleContractDetail> util = new ExcelUtil<VScmSaleContractDetail>(VScmSaleContractDetail.class);
        return util.exportExcel(list, "saleBookReport");
    }
}
