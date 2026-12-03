package view;

import javafx.fxml.FXML;
import javafx.scene.control.TabPane;
import model.Game;
import model.GameLibraryManager;

public class MainViewController
{
  @FXML private TabPane tabPane;
  @FXML private MyLibraryTabController myLibraryTabController;
  @FXML private AddEditGameTabController addEditGameTabController;
  @FXML private RandomGameTabController randomGameTabController;
  @FXML private RecommendationsTabController recommendationsTabController;


  private GameLibraryManager manager;





}
