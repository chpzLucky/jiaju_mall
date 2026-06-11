package com.chpz.furnis.web;

import com.chpz.furnis.entity.Cart;
import com.chpz.furnis.entity.CartItem;
import com.chpz.furnis.entity.Furnish;
import com.chpz.furnis.service.FurnishService;
import com.chpz.furnis.service.impl.FurnishServiceImpl;
import com.chpz.furnis.utils.DataUtils;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CartServlet extends BasicServlet {

    private FurnishService furnishService = new FurnishServiceImpl();

    //添加家居商品到购物车
    protected void addItem(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = DataUtils.parseInt(req.getParameter("id"), 0);
        Furnish furnish = furnishService.queryFurnishById(id);
//        if(null==furnish){
//            return;
//        }

        CartItem cartItem = new CartItem(furnish.getId(), furnish.getName(), furnish.getPrice(), 1, furnish.getPrice());
        Cart cart = (Cart) req.getSession().getAttribute("cart");
        if (null == cart) {
            cart = new Cart();
            req.getSession().setAttribute("cart", cart);
        }
        CartItem existItem = cart.getItems().get(furnish.getId());
        int currentCount = existItem != null ? existItem.getCount() : 0;
        if (currentCount + 1 > furnish.getStock()) {
            req.setAttribute("errMsg", "缺货");
            req.getRequestDispatcher("").forward(req, resp);
            return;
        }

        cart.addItem(cartItem);
        System.out.println(cart);
        String referer = req.getHeader("Referer");
        resp.sendRedirect(referer);
    }
    protected void addItemByAjax(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = DataUtils.parseInt(req.getParameter("id"), 0);
        Furnish furnish = furnishService.queryFurnishById(id);
//        if(null==furnish){
//            return;
//        }

        CartItem cartItem = new CartItem(furnish.getId(), furnish.getName(), furnish.getPrice(), 1, furnish.getPrice());
        Cart cart = (Cart) req.getSession().getAttribute("cart");
        if (null == cart) {
            cart = new Cart();
            req.getSession().setAttribute("cart", cart);
        }
        CartItem existItem = cart.getItems().get(furnish.getId());
        int currentCount = existItem != null ? existItem.getCount() : 0;
        if (currentCount + 1 > furnish.getStock()) {
            req.setAttribute("errMsg", "缺货");
            req.getRequestDispatcher("").forward(req, resp);
            return;
        }

        cart.addItem(cartItem);
        //System.out.println(cart);
//        String referer = req.getHeader("Referer");
//        resp.sendRedirect(referer);
        Map<String,Object> resultMap = new HashMap<>();
        resultMap.put("cartTotalCount",cart.getTotalCount());

        Gson gson = new Gson();
        String resultJson = gson.toJson(resultMap);
        resp.getWriter().write(resultJson);
    }

    protected void updateItem(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = DataUtils.parseInt(req.getParameter("id"), 0);
        int count = DataUtils.parseInt(req.getParameter("count"), 1);
        Cart cart = (Cart) req.getSession().getAttribute("cart");
        if (null != cart) {
            cart.updateItem(id, count);
        }
        resp.sendRedirect(req.getHeader("Referer"));
    }

    protected void delItem(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = DataUtils.parseInt(req.getParameter("id"), 0);
        Cart cart = (Cart) req.getSession().getAttribute("cart");
        if (null != cart) {
            cart.delItem(id);
        }
//        req.getSession().removeAttribute("cart");
        resp.sendRedirect(req.getHeader("Referer"));
    }

    protected void clear(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //int id = DataUtils.parseInt(req.getParameter("id"), 0);
        Cart cart = (Cart) req.getSession().getAttribute("cart");
        if (null != cart) {
            //cart.delItem(id);
            cart.clear();
        }
//        req.getSession().removeAttribute("cart");
        resp.sendRedirect(req.getHeader("Referer"));
    }

}
