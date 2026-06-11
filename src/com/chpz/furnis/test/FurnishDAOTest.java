package com.chpz.furnis.test;

import com.chpz.furnis.dao.FurnishDAO;
import com.chpz.furnis.dao.impl.FurnishDAOImpl;
import com.chpz.furnis.entity.Furnish;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

public class FurnishDAOTest {
    private FurnishDAO furnishDAO = new FurnishDAOImpl();
    @Test
    public void queryFurnish() {
        List<Furnish> list = furnishDAO.queryFurnish();
        System.out.println(list);
    }

    @Test
    public void addFurnishTest(){
        //"古典风格小风扇", "天南大陆", new BigDecimal(500), 233, "999"
        Furnish furnish = new Furnish(null, "古典风格小风扇", "天南大陆", new BigDecimal(500), 233, 999, "assets/images/product-image/6.jpg");
        int b = furnishDAO.addFurnish(furnish);
        System.out.println(b);

    }

    @Test
    public void queryFurnishByIdTest(){
        Furnish furnish = furnishDAO.queryFurnishById(1);
        System.out.println(furnish);
    }

    @Test
    public void updateFurnishTest(){
        Furnish furnish = new Furnish(12, "热情似火小冰箱", "掩月宗", new BigDecimal(500), 233, 999, "assets/images/product-image/6.jpg");
        int i = furnishDAO.updateFurnish(furnish);
        System.out.println(i);
    }

    @Test
    public void getTotalRowTest(){
        System.out.println(furnishDAO.getTotalRow());
    }
    @Test
    public void getItemsTest(){
        List<Furnish> pageItems = furnishDAO.getPageItems(4, 3);
        for (Furnish furnish : pageItems) {
            System.out.println(furnish);
        }
    }

    @Test
    public void getTotalRowByNameTest(){
        System.out.println(furnishDAO.getTotalRowByName("冰箱"));
    }

    @Test
    public void getPageItemsByNameTest(){
        List<Furnish> items = furnishDAO.getPageItemsByName("冰箱", 0, 2);
        for (Furnish furnish : items) {
            System.out.println(furnish);
        }
    }
}
