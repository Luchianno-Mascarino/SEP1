package utils;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * A class with helper methods for reading and writing text files and binary files.
 *
 * @author Group 5
 * @version 1.0
 */
public class MyFileHandler
{
   /**
    * Writes a String to a text file and overwrites existing content.
    *
    * @param fileName the name of the file
    * @param str the String to write
    * @throws FileNotFoundException if the file cannot be opened or created
    */
   public static void writeToTextFile(String fileName, String str) throws FileNotFoundException
   {
      writeText(fileName, str, false);
   }

   /**
    * Appends a String to the end of a text file.
    *
    * @param fileName the name of the file
    * @param str the String to append
    * @throws FileNotFoundException if the file cannot be opened or created
    */
   public static void appendToTextFile(String fileName, String str) throws FileNotFoundException
   {
      writeText(fileName, str, true);
   }

   // writeToTextFile and appendToTextFile are almost identical - only the boolean in the constructor
   // of the FileOutputStream differs. So I made this private method that both methods call
   private static void writeText(String fileName, String str, boolean append) throws FileNotFoundException
   {
      PrintWriter writeToFile = null;

      try
      {
         FileOutputStream fileOutStream = new FileOutputStream(fileName, append);
         writeToFile = new PrintWriter(fileOutStream);
         writeToFile.println(str);
      }
      finally
      {
         if (writeToFile != null)
         {
            writeToFile.close();
         }
      }
   }

   /**
    * Writes all Strings in an array to a text file, one on each line.
    *
    * @param fileName the name of the file
    * @param strs the array of Strings to write
    * @throws FileNotFoundException if the file cannot be opened or created
    */
   public static void writeArrayToTextFile(String fileName, String[] strs) throws FileNotFoundException
   {
      writeText(fileName, strs, false);
   }

   /**
    * Appends all Strings in an array to a text file, one on each line.
    *
    * @param fileName the name of the file
    * @param strs the array of Strings to append
    * @throws FileNotFoundException if the file cannot be opened or created
    */
   public static void appendArrayToTextFile(String fileName, String[] strs) throws FileNotFoundException
   {
      writeText(fileName, strs, true);
   }

   // Again, the writeArrayToTextFile and appendArrayToTextFile methods are almost identical.
   // So I made this private method that both methods call
   private static void writeText(String fileName, String[] strs, boolean append) throws FileNotFoundException
   {
      PrintWriter writeToFile = null;

      try
      {
         FileOutputStream fileOutStream = new FileOutputStream(fileName, append);
         writeToFile = new PrintWriter(fileOutStream);

         for (int i = 0; i < strs.length; i++)
         {
            writeToFile.println(strs[i]);
         }
      }
      finally
      {
         if (writeToFile != null)
         {
            writeToFile.close();
         }
      }
   }

   /**
    * Reads the first line from a text file.
    *
    * @param fileName the name of the file
    * @return the first line as a String
    * @throws FileNotFoundException if the file is not found
    */
   public String readFromTextFile(String fileName) throws FileNotFoundException
   {
      Scanner readFromFile = null;
      String str = "";

      try
      {
         FileInputStream fileInStream = new FileInputStream(fileName);
         readFromFile = new Scanner(fileInStream);
         str = readFromFile.nextLine();
      }
      finally
      {
         if (readFromFile != null)
         {
            readFromFile.close();
         }
      }
      return str;
   }

   /**
    * Reads all lines from a text file.
    *
    * @param fileName the name of the file
    * @return a String array containing all lines from the file
    * @throws FileNotFoundException if the file is not found
    */
   public static String[] readArrayFromTextFile(String fileName) throws FileNotFoundException
   {
      Scanner readFromFile = null;
      ArrayList<String> strs = new ArrayList<String>();

      try
      {
         FileInputStream fileInStream = new FileInputStream(fileName);
         readFromFile = new Scanner(fileInStream);

         while (readFromFile.hasNext())
         {
            strs.add(readFromFile.nextLine());
         }
      }
      finally
      {
         if (readFromFile != null)
         {
            readFromFile.close();
         }
      }

      String[] strsArray = new String[strs.size()];
      return strs.toArray(strsArray);
   }

   /**
    * Writes an object to a binary file.
    *
    * @param fileName the name of the file
    * @param obj the object to write
    * @throws FileNotFoundException if the file cannot be opened or created
    * @throws IOException if an error occurs while writing to the file
    */
   public static void writeToBinaryFile(String fileName, Object obj) throws FileNotFoundException, IOException
   {
      ObjectOutputStream writeToFile = null;

      try
      {
         FileOutputStream fileOutStream = new FileOutputStream(fileName);
         writeToFile = new ObjectOutputStream(fileOutStream);

         writeToFile.writeObject(obj);
      }
      finally
      {
         if (writeToFile != null)
         {
            try
            {
               writeToFile.close();
            }
            catch (IOException e)
            {
               System.out.println("IO Error closing file " + fileName);
            }
         }
      }
   }

   /**
    * Writes all objects in an array to a binary file.
    *
    * @param fileName the name of the file
    * @param objs the array of objects to write
    * @throws FileNotFoundException if the file cannot be opened or created
    * @throws IOException if an error occurs while writing to the file
    */
   public static void writeArrayToBinaryFile(String fileName, Object[] objs) throws FileNotFoundException, IOException
   {
      ObjectOutputStream writeToFile = null;

      try
      {
         FileOutputStream fileOutStream = new FileOutputStream(fileName);
         writeToFile = new ObjectOutputStream(fileOutStream);

         for (int i = 0; i < objs.length; i++)
         {
            writeToFile.writeObject(objs[i]);
         }
      }
      finally
      {
         if (writeToFile != null)
         {
            try
            {
               writeToFile.close();
            }
            catch (IOException e)
            {
               System.out.println("IO Error closing file " + fileName);
            }
         }
      }
   }

   /**
    * Reads the first object from a binary file.
    *
    * @param fileName the name of the file
    * @return the object read from the file, or null if the file is empty
    * @throws FileNotFoundException if the file is not found
    * @throws IOException if an error occurs while reading the file
    * @throws ClassNotFoundException if the object's class cannot be found
    */
   public static Object readFromBinaryFile(String fileName) throws FileNotFoundException, IOException, ClassNotFoundException
   {
      Object obj = null;
      ObjectInputStream readFromFile = null;
      try
      {
         FileInputStream fileInStream = new FileInputStream(fileName);
         readFromFile = new ObjectInputStream(fileInStream);
         try
         {
            obj = readFromFile.readObject();
         }
         catch (EOFException eof)
         {
            //Done reading
         }
      }
      finally
      {
         if (readFromFile != null)
         {
            try
            {
               readFromFile.close();
            }
            catch (IOException e)
            {
               System.out.println("IO Error closing file " + fileName);
            }
         }
      }

      return obj;
   }

   /**
    * Reads all objects from a binary file.
    *
    * @param fileName the name of the file
    * @return an Object array with all objects read from the file
    * @throws FileNotFoundException if the file is not found
    * @throws IOException if an error occurs while reading the file
    * @throws ClassNotFoundException if an object's class cannot be found
    */
   public static Object[] readArrayFromBinaryFile(String fileName) throws FileNotFoundException, IOException, ClassNotFoundException
   {
      ArrayList<Object> objs = new ArrayList<Object>();

      ObjectInputStream readFromFile = null;
      try
      {
         FileInputStream fileInStream = new FileInputStream(fileName);
         readFromFile = new ObjectInputStream(fileInStream);
         while (true)
         {
            try
            {
               objs.add(readFromFile.readObject());
            }
            catch (EOFException eof)
            {
               //Done reading
               break;
            }
         }
      }
      finally
      {
         if (readFromFile != null)
         {
            try
            {
               readFromFile.close();
            }
            catch (IOException e)
            {
               System.out.println("IO Error closing file " + fileName);
            }
         }
      }

      return objs.toArray();
   }
}