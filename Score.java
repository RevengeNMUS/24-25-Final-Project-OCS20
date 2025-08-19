import javax.swing.JLabel;
import java.awt.Font;

/**
 * Class with all static variables and methods that track the player's score.
 *
 * @author Nathan
 */
public class Score
{
    private static int score = 0;
    private static int level = 0; //unused, planned to make levels of pay buyable that would increase the amount of pay you get per correct thing
    private static JLabel label;
    
    /**
     * Gets the score
     * 
     * @return an int of the score
     */
    public static int getScore(){
        return score;
    }
    
    /**
     * Unimplimented feature
     *
    public static void newLevel(){
        level++;
    }
    */
    
    /**
     * sets the Score classes JLabel to a new Label and configures it.
     * 
     * @param l The JLabel for this class.
     */
    public static void setLabel(JLabel l){
        label = l;
        l.setHorizontalAlignment(JLabel.CENTER);
        label.setText("Money: " + score);
    }
    
    /**
     * increases the user's score
     * 
     * @return new score
     */
    public static int increaseScore(){
        label.setText("Money: " + (score += (1+level)));
        return score;
    }
    
    /**
     * Decreases the user's score.
     * 
     * @return the new score
     */
    public static int decreaseScore(){
        label.setText("Money: " + (score -= Math.max(5-level, 0)));
        return score;
    }
}
