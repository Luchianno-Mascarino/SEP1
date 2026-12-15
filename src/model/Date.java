package model;

import java.io.Serializable;

/**
 * A class representing a date with day, month and year.
 *
 * @author Group 5
 * @version 1.0
 */
public class Date implements Serializable
{
  private int day,month,year;

  /**
   * Constructor that creates a Date with day, month and year.
   *
   * @param day the day
   * @param month the month
   * @param year the year
   */
  public Date(int day,int month,int year)
  {
    this.day=day;
    this.month=month;
    this.year=year;
  }

  /**
   * Gets the day.
   *
   * @return the day
   */
  public int getDay()   { return day; }

  /**
   * Gets the month.
   *
   * @return the month
   */
  public int getMonth() { return month; }

  /**
   * Gets the year.
   *
   * @return the year
   */
  public int getYear()  { return year; }

  /**
   * Compares this date with another date.
   *
   * @param other the date to compare with
   * @return a negative number if this date is earlier, 0 if equal, or a positive number if later
   */
  public int compareTo(Date other) {
    if (year != other.year)
      return year - other.year;
    if (month != other.month)
      return month - other.month;
    return day - other.day;
  }

  /**
   * Gets the date as a String in day/month/year format.
   *
   * @return a String with the date
   */
  public String toString()
  {
    return day+"/"+month+"/"+year;
  }

  /**
   * Returns a copy of this Date.
   *
   * @return a new Date object with the same day, month and year
   */
  public Date getDate()
  {
    Date temp=new Date(day,month,year);
    return temp;
  }

  /**
   * Sets a new day, month and year for this Date.
   *
   * @param day the new day
   * @param month the new month
   * @param year the new year
   */
  public void setDate(int day,int month,int year)
  {
    this.day = day;
    this.month = month;
    this.year = year;
  }

  /**
   * Checks if this date is before another date.
   *
   * @param other the date to compare with
   * @return true if this date is earlier than other, else false
   */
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