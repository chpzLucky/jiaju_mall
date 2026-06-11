package com.chpz.furnis.web;

import com.chpz.furnis.entity.Member;
import com.chpz.furnis.service.MemberService;
import com.chpz.furnis.service.impl.MemberServiceImpl;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static com.google.code.kaptcha.Constants.KAPTCHA_SESSION_KEY;

public class MemberServlet extends BasicServlet {
    private MemberService memberService = new MemberServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    // @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        //super.doPost(req, resp);
//        req.setCharacterEncoding("UTF-8");
//        resp.setContentType("text/html;charset=UTF-8");
//        String action = req.getParameter("action");
//        String username = req.getParameter("username");
//        String password = req.getParameter("password");
//        String email = req.getParameter("email");
    // if("login".equals(action)){
//            Member member = memberService.login(username, password);
//            if(member != null){
//                req.getRequestDispatcher("/views/member/login_ok.jsp").forward(req,resp);
//            }else {
//                req.setAttribute("msg", "用户名或者密码错误");
//                req.setAttribute("username", username);
//                req.getRequestDispatcher("/views/member/login.jsp").forward(req,resp);
//            }
//            login(req,resp);
//        }else if("register".equals(action)){
//            if (memberService.isExistMember(username)) {
//                req.getRequestDispatcher("/views/member/login.jsp").forward(req,resp);
//            } else {
//                boolean registerInfo = memberService.registerMember(new Member(null, username, password, email));
//                if(registerInfo){
//                    req.getRequestDispatcher("/views/member/register_ok.jsp").forward(req,resp);
//                }else {
//                    req.getRequestDispatcher("/views/member/register_fail.jsp").forward(req,resp);
//                }
//
//            }
//            register(req,resp);
//        }else{
//            resp.getWriter().write("请求参数有错误");
//        }
//    }

    protected void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // super.doPost(req, resp);
        //System.out.println("LoginServlet的doPost方法被调用了~~~~");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        Member member = memberService.login(username, password);
        if (member != null) {
            req.getSession().setAttribute("member", member);
            if ("admin".equals(member.getUsername())) {
                req.getRequestDispatcher("/views/manage/manage_menu.jsp").forward(req, resp);
            } else {
                req.getRequestDispatcher("/views/member/login_ok.jsp").forward(req, resp);
            }

        } else {
            //将登录错误信息放到request域，展示错误信息
            req.setAttribute("msg", "用户名或者密码错误");
            //回显用户名
            req.setAttribute("username", username);
            req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);
        }
    }

    protected void logout(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //销毁当前用户的session
        req.getSession().invalidate();
        //重定向会网站首页
        resp.sendRedirect(req.getContextPath());
    }

    protected void register(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.doPost(req, resp);
//        System.out.println("doPost方法被调用了~~~~~");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        //获取用户提交的验证码
        String code = req.getParameter("code");
        //获取session端的正确的验证码
        String token = (String) req.getSession().getAttribute(KAPTCHA_SESSION_KEY);
        //立即删除session中的验证码，防止重复使用
        req.getSession().removeAttribute(KAPTCHA_SESSION_KEY);

        //判断验证码是否正确
        if (null != token && token.equalsIgnoreCase(code)) {

            if (!memberService.isExistMember(username)) {
                //用户不存在，注册
//            System.out.println("用户不存在");
                Member member = new Member(null, username, password, email);
                if (memberService.registerMember(member)) {
//                System.out.println("注册成功");
                    req.getRequestDispatcher("/views/member/register_ok.jsp").forward(req, resp);
                } else {
//                System.out.println("注册失败");
                    req.getRequestDispatcher("/views/member/register_fail.jsp").forward(req, resp);
                }

            } else {
                //否则不注册
                //System.out.println("用户存在");
                req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);

            }
        } else {
            req.setAttribute("msg", "验证码不正确！");
            req.setAttribute("active", "register");
            req.setAttribute("username", username);
            req.setAttribute("email", email);
            req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);
        }
    }

    protected void isExistUserName(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        boolean isExistUserName = memberService.isExistMember(username);
        //返回json格式
        //String resultJson = "{\"isExist\":" + isExistUserName + "}";
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("isExist", isExistUserName);
        Gson gson = new Gson();
        String resultJson = gson.toJson(resultMap);
        resp.getWriter().write(resultJson);
    }

    protected void checkCode(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String sessionCode = (String) req.getSession().getAttribute(KAPTCHA_SESSION_KEY);
        String code = req.getParameter("code");
        boolean success = code != null && code.equalsIgnoreCase(sessionCode);
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("success", success);
        Gson gson = new Gson();
        String resultJson = gson.toJson(resultMap);
        resp.getWriter().write(resultJson);
    }
}
