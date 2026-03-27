package terminalUtils;

import java.io.IOException;




//import org.jline.reader.impl.LineReaderImpl;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
//import org.jline.reader.Binding;

/**
 * this clalss is desingned to give input from the keyboard 
 * 
 */
public class Keyboard{


    /**
     * the terminal object, talks to the system terminal
     * 
     */
    public Terminal terminal;
    public int readable;
 
    /**
     * Constructor for the keybinds class
     * Opens the termial in raw mode
     * @throws IOException - if shit goes south
     */
    public Keyboard() throws IOException{
        //Im gonna explain this code in DETAIL so I dont forget
        try{
            //Sets the terminal object to the system terminal
            this.terminal = TerminalBuilder.terminal();

            //sets the system terminal to Raw Mode
            //Raw mode means that all input is converted to the input stream
            //TLDR; you dont need to press enter for input to be take in
            terminal.enterRawMode();
        }catch(IOException e){
            throw new IOException("Terminal Wouldn't Build");
        }
        this.readable = '*';

    }

    /**
     * closes the terminal object, taking the system terminal out of raw mode
     * @throws IOException ~ if shit goes south
     */
    public void close() throws IOException{
        try{
            this.terminal.close();
        } catch(IOException e){
            System.out.println("THIS WENT VERY SOUTH");
        }
    }

    /**
     * 
     * This method listens to the terminal, and sets an internal variable to the result, or waits if another thread is after its ass 
     * @throws IOException ~ If shit goes south
     */
    public synchronized void read() throws IOException, InterruptedException{
        this.readable = this.terminal.reader().read();
        notifyAll();
    }

    /**
     * returns the last thing read from the terminal
     */
    public int getRead(){
        return this.readable;
    }

 
    public synchronized void resetRead() throws InterruptedException{
        this.readable = '*';
        notifyAll();
    }

}






