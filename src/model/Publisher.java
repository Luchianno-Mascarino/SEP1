package model;

public class Publisher
{
  private String name;

  public Publisher(String name){
    this.name = name;
  }

  public String getPublisher(){
    return name;
  }

  public void setPublisher(String name){
    this.name = name;
  }

  public boolean equals(Object obj){
    if(obj == null ||getClass() != obj.getClass()){
      return false;
    }

    Publisher other = (Publisher)obj;

    return name.equals(other.name);
  }

  public String toString(){
    return name;
  }

}
