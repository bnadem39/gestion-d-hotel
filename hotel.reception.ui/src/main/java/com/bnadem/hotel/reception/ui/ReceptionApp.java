package com.bnadem.hotel.reception.ui;

import com.bnadem.hotel.db.api.DataProvider;
import com.bnadem.hotel.services.api.BookingService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class ReceptionApp extends Application {
    private static DataProvider dataProvider;
    public static void setDataProvider(DataProvider dp) { dataProvider = dp; }

    @Override
    public void start(Stage stage) {
        BookingService bookingService = new BookingService(dataProvider);
        ListView<String> rooms = new ListView<>();
        dataProvider.listRooms().forEach(r -> rooms.getItems().add("Room " + r.getId() + " ("+r.getType()+") " + (r.isAvailable()?"AVAILABLE":"BOOKED")));

        TextField username = new TextField(); username.setPromptText("Client username");
        TextField roomId = new TextField(); roomId.setPromptText("Room ID");
        DatePicker start = new DatePicker(LocalDate.now());
        DatePicker end = new DatePicker(LocalDate.now().plusDays(1));
        Button book = new Button("Book");
        book.setOnAction(e -> {
            try {
                bookingService.book(username.getText(), Integer.parseInt(roomId.getText()), start.getValue(), end.getValue());
                rooms.getItems().clear();
                dataProvider.listRooms().forEach(r -> rooms.getItems().add("Room " + r.getId() + " ("+r.getType()+") " + (r.isAvailable()?"AVAILABLE":"BOOKED")));
            } catch (Exception ex) { }
        });

        VBox box = new VBox(12, rooms, new HBox(10, username, roomId, start, end, book));
        box.setPadding(new Insets(20));
        box.getStylesheets().add(getClass().getResource("/futuristic.css").toExternalForm());
        Scene scene = new Scene(box, 720, 480);
        stage.setTitle("Receptionist Tools");
        stage.setScene(scene);
        stage.show();
    }
}
