package model;

import java.io.Serializable;

public class Publisher implements Serializable
{
  private String name;

  public Publisher(String name){
    this.name = name;
  }

  public String getName(){
    return name;
  }

  public boolean equals(Object obj){
    if(obj == null ||getClass() != obj.getClass()){
      return false;
    }

    Publisher other = (Publisher)obj;

    return name != null && name.equals(other.name);
  }

  public int hashCode(){
    if(name == null)
      return 0;
    return name.hashCode();
  }

  public String toString(){
    if(name == null)
      return "";
    return name;
  }

}
