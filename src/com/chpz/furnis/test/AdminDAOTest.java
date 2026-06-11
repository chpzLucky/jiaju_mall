package com.chpz.furnis.test;

import com.chpz.furnis.dao.AdminDAO;
import com.chpz.furnis.dao.impl.AdminDAOImpl;
import com.chpz.furnis.entity.Admin;
import org.junit.jupiter.api.Test;

public class AdminDAOTest {
    private AdminDAO adminDAO = new AdminDAOImpl();
    @Test
    public void queryAdminByUsernameAndPasswordTest() {
        //String sql = "select `username`, `password` from admin where username=?";
        Admin admin = adminDAO.queryAdminByUsernameAndPassword("chpz", "cxy");
        System.out.println(admin);
    }
}
