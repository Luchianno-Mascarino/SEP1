package model;

import java.io.Serializable;

public class Category implements Serializable
{
  // The categories the user can choose from when adding or editing a game
  public static final String[] DEFAULT_NAMES = {
      "Action", "Adventure", "RPG", "Strategy", "Simulation", "Sports",
      "Racing", "Shooter", "Puzzle", "Platformer", "Fighting", "Horror", "Indie"
  };

  private String name;

  //Category Constructor that takes name as a parameter
  public Category(String name){
    this.name = name;
  }

  public String getName()
  {
    return name;
  }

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

  public String toString(){
    return name;
  }

}
