package view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import model.Category;
import model.Game;
import model.GameLibraryManager;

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

  public void init(GameLibraryManager manager, MainGUI mainGUI)
  {
    this.mainGUI = mainGUI;
    this.manager = manager;
    descriptionArea.setEditable(false);
    descriptionArea.setWrapText(true);
    reset();
  }

  // Updates the category list (called when the games change or the tab is opened).
  // The chosen category and the shown game stay as they were if they still exist.
  public void refreshCategories()
  {
    String oldChoice = categoryBox.getValue();
    fillCategories();
    if (oldChoice != null && categoryBox.getItems().contains(oldChoice))
    {
      categoryBox.setValue(oldChoice);
    }
  }

  public void reset()
  {
    fillCategories();
    clearChosenGame();
  }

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