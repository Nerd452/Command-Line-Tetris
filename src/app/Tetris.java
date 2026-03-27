package app;


//Java Library Imports
import java.io.File;
import java.lang.Runnable;
import java.io.IOException;
import java.util.ArrayList;

//project imports
import utils.MusicPlayer;
import static utils.Timer.waitSEC;
import static utils.Timer.waitMIL;
import terminalUtils.Keyboard;
import os.LinuxOS;
import os.UsableOS;
import graphics.TerminalImage;
import graphics.Frame;


/**
 *Assume area is 255 m's big, use 240 of those
 */
public class Tetris{

    public static MusicPlayer MP;

    public static File mainTheme;

    public static Keyboard KB;

    public static boolean RUNNING;

    public static Frame FRAME;

    public static ArrayList<TerminalImage> TI;

    public static TerminalImage TOP;


    



    /**
     * Exits the program with the given exit code
     */
    public static void exit(final int exit) throws IOException{

        System.out.println("Successfull EXIT");//FOR TESTING

        RUNNING = false;
        KB.close();
        System.exit(exit);
    }

    /**
     * Initializes the public variables
     */
    public static void init() throws IOException{
        TOP = new TerminalImage("                                                                                                                  TETRIS-V.0.0                                                                                                                  ");
        KB = new Keyboard();
        mainTheme = new File("dir/music/100444.mid");
        TI = new ArrayList<TerminalImage>();
        TI.add(TOP);
        FRAME = new Frame(TI);
        RUNNING = true;
        try{
            MP = new MusicPlayer();
            MP.setMusic(mainTheme);
        }catch(Exception e){
            exit(1);
        }
    }





    /**
     * THE MAIN METHOD
     */
    public static void main(String[] args) throws IOException{
        //SET UP CODE
        init(); //initializes the variables
        FRAME.OS.clear(); // initial clear

        //Constructing the run function for the mainThread 
        Runnable main = () -> {
            try{
                while (RUNNING){
    
                    FRAME.render();
    
                    //To Exit the Program
                    if(KB.getRead() == 'q' || RUNNING == false){
                        exit(0);
                    }
                    
                    //Left Signal
                    if(KB.getRead() == 'j' || KB.getRead() == 'a'){
                        KB.readable = '*';
                        TI.clear();
                        TI.add(TOP);
                        TI.add(new TerminalImage ("LEFT"));
                        FRAME.setFrame(TI);
                    }

                    //Up Signal
                    if(KB.getRead() == 'i' || KB.getRead() == 'w'){
                        KB.readable = '*';
                        TI.clear();
                        TI.add(TOP);
                        TI.add(new TerminalImage ("UP"));
                        FRAME.setFrame(TI);
                    }
                        
                    //Right Signal
                    if(KB.getRead() == 'l' || KB.getRead() == 'd'){
                        TI.clear();
                        TI.add(TOP);
                        TI.add(new TerminalImage ("RIGHT"));
                        FRAME.setFrame(TI);
                        KB.readable = '*';
                    }

                    //Down Signal
                    if(KB.getRead() == 'k' || KB.getRead() == 's'){
                        TI.clear();
                        TI.add(TOP);
                        TI.add(new TerminalImage ("DOWN"));
                        FRAME.setFrame(TI);
                        KB.readable = '*';
                    }

                    //Checks for music
                    if(MP.playing() == false){
                        TI.clear();
                        TI.add(new TerminalImage("HELP US LORD"));
                        FRAME.setFrame(TI);
                        MP.play();
                    }
                    
                    waitMIL(50);

                }

            }catch(Exception e){
                RUNNING = false;
            }
        };







        //Constructing the run Function for the userInputThread
        Runnable userInput = () -> {
            try{
                while (RUNNING){
                    KB.read();

                    if(KB.getRead() == 'q' || RUNNING == false){
                        exit(0);
                    }
                }

            }catch(Exception e){
                RUNNING = false;
            }
            
        };
        
        //constructs the theads
        var mainThread = new Thread(main);
        var userInputThread = new Thread(userInput);

        //Starts the threads
        mainThread.start();
        userInputThread.start();

        
        
    }




}

