package com.neu.carbon.wms.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 出库申请对象 wms_out_warehouse_apply
 * 
 * @author neuedu
 * @date 2026-11-27
 */
@ApiModel("出库申请")
public class WmsOutWarehouseApply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty("编号")
    @Excel(name = "编号")
    private Long id;

    /** 流水号 */
    @ApiModelProperty("流水号")
    private String serialNo;

    /** 单据号 */
    @ApiModelProperty("单据号")
    @Excel(name = "单据号")
    private Long bizBillId;

    /** 业务类型：3领料出库4发货出库 */
    @ApiModelProperty("业务类型：3领料出库4发货出库")
    @Excel(name = "业务类型：3领料出库4发货出库")
    private String bizType;

    /** 客户编号 */
    @ApiModelProperty("客户编号")
    private Long customerId;
    private String customerName;

    /** 合同编号 */
    @ApiModelProperty("合同编号")
    @Excel(name = "合同编号")
    private Long contractId;
    private String contractNo;

    /** 合同类型：1采购合同2销售合同 */
    @ApiModelProperty("合同类型：1采购合同2销售合同")
    @Excel(name = "合同类型：1采购合同2销售合同")
    private String contractType;

    /** 申请类型：1入库单2出库单3补货单4发货单 */
    @ApiModelProperty("申请类型：1入库单2出库单3补货单4发货单")
    @Excel(name = "申请类型：1入库单2出库单3补货单4发货单")
    private String applyType;

    /** 申请人 */
    @ApiModelProperty("申请人")
    @Excel(name = "申请人")
    private String applyUser;
    private String applyUserName;

    /** 申请日期 */
    @ApiModelProperty(value="申请日期",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "申请日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    /** 申请状态：0未提交1待审核2已审核 */
    @ApiModelProperty("申请状态：0未提交1待审核2已审核")
    @Excel(name = "申请状态：0未提交1待审核2已审核")
    private String applyStatus;

    /** 审核人 */
    @ApiModelProperty("审核人")
    @Excel(name = "审核人")
    private String auditUser;
    private String auditUserName;

    /** 审核日期 */
    @ApiModelProperty(value="审核日期",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date auditTime;

    /** 审核状态：0驳回1通过 */
    @ApiModelProperty("审核状态：0驳回1通过")
    @Excel(name = "审核状态：0驳回1通过")
    private String auditStatus;

    /** 审核意见 */
    @ApiModelProperty("审核意见")
    private String auditComment;

    /** 单据状态：0未出库1已出库 */
    @ApiModelProperty("单据状态：0未出库1已出库")
    private String billStatus;

     /** 出库申请明细信息 */
    @ApiModelProperty(hidden = true)
    private List<WmsOutWarehouseApplyDetail> wmsOutWarehouseApplyDetailList;


    public List<WmsOutWarehouseApplyDetail> getWmsOutWarehouseApplyDetailList() {
        return wmsOutWarehouseApplyDetailList;
    }

    public void setWmsOutWarehouseApplyDetailList(List<WmsOutWarehouseApplyDetail> wmsOutWarehouseApplyDetailList) {
        this.wmsOutWarehouseApplyDetailList = wmsOutWarehouseApplyDetailList;
    }

    private String bizBillNo;
    public String getBizBillNo() { return bizBillNo; }
    public void setBizBillNo(String bizBillNo) { this.bizBillNo = bizBillNo; }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSerialNo(String serialNo) 
    {
        this.serialNo = serialNo;
    }

    public String getSerialNo() 
    {
        return serialNo;
    }
    public void setBizBillId(Long bizBillId) 
    {
        this.bizBillId = bizBillId;
    }

    public Long getBizBillId() 
    {
        return bizBillId;
    }
    public void setBizType(String bizType) 
    {
        this.bizType = bizType;
    }

    public String getBizType() 
    {
        return bizType;
    }
    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }
    public void setContractId(Long contractId) 
    {
        this.contractId = contractId;
    }

    public Long getContractId() 
    {
        return contractId;
    }
    public void setContractType(String contractType) 
    {
        this.contractType = contractType;
    }

    public String getContractType() 
    {
        return contractType;
    }
    public void setApplyType(String applyType) 
    {
        this.applyType = applyType;
    }

    public String getApplyType() 
    {
        return applyType;
    }
    public void setApplyUser(String applyUser) 
    {
        this.applyUser = applyUser;
    }

    public String getApplyUser() 
    {
        return applyUser;
    }
    public void setApplyTime(Date applyTime) 
    {
        this.applyTime = applyTime;
    }

    public Date getApplyTime() 
    {
        return applyTime;
    }
    public void setApplyStatus(String applyStatus) 
    {
        this.applyStatus = applyStatus;
    }

    public String getApplyStatus() 
    {
        return applyStatus;
    }
    public void setAuditUser(String auditUser) 
    {
        this.auditUser = auditUser;
    }

    public String getAuditUser() 
    {
        return auditUser;
    }
    public void setAuditTime(Date auditTime) 
    {
        this.auditTime = auditTime;
    }

    public Date getAuditTime() 
    {
        return auditTime;
    }
    public void setAuditStatus(String auditStatus) 
    {
        this.auditStatus = auditStatus;
    }

    public String getAuditStatus() 
    {
        return auditStatus;
    }
    public void setAuditComment(String auditComment) 
    {
        this.auditComment = auditComment;
    }

    public String getAuditComment() 
    {
        return auditComment;
    }
    public void setBillStatus(String billStatus) 
    {
        this.billStatus = billStatus;
    }

    public String getBillStatus() 
    {
        return billStatus;
    }

    public String getApplyUserName() {
        return applyUserName;
    }

    public void setApplyUserName(String applyUserName) {
        this.applyUserName = applyUserName;
    }

    public String getAuditUserName() {
        return auditUserName;
    }

    public void setAuditUserName(String auditUserName) {
        this.auditUserName = auditUserName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("serialNo", getSerialNo())
            .append("bizBillId", getBizBillId())
            .append("bizType", getBizType())
            .append("customerId", getCustomerId())
            .append("contractId", getContractId())
            .append("contractType", getContractType())
            .append("applyType", getApplyType())
            .append("applyUser", getApplyUser())
            .append("applyTime", getApplyTime())
            .append("applyStatus", getApplyStatus())
            .append("auditUser", getAuditUser())
            .append("auditTime", getAuditTime())
            .append("auditStatus", getAuditStatus())
            .append("auditComment", getAuditComment())
            .append("remark", getRemark())
            .append("billStatus", getBillStatus())
            .append("wmsOutWarehouseApplyDetailList", getWmsOutWarehouseApplyDetailList())
            .toString();
    }
}
