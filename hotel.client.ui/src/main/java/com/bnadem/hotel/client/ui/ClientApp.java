package com.bnadem.hotel.client.ui;

import com.bnadem.hotel.core.model.Review;
import com.bnadem.hotel.db.api.DataProvider;
import com.bnadem.hotel.services.api.ReviewService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ClientApp extends Application {
    private static DataProvider dataProvider;
    public static void setDataProvider(DataProvider dp) { dataProvider = dp; }

    @Override
    public void start(Stage stage) {
        ReviewService reviewService = new ReviewService(dataProvider);
        ListView<String> myReviews = new ListView<>();
        dataProvider.listReviews().forEach(r -> myReviews.getItems().add("#"+r.getId()+" ["+r.getType()+"] "+r.getContent()+ (r.getResponse()!=null? " → " + r.getResponse():"")));

        TextField content = new TextField(); content.setPromptText("Your feedback");
        ChoiceBox<Review.Type> type = new ChoiceBox<>(); type.getItems().addAll(Review.Type.values()); type.getSelectionModel().select(Review.Type.REVIEW);
        Button submit = new Button("Submit");
        submit.setOnAction(e -> {
            reviewService.submit("client", content.getText(), type.getValue());
            myReviews.getItems().clear();
            dataProvider.listReviews().forEach(r -> myReviews.getItems().add("#"+r.getId()+" ["+r.getType()+"] "+r.getContent()+ (r.getResponse()!=null? " → " + r.getResponse():"")));
            content.clear();
        });

        VBox box = new VBox(12, myReviews, new HBox(10, content, type, submit));
        box.setPadding(new Insets(20));
        box.getStylesheets().add(getClass().getResource("/futuristic.css").toExternalForm());
        Scene scene = new Scene(box, 640, 420);
        stage.setTitle("Client Portal");
        stage.setScene(scene);
        stage.show();
    }
}
