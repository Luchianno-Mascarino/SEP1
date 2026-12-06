package model;

import java.rmi.server.ExportException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utils.MyFileHandler;

public class GameLibraryManager
{
  private String fileName;

  private Random random = new Random();
  private GameLibrary library;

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


  public Game getRandomGame(Category category)
  {

    List<Game> games = new ArrayList<>();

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

  public void removeGame(String title)
  {
    Game game = library.getGameByTitle(title);
    if(game != null){
      library.removeGame(game);
      saveGames(library);
    }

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
      return (GameLibrary) MyFileHandler.readFromBinaryFile(fileName);
    }
    catch (Exception e)
    {
      return new GameLibrary();
    }
  }
}