package Controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;

public class DeleteController {

    @FXML private TableView<Manuscript> table;
    @FXML private TableColumn<Manuscript, Integer> colId;
    @FXML private TableColumn<Manuscript, String> colTitle;
    @FXML private TableColumn<Manuscript, String> colAuthor;
    @FXML private TableColumn<Manuscript, String> colYear;
    @FXML private TableColumn<Manuscript, String> colCategory;
    @FXML private TableColumn<Manuscript, String> colConcept;
    @FXML private TableColumn<Manuscript, String> colLocation;
    @FXML private TableColumn<Manuscript, String> colDescription;

    @FXML private TextField searchField;

    ObservableList<Manuscript> list = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getId()).asObject());
        colTitle.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitle()));
        colAuthor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAuthor()));
        colYear.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getYear()));
        colCategory.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCategory()));
        colConcept.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getConcept()));
        colLocation.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLocation()));
        colDescription.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescription()));

        loadData();
    }

    private void loadData() {
        try {
            list.clear();
            Connection con = DbConnection.getConnection();
            String query = "SELECT * FROM manuscripts";

            ResultSet rs = con.createStatement().executeQuery(query);

            while (rs.next()) {
                list.add(new Manuscript(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("year"),
                        rs.getString("category"),
                        rs.getString("concept"),
                        rs.getString("location"),
                        rs.getString("description")
                ));
            }

            table.setItems(list);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleSearch() {

        String keyword = searchField.getText().toLowerCase();

        ObservableList<Manuscript> filtered = FXCollections.observableArrayList();

        for (Manuscript m : list) {
            if (m.getTitle().toLowerCase().contains(keyword) ||
                    m.getAuthor().toLowerCase().contains(keyword)) {
                filtered.add(m);
            }
        }

        table.setItems(filtered);
    }

    @FXML
    public void handleDelete() {

        Manuscript selected = table.getSelectionModel().getSelectedItem();


        // ❌ No row selected
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a row first");
            alert.show();
            return;
        }

        // 🔥 CONFIRMATION POPUP
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText("Delete Manuscript");
        //confirm.setContentText("Are you sure you want to delete this manuscript?");
        confirm.setContentText("Delete manuscript: " + selected.getTitle() + " ?");

        // Wait for user response
        if (confirm.showAndWait().get() == ButtonType.OK) {

            try {
                Connection con = DbConnection.getConnection();

                String query = "DELETE FROM manuscripts WHERE id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, selected.getId());

                int result = ps.executeUpdate();

                if (result > 0) {

                    // ✅ Remove from table
                    table.getItems().remove(selected);

                    Alert success = new Alert(Alert.AlertType.INFORMATION);
                    success.setContentText("Deleted successfully");
                    success.show();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}