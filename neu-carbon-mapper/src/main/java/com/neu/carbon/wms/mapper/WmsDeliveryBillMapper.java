package com.neu.carbon.wms.mapper;

import java.util.List;
import com.neu.carbon.wms.domain.WmsDeliveryBill;
import com.neu.carbon.wms.domain.WmsDeliveryBillDetail;

/**
 * 配送单Mapper接口
 * 
 * @author neuedu
 * @date 2026-12-09
 */
public interface WmsDeliveryBillMapper 
{
    /**
     * 查询配送单
     * 
     * @param id 配送单ID
     * @return 配送单
     */
    public WmsDeliveryBill selectWmsDeliveryBillById(Long id);

    /**
     * 查询配送单列表
     * 
     * @param wmsDeliveryBill 配送单
     * @return 配送单集合
     */
    public List<WmsDeliveryBill> selectWmsDeliveryBillList(WmsDeliveryBill wmsDeliveryBill);

    /**
     * 新增配送单
     * 
     * @param wmsDeliveryBill 配送单
     * @return 结果
     */
    public int insertWmsDeliveryBill(WmsDeliveryBill wmsDeliveryBill);

    /**
     * 修改配送单
     * 
     * @param wmsDeliveryBill 配送单
     * @return 结果
     */
    public int updateWmsDeliveryBill(WmsDeliveryBill wmsDeliveryBill);

    /**
     * 删除配送单
     * 
     * @param id 配送单ID
     * @return 结果
     */
    public int deleteWmsDeliveryBillById(Long id);

    /**
     * 批量删除配送单
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsDeliveryBillByIds(Long[] ids);

    /**
     * 批量删除配送单明细
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsDeliveryBillDetailByDeliveryBillIds(Long[] ids);
    
    /**
     * 批量新增配送单明细
     * 
     * @param wmsDeliveryBillDetailList 配送单明细列表
     * @return 结果
     */
    public int batchWmsDeliveryBillDetail(List<WmsDeliveryBillDetail> wmsDeliveryBillDetailList);
    

    /**
     * 通过配送单ID删除配送单明细信息
     * 
     * @param id 需要删除的数据ID
     * @return 结果
     */
    public int deleteWmsDeliveryBillDetailByDeliveryBillId(Long id);
}
