package Controller.Login;

import Service.impl.loginServiceimpl;
import Service.loginService;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import scene.SceneManager;

import java.sql.SQLException;

public class loginPageController {

    loginService loginService = new loginServiceimpl();

    public Button btnreset;
    public Button btnlogin;
    public TextField txtusername;
    public TextField txtpassword;

    public void btnResetOnAction(ActionEvent actionEvent) {

    }

    public void btnLoginOnAction(ActionEvent actionEvent) throws SQLException {
        if (loginService.authentication(txtusername.getText(),txtpassword.getText())){
            SceneManager.switchPage("/view/dashboard.fxml");
        }else {
            SceneManager.switchPage("/view/FailedNotification/loginFailedNotification.fxml");
        }

    }


}
