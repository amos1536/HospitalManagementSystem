
package org.hms;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.hms.config.DatabaseConfig;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        URL fxmlLocation = Main.class.getResource(
                "/dashboard.fxml"
        );

        if (fxmlLocation == null) {
            throw new RuntimeException("Cannot find patient.fxml!");
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);

        Scene scene = new Scene(loader.load(), 800, 600);

        stage.setTitle("Hospital Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        DatabaseConfig.initDatabase();
        launch(args);
    }
}
