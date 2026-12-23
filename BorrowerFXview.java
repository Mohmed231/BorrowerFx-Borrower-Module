/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BorrworFx;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author Ueser
 */
public class BorrowerFXview extends Application {
        private Borrower borrower;
    private ObservableList<Equipment> availableEquipment;
    private ObservableList<BorrowingRequest> requestRows;

    @Override
    public void start(Stage stage) {
        borrower = new Borrower("Mohammed Yassein", "2513163");

        availableEquipment = FXCollections.observableArrayList(
            new Equipment("Projector"),
            new Equipment("DSLR Camera"),
            new Equipment("Tripod")
        );
        requestRows = FXCollections.observableArrayList();

        Label infoLabel = new Label(
            "Borrower: " + borrower.getName() + " | Matric: " + borrower.getMatricNumber()
        );

        ComboBox<Equipment> equipmentBox = new ComboBox<>(availableEquipment);
        equipmentBox.setPromptText("Select equipment");

        Button makeReqBtn = new Button("Make Request");
        Button cancelReqBtn = new Button("Cancel Selected");

        TableView<BorrowingRequest> table = new TableView<>(requestRows);

        TableColumn<BorrowingRequest, String> itemCol = new TableColumn<>("Equipment");
        itemCol.setCellValueFactory(c ->
            new SimpleStringProperty(c.getValue().getEquipment().getName())
        );

        TableColumn<BorrowingRequest, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(c ->
            new SimpleStringProperty(c.getValue().getStatus())
        );

        table.getColumns().addAll(itemCol, statusCol);

        makeReqBtn.setOnAction(e -> {
            Equipment selected = equipmentBox.getValue();
            BorrowingRequest created = borrower.makeRequest(selected);
            if (created == null) {
                new Alert(Alert.AlertType.WARNING, "Item is not available.").showAndWait();
                return;
            }
            selected.setAvailable(false);
            requestRows.setAll(borrower.getRequests());
            equipmentBox.getSelectionModel().clearSelection();
            equipmentBox.setItems(FXCollections.observableArrayList(availableEquipment));
        });

        cancelReqBtn.setOnAction(e -> {
            BorrowingRequest selectedReq = table.getSelectionModel().getSelectedItem();
            if (selectedReq == null) {
                return;
            }
            boolean cancelled = borrower.cancelRequest(selectedReq);
            if (cancelled) {
                selectedReq.getEquipment().setAvailable(true);
                requestRows.setAll(borrower.getRequests());
                equipmentBox.setItems(FXCollections.observableArrayList(availableEquipment));
            } else {
                new Alert(Alert.AlertType.INFORMATION, "Only pending requests can be cancelled.").showAndWait();
            }
        });

        HBox controls = new HBox(10, equipmentBox, makeReqBtn, cancelReqBtn);
        VBox center = new VBox(10, controls, table);
        center.setPadding(new Insets(12));

        BorderPane root = new BorderPane();
        root.setTop(infoLabel);
        BorderPane.setMargin(infoLabel, new Insets(12));
        root.setCenter(center);

        stage.setTitle("Borrower Dashboard");
        stage.setScene(new Scene(root, 640, 420));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


