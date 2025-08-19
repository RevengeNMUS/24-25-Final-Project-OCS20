import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 * Container that boils the contained Ingredient.
 * 
 * @author Nathan
 */
public class BoilingContainer extends Containers
{
    /**
     * Base Constructor
     * 
     * @param icon Image for this boiling container
     */
    public BoilingContainer(ImageIcon icon){
        super(icon);
    }
    
    /**
     * Replaces the current contained Ingredient with another (as long as i is either raw or has only been boiled)
     * Starts boiling the newly contained ingredient (Unless it is an EmptyIngredient).
     * 
     * 
     * @param i new Ingredient
     * @return old Ingredient
     */
    @Override
    public Ingredient replace(Ingredient i){
        if(getIngredient().getClass() != new EmptyIngredient().getClass())
            super.getIngredient().stopBoiling();
        if(i.getClass() != new EmptyIngredient().getClass())
            if(!(i.isCooked() || i.isChopped())){
                i.startBoiling();
                i.boil();
            }
            else{ //stop the user from putting cooked/chopped items into the container
                ChefMessage.sendMessage("Woah, woah, woah, what are you doing? That food has already been modified \n and shouldn't be boiled!");
                return i;}
        return super.replace(i);
    }
}
