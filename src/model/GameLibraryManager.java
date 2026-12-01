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
  public List<Game> getRecommendations() {
    List<Game> recommendations = new ArrayList<>();
    List<String> preferredCategories = new ArrayList<>();

    for (int i = 0; i < games.size(); i++) {
      Game game = games.get(i);
      if (game.isFavourite()) {
        List<Category> categories = game.getCategories();
        for (int j = 0; j < categories.size(); j++) {
          String catName = categories.get(j).getCategory().toLowerCase();
          if (!preferredCategories.contains(catName)) {
            preferredCategories.add(catName);
          }
        }
      }
    }

    if (preferredCategories.isEmpty()) {
      for (int i = 0; i < games.size(); i++) {
        Game game = games.get(i);
        if (game.isPlayed()) {
          List<Category> categories = game.getCategories();
          for (int j = 0; j < categories.size(); j++) {
            String catName = categories.get(j).getCategory().toLowerCase();
            if (!preferredCategories.contains(catName)) {
              preferredCategories.add(catName);
            }
          }
        }
      }
    }

    if (preferredCategories.isEmpty()) {
      return recommendations;
    }

    for (int i = 0; i < games.size(); i++) {
      Game game = games.get(i);
      if (!game.isPlayed()) {
        List<Category> categories = game.getCategories();
        for (int j = 0; j < categories.size(); j++) {
          String catName = categories.get(j).getCategory().toLowerCase();
          if (preferredCategories.contains(catName)) {
            recommendations.add(game);
            break;
          }
        }
      }
    }

    return recommendations;
  }
  public void removeGame(Game game)
  {
    games.remove(game);
  }
}