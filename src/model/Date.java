package model;

public class Date
{
  private int day,month,year;
  public Date(int day,int month,int year)
  {
    this.day=day;
    this.month=month;
    this.year=year;
  }
  public String toString()
  {
    return day+"/"+month+"/"+year;
  }
  public Date getDate()
  {
    Date temp=new Date(day,month,year);
    return temp;
  }
  public void setDate(int day,int month,int year)
  {
    this.day=day;
    this.month=month;
    this.year=year;
  }
}
