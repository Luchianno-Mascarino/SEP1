package view;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import model.Game;
import model.GameLibraryManager;

/**
 * Main GUI container with the four application tabs and shared Selected Game Details bar.
 *
 * @author Yordan
 * @version 1.0
 */
public class MainGUI
{
  private BorderPane root;
  private TabPane tabPane;
  private Label detailsHeadingLabel;
  private Label detailsDescriptionLabel;
  private GameLibraryManager manager;

  private Tab libraryTab;
  private Tab editTab;
  private GameLibraryViewController libraryController;
  private GameViewController gameController;
  private RandomGameTabController randomController;
  private RecommendationsTabController recommendationController;

  /**
   * Builds the main layout, loads all four FXML views, and wires shared controllers.
   *
   * @param manager the shared GameLibraryManager instance
   * @throws IOException if any FXML file fails to load
   */
  public MainGUI(GameLibraryManager manager) throws IOException
  {
    this.manager = manager;
    root = new BorderPane();
    root.getStyleClass().add("app-root");

    tabPane = new TabPane();

    // Tab 1: My Library (Yordan)
    FXMLLoader libraryLoader = new FXMLLoader();
    libraryLoader.setLocation(getClass().getResource("GameLibraryView.fxml"));
    Parent libraryView = libraryLoader.load();
    libraryController = libraryLoader.getController();
    libraryController.init(manager, this);
    libraryTab = new Tab("My Library", libraryView);
    libraryTab.setClosable(false);

    // Tab 2: Add / Edit Game (Alex)
    FXMLLoader gameLoader = new FXMLLoader();
    gameLoader.setLocation(getClass().getResource("GameViewController.fxml"));
    Parent gameView = gameLoader.load();
    gameController = gameLoader.getController();
    gameController.init(manager, this);
    editTab = new Tab("Add / Edit Game", gameView);
    editTab.setClosable(false);

    // Tab 3: Random Game (Sebastian)
    FXMLLoader randomLoader = new FXMLLoader();
    randomLoader.setLocation(getClass().getResource("RandomGameTab.fxml"));
    Parent randomView = randomLoader.load();
    randomController = randomLoader.getController();
    randomController.init(manager, this);
    Tab randomTab = new Tab("Random Game", randomView);
    randomTab.setClosable(false);

    // Tab 4: Recommendations (Luchianno)
    FXMLLoader recLoader = new FXMLLoader();
    recLoader.setLocation(getClass().getResource("RecommendationsTabController.fxml"));
    Parent recView = recLoader.load();
    recommendationController = recLoader.getController();
    recommendationController.init(manager, this);
    Tab recTab = new Tab("Recommendations", recView);
    recTab.setClosable(false);

    tabPane.getTabs().addAll(libraryTab, editTab, randomTab, recTab);
    root.setCenter(tabPane);

    // Bottom Selected Game Details panel
    VBox detailsBox = new VBox(6);
    detailsBox.setPadding(new Insets(10, 16, 14, 16));
    detailsBox.getStyleClass().add("details-panel");

    detailsHeadingLabel = new Label("Selected Game Details");
    detailsHeadingLabel.getStyleClass().add("details-heading");

    detailsDescriptionLabel = new Label("Select a game to view its description.");
    detailsDescriptionLabel.setWrapText(true);
    detailsDescriptionLabel.getStyleClass().add("details-description");

    detailsBox.getChildren().addAll(detailsHeadingLabel, detailsDescriptionLabel);
    root.setBottom(detailsBox);

    tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
      refreshAllTabs();
    });
  }

  /**
   * Returns the root container node to place in the Scene.
   *
   * @return the root BorderPane
   */
  public BorderPane getRoot()
  {
    return root;
  }

  /**
   * Updates the Selected Game Details bar at the bottom of the window.
   *
   * @param game the selected game whose description should be shown
   */
  public void setSelectedGameDetails(Game game)
  {
    if (game == null)
    {
      detailsHeadingLabel.setText("Selected Game Details");
      detailsDescriptionLabel.setText("Select a game to view its description.");
    }
    else
    {
      detailsHeadingLabel.setText("Selected Game Details");
      detailsDescriptionLabel.setText(game.getDescription());
    }
  }

  /**
   * Switches to the Add / Edit Game tab and loads the chosen game for editing.
   *
   * @param game the game selected in My Library to edit
   */
  public void switchToEditGame(Game game)
  {
    tabPane.getSelectionModel().select(editTab);
    if (gameController != null && game != null)
    {
      gameController.setGameToEdit(game);
    }
  }

  /**
   * Switches back to the My Library tab.
   */
  public void showLibraryTab()
  {
    tabPane.getSelectionModel().select(libraryTab);
  }

  /**
   * Refreshes views when data changes or tabs switch.
   */
  public void refreshAllTabs()
  {
    if (libraryController != null)
    {
      libraryController.refreshTable();
    }
    if (gameController != null)
    {
      gameController.refresh();
    }
    if (randomController != null)
    {
      randomController.refreshCategories();
    }
    if (recommendationController != null)
    {
      recommendationController.refreshGames();
    }
  }
}
