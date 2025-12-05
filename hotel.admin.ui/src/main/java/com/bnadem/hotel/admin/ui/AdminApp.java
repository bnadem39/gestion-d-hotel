package com.bnadem.hotel.admin.ui;

import com.bnadem.hotel.db.api.DataProvider;
import com.bnadem.hotel.services.api.ReviewService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdminApp extends Application {
    private static DataProvider dataProvider;

    public static void setDataProvider(DataProvider dp) { dataProvider = dp; }

    @Override
    public void start(Stage stage) {
        ReviewService reviewService = new ReviewService(dataProvider);
        ListView<String> reviews = new ListView<>();
        dataProvider.listReviews().forEach(r -> reviews.getItems().add("#"+r.getId()+" ["+r.getType()+"] "+r.getContent()+ (r.getResponse()!=null? " → " + r.getResponse():"")));

        TextField reviewId = new TextField(); reviewId.setPromptText("Review ID");
        TextField response = new TextField(); response.setPromptText("Response");
        Button send = new Button("Respond");
        send.setOnAction(e -> {
            try {
                int id = Integer.parseInt(reviewId.getText());
                reviewService.respond(id, response.getText());
                reviews.getItems().clear();
                dataProvider.listReviews().forEach(r -> reviews.getItems().add("#"+r.getId()+" ["+r.getType()+"] "+r.getContent()+ (r.getResponse()!=null? " → " + r.getResponse():"")));
            } catch (NumberFormatException ex) { }
        });

        VBox box = new VBox(12, reviews, new HBox(10, reviewId, response, send));
        box.setPadding(new Insets(20));
        box.getStylesheets().add(getClass().getResource("/futuristic.css").toExternalForm());
        Scene scene = new Scene(box, 640, 420);
        stage.setTitle("Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}
