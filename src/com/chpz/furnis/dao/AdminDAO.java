package com.chpz.furnis.dao;

import com.chpz.furnis.entity.Admin;

public interface AdminDAO{

    public Admin queryAdminByUsernameAndPassword(String username, String password);
}
