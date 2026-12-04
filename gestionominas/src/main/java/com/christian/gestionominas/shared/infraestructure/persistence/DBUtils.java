package com.christian.gestionominas.shared.infraestructure.persistence;

import java.sql.*;
import java.time.LocalDate;

public class DBUtils {

    public static Connection getConnection() throws SQLException {
        final String USER = "root";
        final String PASS = "1234"; //En clase es "123456", en el resto de sitios "1234"
        final String DB_NAME = "gestionominas";
        final String CONN_URL = "jdbc:mariadb://localhost:3306/" + DB_NAME;
        Connection conn = null;

        try{
            Class.forName("org.mariadb.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println("Driver de MariaDB no encontrado: " + e.getMessage());
        }

        conn = DriverManager.getConnection(CONN_URL, USER, PASS);
        return conn;
    }

    public static Connection getTransactionConnection() throws SQLException {
        Connection conn = getConnection();
        conn.setAutoCommit(false);
        return conn;
    }

    public static void close(Connection conn) throws SQLException {
        if (conn != null) {
            conn.close();
        }
    }

    public static void transactionClose(Connection conn) throws SQLException {
        if (conn != null) {
            conn.setAutoCommit(true);
            conn.close();
        }
    }

    public static void close(Statement st) throws SQLException {
        if (st != null) {
            st.close();
        }
    }

    public static void close(ResultSet rs) throws SQLException {
        if (rs != null) {
            rs.close();
        }
    }

    public static Date toSqlDate(LocalDate lDate) {
        return Date.valueOf(lDate);
    }

    public static Date toSqlDate(java.util.Date uDate) {
        return new Date(uDate.getTime());
    }

    public static java.util.Date toUtilDate(Date sqlDate) {
        return new java.util.Date(sqlDate.getTime());
    }

    public static LocalDate toLocalDate(Date sqlDate) {
        return sqlDate.toLocalDate();
    }

}
