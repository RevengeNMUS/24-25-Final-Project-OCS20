import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 * A container that gives unlimited of an ingredient. Also can be used as a trash can that provides an EmptyIngredient.
 * Unless it is a trashcan, does not allow an Ingredient to be placed back into the IngredientBox.
 * 
 * @author Nathan
 * 
*/
public class IngredientBox extends Containers
{   
    /**
     * Constructor for Ingredient box
     * 
     * @param i Ingredient of this Ingredient Box
     * @param icon Image for this Ingredient Box
     */
    public IngredientBox(Ingredient i, ImageIcon icon){
        super(i, icon);
    }
    
    /**
     * Constructor for Ingredient box that acts as a trash can. (contains an EmptyIngredient
     * 
     * @param icon Image for this Ingredient Box
     */
    public IngredientBox(ImageIcon icon){
        super(icon);
    }
    
    /**
     * Either rejects the user if he tries placing an ingredient back into an occupied box, or gives the user one of the contained Ingredient. (Or in the case of trash can, gives the user empty Ingredient in any case).
     * 
     * @param i If this box is used as a normal box, then i should be an Empty Ingredient. If not, any Ingredient is allowed.
     * @return (If i is an empty ingredient) returns one of the contained ingredient (else returns the inputed Ingredient)(Unless used as a trashcan, in which case anything can go in, and it will always give you an EmptyIngredient.
     */
    @Override
    public Ingredient replace(Ingredient i){
        if(super.getIngredient().getClass() == new EmptyIngredient().getClass()) //Checks if this box is a trashcan.
            return new EmptyIngredient();
        else if(i.getClass() != new EmptyIngredient().getClass()){ //stop people from putting items back into the basket.
            ChefMessage.sendMessage("WHAT ARE YOU DOING?!?! Are you TRYING to spoil our food stores? Dont put things in the box! Just take stuff out!");
            return i;
        }
        return new Ingredient(super.getIngredient());
    }
}
