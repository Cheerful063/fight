package com.neu.carbon.wms.service;

import java.util.List;
import com.neu.carbon.wms.domain.WmsWarehouseMaterialMove;

/**
 * 移库记录Service接口
 * 
 * @author neuedu
 * @date 2026-12-10
 */
public interface IWmsWarehouseMaterialMoveService 
{
    /**
     * 查询移库记录
     * 
     * @param id 移库记录ID
     * @return 移库记录
     */
    public WmsWarehouseMaterialMove selectWmsWarehouseMaterialMoveById(Long id);

    /**
     * 查询移库记录列表
     * 
     * @param wmsWarehouseMaterialMove 移库记录
     * @return 移库记录集合
     */
    public List<WmsWarehouseMaterialMove> selectWmsWarehouseMaterialMoveList(WmsWarehouseMaterialMove wmsWarehouseMaterialMove);

    /**
     * 新增移库记录
     * 
     * @param wmsWarehouseMaterialMove 移库记录
     * @return 结果
     */
    public int insertWmsWarehouseMaterialMove(WmsWarehouseMaterialMove wmsWarehouseMaterialMove);

    /**
     * 修改移库记录
     * 
     * @param wmsWarehouseMaterialMove 移库记录
     * @return 结果
     */
    public int updateWmsWarehouseMaterialMove(WmsWarehouseMaterialMove wmsWarehouseMaterialMove);

    /**
     * 批量删除移库记录
     * 
     * @param ids 需要删除的移库记录ID
     * @return 结果
     */
    public int deleteWmsWarehouseMaterialMoveByIds(Long[] ids);

    /**
     * 删除移库记录信息
     * 
     * @param id 移库记录ID
     * @return 结果
     */
    public int deleteWmsWarehouseMaterialMoveById(Long id);
}
