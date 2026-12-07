package view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import model.Category;
import model.Game;
import model.GameLibraryManager;

/**
 * Controller for the Random Game tab:
 * lets the user pick a random game from the library,
 * either from all games or from one chosen category.
 */

public class RandomGameTabController
{
  @FXML private ComboBox<String> categoryBox;
  @FXML private Label titleLabel;
  @FXML private Label publisherLabel;
  @FXML private Label releaseDateLabel;
  @FXML private Label categoriesLabel;
  @FXML private Label statusLabel;
  @FXML private TextArea descriptionArea;

  private MainGUI mainGUI;
  private GameLibraryManager manager;

  /**
   * Sets up the tab. Called once when the program starts.
   *
   * @param manager the manager used to get the games
   * @param mainGUI the main window that holds all the tabs
   */

  public void init(GameLibraryManager manager, MainGUI mainGUI)
  {
    this.mainGUI = mainGUI;
    this.manager = manager;
    descriptionArea.setEditable(false);
    descriptionArea.setWrapText(true);
    reset();
  }

  /**
   * Updates the category list, for example after games were added or changed.
   * The chosen category stays selected if it still exists.
   */
  public void refreshCategories()
  {
    String oldChoice = categoryBox.getValue();
    fillCategories();
    if (oldChoice != null && categoryBox.getItems().contains(oldChoice))
    {
      categoryBox.setValue(oldChoice);
    }
  }

  /**
   * Resets the tab: refills the category list and clears the shown game.
   */
  public void reset()
  {
    fillCategories();
    clearChosenGame();
  }

  /**
   * Fills the category box with "All Categories" and every category in the library.
   */
  private void fillCategories()
  {
    categoryBox.getItems().clear();
    categoryBox.getItems().add("All Categories");
    for (Category category : manager.getAllCategories())
    {
      categoryBox.getItems().add(category.getName());
    }
    categoryBox.getSelectionModel().selectFirst();
  }


  /**
   * Called when the "Pick Random Game" button is pressed.
   * Picks a random game from the chosen category and shows it,
   * or shows a message if there are no games to pick from.
   */
  @FXML
  public void pickRandomGamePressed()
  {
    String selected = categoryBox.getValue();
    Category category = null;
    if (selected != null && !selected.equals("All Categories"))
    {
      category = new Category(selected);
    }

    Game game = manager.getRandomGame(category);

    if (game == null)
    {
      clearChosenGame();
      if (manager.getAllGames().size() == 0)
      {
        titleLabel.setText("No games available");
      }
      else
      {
        titleLabel.setText("No games found in this category");
      }
      return;
    }

    showGame(game);
  }


  /**
   * Shows the details of a game in the "Chosen Game" box.
   *
   * @param game the game to show
   */
  private void showGame(Game game)
  {
    titleLabel.setText(game.getTitle());
    if (game.getPublisher() != null)
    {
      publisherLabel.setText(game.getPublisher().getName());
    }
    else
    {
      publisherLabel.setText("");
    }
    if (game.getReleaseDate() != null)
    {
      releaseDateLabel.setText(game.getReleaseDate().toString());
    }
    else
    {
      releaseDateLabel.setText("");
    }
    categoriesLabel.setText(game.getCategoriesText());
    statusLabel.setText(game.getStatus());
    descriptionArea.setText(game.getDescription());
  }

  /**
   * Clears all the details in the "Chosen Game" box.
   */
  private void clearChosenGame()
  {
    titleLabel.setText("");
    publisherLabel.setText("");
    releaseDateLabel.setText("");
    categoriesLabel.setText("");
    statusLabel.setText("");
    descriptionArea.setText("");
  }
}