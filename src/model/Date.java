package model;

import java.io.Serializable;

public class Date implements Serializable
{
  private int day,month,year;
  public Date(int day,int month,int year)
  {
    this.day=day;
    this.month=month;
    this.year=year;
  }
  public int getDay()   { return day; }
  public int getMonth() { return month; }
  public int getYear()  { return year; }
  public int compareTo(Date other) {
    if (year != other.year)
      return year - other.year;
    if (month != other.month)
      return month - other.month;
    return day - other.day;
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
    this.day = day;
    this.month = month;
    this.year = year;
  }

  public boolean isBefore(Date other){
    if (year < other.year)
    {
      return true;
    }else if(year > other.year) {
      return false;
    } else {
      if (month < other.month){
        return true;
      }else if(month > other.month){
        return false;
      }else {
        if(day < other.day){
          return true;
        }
        else {
          return false;
        }
      }
    }
  }
}
