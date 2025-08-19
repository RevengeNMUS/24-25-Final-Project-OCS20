import javax.swing.Timer;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * A Container that cooks the contained Ingredient.
 *
 * @author Nathan
 */
public class CookingContainer extends Containers
{   
    /**
     * Base Constructor
     * 
     * @param icon Image for this cooking container
     */
    public CookingContainer(ImageIcon icon){
        super(icon);
    }
    
    /**
     * Replaces the current contained Ingredient with another (as long as i is either raw or has only been cooked)
     * Starts cooking the newly contained ingredient (Unless it is an EmptyIngredient).
     * 
     * @param i new Ingredient
     * @return old Ingredient
     */
    @Override
    public Ingredient replace(Ingredient i){
        if(getIngredient().getClass() != new EmptyIngredient().getClass())
            super.getIngredient().stopCooking();
        if(i.getClass() != new EmptyIngredient().getClass())
            if(i.isBoiled() || i.isChopped()){
                JOptionPane.showMessageDialog(null, "Woah, woah, woah, what are you doing? That food has already been modified \n and shouldnt be cooked!", "From Head Chef", 1, new ImageIcon("chef.png"));
                return i;
            }
            else{ //stop the user from putting boiled/chopped items into the container
                i.startCooking();
                i.cook();
            }
        return super.replace(i);
    }
}
