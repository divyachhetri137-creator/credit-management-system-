package project;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CreditSystemUI extends Application  {

	@Override
	public void start(Stage primaryStage ){
		primaryStage.setTitle("Credit Management System - Login");
        primaryStage.setScene(createLoginScene(primaryStage));
        primaryStage.show();
    }
		
	public Scene createLoginScene(Stage stage) {
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(40));
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #f4f7f6;");

        Label title = new Label("Secure Login");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#2c3e50"));
        
        TextField username = new TextField();
        username.setPromptText("Username");
        username.setPrefHeight(40);
        username.setStyle("-fx-background-radius: 5;");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        password.setPrefHeight(40);
        password.setStyle("-fx-background-radius: 5;");
        
        Button loginBtn = new Button("Login");
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.setPrefHeight(40);
        loginBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");

        Hyperlink registerLink = new Hyperlink("Don't have an account? Register here");
        registerLink.setOnAction(e -> showRegistrationScene(stage));

        layout.getChildren().addAll(title, username, password, loginBtn, registerLink);
        return new Scene(layout, 400, 500);

	}
	public void showRegistrationScene(Stage stage) {
	    // This will now have access to 'stage' to change scenes!
	    System.out.println("Switching to Registration...");
	}
	}


