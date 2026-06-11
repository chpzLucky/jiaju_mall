package com.chpz.furnis.test;

import com.chpz.furnis.entity.Admin;
import com.chpz.furnis.service.AdminService;
import com.chpz.furnis.service.impl.AdminServiceImpl;
import org.junit.jupiter.api.Test;

public class AdminServiceTest {
    private AdminService adminService = new AdminServiceImpl();
    @Test
    public void AdminServiceTest(){
//        Admin admin = new Admin();
        Admin admin = adminService.queryAdminByUsernameAndPassword("chpz", "cxy");
        System.out.println(admin);
    }
}
