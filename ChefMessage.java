import javax.swing.Timer;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.util.ArrayList;

/**
 * Has a static method that allows a message to be displayed from the head chef. Pauses all timers while the messag is active.
 *
 * @author Nathan
 */
public class ChefMessage
{
    private static ArrayList<Timer> timers = new ArrayList<>();
    
    /**
     * Set the timer of the FinalPlate (so that it can be paused)
     */
    public static void addTimer(Timer t){
        timers.add(t);
    }
    
    /**
     * Sends the provided message in a Dialog Window
     * 
     * @param message The message to be sent.
     */
    public static void sendMessage(String message)
    {
        ArrayList<Timer> activeTimers = new ArrayList<>();
        for(Timer t : timers){ //pause and take not of the active timers
            if(t.isRunning()){
                activeTimers.add(t);
                t.stop();
            }
        }
            
        JOptionPane.showMessageDialog(null, message, "From Head Chef...", 1, new ImageIcon("chef.png"));
        
        for(Timer t : activeTimers)
            t.start(); //Unpause the neccesary timers
    }
    
    /**
     * Sends the provided message in a Dialog Window
     * 
     * @param message The message to be sent
     * @param header The header of the dialog box that will be displayed
     */
    public static void sendMessage(String message, String header)
    {
        ArrayList<Timer> activeTimers = new ArrayList<>();
        for(Timer t : timers){ //pause and take not of the active timers
            if(t.isRunning()){
                activeTimers.add(t);
            }
            t.stop();
        }
        JOptionPane.showMessageDialog(null, message, header, 1, new ImageIcon("chef.png"));
        for(Timer t : activeTimers)
            t.start(); //Unpause the needed timers
    }
}
