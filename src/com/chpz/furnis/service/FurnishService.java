package com.chpz.furnis.service;

import com.chpz.furnis.entity.Furnish;
import com.chpz.furnis.entity.Page;

import java.util.List;

public interface FurnishService {

    public List<Furnish> queryFurnish();

    public int add(Furnish furnish);

    public int deleteFurnishById(int id);

    public Furnish queryFurnishById(int id);

    public int updateFurnish(Furnish furnish);

    public Page<Furnish> getPage(int pageNo, int pageSize);

    public Page<Furnish> getPageByName(String name, int pageNo, int pageSize);
}
