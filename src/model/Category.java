package model;

import java.io.Serializable;

/**
 * A category that a game can belong to, for example "RPG" or "Indie".
 * Two categories are the same if they have the same name.
 */
public class Category implements Serializable
{
  private String name;

  /** The categories the user can choose from when adding or editing a game. */
  public static final String[] DEFAULT_NAMES = {
      "Action", "Adventure", "RPG", "Strategy", "Simulation", "Sports",
      "Racing", "Shooter", "Puzzle", "Platformer", "Fighting", "Horror", "Indie"
  };


  /**
   * Creates a category with the given name.
   *
   * @param name the name of the category
   */
  public Category(String name){
    this.name = name;
  }

  /**
   * Returns the name of the category.
   *
   * @return the name
   */
  public String getName()
  {
    return name;
  }


  /**
   * Checks if this category is the same as another object.
   * Two categories are equal if they have the same name.
   *
   * @param obj the object to compare with
   * @return true if obj is a Category with the same name, otherwise false
   */
  public boolean equals(Object obj){
    if(obj == null ||getClass() != obj.getClass()){
      return false;
    }

    Category other = (Category)obj;

    return name != null && name.equals(other.name);
  }

  public int hashCode(){
    if(name == null)
      return 0;
    return name.hashCode();
  }


  /**
   * Returns the name of the category, so it can be shown directly in the GUI.
   *
   * @return the name
   */
  public String toString(){
    return name;
  }

}
