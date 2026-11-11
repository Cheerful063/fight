package com.neu.carbon.footprint.service;

import java.util.List;
import com.neu.carbon.footprint.domain.CfElectricCheckpoint;

/**
 * 能效预警Service接口
 * 
 * @author neuedu
 * @date 2026-11-11
 */
public interface ICfElectricCheckpointService 
{
    /**
     * 查询能效预警
     * 
     * @param id 能效预警ID
     * @return 能效预警
     */
    public CfElectricCheckpoint selectCfElectricCheckpointById(Long id);

    /**
     * 查询能效预警列表
     * 
     * @param cfElectricCheckpoint 能效预警
     * @return 能效预警集合
     */
    public List<CfElectricCheckpoint> selectCfElectricCheckpointList(CfElectricCheckpoint cfElectricCheckpoint);

    /**
     * 新增能效预警
     * 
     * @param cfElectricCheckpoint 能效预警
     * @return 结果
     */
    public int insertCfElectricCheckpoint(CfElectricCheckpoint cfElectricCheckpoint);

    /**
     * 修改能效预警
     * 
     * @param cfElectricCheckpoint 能效预警
     * @return 结果
     */
    public int updateCfElectricCheckpoint(CfElectricCheckpoint cfElectricCheckpoint);

    /**
     * 批量删除能效预警
     * 
     * @param ids 需要删除的能效预警ID
     * @return 结果
     */
    public int deleteCfElectricCheckpointByIds(Long[] ids);

    /**
     * 删除能效预警信息
     * 
     * @param id 能效预警ID
     * @return 结果
     */
    public int deleteCfElectricCheckpointById(Long id);
}
