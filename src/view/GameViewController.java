package view;

import java.time.LocalDate;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import model.Category;
import model.Date;
import model.Game;
import model.GameLibraryManager;
import model.Publisher;

/**
 * Controller for the "Add / Edit Game" tab.
 * The tab is a form. It is used to add a new game, or to change a game
 * that was chosen with "Edit Selected" in the My Library tab.
 * Categories are chosen with check boxes, so nothing has to be typed.
 */
public class GameViewController
{
  private GameLibraryManager manager;
  private MainGUI mainGUI;

  // The game that is being edited. null means the form adds a new game.
  private Game gameBeingEdited;

  // One check box for every category the user can choose
  private ArrayList<CheckBox> categoryBoxes = new ArrayList<CheckBox>();

  // These are connected to the fx:id names in GameViewController.fxml
  @FXML private Label headingLabel;
  @FXML private TextField titleField;
  @FXML private TextField publisherField;
  @FXML private FlowPane categoryPane;
  @FXML private DatePicker releaseDatePicker;
  @FXML private TextArea descriptionArea;
  @FXML private CheckBox playedBox;
  @FXML private CheckBox favouriteBox;
  @FXML private Button saveButton;
  @FXML private Label messageLabel;

  // JavaFX calls this by itself once the FXML file has been loaded
  @FXML
  private void initialize()
  {
    fillCategoryChoices(new ArrayList<String>());
  }

  // Gives the controller the library it should use
  public void init(GameLibraryManager manager, MainGUI mainGUI)
  {
    this.manager = manager;
    this.mainGUI = mainGUI;
    refresh();
  }

  // Called from the My Library tab: puts the game in the form so it can be changed
  public void setGameToEdit(Game game)
  {
    if (game == null)
    {
      return;
    }
    gameBeingEdited = game;

    headingLabel.setText("Edit Game");
    saveButton.setText("Save Changes");
    messageLabel.setText("");

    titleField.setText(game.getTitle());
    if (game.getPublisher() != null)
    {
      publisherField.setText(game.getPublisher().getName());
    }
    else
    {
      publisherField.setText("");
    }

    Date date = game.getReleaseDate();
    if (date != null)
    {
      releaseDatePicker.setValue(LocalDate.of(date.getYear(), date.getMonth(), date.getDay()));
    }
    else
    {
      releaseDatePicker.setValue(null);
    }

    descriptionArea.setText(game.getDescription());
    playedBox.setSelected(game.isPlayed());
    favouriteBox.setSelected(game.isFavourite());

    // Tick the categories the game already has
    ArrayList<String> names = new ArrayList<String>();
    for (int i = 0; i < game.getCategories().size(); i++)
    {
      names.add(game.getCategories().get(i).getName());
    }
    fillCategoryChoices(names);
  }

  // Called when the data changed or the tab was opened.
  // Keeps what the user typed, but updates the category choices.
  public void refresh()
  {
    // If the game that is being edited was removed, the form starts over
    if (manager != null && gameBeingEdited != null && !manager.getGames().contains(gameBeingEdited))
    {
      clearForm();
    }
    fillCategoryChoices(getCheckedCategories());
  }

  //  button handlers

  @FXML
  private void onSave()
  {
    String title = titleField.getText().trim();
    if (title.equals(""))
    {
      showError("The title can't be empty.");
      return;
    }

    boolean isNew = (gameBeingEdited == null);
    Game game;
    if (isNew)
    {
      game = new Game(title);
    }
    else
    {
      game = gameBeingEdited;
      game.setTitle(title);
    }

    String publisherText = publisherField.getText().trim();
    if (publisherText.equals(""))
    {
      game.removePublisher();
    }
    else
    {
      game.setPublisher(new Publisher(publisherText));
    }

    game.removeCategory();
    ArrayList<String> checked = getCheckedCategories();
    for (int i = 0; i < checked.size(); i++)
    {
      game.addCategory(new Category(checked.get(i)));
    }

    LocalDate chosen = releaseDatePicker.getValue();
    if (chosen == null)
    {
      game.removeDate();
    }
    else
    {
      game.setReleaseDate(new Date(chosen.getDayOfMonth(), chosen.getMonthValue(), chosen.getYear()));
    }

    game.setDescription(descriptionArea.getText().trim());
    game.setPlayed(playedBox.isSelected());
    game.setFavorite(favouriteBox.isSelected());

    if (isNew)
    {
      manager.addGame(game); // addGame also saves
    }
    else
    {
      manager.save(); // the game was changed, so the library must be saved again
    }

    clearForm();
    if (isNew)
    {
      messageLabel.setText("\"" + title + "\" was added to your library.");
    }

    if (mainGUI != null)
    {
      mainGUI.refreshAllTabs();
      if (!isNew)
      {
        mainGUI.showLibraryTab();
      }
    }
  }

  @FXML
  private void onClear()
  {
    clearForm();
  }

  //  helpers

  // Empties the form and goes back to "add" mode
  private void clearForm()
  {
    gameBeingEdited = null;
    headingLabel.setText("Add Game");
    saveButton.setText("Add Game");
    messageLabel.setText("");

    titleField.clear();
    publisherField.clear();
    releaseDatePicker.setValue(null);
    descriptionArea.clear();
    playedBox.setSelected(false);
    favouriteBox.setSelected(false);
    fillCategoryChoices(new ArrayList<String>());
  }

  // The names of the ticked categories
  private ArrayList<String> getCheckedCategories()
  {
    ArrayList<String> checked = new ArrayList<String>();
    for (int i = 0; i < categoryBoxes.size(); i++)
    {
      if (categoryBoxes.get(i).isSelected())
      {
        checked.add(categoryBoxes.get(i).getText());
      }
    }
    return checked;
  }

  // Makes one check box for each category: first the standard ones, then any other
  // category that already exists in the library. The names in "checked" are ticked.
  private void fillCategoryChoices(ArrayList<String> checked)
  {
    ArrayList<String> names = new ArrayList<String>();
    for (int i = 0; i < Category.DEFAULT_NAMES.length; i++)
    {
      names.add(Category.DEFAULT_NAMES[i]);
    }
    if (manager != null)
    {
      ArrayList<Category> existing = manager.getAllCategories();
      for (int i = 0; i < existing.size(); i++)
      {
        String name = existing.get(i).getName();
        if (name != null && !names.contains(name))
        {
          names.add(name);
        }
      }
    }

    categoryPane.getChildren().clear();
    categoryBoxes.clear();
    for (int i = 0; i < names.size(); i++)
    {
      CheckBox box = new CheckBox(names.get(i));
      box.setSelected(checked.contains(names.get(i)));
      categoryBoxes.add(box);
      categoryPane.getChildren().add(box);
    }
  }

  private void showError(String message)
  {
    Alert alert = new Alert(Alert.AlertType.ERROR, message);
    alert.setHeaderText(null);
    if (titleField.getScene() != null)
    {
      alert.getDialogPane().getStylesheets().addAll(titleField.getScene().getStylesheets());
    }
    alert.showAndWait();
  }
}
