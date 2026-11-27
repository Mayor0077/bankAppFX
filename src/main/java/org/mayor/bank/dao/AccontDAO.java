package org.mayor.bank.dao;

import java.sql.Connection;

public class AccontDAO {

    public boolean register( String username, String Password, String fullname){
        String sql = "INSERT INTO account ( username, password, full_name, balance) VALUES(?,?,?,0)";
//        try (Connection
        return true;
    }
}
