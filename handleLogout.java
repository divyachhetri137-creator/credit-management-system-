package project; // Ensure this matches your folder name

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;

public class handleLogout {

    // All code must be inside a method like this one
    public void showConfirmation(Button logoutButton) {
        
        // 1. Create a Confirmation Alert
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Logout Confirmation");
        alert.setHeaderText("Log out from Credit Ledger?");
        alert.setContentText("Are you sure you want to exit? Any unsaved changes may be lost.");

        // 2. Handle the User's Choice
        if (alert.showAndWait().get() == ButtonType.OK) {
            try {
                // Load the Login Screen
                FXMLLoader loader = new FXMLLoader(getClass().getResource("CreditLedgerLogin.fxml"));
                Scene loginScene = new Scene(loader.load());
                
                Stage stage = new Stage();
                stage.setScene(loginScene);
                stage.setTitle("Credit Ledger - Login");
                stage.show();

                // Close the current Dashboard window
                Stage currentStage = (Stage) logoutButton.getScene().getWindow();
                currentStage.close();
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}