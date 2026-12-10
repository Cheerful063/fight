package com.neu.carbon.wms.domain;

import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 配送单明细对象 wms_delivery_bill_detail
 * 
 * @author neuedu
 * @date 2026-12-09
 */
public class WmsDeliveryBillDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 配送单id */
    @Excel(name = "配送单id")
    private Long deliveryBillId;

    /** 物料档案编号 */
    @Excel(name = "物料档案编号")
    private Long materialId;
    private String materialName;

    /** 生产批号 */
    @Excel(name = "生产批号")
    private String batchNo;

    /** 仓库编号 */
    @Excel(name = "仓库编号")
    private Long warehouseId;
    private String warehouseName;

    /** 库区编号 */
    @Excel(name = "库区编号")
    private Long whRegionId;
    private String whRegionName;

    /** 库位编号 */
    @Excel(name = "库位编号")
    private Long whLocationId;
    private String whLocationName;

    /** 发货数量 */
    @Excel(name = "发货数量")
    private Long deliveryQuantity;

    /** 价格 */
    @Excel(name = "价格")
    private BigDecimal price;

    /** 备注 */
    @Excel(name = "备注")
    private String detailRemark;


    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getWhRegionName() {
        return whRegionName;
    }

    public void setWhRegionName(String whRegionName) {
        this.whRegionName = whRegionName;
    }

    public String getWhLocationName() {
        return whLocationName;
    }

    public void setWhLocationName(String whLocationName) {
        this.whLocationName = whLocationName;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setDeliveryBillId(Long deliveryBillId) 
    {
        this.deliveryBillId = deliveryBillId;
    }

    public Long getDeliveryBillId() 
    {
        return deliveryBillId;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setBatchNo(String batchNo) 
    {
        this.batchNo = batchNo;
    }

    public String getBatchNo() 
    {
        return batchNo;
    }
    public void setWarehouseId(Long warehouseId) 
    {
        this.warehouseId = warehouseId;
    }

    public Long getWarehouseId() 
    {
        return warehouseId;
    }
    public void setWhRegionId(Long whRegionId) 
    {
        this.whRegionId = whRegionId;
    }

    public Long getWhRegionId() 
    {
        return whRegionId;
    }
    public void setWhLocationId(Long whLocationId) 
    {
        this.whLocationId = whLocationId;
    }

    public Long getWhLocationId() 
    {
        return whLocationId;
    }
    public void setDeliveryQuantity(Long deliveryQuantity) 
    {
        this.deliveryQuantity = deliveryQuantity;
    }

    public Long getDeliveryQuantity() 
    {
        return deliveryQuantity;
    }
    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }
    public void setDetailRemark(String detailRemark) 
    {
        this.detailRemark = detailRemark;
    }

    public String getDetailRemark() 
    {
        return detailRemark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("deliveryBillId", getDeliveryBillId())
            .append("materialId", getMaterialId())
            .append("batchNo", getBatchNo())
            .append("warehouseId", getWarehouseId())
            .append("whRegionId", getWhRegionId())
            .append("whLocationId", getWhLocationId())
            .append("deliveryQuantity", getDeliveryQuantity())
            .append("price", getPrice())
            .append("detailRemark", getDetailRemark())
            .toString();
    }
}
