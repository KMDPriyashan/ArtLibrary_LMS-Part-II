package Service.impl;

import Repository.loginRepository;
import db.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class loginServiceimpl {

    loginRepository loginRepository = new loginRepository();

    Connection connection = DBConnection.getInstance().getConnection();

    public boolean authentication(String username , String password) throws SQLException {
        Boolean logined = loginRepository.loginCredintialCheck(username, password);
        return logined;
    }

}
