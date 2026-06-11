package com.chpz.furnis.dao.impl;

import com.chpz.furnis.dao.BasicDAO;
import com.chpz.furnis.dao.FurnishDAO;
import com.chpz.furnis.entity.Furnish;

import java.util.List;

public class FurnishDAOImpl extends BasicDAO<Furnish> implements FurnishDAO {
    @Override
    public List<Furnish> queryFurnish() {
        String sql = "select `id`, `name`, `maker`,`price`, `sales`, `stock`,`img_path` imgPath from furn";
        return queryMulti(sql, Furnish.class);
    }

    @Override
    public int addFurnish(Furnish furnish) {
        String sql = "INSERT INTO furn(`id` , `name` , `maker` , `price` , `sales` , `stock` , `img_path`) \n" +
                "VALUES(NULL , ? , ? , ? , ? , ? , ?);";
        int update = update(sql, furnish.getName(), furnish.getMaker(), furnish.getPrice(), furnish.getSales(), furnish.getStock(), furnish.getImgPath());
        return update;
    }

    @Override
    public int deleteFurnishById(int id) {
        String sql = "DELETE FROM furn WHERE `id` = ?;";
        int update = update(sql, id);
        return update;
    }

    @Override
    public Furnish queryFurnishById(int id) {
        String sql = "SELECT id,`name`, `maker`,`price`,`sales`, `stock`, `img_path` imgPath FROM `furn` WHERE id = ?";
        Furnish furnish = querySingle(sql, Furnish.class, id);
        return furnish;
    }

    @Override
    public int updateFurnish(Furnish furnish) {
        String sql = "UPDATE `furn` SET `name` = ?, `maker` = ?, `price` = ?, `sales` = ?, `stock` = ?,`img_path` = ? " +
                "WHERE id = ?  ";
        return update(sql, furnish.getName(), furnish.getMaker(), furnish.getPrice(), furnish.getSales(), furnish.getStock(), furnish.getImgPath(), furnish.getId());
    }

    @Override
    public int getTotalRow() {
        String sql = "SELECT COUNT(*) FROM furn";
        //return (Integer)queryScalar(sql);可能会报CLassCast异常
        return ((Number) queryScalar(sql)).intValue();
    }

    @Override
    public List<Furnish> getPageItems(int begin, int pageSize) {
        String sql =
                "SELECT id,`name`, `maker`,`price`,`sales`, `stock`, `img_path` imgPath FROM `furn` LIMIT ?, ?;";
        return queryMulti(sql, Furnish.class, begin, pageSize);
    }

    @Override
    public int getTotalRowByName(String name) {
        String sql = "SELECT COUNT(*) FROM furn WHERE `name` LIKE ?; ";
        return ((Number) queryScalar(sql, "%" + name + "%")).intValue();
    }

    @Override
    public List<Furnish> getPageItemsByName(String name, int begin, int pageSize) {
        String sql =
                "SELECT id,`name`, `maker`,`price`,`sales`, `stock`, `img_path` imgPath FROM `furn` where `name` like ? LIMIT ?, ?;";
        return queryMulti(sql, Furnish.class, "%" + name + "%", begin, pageSize);
    }


}
