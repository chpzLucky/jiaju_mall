package com.chpz.furnis.test;

import com.chpz.furnis.utils.JDBCUtilsByDruid;
import org.junit.jupiter.api.Test;

import java.sql.Connection;

public class JDBCTest {
    @Test
    public void getConnection() {
        Connection connection = JDBCUtilsByDruid.getConnection();
        System.out.println(connection);
        JDBCUtilsByDruid.close(null, null, connection);
    }
}
