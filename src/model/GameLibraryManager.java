package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameLibraryManager
{
  private String fileName;


  private ArrayList<Game> games;
  private Random random = new Random();

  public GameLibraryManager(String fileName)
  {
    games = new ArrayList<>();
    this.fileName = fileName;
  }
  public void addGame(Game game)
  {
    games.add(game);
  }
  public ArrayList<Game> getGames()
  {
    return new ArrayList<>(games);
  }
  public List<Game> getRecommendations(Category category) {
    List<Game> recommendations = new ArrayList<>();
    GameLibrary library = getAllGames();
    ArrayList<Game> unplayedGames = library.getUnplayedGames();

    if(category != null){
      for (int i = 0; i < unplayedGames.size(); i++){
        Game game = unplayedGames.get(i);
        if(game.hasCategory(category)){
          recommendations.add(game);
        }
      }
    }

    return recommendations;

    ArrayList<Game> playedGames = library.getPlayedGames();
    ArrayList<Category> playedCategories = new ArrayList<>();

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
    GameLibrary library = getAllGames();
    ArrayList<Game> games;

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
      return games.get(random.nextInt(game.size()));
    }
    else
    {
      return null;
    }
  }


  public void removeGame(Game game)
  {
    games.remove(game);
  }
}