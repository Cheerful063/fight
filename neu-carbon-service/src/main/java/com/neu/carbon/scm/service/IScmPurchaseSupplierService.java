package com.neu.carbon.scm.service;

import java.util.List;
import com.neu.carbon.scm.domain.ScmPurchaseSupplier;

/**
 * 供应商审核Service接口
 * 
 * @author neuedu
 * @date 2026-11-26
 */
public interface IScmPurchaseSupplierService 
{
    /**
     * 查询供应商审核
     * 
     * @param id 供应商审核ID
     * @return 供应商审核
     */
    public ScmPurchaseSupplier selectScmPurchaseSupplierById(Long id);

    /**
     * 查询供应商审核列表
     * 
     * @param scmPurchaseSupplier 供应商审核
     * @return 供应商审核集合
     */
    public List<ScmPurchaseSupplier> selectScmPurchaseSupplierList(ScmPurchaseSupplier scmPurchaseSupplier);

    /**
     * 新增供应商审核
     * 
     * @param scmPurchaseSupplier 供应商审核
     * @return 结果
     */
    public int insertScmPurchaseSupplier(ScmPurchaseSupplier scmPurchaseSupplier);

    /**
     * 修改供应商审核
     * 
     * @param scmPurchaseSupplier 供应商审核
     * @return 结果
     */
    public int updateScmPurchaseSupplier(ScmPurchaseSupplier scmPurchaseSupplier);

    /**
     * 批量删除供应商审核
     * 
     * @param ids 需要删除的供应商审核ID
     * @return 结果
     */
    public int deleteScmPurchaseSupplierByIds(Long[] ids);

    /**
     * 删除供应商审核信息
     * 
     * @param id 供应商审核ID
     * @return 结果
     */
    public int deleteScmPurchaseSupplierById(Long id);
}
