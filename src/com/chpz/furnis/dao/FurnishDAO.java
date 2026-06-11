package com.chpz.furnis.dao;

import com.chpz.furnis.entity.Furnish;

import java.util.List;

public interface FurnishDAO {
    public List<Furnish> queryFurnish();

    public int addFurnish(Furnish furnish);

    public int deleteFurnishById(int id);

    public Furnish queryFurnishById(int id);

    public int updateFurnish(Furnish furnish);

    //获取总记录数
    public int getTotalRow();

    /**
     * 获取当前页显示的内容
     * @param begin 表示从第几条记录开始读取，下标从0开始
     * @param pageSize 表示取出多少条记录
     * @return
     */
    public List<Furnish> getPageItems(int begin, int pageSize);

    public int getTotalRowByName(String name);

    public List<Furnish> getPageItemsByName(String name, int begin, int pageSize);
}
