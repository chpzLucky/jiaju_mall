package com.chpz.furnis.service.impl;

import com.chpz.furnis.dao.FurnishDAO;
import com.chpz.furnis.dao.impl.FurnishDAOImpl;
import com.chpz.furnis.entity.Furnish;
import com.chpz.furnis.entity.Page;
import com.chpz.furnis.service.FurnishService;

import java.util.List;

public class FurnishServiceImpl implements FurnishService {
    private FurnishDAO furnishDAO = new FurnishDAOImpl();

    @Override
    public List<Furnish> queryFurnish() {
        return furnishDAO.queryFurnish();
    }

    @Override
    public int add(Furnish furnish) {
        return furnishDAO.addFurnish(furnish);
    }

    @Override
    public int deleteFurnishById(int id) {
        return furnishDAO.deleteFurnishById(id);
    }

    @Override
    public Furnish queryFurnishById(int id) {
        Furnish furnish = furnishDAO.queryFurnishById(id);
        return furnish;
    }

    @Override
    public int updateFurnish(Furnish furnish) {
        return furnishDAO.updateFurnish(furnish);
    }

    @Override
    public Page<Furnish> getPage(int pageNo, int pageSize) {
        Page<Furnish> furnishPage = new Page<>();
        furnishPage.setPageNo(pageNo);
        furnishPage.setPageSize(pageSize);

        int totalRow = furnishDAO.getTotalRow();
        furnishPage.setTotalRow(totalRow);

        //总页数
        int pageTotalCount = totalRow / pageSize;
        if (totalRow % pageSize > 0) {
            pageTotalCount += 1;
        }
        furnishPage.setPageTotalCount(pageTotalCount);

        //begin:是数据库查询记录的起始下标。比如要显示第3页，每页2条记录，那么pageNo=3，减去1(减去第3页，因为要算前面两页总共几条)，再乘以pageSize
        int begin = (pageNo - 1) * pageSize;
        //当前页展示的内容，所以需要数据库提供当前页那条记录开始begin,以及当前页记录的总条数pageSize
        List<Furnish> pageItems = furnishDAO.getPageItems(begin, pageSize);
        furnishPage.setItems(pageItems);
        return furnishPage;
    }

    @Override
    public Page<Furnish> getPageByName(String name, int pageNo, int pageSize) {

        Page<Furnish> furnishPage = new Page<>();
        furnishPage.setPageNo(pageNo);
        furnishPage.setPageSize(pageSize);

        int totalRow = furnishDAO.getTotalRowByName(name);
        furnishPage.setTotalRow(totalRow);

        int pageTotalCount = totalRow / pageSize;
        if (totalRow % pageSize > 0) {
            pageTotalCount += 1;
        }
        furnishPage.setPageTotalCount(pageTotalCount);

        int begin = (pageNo - 1) * pageSize;
        List<Furnish> pageItems = furnishDAO.getPageItemsByName(name, begin, pageSize);
        furnishPage.setItems(pageItems);
        return furnishPage;
    }
}
