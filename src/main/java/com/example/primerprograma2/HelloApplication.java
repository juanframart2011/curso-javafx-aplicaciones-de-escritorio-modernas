package com.example.primerprograma2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public static void start(Stage primaryStage) throws IOException {

        Button btn = new Button();
        btn.setText( "Say 'Hello World'" );
        btn.setOnAction( new EventHandler<ActionEvent>){
            @Override
                    public void handle(ActionEvent event){
                System.out.println("Hello World");
            }
        }
    }

    Checkbox check = new Checkbox("Checkbox");
    TextField text = new TextField("Text Field");

    HBox hbox = new HBox();
    hbox.getChildren().addAll(check, text);

    AnchorPane root = new AnchorPane();
    root.getChildren().addAll(hbox);

    Scene scene = new Scene( root, 300, 250);

    primaryStage.setTitle("Hello World");
    primaryStage.setScene(scene);
    primaryStage.show();
}