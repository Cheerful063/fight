package com.neu.carbon.wms.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neu.carbon.wms.mapper.WmsWarehouseMaterialMoveMapper;
import com.neu.carbon.wms.domain.WmsWarehouseMaterialMove;
import com.neu.carbon.wms.service.IWmsWarehouseMaterialMoveService;

/**
 * 移库记录Service业务层处理
 * 
 * @author neuedu
 * @date 2026-12-10
 */
@Service
public class WmsWarehouseMaterialMoveServiceImpl implements IWmsWarehouseMaterialMoveService 
{
    @Autowired
    private WmsWarehouseMaterialMoveMapper wmsWarehouseMaterialMoveMapper;

    /**
     * 查询移库记录
     * 
     * @param id 移库记录ID
     * @return 移库记录
     */
    @Override
    public WmsWarehouseMaterialMove selectWmsWarehouseMaterialMoveById(Long id)
    {
        return wmsWarehouseMaterialMoveMapper.selectWmsWarehouseMaterialMoveById(id);
    }

    /**
     * 查询移库记录列表
     * 
     * @param wmsWarehouseMaterialMove 移库记录
     * @return 移库记录
     */
    @Override
    public List<WmsWarehouseMaterialMove> selectWmsWarehouseMaterialMoveList(WmsWarehouseMaterialMove wmsWarehouseMaterialMove)
    {
        return wmsWarehouseMaterialMoveMapper.selectWmsWarehouseMaterialMoveList(wmsWarehouseMaterialMove);
    }

    /**
     * 新增移库记录
     * 
     * @param wmsWarehouseMaterialMove 移库记录
     * @return 结果
     */
    @Override
    public int insertWmsWarehouseMaterialMove(WmsWarehouseMaterialMove wmsWarehouseMaterialMove)
    {
        return wmsWarehouseMaterialMoveMapper.insertWmsWarehouseMaterialMove(wmsWarehouseMaterialMove);
    }

    /**
     * 修改移库记录
     * 
     * @param wmsWarehouseMaterialMove 移库记录
     * @return 结果
     */
    @Override
    public int updateWmsWarehouseMaterialMove(WmsWarehouseMaterialMove wmsWarehouseMaterialMove)
    {
        return wmsWarehouseMaterialMoveMapper.updateWmsWarehouseMaterialMove(wmsWarehouseMaterialMove);
    }

    /**
     * 批量删除移库记录
     * 
     * @param ids 需要删除的移库记录ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseMaterialMoveByIds(Long[] ids)
    {
        return wmsWarehouseMaterialMoveMapper.deleteWmsWarehouseMaterialMoveByIds(ids);
    }

    /**
     * 删除移库记录信息
     * 
     * @param id 移库记录ID
     * @return 结果
     */
    @Override
    public int deleteWmsWarehouseMaterialMoveById(Long id)
    {
        return wmsWarehouseMaterialMoveMapper.deleteWmsWarehouseMaterialMoveById(id);
    }
}
