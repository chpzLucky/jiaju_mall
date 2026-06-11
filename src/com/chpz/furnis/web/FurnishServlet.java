package com.chpz.furnis.web;

import com.chpz.furnis.entity.Furnish;
import com.chpz.furnis.entity.Page;
import com.chpz.furnis.service.FurnishService;
import com.chpz.furnis.service.impl.FurnishServiceImpl;
import com.chpz.furnis.utils.DataUtils;
import com.chpz.furnis.utils.WebUtils;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class FurnishServlet extends BasicServlet {

    private static final String FURN_MANAGE_JSP = "/views/manage/furn_manage.jsp";
    private static final String FURN_ADD_JSP = "/views/manage/furn_add.jsp";
    private static final String FURN_UPDATE_JSP = "/views/manage/furn_update.jsp";
    private static final String FURN_UPDATE_OK_JSP = "/views/manage/update_ok.jsp";
    private static final String SERVLET_URL = "/manage/furnishServlet";

    private final FurnishService furnishService = new FurnishServiceImpl();

    /**
     * 查询所有家居列表（不分页）
     */
    protected void listFurnish(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Furnish> furnishList = furnishService.queryFurnish();
        req.setAttribute("furnishList", furnishList);
        req.getRequestDispatcher(FURN_MANAGE_JSP).forward(req, resp);
    }

    /**
     * 新增家居
     */
    protected void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pageNo = req.getParameter("pageNo");
        Furnish furnish = DataUtils.copyParamToBean(req.getParameterMap(), new Furnish());
        if (furnishService.add(furnish) > 0) {
            resp.sendRedirect(req.getContextPath() + SERVLET_URL + "?action=page&pageNo=" + pageNo);
        } else {
            //resp.sendRedirect(req.getContextPath() + SERVLET_URL + "?action=page&pageNo=" + pageNo);
            resp.sendRedirect(req.getContextPath() + FURN_ADD_JSP);
        }
    }

    /**
     * 根据id删除家居
     */
    protected void delete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null || idStr.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少id参数");
            return;
        }
        int id = DataUtils.parseInt(idStr, 0);
        if (id <= 0) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "id参数无效");
            return;
        }
        furnishService.deleteFurnishById(id);
        resp.sendRedirect(req.getContextPath() + SERVLET_URL + "?action=page&pageNo=" + req.getParameter("pageNo"));
    }

    /**
     * 展示家居修改页面
     */
    protected void showFurn(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null || idStr.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少id参数");
            return;
        }
        int id = DataUtils.parseInt(idStr, 0);
        if (id <= 0) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "id参数无效");
            return;
        }
        Furnish furnish = furnishService.queryFurnishById(id);
        req.setAttribute("furnish", furnish);
        req.getRequestDispatcher(FURN_UPDATE_JSP).forward(req, resp);
    }

    /**
     * 更新家居信息
     */
    protected void update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        Furnish furnish = DataUtils.copyParamToBean(req.getParameterMap(), new Furnish());
//        if (furnish.getId() == null || furnish.getId() <= 0) {
//            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少有效的id参数");
//            return;
//        }
//        furnishService.updateFurnish(furnish);
//        resp.sendRedirect(req.getContextPath() + SERVLET_URL + "?action=page&pageNo=" + req.getParameter("pageNo"));
//        String id = req.getParameter("id");
        int id = DataUtils.parseInt(req.getParameter("id"), 0);
        Furnish furnish = furnishService.queryFurnishById(id);
        if (null == furnish) {
            return;
        }
        if (ServletFileUpload.isMultipartContent(req)) {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload fileUpload = new ServletFileUpload(factory);
            fileUpload.setHeaderEncoding("UTF-8");

            try {
                List<FileItem> itemList = fileUpload.parseRequest(req);
                for (FileItem fileItem : itemList) {
                    if (fileItem.isFormField()) {
                        //普通表单字段
                        if ("name".equals(fileItem.getFieldName())) {
                            furnish.setName(fileItem.getString("UTF-8"));
                        } else if ("maker".equals(fileItem.getFieldName())) {
                            furnish.setMaker(fileItem.getString("UTF-8"));
                        } else if ("price".equals(fileItem.getFieldName())) {
                            furnish.setPrice(new BigDecimal(fileItem.getString("UTF-8")));
                        } else if ("sales".equals(fileItem.getFieldName())) {
                            furnish.setSales(Integer.parseInt(fileItem.getString("UTF-8")));
                        } else if ("stock".equals(fileItem.getFieldName())) {
                            furnish.setStock(Integer.parseInt(fileItem.getString("UTF-8")));
                        }
                    } else {
                        //是一个文件
                        String name = fileItem.getName();
                        if (!"".equals(name)) {
                            String fileRefPath = "/" + WebUtils.FURN_IMG_DIRECTORY;
                            String fileRealPath = req.getServletContext().getRealPath(fileRefPath);
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                            String datePath = sdf.format(new Date());
                            fileRealPath = fileRealPath + datePath;
                            File file = new File(fileRealPath);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            name = UUID.randomUUID().toString() + "_" + System.currentTimeMillis() + "_" + name;

                            String fileFullPath = fileRealPath + File.separator + name;
                            try {
                                fileItem.write(new File(fileFullPath));
                                fileItem.getOutputStream().close();
                                String oldImgPath = furnish.getImgPath();
                                furnish.setImgPath(WebUtils.FURN_IMG_DIRECTORY + "/" + datePath + "/" + name);
                                String newImgPath = furnish.getImgPath();
                                if(!"".equals(oldImgPath) && !oldImgPath.equals(newImgPath)) {
                                    String oldImgRealPath = req.getServletContext().getRealPath(oldImgPath);
                                    new File(oldImgRealPath).delete();
                                }

                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                }
            } catch (FileUploadException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("不是文件表单");
        }

        furnishService.updateFurnish(furnish);
        req.getRequestDispatcher(FURN_UPDATE_OK_JSP).forward(req, resp);
    }

    /**
     * 分页查询家居
     */
    protected void page(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int pageNo = DataUtils.parseInt(req.getParameter("pageNo"), 1);
        int pageSize = DataUtils.parseInt(req.getParameter("pageSize"), Page.PAGE_SIZE);
        Page<Furnish> page = furnishService.getPage(pageNo, pageSize);
        req.setAttribute("page", page);
        req.getRequestDispatcher(FURN_MANAGE_JSP).forward(req, resp);
    }
}
