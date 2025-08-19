import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 * Write a description of class ChoppingContainer here.
 *
 * @author Nathan
 */
public class ChoppingContainer extends Containers
{   
    /**
     * Base Constructor
     * 
     * @param icon Image for this chopping container
     */
    public ChoppingContainer(ImageIcon icon){
        super(icon);
    }
    
    /**
     * Replaces the current contained Ingredient with another (as long as i is either raw or has only been chopped)
     * Starts chopping the newly contained ingredient (Unless it is an EmptyIngredient).
     * 
     * @param i new Ingredient
     * @return old Ingredient
     */
    @Override
    public Ingredient replace(Ingredient i){
        if(getIngredient().getClass() != new EmptyIngredient().getClass())
            super.getIngredient().stopChopping();
        if(i.getClass() != new EmptyIngredient().getClass())
            if(!(i.isCooked() || i.isBoiled())){
                i.startChopping();
                i.chop();
            }
            else{ //stop the user from putting boiled/cooked items into the container
                JOptionPane.showMessageDialog(null, "Woah, woah, woah, what are you doing? That food has already been modified \n and shouldn't be chopped!", "From Head Chef", 1, new ImageIcon("chef.png"));
                return i;}
        return super.replace(i);
    }
}
