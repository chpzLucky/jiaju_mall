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
//public class RegisterServlet extends HttpServlet {
//
//    private MemberService memberService = new MemberServiceImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        doPost(req, resp);
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
////        super.doPost(req, resp);
////        System.out.println("doPost方法被调用了~~~~~");
//        String username = req.getParameter("username");
//        String password = req.getParameter("password");
//        String email = req.getParameter("email");
//        if (!memberService.isExistMember(username)) {
//            //用户不存在，注册
////            System.out.println("用户不存在");
//            Member member = new Member(null, username, password, email);
//            if (memberService.registerMember(member)) {
////                System.out.println("注册成功");
//                req.getRequestDispatcher("/views/member/register_ok.jsp").forward(req, resp);
//            } else {
////                System.out.println("注册失败");
//                req.getRequestDispatcher("/views/member/register_fail.jsp").forward(req, resp);
//            }
//
//        } else {
//            //否则不注册
//            //System.out.println("用户存在");
//            req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);
//
//        }
//    }
//}
