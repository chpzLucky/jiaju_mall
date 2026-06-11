package com.chpz.furnis.web;

import com.chpz.furnis.entity.Admin;
import com.chpz.furnis.service.AdminService;
import com.chpz.furnis.service.impl.AdminServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AdminServlet extends BasicServlet{
    private AdminService adminService = new AdminServiceImpl();

    protected void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //super.doPost(req, resp);
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        Admin admin = adminService.queryAdminByUsernameAndPassword(username, password);
        if(admin!=null){
            req.getRequestDispatcher("/views/manage/manage_menu.jsp").forward(req, resp);
        }else {
            req.setAttribute("AdminMsg", "用户名或者密码错误");
            req.setAttribute("username", username);
            req.getRequestDispatcher("/views/manage/manage_login.jsp").forward(req, resp);
        }

    }
}
