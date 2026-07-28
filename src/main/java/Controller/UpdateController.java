package Controller;

import javafx.beans.property.*;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;

public class UpdateController {

    @FXML private TableView<Manuscript> table;

    @FXML private TableColumn<Manuscript, Integer> colId;
    @FXML private TableColumn<Manuscript, String> colTitle;
    @FXML private TableColumn<Manuscript, String> colAuthor;
    @FXML private TableColumn<Manuscript, String> colYear;
    @FXML private TableColumn<Manuscript, String> colCategory;
    @FXML private TableColumn<Manuscript, String> colConcept;
    @FXML private TableColumn<Manuscript, String> colLocation;
    @FXML private TableColumn<Manuscript, String> colDescription;

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField yearField;
    @FXML private TextField categoryField;
    @FXML private TextField conceptField;
    @FXML private TextField locationField;
    @FXML private TextField descriptionField;

    private ObservableList<Manuscript> list = FXCollections.observableArrayList();
    private Manuscript selected;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getId()).asObject());
        colTitle.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTitle()));
        colAuthor.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAuthor()));
        colYear.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getYear()));
        colCategory.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCategory()));
        colConcept.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getConcept()));
        colLocation.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLocation()));
        colDescription.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDescription()));

        loadData();

        // 🔥 AUTO-FILL ON ROW CLICK
        table.setOnMouseClicked(e -> {
            selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {
                titleField.setText(selected.getTitle());
                authorField.setText(selected.getAuthor());
                yearField.setText(selected.getYear());
                categoryField.setText(selected.getCategory());
                conceptField.setText(selected.getConcept());
                locationField.setText(selected.getLocation());
                descriptionField.setText(selected.getDescription());
            }
        });
    }

    private void loadData() {
        try {
            list.clear();
            Connection con = DbConnection.getConnection();

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM manuscripts");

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
    public void handleUpdate() {

        if (selected == null) {
            System.out.println("Select a row first");
            return;
        }

        try {
            Connection con = DbConnection.getConnection();

            String query = "UPDATE manuscripts SET title=?, author=?, year=?, category=?, concept=?, location=?, description=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, titleField.getText());
            ps.setString(2, authorField.getText());
            ps.setString(3, yearField.getText());
            ps.setString(4, categoryField.getText());
            ps.setString(5, conceptField.getText());
            ps.setString(6, locationField.getText());
            ps.setString(7, descriptionField.getText());
            ps.setInt(8, selected.getId());

            ps.executeUpdate();

            System.out.println("Updated successfully");

            loadData(); // 🔄 refresh

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}