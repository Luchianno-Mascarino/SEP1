package model;

import java.io.Serializable;

/**
 * A class representing the publisher of a game.
 *
 * @author Group 5
 * @version 1.0
 */
public class Publisher implements Serializable
{
  private String name;

  /**
   * Constructor that creates a Publisher with a name.
   *
   * @param name the name of the publisher
   */
  public Publisher(String name){
    this.name = name;
  }

  /**
   * Gets the name of the publisher.
   *
   * @return the name
   */
  public String getName(){
    return name;
  }

  /**
   * Checks if this Publisher is equal to another object.
   * Two publishers are equal if they have the same name.
   *
   * @param obj the object to compare with
   * @return true if obj is a Publisher with the same name, else false
   */
  public boolean equals(Object obj){
    if(obj == null ||getClass() != obj.getClass()){
      return false;
    }

    Publisher other = (Publisher)obj;

    return name != null && name.equals(other.name);
  }

  /**
   * Gets the hash code of the publisher.
   *
   * @return the hash code of the name, or 0 if name is null
   */
  public int hashCode(){
    if(name == null)
      return 0;
    return name.hashCode();
  }

  /**
   * Gets a String representation of the publisher.
   *
   * @return the publisher name, or an empty String if null
   */
  public String toString(){
    if(name == null)
      return "";
    return name;
  }

}
