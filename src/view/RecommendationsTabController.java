package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import model.Category;
import model.Game;
import model.GameLibrary;
import model.GameLibraryManager;

import java.util.ArrayList;

public class RecommendationsTabController {

  private MainGUI mainGUI;
  private GameLibraryManager manager;

  @FXML
  private ComboBox<String> categoryBox;

  @FXML
  private ListView<Game> recommendationList;

  public void init(GameLibraryManager manager, MainGUI mainGUI) {
    this.mainGUI = mainGUI;
    this.manager = manager;
    reset();
  }

  // Updates the category list and clears the old recommendations (called when the tab is opened)
  public void refreshGames() {
    String oldChoice = categoryBox.getValue();
    reset();
    if (oldChoice != null && categoryBox.getItems().contains(oldChoice)) {
      categoryBox.setValue(oldChoice);
    }
  }

  public void reset() {
    categoryBox.getItems().clear();
    categoryBox.getItems().add("All Played Categories");

    GameLibrary library = manager.getAllGames();
    ArrayList<Game> playedGames = library.getPlayedGames();

    for (int i = 0; i < playedGames.size(); i++) {
      ArrayList<Category> cats = playedGames.get(i).getCategories();
      for (int j = 0; j < cats.size(); j++) {
        String catName = cats.get(j).getName();
        if (!categoryBox.getItems().contains(catName)) {
          categoryBox.getItems().add(catName);
        }
      }
    }

    categoryBox.getSelectionModel().selectFirst();
    recommendationList.getItems().clear();
  }

  @FXML
  public void generateRecommendationsPressed() {
    recommendationList.getItems().clear();


    GameLibrary library = manager.getAllGames();
    if (library.getPlayedGames().isEmpty()) {
      showInfo("Mark some games as played first");
      return;
    }

    String selected = categoryBox.getValue();
    Category category = null;
    if (selected != null && !selected.equals("All Played Categories")) {
      category = new Category(selected);
    }


    ArrayList<Game> recommendations = manager.getRecommendations(category);


    if (recommendations.isEmpty()) {
      showInfo("No recommendations available");
    } else {
      recommendationList.getItems().addAll(recommendations);
    }
  }

  private void showInfo(String message) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}