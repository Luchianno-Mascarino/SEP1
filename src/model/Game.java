package model;

public class Game
{
  private String title;
  private Date relseaseDate;
  private Publisher publisher;
  private Category category;
  public Game(Publisher publisher,Category category,Date relseasedate)
  {
    this.category=category;
    this.publisher=publisher;
    this.relseaseDate=relseasedate;
  }
  public Game(String title)
  {
    this.title=title;
    relseaseDate=null;
    publisher=null;
    category=null;
  }
  public String getTitle()
  {
    return title;
  }

  public Category getCategory()
  {
    return category;
  }

  public Date getRelseaseDate()
  {
    return relseaseDate;
  }

  public Publisher getPublisher()
  {
    return publisher;
  }
  public void removeDate()
  {
    relseaseDate=null;
  }
  public void removeCategory()
  {
    category=null;
  }
  public void removePublisher()
  {
    publisher=null;
  }
}