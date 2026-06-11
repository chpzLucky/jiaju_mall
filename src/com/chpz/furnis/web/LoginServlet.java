//package com.chpz.furnis.web;
//
//import com.chpz.furnis.entity.Member;
//import com.chpz.furnis.service.MemberService;
//import com.chpz.furnis.service.impl.MemberServiceImpl;
//
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//public class LoginServlet extends HttpServlet {
//    private MemberService memberService = new MemberServiceImpl();
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        doPost(req, resp);
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//       // super.doPost(req, resp);
//        //System.out.println("LoginServlet的doPost方法被调用了~~~~");
//        String username = req.getParameter("username");
//        String password = req.getParameter("password");
//        Member member = memberService.login(username, password);
//        if(member != null){
//            req.getRequestDispatcher("/views/member/login_ok.jsp").forward(req, resp);
//        }else {
//            //将登录错误信息放到request域，展示错误信息
//            req.setAttribute("msg", "用户名或者密码错误");
//            //回显用户名
//            req.setAttribute("username", username);
//            req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);
//        }
//    }
//}
