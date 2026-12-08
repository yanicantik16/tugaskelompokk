
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.CharacterController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        CharacterManager manager = new CharacterManager();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/unpri/charactermanager/view/CharacterView.fxml"
                )
        );

        Scene scene = new Scene(loader.load());

        CharacterController controller = loader.getController();
        controller.setManager(manager);

        stage.setTitle("Character Manager v0.7");
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(600);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
