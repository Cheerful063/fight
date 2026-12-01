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
 * 产品承运申请对象 wms_carrier_apply
 * 
 * @author neuedu
 * @date 2026-12-01
 */
@ApiModel("产品承运申请")
public class WmsCarrierApply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty("编号")
    @Excel(name = "编号")
    private Long id;

    /** 单据号 */
    @ApiModelProperty("单据号")
    @Excel(name = "单据号")
    private String serialNo;

    /** 客户id */
    @ApiModelProperty("客户id")
    @Excel(name = "客户id")
    private Long customerId;
    private String customerName;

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

    /** 申请状态：0未提交1待审核 */
    @ApiModelProperty("申请状态：0未提交1待审核")
    @Excel(name = "申请状态：0未提交1待审核")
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

    /** 审核状态：0审核未通过1审核通过 */
    @ApiModelProperty("审核状态：0审核未通过1审核通过")
    @Excel(name = "审核状态：0审核未通过1审核通过")
    private String auditStatus;

    /** 出库单id */
    @ApiModelProperty("出库单id")
    private Long outWarehouseId;

    /** 出库单号 */
    @ApiModelProperty("出库单号")
    @Excel(name = "出库单号")
    private String outWarehouseNo;

    /** 发货单id */
    @ApiModelProperty("发货单id")
    private Long saleDeliveryId;

    /** 发货单流水号 */
    @ApiModelProperty("发货单流水号")
    @Excel(name = "发货单流水号")
    private String saleDeliveryNo;

    /** 收货地址 */
    @ApiModelProperty("收货地址")
    @Excel(name = "收货地址")
    private String shippingAddress;

    /** 联系人 */
    @ApiModelProperty("联系人")
    @Excel(name = "联系人")
    private String contact;

    /** 联系电话 */
    @ApiModelProperty("联系电话")
    @Excel(name = "联系电话")
    private String contactTel;

    /** 承运人 */
    @ApiModelProperty("承运人")
    @Excel(name = "承运人")
    private String carrierUser;
    private String carrierUserName;

    /** 运输距离 */
    @ApiModelProperty("运输距离")
    @Excel(name = "运输距离")
    private Long distance;

    /** 审核意见 */
    @ApiModelProperty("审核意见")
    private String auditComment;

    /** 交货日期 */
    @ApiModelProperty(value="交货日期",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 产品承运申请明细信息 */
	@ApiModelProperty(hidden = true)
    private List<WmsCarrierApplyDetail> wmsCarrierApplyDetailList;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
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

    public String getCarrierUserName() {
        return carrierUserName;
    }

    public void setCarrierUserName(String carrierUserName) {
        this.carrierUserName = carrierUserName;
    }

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
    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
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
    public void setOutWarehouseId(Long outWarehouseId) 
    {
        this.outWarehouseId = outWarehouseId;
    }

    public Long getOutWarehouseId() 
    {
        return outWarehouseId;
    }
    public void setOutWarehouseNo(String outWarehouseNo) 
    {
        this.outWarehouseNo = outWarehouseNo;
    }

    public String getOutWarehouseNo() 
    {
        return outWarehouseNo;
    }
    public void setSaleDeliveryId(Long saleDeliveryId) 
    {
        this.saleDeliveryId = saleDeliveryId;
    }

    public Long getSaleDeliveryId() 
    {
        return saleDeliveryId;
    }
    public void setSaleDeliveryNo(String saleDeliveryNo) 
    {
        this.saleDeliveryNo = saleDeliveryNo;
    }

    public String getSaleDeliveryNo() 
    {
        return saleDeliveryNo;
    }
    public void setShippingAddress(String shippingAddress) 
    {
        this.shippingAddress = shippingAddress;
    }

    public String getShippingAddress() 
    {
        return shippingAddress;
    }
    public void setContact(String contact) 
    {
        this.contact = contact;
    }

    public String getContact() 
    {
        return contact;
    }
    public void setContactTel(String contactTel) 
    {
        this.contactTel = contactTel;
    }

    public String getContactTel() 
    {
        return contactTel;
    }
    public void setCarrierUser(String carrierUser) 
    {
        this.carrierUser = carrierUser;
    }

    public String getCarrierUser() 
    {
        return carrierUser;
    }
    public void setDistance(Long distance) 
    {
        this.distance = distance;
    }

    public Long getDistance() 
    {
        return distance;
    }
    public void setAuditComment(String auditComment) 
    {
        this.auditComment = auditComment;
    }

    public String getAuditComment() 
    {
        return auditComment;
    }
    public void setDeliveryDate(Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() 
    {
        return deliveryDate;
    }

    public List<WmsCarrierApplyDetail> getWmsCarrierApplyDetailList()
    {
        return wmsCarrierApplyDetailList;
    }

    public void setWmsCarrierApplyDetailList(List<WmsCarrierApplyDetail> wmsCarrierApplyDetailList)
    {
        this.wmsCarrierApplyDetailList = wmsCarrierApplyDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("serialNo", getSerialNo())
            .append("customerId", getCustomerId())
            .append("applyUser", getApplyUser())
            .append("applyTime", getApplyTime())
            .append("applyStatus", getApplyStatus())
            .append("auditUser", getAuditUser())
            .append("auditTime", getAuditTime())
            .append("auditStatus", getAuditStatus())
            .append("outWarehouseId", getOutWarehouseId())
            .append("outWarehouseNo", getOutWarehouseNo())
            .append("saleDeliveryId", getSaleDeliveryId())
            .append("saleDeliveryNo", getSaleDeliveryNo())
            .append("shippingAddress", getShippingAddress())
            .append("contact", getContact())
            .append("contactTel", getContactTel())
            .append("carrierUser", getCarrierUser())
            .append("distance", getDistance())
            .append("remark", getRemark())
            .append("auditComment", getAuditComment())
            .append("deliveryDate", getDeliveryDate())
            .append("wmsCarrierApplyDetailList", getWmsCarrierApplyDetailList())
            .toString();
    }
}
