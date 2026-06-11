package com.chpz.furnis.entity;

import java.util.List;

public class Page<T> {

    public static final Integer PAGE_SIZE = 3;

    //表示显示的当前页号,前端页面来的
    private Integer pageNo;
    //表示每页显示多少条记录，规定的，或者可以动态改的
    private Integer pageSize = PAGE_SIZE;
    //表示共有多少页，计算得来的
    private Integer pageTotalCount;
    //表示共有多少条记录,数据库来的，放在DAO层
    private Integer totalRow;
    //表示当前页要显示的数据，数据库来的，放在DAO层
    private List<T> items;
    //分页导航字符串
    private String url;

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageTotalCount() {
        return pageTotalCount;
    }

    public void setPageTotalCount(Integer pageTotalCount) {
        this.pageTotalCount = pageTotalCount;
    }

    public Integer getTotalRow() {
        return totalRow;
    }

    public void setTotalRow(Integer totalRow) {
        this.totalRow = totalRow;
    }

    public List<T> getItems() {
        return items;
    }

    public void setItems(List<T> items) {
        this.items = items;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
