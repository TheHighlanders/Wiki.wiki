import java.io.*;
import java.util.*;

class Webcrawler
{
    public static void main (String [] args)
    {
        Scanner keyboard = new Scanner (System.in);
        System.out.print ("Type the name of a file or directory: ");
        String name = keyboard.nextLine();
        
        File f = new File (name);
        if ( ! f.exists() ) 
        {
             System.out.println ("Sorry, no such file/directory!");
        }
        else printStuff (f);
    }
    
    public static void printStuff (File f)
    {
        try {
            File ff = new File ("SiteMap.txt");
            FileWriter fw = new FileWriter(ff, true);
            if (f.isDirectory() && f.canRead())
            {
                for (File subF : f.listFiles()){
                  
                    fw.append("https://www.github.com/SHSSRobotics/Wiki/wiki/" + subF.getName() + "\n");
                }
            }
            else {
              System.out.println("Can't read file");
            }
            fw.close();
        }
        catch (IOException e) {
            System.out.println("File open failed." + e.getStackTrace());
        }
    }
}                  
