package view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import model.GameLibraryManager;
import model.Game;
import java.util.List;

public class GameRecommendationViewController
{
  private GameLibraryManager manager;

  @FXML
  private ListView<Game> recommendedGamesList;

  @FXML
  private ComboBox<String> categoryComboBox;

  @FXML
  private Label statusLabel;

  public void init(GameLibraryManager manager){
    this.manager = manager;
    reset();
  }

  @FXML
  private void onGenerateRecommendation(){
    List<Game> recs = manager.getRecommendations();

    recommendedGamesList.getItems().clear();

    if(recs.isEmpty()){
      statusLabel.setText("No recommendations found. Mark some games as favourite or played.");
    }
    else {
      statusLabel.setText("");
      recommendedGamesList.getItems().addAll(recs);
    }
  }

  public void reset(){
    categoryComboBox.getItems().clear();
    categoryComboBox.getItems().add("All Played Categories");
    categoryComboBox.getSelectionModel().selectFirst();
    recommendedGamesList.getItems().clear();
    statusLabel.setText("");
  }



}
