package com.neu.carbon.scm.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neu.carbon.scm.mapper.ScmPurchaseSupplierMapper;
import com.neu.carbon.scm.domain.ScmPurchaseSupplier;
import com.neu.carbon.scm.service.IScmPurchaseSupplierService;

/**
 * 供应商审核Service业务层处理
 * 
 * @author neuedu
 * @date 2026-11-26
 */
@Service
public class ScmPurchaseSupplierServiceImpl implements IScmPurchaseSupplierService 
{
    @Autowired
    private ScmPurchaseSupplierMapper scmPurchaseSupplierMapper;

    /**
     * 查询供应商审核
     * 
     * @param id 供应商审核ID
     * @return 供应商审核
     */
    @Override
    public ScmPurchaseSupplier selectScmPurchaseSupplierById(Long id)
    {
        return scmPurchaseSupplierMapper.selectScmPurchaseSupplierById(id);
    }

    /**
     * 查询供应商审核列表
     * 
     * @param scmPurchaseSupplier 供应商审核
     * @return 供应商审核
     */
    @Override
    public List<ScmPurchaseSupplier> selectScmPurchaseSupplierList(ScmPurchaseSupplier scmPurchaseSupplier)
    {
        return scmPurchaseSupplierMapper.selectScmPurchaseSupplierList(scmPurchaseSupplier);
    }

    /**
     * 新增供应商审核
     * 
     * @param scmPurchaseSupplier 供应商审核
     * @return 结果
     */
    @Override
    public int insertScmPurchaseSupplier(ScmPurchaseSupplier scmPurchaseSupplier)
    {
        return scmPurchaseSupplierMapper.insertScmPurchaseSupplier(scmPurchaseSupplier);
    }

    /**
     * 修改供应商审核
     * 
     * @param scmPurchaseSupplier 供应商审核
     * @return 结果
     */
    @Override
    public int updateScmPurchaseSupplier(ScmPurchaseSupplier scmPurchaseSupplier)
    {
        return scmPurchaseSupplierMapper.updateScmPurchaseSupplier(scmPurchaseSupplier);
    }

    /**
     * 批量删除供应商审核
     * 
     * @param ids 需要删除的供应商审核ID
     * @return 结果
     */
    @Override
    public int deleteScmPurchaseSupplierByIds(Long[] ids)
    {
        return scmPurchaseSupplierMapper.deleteScmPurchaseSupplierByIds(ids);
    }

    /**
     * 删除供应商审核信息
     * 
     * @param id 供应商审核ID
     * @return 结果
     */
    @Override
    public int deleteScmPurchaseSupplierById(Long id)
    {
        return scmPurchaseSupplierMapper.deleteScmPurchaseSupplierById(id);
    }
}
