package com.chpz.furnis.utils;

import javax.servlet.http.HttpServletRequest;

public class WebUtils {

    public static String FURN_IMG_DIRECTORY = "assets/images/product-image";

    public static boolean isAjaxRequest(HttpServletRequest request) {
        return "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));
    }
}
