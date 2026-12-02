package Service;

import java.sql.SQLException;

public interface loginService {

    public boolean authentication(String username , String password) throws SQLException;
}
