package com.bnadem.hotel.main;

import com.bnadem.hotel.auth.LoginService;
import com.bnadem.hotel.core.model.User;
import com.bnadem.hotel.db.api.DataProvider;
import com.bnadem.hotel.db.memory.InMemoryDataProvider;
import com.bnadem.hotel.admin.ui.AdminApp;
import com.bnadem.hotel.reception.ui.ReceptionApp;
import com.bnadem.hotel.client.ui.ClientApp;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Launcher extends Application {
    private final DataProvider dataProvider = new InMemoryDataProvider();

    @Override
    public void start(Stage stage) {
        LoginService loginService = new LoginService(dataProvider);

        TextField username = new TextField(); username.setPromptText("Username: admin | reception | client");
        PasswordField password = new PasswordField(); password.setPromptText("Password (same as username)");
        Label info = new Label("Login to continue");
        Button login = new Button("Login");

        login.setOnAction(e -> {
            loginService.login(username.getText(), password.getText()).ifPresentOrElse(user -> {
                Stage newStage = new Stage();
                switch (user.getRole()) {
                    case ADMIN -> { AdminApp.setDataProvider(dataProvider); new AdminApp().start(newStage); }
                    case RECEPTION -> { ReceptionApp.setDataProvider(dataProvider); new ReceptionApp().start(newStage); }
                    case CLIENT -> { ClientApp.setDataProvider(dataProvider); new ClientApp().start(newStage); }
                }
                stage.close();
            }, () -> info.setText("Invalid credentials"));
        });

        VBox box = new VBox(12, info, username, password, login);
        box.setPadding(new Insets(20));
        Scene scene = new Scene(box, 400, 240);
        stage.setTitle("Hotel Management – Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
