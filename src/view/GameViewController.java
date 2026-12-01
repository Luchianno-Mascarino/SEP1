package view;

import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import model.Category;
import model.Date;
import model.Game;
import model.GameLibraryManager;
import model.Publisher;

public class GameViewController
{
  // The choices in the "Sort by" box
  private static final String SORT_TITLE = "Title";
  private static final String SORT_PUBLISHER = "Publisher";
  private static final String SORT_RELEASE = "Release Date";
  private static final String SORT_STATUS = "Status";

  private GameLibraryManager manager;

  // These are connected to the fx:id names in GameViewController.fxml
  @FXML private TextField searchField;
  @FXML private ComboBox<String> sortBox;
  @FXML private TableView<Game> gameTable;
  @FXML private TableColumn<Game, Object> titleCol;
  @FXML private TableColumn<Game, Object> publisherCol;
  @FXML private TableColumn<Game, Object> categoriesCol;
  @FXML private TableColumn<Game, Object> releaseCol;
  @FXML private TableColumn<Game, Object> statusCol;
  @FXML private TextArea detailsArea;

  // JavaFX calls this by itself once the FXML file has been loaded
  @FXML
  private void initialize()
  {
    // Each column shows the value of a getter in Game:
    // "title" -> getTitle(), "publisher" -> getPublisher(), and so on
    titleCol.setCellValueFactory(new PropertyValueFactory<Game, Object>("title"));
    publisherCol.setCellValueFactory(new PropertyValueFactory<Game, Object>("publisher"));
    categoriesCol.setCellValueFactory(new PropertyValueFactory<Game, Object>("categoriesText"));
    releaseCol.setCellValueFactory(new PropertyValueFactory<Game, Object>("relseaseDate"));
    statusCol.setCellValueFactory(new PropertyValueFactory<Game, Object>("status"));

    sortBox.getItems().add(SORT_TITLE);
    sortBox.getItems().add(SORT_PUBLISHER);
    sortBox.getItems().add(SORT_RELEASE);
    sortBox.getItems().add(SORT_STATUS);
    sortBox.getSelectionModel().selectFirst();
  }

  // Gives the controller the library it should show
  public void init(GameLibraryManager manager)
  {
    this.manager = manager;
    refresh();
  }

  //  button handlers

  @FXML
  private void onAdd()
  {
    Game newGame = new Game("");
    boolean saved = showGameForm(newGame, true);
    if (saved)
    {
      manager.addGame(newGame);
      refresh();
      gameTable.getSelectionModel().select(newGame);
      showDetails(newGame);
    }
  }

  @FXML
  private void onEditSelected()
  {
    Game selected = gameTable.getSelectionModel().getSelectedItem();
    if (selected == null)
    {
      showMessage(Alert.AlertType.INFORMATION, "Select a game in the table first.");
      return;
    }

    boolean saved = showGameForm(selected, false);
    if (saved)
    {
      refresh();
      gameTable.getSelectionModel().select(selected);
      showDetails(selected);
    }
  }

  @FXML
  private void onRemove()
  {
    Game selected = gameTable.getSelectionModel().getSelectedItem();
    if (selected == null)
    {
      showMessage(Alert.AlertType.INFORMATION, "Select a game in the table first.");
      return;
    }

    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
        "Remove \"" + selected.getTitle() + "\" from your library?", ButtonType.YES, ButtonType.NO);
    confirm.setHeaderText(null);
    useStyle(confirm);
    confirm.showAndWait();

    if (confirm.getResult() == ButtonType.YES)
    {
      manager.removeGame(selected);
      refresh();
    }
  }

  // Called when a key is released in the search field
  @FXML
  private void onSearch()
  {
    refresh();
  }

  // Called when another choice is picked in the "Sort by" box
  @FXML
  private void onSortChanged()
  {
    refresh();
  }

  // Called when the table is clicked or a key is used in it
  @FXML
  private void onTableClicked()
  {
    showDetails(gameTable.getSelectionModel().getSelectedItem());
  }

  //  table

  // Fills the table again: first search, then sort
  public void refresh()
  {
    if (manager == null)
    {
      return;
    }

    String search = searchField.getText().trim().toLowerCase();

    // 1. Find the games that match the search text
    ArrayList<Game> shown = new ArrayList<Game>();
    ArrayList<Game> allGames = new ArrayList<Game>(manager.getGames());
    for (int i = 0; i < allGames.size(); i++)
    {
      Game game = allGames.get(i);
      if (matchesSearch(game, search))
      {
        shown.add(game);
      }
    }

    // 2. Sort them the way the "Sort by" box says
    sortGames(shown, sortBox.getValue());

    // 3. Put them in the table (and keep the selected game selected if it is still there)
    Game selected = gameTable.getSelectionModel().getSelectedItem();
    gameTable.getItems().clear();
    gameTable.getItems().addAll(shown);
    if (selected != null && shown.contains(selected))
    {
      gameTable.getSelectionModel().select(selected);
    }
    showDetails(gameTable.getSelectionModel().getSelectedItem());
  }

  // True if the search text is empty or found in the title, publisher or categories
  private boolean matchesSearch(Game game, String search)
  {
    if (search.equals(""))
    {
      return true;
    }
    if (publisherName(game).toLowerCase().contains(search))
    {
      return true;
    }
    if (game.getCategoriesText().toLowerCase().contains(search))
    {
      return true;
    }
    return game.getTitle().toLowerCase().contains(search);
  }

  // Selection sort: puts the smallest game first, then the next smallest, and so on
  private void sortGames(ArrayList<Game> games, String sortBy)
  {
    for (int i = 0; i < games.size() - 1; i++)
    {
      int smallest = i;
      for (int j = i + 1; j < games.size(); j++)
      {
        if (comesBefore(games.get(j), games.get(smallest), sortBy))
        {
          smallest = j;
        }
      }
      Game temp = games.get(i);
      games.set(i, games.get(smallest));
      games.set(smallest, temp);
    }
  }

  // True if game a should be placed before game b
  private boolean comesBefore(Game a, Game b, String sortBy)
  {
    int result = 0;

    if (SORT_PUBLISHER.equals(sortBy))
    {
      result = publisherName(a).compareToIgnoreCase(publisherName(b));
    }
    else if (SORT_RELEASE.equals(sortBy))
    {
      result = compareDates(a.getRelseaseDate(), b.getRelseaseDate());
    }
    else if (SORT_STATUS.equals(sortBy))
    {
      result = statusNumber(a) - statusNumber(b);
    }

    // Same value (or sorting by title)? Then the title decides
    if (result == 0)
    {
      result = a.getTitle().compareToIgnoreCase(b.getTitle());
    }
    return result < 0;
  }

  // Negative if an is earlier than b. A game without a date goes last.
  private int compareDates(Date a, Date b)
  {
    if (a == null && b == null)
    {
      return 0;
    }
    if (a == null)
    {
      return 1;
    }
    if (b == null)
    {
      return -1;
    }
    return a.compareTo(b);
  }

  // Favourites first (0), then played games (1), then games not played (2)
  private int statusNumber(Game game)
  {
    if (game.isFavourite())
    {
      return 0;
    }
    if (game.isPlayed())
    {
      return 1;
    }
    return 2;
  }

  // Shows only the description of the game in the text area at the bottom
  private void showDetails(Game game)
  {
    if (game == null)
    {
      detailsArea.setText("");
      return;
    }

    detailsArea.setText(game.getDescription());
  }

  //  add/edit form

  // Shows a form for the game. The game is only changed when the user presses OK
  // and the input is correct. Returns true if the game was changed.
  private boolean showGameForm(Game game, boolean isNew)
  {
    // Build the form
    Dialog<ButtonType> dialog = new Dialog<ButtonType>();
    if (isNew)
    {
      dialog.setTitle("Add Game");
    }
    else
    {
      dialog.setTitle("Edit Game");
    }
    dialog.getDialogPane().getButtonTypes().add(ButtonType.OK);
    dialog.getDialogPane().getButtonTypes().add(ButtonType.CANCEL);
    useStyle(dialog);

    TextField titleField = new TextField(game.getTitle());
    TextField publisherField = new TextField(publisherName(game));
    TextField categoriesField = new TextField(game.getCategoriesText());
    categoriesField.setPromptText("For example: RPG, Adventure");
    TextField dateField = new TextField();
    if (game.getRelseaseDate() != null)
    {
      dateField.setText(game.getRelseaseDate().toString());
    }
    dateField.setPromptText("day/month/year, for example 24/12/2020");
    TextArea descriptionField = new TextArea(game.getDescription());
    descriptionField.setPrefRowCount(3);
    descriptionField.setWrapText(true);
    CheckBox playedBox = new CheckBox("Played");
    playedBox.setSelected(game.isPlayed());
    CheckBox favouriteBox = new CheckBox("Favourite");
    favouriteBox.setSelected(game.isFavourite());

    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(8);
    grid.setPadding(new Insets(10));
    grid.add(new Label("Title:"), 0, 0);
    grid.add(titleField, 1, 0);
    grid.add(new Label("Publisher:"), 0, 1);
    grid.add(publisherField, 1, 1);
    grid.add(new Label("Categories:"), 0, 2);
    grid.add(categoriesField, 1, 2);
    grid.add(new Label("Release date:"), 0, 3);
    grid.add(dateField, 1, 3);
    grid.add(new Label("Description:"), 0, 4);
    grid.add(descriptionField, 1, 4);
    grid.add(playedBox, 1, 5);
    grid.add(favouriteBox, 1, 6);
    dialog.getDialogPane().setContent(grid);

    // Show the form again until the input is correct or the user cancels
    while (true)
    {
      dialog.showAndWait();

      if (dialog.getResult() != ButtonType.OK)
      {
        return false; // Cancel
      }

      String title = titleField.getText().trim();
      if (title.equals(""))
      {
        showMessage(Alert.AlertType.ERROR, "The title can't be empty.");
        continue; // go back to the top of the loop and show the form again
      }

      Date date = null;
      String dateText = dateField.getText().trim();
      if (!dateText.equals(""))
      {
        date = readDate(dateText);
        if (date == null)
        {
          showMessage(Alert.AlertType.ERROR, "The date must look like day/month/year, for example 24/12/2020.");
          continue;
        }
      }

      // The input is correct, so now the game can be changed
      game.setTitle(title);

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
      String[] categoryNames = categoriesField.getText().split(",");
      for (int i = 0; i < categoryNames.length; i++)
      {
        String name = categoryNames[i].trim();
        if (!name.equals(""))
        {
          game.addCategory(new Category(name));
        }
      }

      if (date == null)
      {
        game.removeDate();
      }
      else
      {
        game.setReleaseDate(date);
      }

      game.setDescription(descriptionField.getText().trim());
      game.setPlayed(playedBox.isSelected());
      game.setFavorite(favouriteBox.isSelected());
      return true;
    }
  }

  // Turns text like "24/12/2020" into a Date. Returns null if the text is not a date.
  private Date readDate(String text)
  {
    String[] parts = text.split("/");
    if (parts.length != 3)
    {
      return null;
    }

    int day;
    int month;
    int year;
    try
    {
      day = Integer.parseInt(parts[0].trim());
      month = Integer.parseInt(parts[1].trim());
      year = Integer.parseInt(parts[2].trim());
    }
    catch (NumberFormatException e)
    {
      return null; // one of the parts was not a number
    }

    if (day < 1 || day > 31 || month < 1 || month > 12 || year < 1)
    {
      return null;
    }
    return new Date(day, month, year);
  }

  // ----------------------------------------------------------------- helpers

  // The publisher's name, or "" if the game has no publisher
  private String publisherName(Game game)
  {
    if (game.getPublisher() == null || game.getPublisher().getPublisher() == null)
    {
      return "";
    }
    return game.getPublisher().getPublisher();
  }

  private void showMessage(Alert.AlertType type, String message)
  {
    Alert alert = new Alert(type, message);
    alert.setHeaderText(null);
    useStyle(alert);
    alert.showAndWait();
  }

  // Gives a pop-up window the same dark style as the main window
  private void useStyle(Dialog<?> dialog)
  {
    if (gameTable.getScene() != null)
    {
      dialog.getDialogPane().getStylesheets().addAll(gameTable.getScene().getStylesheets());
    }
  }
}