import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.Timer;
import javax.swing.JOptionPane;

/**
 * The Container that checks what you have put in it, and makes sure
 * it alligns with the order it gave you, and you have submitted it in
 * the given time frame. It does NOT penalize you for submitting the wrong
 * Ingredient, but does penalize you for not submitting the correct ingredient in time.
 *
 * @author Nathan
 */
public class FinalPlate extends Containers
{
    private Timer timer;
    private Ingredient goal;
    private Scene s;
    private boolean firstTime = true; //So that the chef doesnt yell at them if it isnt their first time and they havent put the ingredient on the plate
    
    /**
     * Constructor that takes a time period in seconds
     * 
     * @param t The time of each period
     */
    public FinalPlate(int t){
        super(new ImageIcon("plate.png"));
        timer = new Timer(t*1000, e -> updateIngredient(false));
        timer.start();
        goal = new EmptyIngredient();
    }
    
    /**
     * Sets the time interval to a new time interval
     * 
     * @param t The new time interval
     */
    public void setTime(int time){
        timer = new Timer(time*1000, e -> updateIngredient(false));
    }
    
    /**
     * Allows the program to update the graphics on its own.
     * 
     * @param sc the new Scene.
     */
    public void addScene(Scene sc){
        s = sc;
    }
    
    /**
     * Updates the goal ingredient of this plate
     * 
     * @param wasSuccessful Whether the user was succesful in fullfilling the last goal.
     */
    private Ingredient updateIngredient(boolean wasSuccessful){
        timer.stop();
        if(!wasSuccessful && !firstTime){
            ChefMessage.sendMessage("You failed... Do better. New money amount: " + Score.decreaseScore(), "From Head Chef");            
        }
        
        firstTime = false;
        
        int r = (int)(Math.random()*7);
        
        //randomizes Ingredient and preparation type
        if(r == 0){
            goal = new Ingredient(INGREDIENTS.INGREDIENTS_LIST[(int)(Math.random() * INGREDIENTS.INGREDIENTS_LIST.length)], 0, false, false, false);
            JOptionPane.showMessageDialog(null, "NEW ORDER RECIEVED! Raw " + goal.name() + ".",  "ORDER ALERT", 1);
        }else if(r <= 2){
            goal = new Ingredient(INGREDIENTS.INGREDIENTS_LIST[(int)(Math.random() * INGREDIENTS.INGREDIENTS_LIST.length)], (int)(Math.random() * (INGREDIENTS.STAGES-1))+1, false, true, false);
            JOptionPane.showMessageDialog(null, "NEW ORDER RECIEVED! " + goal.getStage() + "x Cooked " + goal.name() + ".",  "ORDER ALERT", 1);
        }else if(r <= 4){
            goal = new Ingredient(INGREDIENTS.INGREDIENTS_LIST[(int)(Math.random() * INGREDIENTS.INGREDIENTS_LIST.length)], (int)(Math.random() * (INGREDIENTS.STAGES-1))+1, true, false, false);
            JOptionPane.showMessageDialog(null, "NEW ORDER RECIEVED! " + goal.getStage() + "x Boiled " + goal.name() + ".",  "ORDER ALERT", 1);
        }else if(r <= 6){
            goal = new Ingredient(INGREDIENTS.INGREDIENTS_LIST[(int)(Math.random() * INGREDIENTS.INGREDIENTS_LIST.length)], (int)(Math.random() * (INGREDIENTS.STAGES-1))+1, false, false, true);
            JOptionPane.showMessageDialog(null, "NEW ORDER RECIEVED! " + goal.getStage() + "x Chopped " + goal.name() + ".",  "ORDER ALERT", 1);
        }
        
        //In case, somehow, the user predicts the next ingredient
        if(goal.equals(super.getIngredient())){
            ChefMessage.sendMessage("Woah! That was quick! How did you predict the order? In any case, keep it up! ");
            replace(new EmptyIngredient());
            Score.increaseScore();
            s.update();
            JOptionPane.showMessageDialog(null, "NEW ORDER RECIEVED! " + goal,  "ORDER ALERT", 1);
        }
        timer.start();
        return goal;
    }
    
    /**
     * Checks if new ingredient on plate matches the goal ingredient, and, if so, updates goal ingredient, increases the score, and displays a message.
     * 
     * @param i new Ingredient to be placed on the plate.
     * @return Just replaced Ingredient.
     */
    @Override
    public Ingredient replace(Ingredient i){
        Ingredient temp = super.replace(i);
        s.update();
        if(!i.equals(new EmptyIngredient())){
            //check if i is the correct Ingredient
            if(i.equals(goal)){
                timer.stop();
                Score.increaseScore();
                
                //semi randomizes the responce
                if((int)(Math.random() * 10) == 0)
                    ChefMessage.sendMessage("Good Job! Keep working like this and you might get a raise... In a few years. New money amount: " + Score.getScore());
                else
                    ChefMessage.sendMessage("Nice work. New money amount: " + Score.getScore());
                
                super.replace(new EmptyIngredient());
                updateIngredient(true);
                timer.restart();
                s.update();

            }
        }
        
        return temp;
    }
    
    public Timer getTimer(){
        return timer;
    }
}
