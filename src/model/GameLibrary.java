package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the user's collection of games in the Game Library System.
 *
 * @author Yordan
 * @version 1.1
 */
public class GameLibrary implements Serializable
{
  private List<Game> games;

  /**
   * No-argument constructor initializing an empty game collection.
   */
  public GameLibrary()
  {
    this.games = new ArrayList<Game>();
  }

  /**
   * Adds a game to the library if it is not null and not already present.
   *
   * @param game the game to add
   */
  public void addGame(Game game)
  {
    if (game == null)
    {
      throw new IllegalArgumentException("Game cannot be null");
    }
    if (!games.contains(game))
    {
      games.add(game);
    }
  }

  /**
   * Removes a game from the library.
   *
   * @param game the game to remove
   */
  public void removeGame(Game game)
  {
    if (game != null)
    {
      games.remove(game);
    }
  }

  /**
   * Gets the list of games currently in the library.
   *
   * @return the list of Game objects
   */
  public List<Game> getGames()
  {
    return games;
  }

  public Game getGame(int index)
  {
    if (index >= 0 && index < games.size())
    {
      return games.get(index);
    }
    return null;
  }

  public int size()
  {
    return games.size();
  }

  public List<Game> getAllGames()
  {
    List<Game> allGames = new ArrayList<Game>();
    for (int i = 0; i < games.size(); i++)
    {
      allGames.add(games.get(i));
    }
    return allGames;
  }

  public ArrayList<Category> getAllCategories()
  {
    ArrayList<Category> allCategories = new ArrayList<Category>();

    for (int i = 0; i < games.size(); i++)
    {
      List<Category> gameCategories = games.get(i).getCategories();
      for (int j = 0; j < gameCategories.size(); j++)
      {
        Category cat = gameCategories.get(j);
        if (cat != null && !allCategories.contains(cat))
        {
          allCategories.add(cat);
        }
      }
    }

    return allCategories;
  }

  public ArrayList<Game> getPlayedGames()
  {
    ArrayList<Game> playedGames = new ArrayList<Game>();
    for (int i = 0; i < games.size(); i++)
    {
      if (games.get(i).isPlayed())
      {
        playedGames.add(games.get(i));
      }
    }
    return playedGames;
  }

  public ArrayList<Game> getUnplayedGames()
  {
    ArrayList<Game> unplayedGames = new ArrayList<Game>();
    for (int i = 0; i < games.size(); i++)
    {
      if (!games.get(i).isPlayed())
      {
        unplayedGames.add(games.get(i));
      }
    }
    return unplayedGames;
  }

  public ArrayList<Game> getGamesByCategory(Category category)
  {
    ArrayList<Game> gamesByCat = new ArrayList<Game>();
    for (int i = 0; i < games.size(); i++)
    {
      if (games.get(i).hasCategory(category))
      {
        gamesByCat.add(games.get(i));
      }
    }
    return gamesByCat;
  }

  public ArrayList<Game> searchByTitle(String text)
  {
    ArrayList<Game> searchedGames = new ArrayList<Game>();

    if (text == null || text.isEmpty())
    {
      return new ArrayList<Game>(games);
    }

    String query = text.toLowerCase();

    for (int i = 0; i < games.size(); i++)
    {
      String title = games.get(i).getTitle();
      if (title != null && title.toLowerCase().contains(query))
      {
        searchedGames.add(games.get(i));
      }
    }
    return searchedGames;
  }

  public ArrayList<Game> searchByTitleOrPublisher(String text)
  {
    ArrayList<Game> matchingGames = new ArrayList<Game>();

    if (text == null || text.trim().isEmpty())
    {
      return new ArrayList<Game>(games);
    }

    String query = text.trim().toLowerCase();

    for (int i = 0; i < games.size(); i++)
    {
      Game current = games.get(i);
      String title = current.getTitle();
      boolean titleMatches = title != null && title.toLowerCase().contains(query);

      String publisherName = "";
      if (current.getPublisher() != null && current.getPublisher().getName() != null)
      {
        publisherName = current.getPublisher().getName();
      }
      boolean publisherMatches = publisherName.toLowerCase().contains(query);

      if (titleMatches || publisherMatches)
      {
        matchingGames.add(current);
      }
    }
    return matchingGames;
  }

  public void sortByTitle()
  {
    for (int i = 0; i < games.size() - 1; i++)
    {
      int minIndex = i;
      for (int j = i + 1; j < games.size(); j++)
      {
        String t1 = games.get(j).getTitle() != null ? games.get(j).getTitle() : "";
        String t2 = games.get(minIndex).getTitle() != null ? games.get(minIndex).getTitle() : "";
        if (t1.compareToIgnoreCase(t2) < 0)
        {
          minIndex = j;
        }
      }
      Game temp = games.get(i);
      games.set(i, games.get(minIndex));
      games.set(minIndex, temp);
    }
  }

  public void sortByReleaseDate()
  {
    for (int i = 0; i < games.size() - 1; i++)
    {
      int minIndex = i;
      for (int j = i + 1; j < games.size(); j++)
      {
        Date dateJ = games.get(j).getReleaseDate();
        Date dateMin = games.get(minIndex).getReleaseDate();
        if (dateJ != null && (dateMin == null || dateJ.isBefore(dateMin)))
        {
          minIndex = j;
        }
      }
      Game temp = games.get(i);
      games.set(i, games.get(minIndex));
      games.set(minIndex, temp);
    }
  }

  public void sortByCategory()
  {
    for (int i = 0; i < games.size() - 1; i++)
    {
      int minIndex = i;
      for (int j = i + 1; j < games.size(); j++)
      {
        String catJ = "";
        if (!games.get(j).getCategories().isEmpty()
            && games.get(j).getCategories().get(0).getName() != null)
        {
          catJ = games.get(j).getCategories().get(0).getName();
        }

        String catMin = "";
        if (!games.get(minIndex).getCategories().isEmpty()
            && games.get(minIndex).getCategories().get(0).getName() != null)
        {
          catMin = games.get(minIndex).getCategories().get(0).getName();
        }

        if (catJ.compareToIgnoreCase(catMin) < 0)
        {
          minIndex = j;
        }
      }
      Game temp = games.get(i);
      games.set(i, games.get(minIndex));
      games.set(minIndex, temp);
    }
  }

  public Game getGameByTitle(String title)
  {
    if (title == null)
    {
      return null;
    }

    for (int i = 0; i < games.size(); i++)
    {
      if (games.get(i).getTitle() != null
          && games.get(i).getTitle().equalsIgnoreCase(title))
      {
        return games.get(i);
      }
    }
    return null;
  }

  /**
   * Returns a string representation of all games in the library.
   *
   * @return formatted string containing every game in the collection
   */
  @Override
  public String toString()
  {
    String result = "";
    for (int i = 0; i < games.size(); i++)
    {
      result += games.get(i).toString() + "\n";
    }
    return result;
  }

  /**
   * Compares this GameLibrary with another object for equality.
   *
   * @param obj the object to compare with
   * @return true if both objects are GameLibrary instances with equal game lists
   */
  @Override
  public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    GameLibrary other = (GameLibrary) obj;
    return games.equals(other.games);
  }
}
