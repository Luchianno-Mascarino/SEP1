package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Date;
import model.Game;
import model.GameLibraryManager;

/**
 * Controller for the My Library tab: displaying, searching, sorting,
 * editing, and removing games, plus updating selected game details.
 *
 * @author Yordan
 * @version 1.0
 */
public class GameLibraryViewController
{
  @FXML private TextField searchField;
  @FXML private ComboBox<String> searchCriteriaBox;
  @FXML private Button searchButton;
  @FXML private Button resetButton;
  @FXML private ComboBox<String> sortCriteriaBox;
  @FXML private Button editSelectedButton;
  @FXML private Button removeButton;
  @FXML private Label statusLabel;

  @FXML private TableView<Game> gamesTable;
  @FXML private TableColumn<Game, String> titleColumn;
  @FXML private TableColumn<Game, String> publisherColumn;
  @FXML private TableColumn<Game, String> categoriesColumn;
  @FXML private TableColumn<Game, String> releaseDateColumn;
  @FXML private TableColumn<Game, String> statusColumn;

  private GameLibraryManager manager;
  private MainGUI mainGUI;
  private ArrayList<Game> displayedGames;

  /**
   * Initializes controller fields.
   */
  public GameLibraryViewController()
  {
    displayedGames = new ArrayList<Game>();
  }

  /**
   * Configures combo boxes, table columns, status pills, and row selection listener.
   */
  @FXML
  public void initialize()
  {
    searchCriteriaBox.getItems().addAll("Title & Publisher", "Title", "Publisher");
    searchCriteriaBox.getSelectionModel().selectFirst();

    sortCriteriaBox.getItems().addAll("Title (A-Z)", "Release Date", "Category");
    sortCriteriaBox.getSelectionModel().selectFirst();

    titleColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getTitle()));

    publisherColumn.setCellValueFactory(cellData -> {
      if (cellData.getValue().getPublisher() != null)
      {
        return new SimpleStringProperty(cellData.getValue().getPublisher().getName());
      }
      return new SimpleStringProperty("");
    });

    categoriesColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getCategoriesText()));

    releaseDateColumn.setCellValueFactory(cellData -> {
      if (cellData.getValue().getReleaseDate() != null)
      {
        return new SimpleStringProperty(cellData.getValue().getReleaseDate().toString());
      }
      return new SimpleStringProperty("");
    });

    statusColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getStatus()));

    statusColumn.setCellFactory(col -> new TableCell<Game, String>() {
      @Override
      protected void updateItem(String status, boolean empty)
      {
        super.updateItem(status, empty);
        getStyleClass().removeAll("pill", "pill-available", "pill-lent");
        if (empty || status == null)
        {
          setText(null);
        }
        else
        {
          setText(status);
          getStyleClass().add("pill");
          if (status.toLowerCase().contains("lent"))
          {
            getStyleClass().add("pill-lent");
          }
          else
          {
            getStyleClass().add("pill-available");
          }
        }
      }
    });

    gamesTable.getSelectionModel().selectedItemProperty().addListener((obs, oldGame, newGame) -> {
      if (mainGUI != null)
      {
        mainGUI.setSelectedGameDetails(newGame);
      }
    });
  }

  /**
   * Connects the shared GameLibraryManager and MainGUI, then loads the table.
   *
   * @param manager the shared GameLibraryManager
   * @param mainGUI the parent MainGUI container
   */
  public void init(GameLibraryManager manager, MainGUI mainGUI)
  {
    this.manager = manager;
    this.mainGUI = mainGUI;
    refreshTable();
  }

  /**
   * Reloads games from the manager, applies sorting, and updates table rows.
   */
  public void refreshTable()
  {
    displayedGames.clear();
    if (manager != null && manager.getGames() != null)
    {
      List<Game> allGames = manager.getGames();
      for (int i = 0; i < allGames.size(); i++)
      {
        displayedGames.add(allGames.get(i));
      }
    }
    applySorting();
    updateTableItems();
  }

  @FXML
  public void handleSearch(ActionEvent e)
  {
    if (e.getSource() == searchButton)
    {
      if (manager == null || manager.getGames().size() == 0)
      {
        showAlert(AlertType.INFORMATION, "Empty Library",
            "No games exist in the collection. Please add a game first.");
        return;
      }

      String query = searchField.getText();
      if (query == null || query.trim().equals(""))
      {
        showAlert(AlertType.WARNING, "Missing Search Text",
            "Please enter a title or publisher to search for.");
        return;
      }

      String lowerQuery = query.trim().toLowerCase();
      String criteria = searchCriteriaBox.getSelectionModel().getSelectedItem();
      if (criteria == null)
      {
        criteria = "Title & Publisher";
      }

      List<Game> allGames = manager.getGames();
      ArrayList<Game> matches = new ArrayList<Game>();

      for (int i = 0; i < allGames.size(); i++)
      {
        Game g = allGames.get(i);
        boolean titleMatch = g.getTitle() != null
            && g.getTitle().toLowerCase().contains(lowerQuery);
        boolean publisherMatch = g.getPublisher() != null
            && g.getPublisher().getName() != null
            && g.getPublisher().getName().toLowerCase().contains(lowerQuery);

        if (criteria.equals("Title") && titleMatch)
        {
          matches.add(g);
        }
        else if (criteria.equals("Publisher") && publisherMatch)
        {
          matches.add(g);
        }
        else if (criteria.equals("Title & Publisher") && (titleMatch || publisherMatch))
        {
          matches.add(g);
        }
      }

      if (matches.size() == 0)
      {
        showAlert(AlertType.INFORMATION, "No Matches Found",
            "No games matched \"" + query.trim() + "\".");
      }
      else
      {
        displayedGames = matches;
        applySorting();
        updateTableItems();
      }
    }
  }

  @FXML
  public void handleReset(ActionEvent e)
  {
    if (e.getSource() == resetButton)
    {
      searchField.clear();
      refreshTable();
    }
  }

  @FXML
  public void handleSort(ActionEvent e)
  {
    if (e.getSource() == sortCriteriaBox)
    {
      applySorting();
      updateTableItems();
    }
  }

  // Writes all games to the file the website reads (website/games-data.js)
  @FXML
  public void handleExport(ActionEvent e)
  {
    if (manager == null)
    {
      return;
    }
    if (manager.exportToWebsite())
    {
      showAlert(AlertType.INFORMATION, "Export Done",
          manager.getGames().size() + " game(s) saved to " + GameLibraryManager.WEBSITE_FILE
              + "\nOpen website/index.html in a browser to see them.");
    }
    else
    {
      showAlert(AlertType.ERROR, "Export Failed",
          "Could not write " + GameLibraryManager.WEBSITE_FILE);
    }
  }

  @FXML
  public void handleEditSelected(ActionEvent e)
  {
    if (e.getSource() == editSelectedButton)
    {
      Game selected = gamesTable.getSelectionModel().getSelectedItem();
      if (selected == null)
      {
        showAlert(AlertType.INFORMATION, "No Game Selected",
            "Please select a game from the table to edit.");
        return;
      }
      if (mainGUI != null)
      {
        mainGUI.switchToEditGame(selected);
      }
    }
  }

  @FXML
  public void handleRemoveGame(ActionEvent e)
  {
    if (e.getSource() == removeButton)
    {
      Game selected = gamesTable.getSelectionModel().getSelectedItem();
      if (selected == null)
      {
        showAlert(AlertType.WARNING, "No Game Selected",
            "Please select a game to remove.");
        return;
      }

      Alert confirm = new Alert(AlertType.CONFIRMATION);
      confirm.setTitle("Confirm Removal");
      confirm.setHeaderText("Remove \"" + selected.getTitle() + "\"?");
      confirm.setContentText("Are you sure you want to remove this game from your library?");

      Optional<ButtonType> result = confirm.showAndWait();
      if (result.isPresent() && result.get() == ButtonType.OK)
      {
        manager.removeGame(selected);
        refreshTable();
        if (mainGUI != null)
        {
          mainGUI.setSelectedGameDetails(null);
          mainGUI.refreshAllTabs();
        }
      }
    }
  }

  private void applySorting()
  {
    String sortBy = sortCriteriaBox.getSelectionModel().getSelectedItem();
    if (sortBy == null)
    {
      sortBy = "Title (A-Z)";
    }

    for (int i = 0; i < displayedGames.size() - 1; i++)
    {
      int minIndex = i;
      for (int j = i + 1; j < displayedGames.size(); j++)
      {
        if (compareGames(displayedGames.get(j), displayedGames.get(minIndex), sortBy) < 0)
        {
          minIndex = j;
        }
      }
      if (minIndex != i)
      {
        Game temp = displayedGames.get(i);
        displayedGames.set(i, displayedGames.get(minIndex));
        displayedGames.set(minIndex, temp);
      }
    }
  }

  private int compareGames(Game g1, Game g2, String sortBy)
  {
    if (sortBy.equals("Release Date"))
    {
      Date d1 = g1.getReleaseDate();
      Date d2 = g2.getReleaseDate();
      if (d1 == null && d2 == null)
      {
        return 0;
      }
      if (d1 == null)
      {
        return 1;
      }
      if (d2 == null)
      {
        return -1;
      }
      int dateCompare = d1.compareTo(d2);
      if (dateCompare != 0)
      {
        return dateCompare;
      }
      String t1 = g1.getTitle() != null ? g1.getTitle() : "";
      String t2 = g2.getTitle() != null ? g2.getTitle() : "";
      return t1.compareToIgnoreCase(t2);
    }
    else if (sortBy.equals("Category"))
    {
      String c1 = g1.getCategoriesText();
      String c2 = g2.getCategoriesText();
      int catCompare = c1.compareToIgnoreCase(c2);
      if (catCompare != 0)
      {
        return catCompare;
      }
      String t1 = g1.getTitle() != null ? g1.getTitle() : "";
      String t2 = g2.getTitle() != null ? g2.getTitle() : "";
      return t1.compareToIgnoreCase(t2);
    }
    else
    {
      String t1 = g1.getTitle() != null ? g1.getTitle() : "";
      String t2 = g2.getTitle() != null ? g2.getTitle() : "";
      return t1.compareToIgnoreCase(t2);
    }
  }

  private void updateTableItems()
  {
    gamesTable.getItems().clear();
    for (int i = 0; i < displayedGames.size(); i++)
    {
      gamesTable.getItems().add(displayedGames.get(i));
    }
    if (displayedGames.size() == 0)
    {
      statusLabel.setText("0 games in library");
    }
    else
    {
      statusLabel.setText(displayedGames.size() + " game(s) displayed");
    }
  }

  private void showAlert(AlertType type, String title, String message)
  {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}

    alert.setContentText(message);
    alert.showAndWait();
  }
}
