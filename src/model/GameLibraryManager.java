package model;

import java.util.ArrayList;
import java.util.List;

public class GameLibraryManager
{
  private ArrayList<Game> games;

  public GameLibraryManager()
  {
    games = new ArrayList<>();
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
  }


  public void removeGame(Game game)
  {
    games.remove(game);
  }
}