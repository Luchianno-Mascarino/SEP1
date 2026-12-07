package model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utils.MyFileHandler;

/**
 * Handles the game library: saving/loading it, searching, sorting,
 * recommendations, random games and exporting the games to the website.
 */
public class GameLibraryManager
{
  // The file where the library is saved between runs
  public static final String DEFAULT_FILE = "games.bin";
  // The file the website reads its games from
  public static final String WEBSITE_FILE = "website/games-data.js";

  private String fileName;

  private Random random = new Random();
  private GameLibrary library;

  // Uses the default save file
  public GameLibraryManager()
  {
    this(DEFAULT_FILE);
  }

  public GameLibraryManager(String fileName)
  {
    this.fileName = fileName;
    this.library = loadLibrary();
  }

  public GameLibrary getAllGames(){
    return library;
  }

  public void saveGames(GameLibrary library){
    try
    {
      MyFileHandler.writeToBinaryFile(fileName, library);
    }
    catch (Exception e)
    {
      e.printStackTrace();
    }
    // Keep the website up to date every time the library is saved
    exportToWebsite();
  }

  // Saves the current library. Call this after a game has been changed.
  public void save()
  {
    saveGames(library);
  }

  public void addGame(Game game)
  {
    library.addGame(game);
    saveGames(library);
  }


  public List<Game> getGames()
  {
    return library.getAllGames();
  }

  public ArrayList<Category> getAllCategories(){
    return library.getAllCategories();
  }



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
   * Picks a random game from the library.
   * If a category is given, the game is picked only from games in that category.
   *
   * @param category the category to pick from, or null to pick from all games
   * @return a random game, or null if there are no games to pick from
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

  public ArrayList<Game> searchGames(String text){

    return library.searchByTitle(text);

  }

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

  // Removes exactly this game (two games can have the same title)
  public void removeGame(Game game)
  {
    if (game != null)
    {
      library.removeGame(game);
      saveGames(library);
    }
  }

  public void removeGame(String title)
  {
    Game game = library.getGameByTitle(title);
    removeGame(game);
  }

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
      // No file yet (first start) or the file could not be read
      return new GameLibrary();
    }
  }

  // ---------------------------------------------------------------- website

  /**
   * Writes all games to website/games-data.js. The website (index.html)
   * loads that file and shows the games.
   *
   * @return true if the file was written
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

  // Builds the text of games-data.js: a JavaScript list with one entry per game
  private String createWebsiteText()
  {
    List<Game> games = library.getAllGames();
    String text = "// This file is made by the Java program. Do not edit it by hand.\n";
    text += "const games = [\n";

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

      // ["RPG", "Adventure"]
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
      text += "    title: \"" + clean(game.getTitle()) + "\",\n";
      text += "    publisher: \"" + clean(publisher) + "\",\n";
      text += "    categories: " + categories + ",\n";
      text += "    releaseDate: \"" + clean(date) + "\",\n";
      text += "    status: \"" + clean(game.getStatus()) + "\",\n";
      text += "    description: \"" + clean(game.getDescription()) + "\"\n";
      text += "  }";
      if (i < games.size() - 1)
      {
        text += ",";
      }
      text += "\n";
    }

    text += "];";
    return text;
  }

  // Makes a text safe to put between quotes in the JavaScript file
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
