package model;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * A class representing a video game with title, description, release date,
 * publisher, categories and played/favourite status.
 *
 * @author Group 5
 * @version 1.0
 */
public class Game implements Serializable
{
  private String title = "";
  private String description = "";
  private Date releaseDate;
  private Publisher publisher;
  private ArrayList<Category> category;
  private boolean isPlayed,isFavorite;

  /**
   * Constructor that creates a Game with publisher, category and release date.
   *
   * @param publisher the publisher of the game
   * @param category the first category of the game
   * @param relseasedate the release date of the game
   */
  public Game(Publisher publisher,Category category,Date relseasedate)
  {
    this.category=new ArrayList<Category>();
    if (category != null)
    {
      this.category.add(category);
    }
    this.publisher=publisher;
    this.releaseDate=relseasedate;
  }

  /**
   * Constructor that creates a Game with title, publisher, category and release date.
   *
   * @param title the title of the game
   * @param publisher the publisher of the game
   * @param category the first category of the game
   * @param relseasedate the release date of the game
   */
  public Game(String title,Publisher publisher,Category category,Date relseasedate)
  {
    this(publisher,category,relseasedate);
    this.title=title;
  }

  /**
   * Constructor that creates a Game with only a title.
   *
   * @param title the title of the game
   */
  public Game(String title)
  {
    this.title=title;
    this.description="";
    releaseDate=null;
    publisher=null;
    this.category=new ArrayList<Category>();
  }

  /**
   * Gets the title of the game.
   *
   * @return the title
   */
  public String getTitle()
  {
    return title;
  }

  /**
   * Sets the title of the game.
   *
   * @param title the new title
   */
  public void setTitle(String title)
  {
    if (title == null)
      this.title="";
    else this.title=title;
  }

  /**
   * Gets the list of categories for the game.
   *
   * @return ArrayList of categories
   */
  public ArrayList<Category> getCategories()
  {
    return category;
  }

  /**
   * Adds a category to the game.
   *
   * @param category the category to add
   */
  public void addCategory(Category category)
  {
    this.category.add(category);
  }

  /**
   * Gets the description of the game.
   *
   * @return the description, or an empty String if null
   */
  public String getDescription()
  {
    if(description==null)
      return "";
    else return description;
  }

  /**
   * Sets the description of the game.
   *
   * @param description the new description
   */
  public void setDescription(String description)
  {
    if(description==null)
      this.description="";
    else this.description=description;
  }

  /**
   * Gets all category names in one String separated by commas.
   *
   * @return a String with the category names
   */
  public String getCategoriesText()
  {
    StringBuilder sb = new StringBuilder();
    for (int i=0;i<category.size();i++)
    {
      if (category.get(i) != null && category.get(i).getName() != null)
      {
        if (sb.length() > 0)
        {
          sb.append(", ");
        }
        sb.append(category.get(i).getName());
      }
    }
    return sb.toString();
  }

  /**
   * Gets a text showing if the game is played and/or favourite.
   *
   * @return the status as a String
   */
  public String getStatus()
  {
    if (isFavorite && isPlayed) return "Played, Favourite";
    if (isFavorite) return "Favourite";
    if (isPlayed) return "Played";
    return "Not played";
  }

  /**
   * Gets the release date of the game.
   *
   * @return the release date, or null if not set
   */
  public Date getReleaseDate()
  {
    return releaseDate;
  }

  /**
   * Checks if the game has the given category.
   *
   * @param searchedCategory the category to check for
   * @return true if the game has the category, else false
   */
  public boolean hasCategory(Category searchedCategory)
  {
    if (searchedCategory == null)
    {
      return false;
    }
    for (int i = 0; i < category.size(); i++)
    {
      if (searchedCategory.equals(category.get(i)))
      {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if the game is marked as favourite.
   *
   * @return true if favourite, else false
   */
  public boolean isFavourite()
  {
    return isFavorite;
  }

  /**
   * Checks if the game is marked as played.
   *
   * @return true if played, else false
   */
  public boolean isPlayed()
  {
    return isPlayed;
  }

  /**
   * Gets the publisher of the game.
   *
   * @return the publisher, or null if not set
   */
  public Publisher getPublisher()
  {
    return publisher;
  }

  /**
   * Removes the release date from the game.
   */
  public void removeDate()
  {
    releaseDate=null;
  }

  /**
   * Removes all categories from the game.
   */
  public void removeCategory()
  {
    category.clear();
  }

  /**
   * Removes the publisher from the game.
   */
  public void removePublisher()
  {
    publisher=null;
  }

  /**
   * Marks the game as favourite.
   */
  public void setFavorite()
  {
    isFavorite=true;
  }

  /**
   * Marks the game as played.
   */
  public void setPlayed()
  {
    isPlayed=true;
  }

  /**
   * Sets if the game is favourite.
   *
   * @param favorite true if favourite, else false
   */
  public void setFavorite(boolean favorite)
  {
    isFavorite=favorite;
  }

  /**
   * Sets if the game has been played.
   *
   * @param played true if played, else false
   */
  public void setPlayed(boolean played)
  {
    isPlayed=played;
  }

  /**
   * Sets the publisher of the game.
   *
   * @param publisher the new publisher
   */
  public void setPublisher(Publisher publisher)
  {
    this.publisher=publisher;
  }

  /**
   * Sets the release date of the game.
   *
   * @param date the new release date
   */
  public void setReleaseDate(Date date)
  {
    releaseDate=date;
  }

  /**
   * Gets a String representation of the game.
   *
   * @return the title of the game, or "Untitled" if empty
   */
  public String toString()
  {
    if(title==null || title.equals(""))
      return "Untitled";
    else return title;
  }
}