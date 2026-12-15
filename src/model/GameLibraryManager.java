package model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utils.MyFileHandler;

/**
 * Class that manages the game library, file saving and website export.
 *
 * @author Group 5
 * @version 1.0
 */
public class GameLibraryManager
{
  /** Default binary file name for saving the library. */
  public static final String DEFAULT_FILE = "games.bin";

  /** Path to the json file used by the website. */
  public static final String WEBSITE_FILE = "src/website/games.json";

  private String fileName;

  private Random random = new Random();
  private GameLibrary library;

  /**
   * No-argument constructor that uses the default file name.
   */
  public GameLibraryManager()
  {
    this(DEFAULT_FILE);
  }

  /**
   * Constructor that sets the file name and loads the library.
   *
   * @param fileName the name of the binary file
   */
  public GameLibraryManager(String fileName)
  {
    this.fileName = fileName;
    this.library = loadLibrary();
  }

  /**
   * Gets the GameLibrary object.
   *
   * @return the game library
   */
  public GameLibrary getAllGames(){
    return library;
  }

  /**
   * Saves the library to the binary file and updates the website json file.
   *
   * @param library the library to save
   */
  public void saveGames(GameLibrary library){
    try
    {
      MyFileHandler.writeToBinaryFile(fileName, library);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    // Update the website file when saving
    exportToWebsite();
  }

  /**
   * Saves the current library to file.
   */
  public void save()
  {
    saveGames(library);
  }

  /**
   * Adds a game to the library and saves it.
   *
   * @param game the game to add
   */
  public void addGame(Game game)
  {
    library.addGame(game);
    saveGames(library);
  }

  /**
   * Gets a list of all games in the library.
   *
   * @return list of all games
   */
  public List<Game> getGames()
  {
    return library.getAllGames();
  }

  /**
   * Gets all categories from the games in the library.
   *
   * @return ArrayList of categories
   */
  public ArrayList<Category> getAllCategories(){
    return library.getAllCategories();
  }

  /**
   * Gets recommended games that have not been played yet.
   * Filters by the given category, or uses categories from played games if null.
   *
   * @param category the category to filter by, or null for all played categories
   * @return ArrayList of recommended games
   */
  public ArrayList<Game> getRecommendations(Category category) {
    ArrayList<Game> recommendations = new ArrayList<>();
    List<Game> unplayedGames = library.getUnplayedGames();

    if(category != null){
      for (int i = 0; i < unplayedGames.size(); i++){
        Game game = unplayedGames.get(i);
        if(game.hasCategory(category)){
          recommendations.add(game);
        }
      }
      return recommendations;
    }

    List<Game> playedGames = library.getPlayedGames();
    List<Category> playedCategories = new ArrayList<>();

    for (int i = 0; i < playedGames.size(); i++) {
      ArrayList<Category> cats = playedGames.get(i).getCategories();
      for (int j = 0; j < cats.size(); j++) {
        if (!playedCategories.contains(cats.get(j))) {
          playedCategories.add(cats.get(j));
        }
      }
    }

    for (int i = 0; i < unplayedGames.size(); i++) {
      Game game = unplayedGames.get(i);
      for (int j = 0; j < playedCategories.size(); j++) {
        if (game.hasCategory(playedCategories.get(j))) {
          recommendations.add(game);
          break;
        }
      }
    }

    return recommendations;
  }

  /**
   * Picks a random game from the library or from a specific category.
   *
   * @param category the category to pick from, or null for all games
   * @return a random game, or null if no games are found
   */
  public Game getRandomGame(Category category)
  {
    List<Game> games;

    if(category == null)
    {
      games = library.getAllGames();
    }
    else
    {
      games = library.getGamesByCategory(category);
    }

    if (!games.isEmpty())
    {
      return games.get(random.nextInt(games.size()));
    }
    else
    {
      return null;
    }
  }

  /**
   * Searches for games by title.
   *
   * @param text the title text to search for
   * @return ArrayList of matching games
   */
  public ArrayList<Game> searchGames(String text){

    return library.searchByTitle(text);

  }

  /**
   * Sorts the games by the given criteria and returns them.
   *
   * @param criteria how to sort ("Title", "Release Date" or "Category")
   * @return ArrayList of sorted games
   */
  public ArrayList<Game> getSortedGames(String criteria){
    if(criteria != null){
      if(criteria.equals("Title"))
      {
        library.sortByTitle();
      }
      else if (criteria.equals("Release Date"))
      {
        library.sortByReleaseDate();
      }
      else if (criteria.equals("Category"))
      {
        library.sortByCategory();
      }
    }
    return new ArrayList<>(library.getAllGames());
  }

  /**
   * Removes a game from the library and saves the file.
   *
   * @param game the game to remove
   */
  public void removeGame(Game game)
  {
    if (game != null)
    {
      library.removeGame(game);
      saveGames(library);
    }
  }

  /**
   * Removes a game by its title and saves the file.
   *
   * @param title the title of the game to remove
   */
  public void removeGame(String title)
  {
    Game game = library.getGameByTitle(title);
    removeGame(game);
  }

  /**
   * Updates an existing game by replacing it with a new Game object.
   *
   * @param oldTitle the old title of the game
   * @param game the updated game
   */
  public void updateGame(String oldTitle, Game game)
  {
    if (oldTitle == null || game == null)
    {
      return;
    }

    Game existingGame = library.getGameByTitle(oldTitle);

    if (existingGame != null)
    {
      library.removeGame(existingGame);
      library.addGame(game);
      saveGames(library);
    }
  }

  // Loads the library from the binary file, or makes a new one if it fails
  private GameLibrary loadLibrary()
  {
    try
    {
      GameLibrary loaded = (GameLibrary) MyFileHandler.readFromBinaryFile(fileName);
      if (loaded == null)
      {
        return new GameLibrary();
      }
      return loaded;
    }
    catch (Exception e)
    {
      return new GameLibrary();
    }
  }

  /**
   * Exports all games to the website json file.
   *
   * @return true if the export worked, else false
   */
  public boolean exportToWebsite()
  {
    try
    {
      File folder = new File(WEBSITE_FILE).getParentFile();

      if (folder != null && !folder.exists())
      {
        folder.mkdirs();
      }
      MyFileHandler.writeToTextFile(WEBSITE_FILE, createWebsiteText());
      return true;
    }
    catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

  // Creates the json text with all games
  private String createWebsiteText()
  {
    List<Game> games = library.getAllGames();
    String text = "[\n";

    for (int i = 0; i < games.size(); i++)
    {
      Game game = games.get(i);

      String publisher = "";
      if (game.getPublisher() != null)
      {
        publisher = game.getPublisher().toString();
      }

      String date = "";
      if (game.getReleaseDate() != null)
      {
        date = game.getReleaseDate().toString();
      }

      String categories = "[";
      ArrayList<Category> cats = game.getCategories();
      for (int j = 0; j < cats.size(); j++)
      {
        if (j > 0)
        {
          categories += ", ";
        }
        categories += "\"" + clean(cats.get(j).getName()) + "\"";
      }
      categories += "]";

      text += "  {\n";
      text += "    \"title\": \"" + clean(game.getTitle()) + "\",\n";
      text += "    \"publisher\": \"" + clean(publisher) + "\",\n";
      text += "    \"categories\": " + categories + ",\n";
      text += "    \"releaseDate\": \"" + clean(date) + "\",\n";
      text += "    \"status\": \"" + clean(game.getStatus()) + "\",\n";
      text += "    \"description\": \"" + clean(game.getDescription()) + "\"\n";
      text += "  }";
      if (i < games.size() - 1)
      {
        text += ",";
      }
      text += "\n";
    }

    text += "]";
    return text;
  }

  // Cleans special characters so the json does not break
  private String clean(String text)
  {
    if (text == null)
    {
      return "";
    }
    text = text.replace("\\", "\\\\");
    text = text.replace("\"", "\\\"");
    text = text.replace("\r", "");
    text = text.replace("\n", "\\n");
    text = text.replace("\t", " ");
    return text;
  }
}