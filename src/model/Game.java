package model;

import java.io.Serializable;
import java.util.ArrayList;

public class Game implements Serializable
{
  private String title;
  private String description = "";
  private Date relseaseDate;
  private Publisher publisher;
  private ArrayList<Category> category;
  private boolean played, lentOut;

  public Game(Publisher publisher,Category category,Date relseasedate)
  {
    this.category=new ArrayList<Category>();
    this.category.add(category);
    this.publisher=publisher;
    this.relseaseDate=relseasedate;
    this.lentOut = false;
    this.played = false;
  }

  public Game(String title,Publisher publisher,Category category,Date relseasedate)
  {
    this(publisher,category,relseasedate);
    this.title=title;
  }

  public Game(String title)
  {
    this.title=title;
    relseaseDate=null;
    publisher=null;
    this.category=new ArrayList<Category>();
  }
  public String getTitle()
  {
    return title;
  }

  public void setTitle(String title)
  {
    this.title=title;
  }

  public ArrayList<Category> getCategories()
  {
    return category;
  }

  public void addCategory(Category category)
  {
    this.category.add(category);
  }

  public boolean hasCategory(Category category1){
    if(category1 == null)
    {
      return false;
    }

    for(int i = 0; i < category.size(); i++){
      if(category.get(i).equals(category1)){
        return true;
      }
    }
    return false;
  }

  public String getDescription()
  {
    if(description==null)
      return "";
    else return description;
  }

  public void setDescription(String description)
  {
    if(description==null)
      this.description="";
    else this.description=description;
  }

  public String getCategoriesText()
  {
    StringBuilder sb = new StringBuilder();
    for (int i=0;i<category.size();i++)
    {
      if (category.get(i) != null && category.get(i).getCategory() != null)
      {
        if (sb.length() > 0)
        {
          sb.append(", ");
        }
        sb.append(category.get(i).getCategory());
      }
    }
    return sb.toString();
  }


  public Date getRelseaseDate()
  {
    return relseaseDate;
  }

  public boolean isFavourite()
  {
    return lentOut;
  }
  public boolean isPlayed()
  {
    return played;
  }
  public Publisher getPublisher()
  {
    return publisher;
  }
  public void removeDate()
  {
    relseaseDate=null;
  }
  public void removeCategory(Category category)
  {
    if (category != null)
    {
      this.category.remove(category);
    }
  }
  public void removePublisher()
  {
    publisher=null;
  }

  public void setPlayed()
  {
    played=true;
  }

  public void setPlayed(boolean played)
  {
    this.played=played;
  }
  public void setPublisher(Publisher publisher)
  {
    this.publisher=publisher;
  }
  public void setReleaseDate(Date date)
  {
    relseaseDate=date;
  }

  public boolean isLentOut(){
    return lentOut;
  }

  public void setLentOut(boolean lentOut){
    this.lentOut = lentOut;
  }

  public String getStatus(){
    if(lentOut){
      return "Lent out";
    }
    return "Available";
  }

  public String toString()
  {
    if(title==null)
      return "Untitled";
    else return title;
  }

  public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
    {
      return false;
    }
    Game other = (Game) obj;
    return title.equals(other.title);
  }
}
