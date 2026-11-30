package com.neu.carbon.wms.mapper;

import java.util.List;
import com.neu.carbon.wms.domain.WmsCarrierApply;

/**
 * 产品承运申请Mapper接口
 * 
 * @author neuedu
 * @date 2026-11-30
 */
public interface WmsCarrierApplyMapper 
{
    /**
     * 查询产品承运申请
     * 
     * @param id 产品承运申请ID
     * @return 产品承运申请
     */
    public WmsCarrierApply selectWmsCarrierApplyById(Long id);

    /**
     * 查询产品承运申请列表
     * 
     * @param wmsCarrierApply 产品承运申请
     * @return 产品承运申请集合
     */
    public List<WmsCarrierApply> selectWmsCarrierApplyList(WmsCarrierApply wmsCarrierApply);

    /**
     * 新增产品承运申请
     * 
     * @param wmsCarrierApply 产品承运申请
     * @return 结果
     */
    public int insertWmsCarrierApply(WmsCarrierApply wmsCarrierApply);

    /**
     * 修改产品承运申请
     * 
     * @param wmsCarrierApply 产品承运申请
     * @return 结果
     */
    public int updateWmsCarrierApply(WmsCarrierApply wmsCarrierApply);

    /**
     * 删除产品承运申请
     * 
     * @param id 产品承运申请ID
     * @return 结果
     */
    public int deleteWmsCarrierApplyById(Long id);

    /**
     * 批量删除产品承运申请
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsCarrierApplyByIds(Long[] ids);
}
