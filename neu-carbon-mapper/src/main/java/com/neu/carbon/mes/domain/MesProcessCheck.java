package com.neu.carbon.mes.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neu.common.annotation.Excel;
import com.neu.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 生产采样单对象 mes_process_check
 * 
 * @author neuedu
 * @date 2026-11-20
 */
@ApiModel("生产采样单")
public class MesProcessCheck extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private String planNo;
    private String jobName;
    private String materialName;
    private String materialSpec;
    private String materialUnit;
    private String materialModel;
    private String checkItemName;
    private String checkUserName;

    /** 编号 */
    @ApiModelProperty("编号")
    @Excel(name = "编号")
    private Long id;

    /** 流水号 */
    @ApiModelProperty("流水号")
    @Excel(name = "流水号")
    private String serialNo;

    /** 生产编号 */
    @ApiModelProperty("生产编号")
    private Long productPlanId;

    /** 计划编号 */
    @ApiModelProperty("计划编号")
    private Long productScheduleId;

    /** 生产线编号 */
    @ApiModelProperty("生产线编号")
    private Long productLineId;

    /** 生产作业编号 */
    @ApiModelProperty("生产作业编号")
    private Long productJobId;

    /** 物料档案编号 */
    @ApiModelProperty("物料档案编号")
    private Long materialId;

    /** 检验标准编号 */
    @ApiModelProperty("检验标准编号")
    private Long checkStandardId;

    /** 生产数量 */
    @ApiModelProperty("生产数量")
    @Excel(name = "生产数量")
    private Long productQuantity;

    /** 采样数量 */
    @ApiModelProperty("采样数量")
    @Excel(name = "采样数量")
    private Long checkQuantity;

    /** 检验值 */
    @ApiModelProperty("检验值")
    @Excel(name = "检验值")
    private Long checkValue;

    /** 阈值上限 */
    @ApiModelProperty("阈值上限")
    @Excel(name = "阈值上限")
    private Long maxValue;

    /** 阈值下限 */
    @ApiModelProperty("阈值下限")
    @Excel(name = "阈值下限")
    private Long minValue;

    /** 检验结果：0不合格1合格 */
    @ApiModelProperty("检验结果：0不合格1合格")
    @Excel(name = "检验结果：0不合格1合格")
    private String checkResult;

    /** 检验人 */
    @ApiModelProperty("检验人")
    private String checkUser;

    /** 检验时间 */
    @ApiModelProperty(value="检验时间",example = "2021-09-10")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date checkDate;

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
    public void setProductPlanId(Long productPlanId) 
    {
        this.productPlanId = productPlanId;
    }

    public Long getProductPlanId() 
    {
        return productPlanId;
    }
    public void setProductScheduleId(Long productScheduleId) 
    {
        this.productScheduleId = productScheduleId;
    }

    public Long getProductScheduleId() 
    {
        return productScheduleId;
    }
    public void setProductLineId(Long productLineId) 
    {
        this.productLineId = productLineId;
    }

    public Long getProductLineId() 
    {
        return productLineId;
    }
    public void setProductJobId(Long productJobId) 
    {
        this.productJobId = productJobId;
    }

    public Long getProductJobId() 
    {
        return productJobId;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setCheckStandardId(Long checkStandardId) 
    {
        this.checkStandardId = checkStandardId;
    }

    public Long getCheckStandardId() 
    {
        return checkStandardId;
    }
    public void setProductQuantity(Long productQuantity) 
    {
        this.productQuantity = productQuantity;
    }

    public Long getProductQuantity() 
    {
        return productQuantity;
    }
    public void setCheckQuantity(Long checkQuantity) 
    {
        this.checkQuantity = checkQuantity;
    }

    public Long getCheckQuantity() 
    {
        return checkQuantity;
    }
    public void setCheckValue(Long checkValue) 
    {
        this.checkValue = checkValue;
    }

    public Long getCheckValue() 
    {
        return checkValue;
    }
    public void setMaxValue(Long maxValue) 
    {
        this.maxValue = maxValue;
    }

    public Long getMaxValue() 
    {
        return maxValue;
    }
    public void setMinValue(Long minValue) 
    {
        this.minValue = minValue;
    }

    public Long getMinValue() 
    {
        return minValue;
    }
    public void setCheckResult(String checkResult) 
    {
        this.checkResult = checkResult;
    }

    public String getCheckResult() 
    {
        return checkResult;
    }
    public void setCheckUser(String checkUser) 
    {
        this.checkUser = checkUser;
    }

    public String getCheckUser() 
    {
        return checkUser;
    }
    public void setCheckDate(Date checkDate) 
    {
        this.checkDate = checkDate;
    }

    public Date getCheckDate() 
    {
        return checkDate;
    }

    public String getPlanNo() {
        return planNo;
    }

    public void setPlanNo(String planNo) {
        this.planNo = planNo;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialSpec() {
        return materialSpec;
    }

    public void setMaterialSpec(String materialSpec) {
        this.materialSpec = materialSpec;
    }

    public String getMaterialUnit() {
        return materialUnit;
    }

    public void setMaterialUnit(String materialUnit) {
        this.materialUnit = materialUnit;
    }

    public String getMaterialModel() {
        return materialModel;
    }

    public void setMaterialModel(String materialModel) {
        this.materialModel = materialModel;
    }

    public String getCheckItemName() {
        return checkItemName;
    }

    public void setCheckItemName(String checkItemName) {
        this.checkItemName = checkItemName;
    }

    public String getCheckUserName() {
        return checkUserName;
    }

    public void setCheckUserName(String checkUserName) {
        this.checkUserName = checkUserName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("serialNo", getSerialNo())
            .append("productPlanId", getProductPlanId())
            .append("productScheduleId", getProductScheduleId())
            .append("productLineId", getProductLineId())
            .append("productJobId", getProductJobId())
            .append("materialId", getMaterialId())
            .append("checkStandardId", getCheckStandardId())
            .append("productQuantity", getProductQuantity())
            .append("checkQuantity", getCheckQuantity())
            .append("checkValue", getCheckValue())
            .append("maxValue", getMaxValue())
            .append("minValue", getMinValue())
            .append("checkResult", getCheckResult())
            .append("remark", getRemark())
            .append("checkUser", getCheckUser())
            .append("checkDate", getCheckDate())
            .toString();
    }
}
