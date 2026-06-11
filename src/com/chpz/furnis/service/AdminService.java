package com.chpz.furnis.service;

import com.chpz.furnis.entity.Admin;

public interface AdminService {

    public Admin queryAdminByUsernameAndPassword(String username, String password);
}
