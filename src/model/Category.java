package model;

import java.io.Serializable;

public class Category implements Serializable
{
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

    return name.equals(other.name);
  }

  public String toString(){
    return name;
  }

}
