package com.chpz.furnis.filter;

import com.chpz.furnis.entity.Member;
import com.chpz.furnis.utils.WebUtils;
import com.google.gson.Gson;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用于登录鉴权的过滤器，对指定的url进行登录验证
 * 如果已经登录，则放行，否则回到登录页面重新登陆
 */
public class AuthFilter implements Filter {

    private List<String> excludedUrls;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        String strExcludeUrls = filterConfig.getInitParameter("excludedUrls");
        String[] splitUrl = strExcludeUrls.split(",");
//        Arrays.asList()将一组值转成list
        excludedUrls = Arrays.asList(splitUrl);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        String url = request.getServletPath();
        //System.out.println(url);
        if (!excludedUrls.contains(url)) {
            Member member = (Member) request.getSession().getAttribute("member");
            if (null == member) {
                if (!WebUtils.isAjaxRequest(request)) {
                    //转发到登录页面，转发是不走过滤器的
                    request.getRequestDispatcher("/views/member/login.jsp").forward(servletRequest, servletResponse);
//            //如果这里是重定向的话，会经过滤器，因为没登录，所以被打回，然后后重定向，又被打回，一直无限重定向循环
//            ((HttpServletResponse)servletResponse).sendRedirect(request.getContextPath()+"/views/member/login.jsp");

                } else {
                    Map<String, Object> map = new HashMap<>();
                    map.put("url", "views/member/login.jsp");
                    Gson gson = new Gson();
                    String json = gson.toJson(map);
                    servletResponse.getWriter().write(json);
                }
                return;
            }
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
    }
}
