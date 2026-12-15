package model;

import java.io.Serializable;

/**
 * A class representing a game category, like "RPG" or "Indie".
 * Two categories are equal if they have the same name.
 *
 * @author Group 5
 * @version 1.0
 */
public class Category implements Serializable
{
  private String name;

  /**
   * Default category names that can be chosen when adding or editing a game.
   */
  public static final String[] DEFAULT_NAMES = {
      "Action", "Adventure", "RPG", "Strategy", "Simulation", "Sports",
      "Racing", "Shooter", "Puzzle", "Platformer", "Fighting", "Horror", "Indie"
  };

  /**
   * Constructor that creates a Category with a name.
   *
   * @param name the name of the category
   */
  public Category(String name){
    this.name = name;
  }

  /**
   * Gets the name of the category.
   *
   * @return the name
   */
  public String getName()
  {
    return name;
  }

  /**
   * Checks if this Category is equal to another object.
   * Two categories are equal if they have the same name.
   *
   * @param obj the object to compare with
   * @return true if obj is a Category with the same name, else false
   */
  public boolean equals(Object obj){
    if(obj == null ||getClass() != obj.getClass()){
      return false;
    }

    Category other = (Category)obj;

    return name != null && name.equals(other.name);
  }

  /**
   * Gets the hash code of the category.
   *
   * @return the hash code of the name, or 0 if name is null
   */
  public int hashCode(){
    if(name == null)
      return 0;
    return name.hashCode();
  }

  /**
   * Gets a String representation of the category.
   *
   * @return the name of the category
   */
  public String toString(){
    return name;
  }

}