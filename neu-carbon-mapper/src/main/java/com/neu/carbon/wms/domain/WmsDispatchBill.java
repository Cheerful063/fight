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
 * 车辆调度单对象 wms_dispatch_bill
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@ApiModel("车辆调度单")
public class WmsDispatchBill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @ApiModelProperty("编号")
    private Long id;

    /** 流水号 */
    @ApiModelProperty("流水号")
    @Excel(name = "流水号")
    private String serialNo;

    /** 承运单id */
    @ApiModelProperty("承运单id")
    @Excel(name = "承运单id")
    private Long carrierApplyId;
    private String carrierNo;

    /** 出库单id */
    @ApiModelProperty("出库单id")
    @Excel(name = "出库单id")
    private Long outWarehouseId;
    private String outWarehouseNo;

    /** 销售订单id */
    @ApiModelProperty("销售订单id")
    @Excel(name = "销售订单id")
    private Long saleOrderId;

    /** 车辆调度单明细信息 */
    @ApiModelProperty(hidden = true)
    private List<WmsDispatchBillDetail> wmsDispatchBillDetailList;

    private Long customerId;
    private String customerName;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date deliveryDate;
    private String address;
    private  String contact;
    private String contactTel;
    private String carrierUserName;
    private String carrierUser;
    private Long distance;


    public String getOutWarehouseNo() {
        return outWarehouseNo;
    }

    public void setOutWarehouseNo(String outWarehouseNo) {
        this.outWarehouseNo = outWarehouseNo;
    }

    public List<WmsDispatchBillDetail> getWmsDispatchBillDetailList()
    {
        return wmsDispatchBillDetailList;
    }

    public void setWmsDispatchBillDetailList(List<WmsDispatchBillDetail> wmsDispatchBillDetailList)
    {
        this.wmsDispatchBillDetailList = wmsDispatchBillDetailList;
    }
    public String getCarrierUser() {
        return carrierUser;
    }

    public void setCarrierUser(String carrierUser) {
        this.carrierUser = carrierUser;
    }

    public String getCarrierNo() {
        return carrierNo;
    }

    public void setCarrierNo(String carrierNo) {
        this.carrierNo = carrierNo;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getContactTel() {
        return contactTel;
    }

    public void setContactTel(String contactTel) {
        this.contactTel = contactTel;
    }

    public String getCarrierUserName() {
        return carrierUserName;
    }

    public void setCarrierUserName(String carrierUserName) {
        this.carrierUserName = carrierUserName;
    }

    public Long getDistance() {
        return distance;
    }

    public void setDistance(Long distance) {
        this.distance = distance;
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
    public void setCarrierApplyId(Long carrierApplyId) 
    {
        this.carrierApplyId = carrierApplyId;
    }

    public Long getCarrierApplyId() 
    {
        return carrierApplyId;
    }
    public void setOutWarehouseId(Long outWarehouseId) 
    {
        this.outWarehouseId = outWarehouseId;
    }

    public Long getOutWarehouseId() 
    {
        return outWarehouseId;
    }
    public void setSaleOrderId(Long saleOrderId) 
    {
        this.saleOrderId = saleOrderId;
    }

    public Long getSaleOrderId() 
    {
        return saleOrderId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("serialNo", getSerialNo())
            .append("carrierApplyId", getCarrierApplyId())
            .append("outWarehouseId", getOutWarehouseId())
            .append("saleOrderId", getSaleOrderId())
            .append("remark", getRemark())
            .append("wmsDispatchBillDetailList", getWmsDispatchBillDetailList())
            .toString();
    }
}
