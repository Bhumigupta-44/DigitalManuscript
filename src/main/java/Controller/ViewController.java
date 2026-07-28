package Controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.*;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import java.util.List;
import java.util.ArrayList;

public class ViewController {

    @FXML private TableView<Manuscript> table;
    @FXML private TextField searchField;

    @FXML private TableColumn<Manuscript, Integer> colId;
    @FXML private TableColumn<Manuscript, String> colTitle;
    @FXML private TableColumn<Manuscript, String> colAuthor;
    @FXML private TableColumn<Manuscript, String> colYear;
    @FXML private TableColumn<Manuscript, String> colCategory;
    @FXML private TableColumn<Manuscript, String> colConcept;
    @FXML private TableColumn<Manuscript, String> colLocation;
    @FXML private TableColumn<Manuscript, String> colDescription;
    @FXML private ComboBox<String> categoryFilter;
    @FXML private ComboBox<String> conceptFilter;
    @FXML private Label countLabel;

    ObservableList<Manuscript> list = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // 🔹 Set table columns
        colId.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getId()).asObject());
        colTitle.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitle()));
        colAuthor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAuthor()));
        colYear.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getYear()));
        colCategory.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCategory()));
        colConcept.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getConcept()));
        colLocation.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLocation()));
        colDescription.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescription()));

        loadData();

        // 🔥 Row click → show details
        table.setOnMouseClicked(event -> {
            Manuscript m = table.getSelectionModel().getSelectedItem();
            if (m != null) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Manuscript Details");
                alert.setHeaderText(m.getTitle());

                alert.setContentText(
                        "Author: " + m.getAuthor() +
                                "\nYear: " + m.getYear() +
                                "\nCategory: " + m.getCategory() +
                                "\nConcept: " + m.getConcept() +
                                "\nLocation: " + m.getLocation() +
                                "\n\nDescription:\n" + m.getDescription()
                );

                alert.showAndWait();
            }
        });

        categoryFilter.setItems(FXCollections.observableArrayList(
                "Religious", "Epic", "Vedic", "Philosophy", "Medical", "Literature", "Political", "Art", "Buddhist"
        ));

        conceptFilter.setItems(FXCollections.observableArrayList(
                "Krishna Philosophy", "War Ethics", "Ayurveda", "Surgery",
                "Hymns", "Rituals", "Yoga", "Poetry", "Ethics"
        ));
        table.setRowFactory(tv -> {
            TableRow<Manuscript> row = new TableRow<>();

            row.setOnMouseEntered(e -> {
                if (!row.isEmpty()) {
                    row.setStyle("-fx-background-color:#f1f2f6;");
                }
            });

            row.setOnMouseExited(e -> {
                row.setStyle("");
            });

            return row;
        });
    }

    private List<String> expandQuery(String input) {

        input = input.toLowerCase();

        List<String> keywords = new ArrayList<>();
        keywords.add(input);

        // 🔥 Semantic mapping
        if (input.contains("krishna")) {
            keywords.add("bhakti");
            keywords.add("gita");
            keywords.add("mahabharata");
        }

        if (input.contains("war")) {
            keywords.add("battle");
            keywords.add("kurukshetra");
        }

        if (input.contains("yoga")) {
            keywords.add("meditation");
            keywords.add("philosophy");
        }

        if (input.contains("vedic")) {
            keywords.add("ritual");
            keywords.add("scripture");
        }

        return keywords;
    }
    @FXML
    public void handleFilter() {

        String selectedCategory = categoryFilter.getValue();
        String selectedConcept = conceptFilter.getValue();

        ObservableList<Manuscript> filteredList = FXCollections.observableArrayList();

        for (Manuscript m : list) {

            boolean matchesCategory = (selectedCategory == null ||
                    m.getCategory().equalsIgnoreCase(selectedCategory));

            boolean matchesConcept = (selectedConcept == null ||
                    m.getConcept().equalsIgnoreCase(selectedConcept));

            if (matchesCategory && matchesConcept) {
                filteredList.add(m);
            }
        }

        table.setItems(filteredList);
    }
    @FXML
    public void handleClearFilter() {

        // Clear dropdown selections
        categoryFilter.setValue(null);
        conceptFilter.setValue(null);

        // Reset table to full list
        table.setItems(list);

        System.out.println("Filter cleared");
    }
    private String safe(String s) {
        return s == null ? "" : s;
    }
    // 🔍 SEARCH
    @FXML
    public void handleSearch() {

        String keyword = searchField.getText();

        if (keyword == null || keyword.trim().isEmpty()) {
            table.setItems(list);
            return;
        }

        keyword = keyword.toLowerCase().trim();

        // 🔥 MULTI-KEYWORD SEMANTIC EXPANSION
        List<String> keywords = new ArrayList<>();
        keywords.add(keyword);

        if (keyword.contains("krishna")) {
            keywords.add("gita");
            keywords.add("bhakti");
            keywords.add("mahabharata");
        }
        if (keyword.contains("war")) {
            keywords.add("battle");
            keywords.add("kurukshetra");
        }
        if (keyword.contains("medical") || keyword.contains("health")) {
            keywords.add("ayurveda");
            keywords.add("healing");
        }
        if (keyword.contains("vedic") || keyword.contains("veda")) {
            keywords.add("hymns");
            keywords.add("rituals");
        }
        if (keyword.contains("yoga")) {
            keywords.add("meditation");
            keywords.add("philosophy");
        }
        if (keyword.contains("law")) {
            keywords.add("social code");
            keywords.add("ethics");
        }

        ObservableList<Manuscript> filteredList = FXCollections.observableArrayList();

        for (Manuscript m : list) {

            String data = (
                    safe(m.getTitle()) + " " +
                            safe(m.getAuthor()) + " " +
                            safe(m.getCategory()) + " " +
                            safe(m.getConcept()) + " " +
                            safe(m.getLocation()) + " " +
                            safe(m.getDescription())
            ).toLowerCase();

            for (String key : keywords) {
                if (data.contains(key)) {
                    filteredList.add(m);
                    break;
                }
            }
        }

        table.setItems(filteredList);

        if (filteredList.isEmpty()) {
            System.out.println("No results found for: " + keyword);
        }
    }
    // 📥 LOAD DATA FROM DB
    private void loadData() {
        try {
            list.clear();

            Connection con = DbConnection.getConnection();
            String query = "SELECT * FROM manuscripts";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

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
            countLabel.setText("Total Manuscripts: " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}