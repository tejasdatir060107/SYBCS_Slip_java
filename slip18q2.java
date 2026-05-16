/* Create a text file and display the file information such as name,directory name,absolute 
path,length of file using methods. */
                                                                                  
import java.io.*;

class FileInfo
{
    public static void main(String args[]) throws Exception
    {
        File f = new File("sample.txt");

        f.createNewFile();

        System.out.println("File Name : " + f.getName());
        System.out.println("Directory Name : " + f.getParent());
        System.out.println("Absolute Path : " + f.getAbsolutePath());
        System.out.println("File Length : " + f.length());
    }
}