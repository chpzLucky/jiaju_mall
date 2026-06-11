package com.chpz.furnis.service.impl;

import com.chpz.furnis.dao.AdminDAO;
import com.chpz.furnis.dao.impl.AdminDAOImpl;
import com.chpz.furnis.entity.Admin;
import com.chpz.furnis.service.AdminService;

public class AdminServiceImpl implements AdminService {

    private AdminDAO adminDAO = new AdminDAOImpl();
    @Override
    public Admin queryAdminByUsernameAndPassword(String username, String password) {
        return adminDAO.queryAdminByUsernameAndPassword(username, password);
    }
}
