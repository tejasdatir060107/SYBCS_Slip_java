/*  Write a program to display the following menus and sub-menus.   
    file
        new
        open
        save
        saveas  ppt
                docs
                pdf
*/
 
import javax.swing.*;

 public class slip12q2
{
    public static void main(String[] args)
    {
    	JFrame frame=new JFrame("example");
    	
    	JMenuBar mb=new JMenuBar();
    	
    	JMenu file=new JMenu("file");
    	
    	JMenuItem newItem=new JMenuItem("new");
    	JMenuItem openItem=new JMenuItem("open");
    	JMenuItem saveItem=new JMenuItem("save");
    	 
    	JMenu saveas=new JMenu("save as:");
    	JMenuItem pdf=new JMenuItem("pdf");
    	JMenuItem docs=new JMenuItem("docs");
    	JMenuItem ppt=new JMenuItem("ppt");

    	saveas.add(pdf);
    	saveas.add(docs);
    	saveas.add(ppt);
    	
    	file.add(newItem);
    	file.add(openItem);
    	file.add(saveItem);
    	file.add(saveas);
    	
    	mb.add(file);
    	
    	frame.setJMenuBar(mb);
    	
    	frame.setSize(400,300);
    	frame.setVisible(true);
    	

    	
    }
}
 
    	 
    	 
    	 
    	 
    	 
    	
