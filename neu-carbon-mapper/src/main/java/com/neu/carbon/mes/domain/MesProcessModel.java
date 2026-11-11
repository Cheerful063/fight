package com.neu.carbon.mes.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 工艺建模对象 mes_process_model
 *
 * @author neuedu
 * @date 2026-11-11
 */
@ApiModel("工艺建模")
public class MesProcessModel extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @ApiModelProperty("编号")
    @Excel(name = "编号")
    private Long id;

    /**
     * 产品
     */
    @ApiModelProperty("产品")
    private Long materialId;

    /**
     * 工艺名称
     */
    @ApiModelProperty("工艺名称")
    @Excel(name = "工艺名称")
    private String processName;

    /**
     * 工艺描述
     */
    @ApiModelProperty("工艺描述")
    private String description;

    /**
     * 单位耗电量
     */
    @ApiModelProperty("单位耗电量")
    @Excel(name = "单位耗电量")
    private Long powerConsume;

    //    productName、productType、productSpec、productUnit
    @ApiModelProperty("产品")
    @Excel(name = "产品")
    private String productName;

    @ApiModelProperty("型号")
    @Excel(name = "型号")
    private String productType;

    @ApiModelProperty("规格")
    @Excel(name = "规格")
    private String productSpec;

    @ApiModelProperty("单位")
    @Excel(name = "单位")
    private String productUnit;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductSpec() {
        return productSpec;
    }

    public void setProductSpec(String productSpec) {
        this.productSpec = productSpec;
    }

    public String getProductUnit() {
        return productUnit;
    }

    public void setProductUnit(String productUnit) {
        this.productUnit = productUnit;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public String getProcessName() {
        return processName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setPowerConsume(Long powerConsume) {
        this.powerConsume = powerConsume;
    }

    public Long getPowerConsume() {
        return powerConsume;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("materialId", getMaterialId())
                .append("processName", getProcessName())
                .append("description", getDescription())
                .append("powerConsume", getPowerConsume())
                .append("remark", getRemark())
                .toString();
    }
}
