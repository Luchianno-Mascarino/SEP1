package model;

public class Category
{
  private String name;

  //Category Constructor that takes name as a parameter
  public Category(String name){
    this.name = name;
  }

  //Gets Category name
  public String getCategory()
  {
    return name;
  }

  //Sets category name
  public void setCategory(String name)
  {
    this.name = name;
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
