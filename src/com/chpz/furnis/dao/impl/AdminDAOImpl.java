package com.chpz.furnis.dao.impl;

import com.chpz.furnis.dao.AdminDAO;
import com.chpz.furnis.dao.BasicDAO;
import com.chpz.furnis.entity.Admin;

public class AdminDAOImpl extends BasicDAO<Admin> implements AdminDAO {
    @Override
    public Admin queryAdminByUsernameAndPassword(String username, String password) {
        String sql = "select `username`, `password` from admin where username=? and password=MD5(?)";
        return querySingle(sql, Admin.class, username, password);
    }
}
