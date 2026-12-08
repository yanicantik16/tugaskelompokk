
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeCombo;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Label messageLabel;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label avgLevelLabel;

    @FXML
    private Label statusLabel;

    private CharacterManager manager;

    @FXML
    public void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );

        messageLabel.setText("");
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {

        if (manager == null) {
            messageLabel.setText("Manager belum tersedia.");
            return;
        }

        String name = nameField.getText().trim();

        // Validasi 1: nama tidak boleh kosong
        if (name.isEmpty()) {
            messageLabel.setText("Nama wajib diisi.");
            return;
        }

        // Validasi 2: panjang nama 3-20 karakter
        if (name.length() < 3 || name.length() > 20) {
            messageLabel.setText(
                "Nama harus terdiri dari 3-20 karakter."
            );
            return;
        }

        // Validasi 3: hanya huruf dan spasi
        if (!name.matches("[A-Za-z ]+")) {
            messageLabel.setText(
                "Nama hanya boleh berisi huruf dan spasi."
            );
            return;
        }

        // Validasi 4: nama tidak boleh duplikat
        if (manager.isNameTaken(name)) {
            messageLabel.setText("Nama karakter sudah digunakan.");
            return;
        }

        CharacterType type = typeCombo.getValue();
        int level = levelSpinner.getValue();

        try {
            Character character = new Character(name, type, level);

            boolean berhasil = manager.addCharacter(character);

            if (berhasil) {
                messageLabel.setText(
                    "Karakter berhasil ditambahkan!"
                );

                handleReset();
                refreshList();
            } else {
                messageLabel.setText(
                    "Karakter gagal ditambahkan."
                );
            }

        } catch (IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void handleReset() {
        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);
        messageLabel.setText("");
    }

    private void refreshList() {

        if (manager == null) {
            return;
        }

        cardsBox.getChildren().clear();

        for (Character character : manager.getAllCharacters()) {

            VBox card = new VBox(5);

            card.setStyle(
                "-fx-padding: 12;" +
                "-fx-background-color: #292940;" +
                "-fx-background-radius: 10;"
            );

            Label nameLabel = new Label(
                character.getName()
            );

            Label detailLabel = new Label(
                "Role: " + character.getType() +
                " | Level: " + character.getLevel() +
                " | HP: " + character.getHitPoints() +
                " | ATK: " + character.getAttackPower()
            );

            nameLabel.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
            );

            detailLabel.setStyle(
                "-fx-text-fill: #dddddd;"
            );

            card.getChildren().addAll(
                nameLabel,
                detailLabel
            );

            cardsBox.getChildren().add(card);
        }

        countLabel.setText(
            "Total Karakter: " + manager.getTotalCharacters()
        );

        avgLevelLabel.setText(
            String.format(
                java.util.Locale.US,
                "Rata-rata Level: %.2f",
                manager.getAverageLevel()
            )
        );

        statusLabel.setText(
            manager.getTotalCharacters() == 0
                ? "Belum ada karakter."
                : "Data karakter berhasil dimuat."
        );
    }
}
