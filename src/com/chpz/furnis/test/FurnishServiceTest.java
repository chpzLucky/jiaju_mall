package com.chpz.furnis.test;

import com.chpz.furnis.entity.Furnish;
import com.chpz.furnis.entity.Page;
import com.chpz.furnis.service.FurnishService;
import com.chpz.furnis.service.impl.FurnishServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

public class FurnishServiceTest {
    FurnishService furnishService = new FurnishServiceImpl();
    @Test
    public void furnishServiceTest() {
        List<Furnish> list = furnishService.queryFurnish();
        for (Furnish furnish : list) {
            System.out.println(furnish);
        }
    }

    @Test
    public void deleteFurnishById() {
        int i = furnishService.deleteFurnishById(13);
        System.out.println(i);
    }

    @Test
    public void pageTest(){
        Page<Furnish> page = furnishService.getPage(2, 2);
        System.out.println(page);
    }
}
