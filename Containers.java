import javax.swing.JLabel;
import javax.swing.ImageIcon;

/**
 * Main class for a Container (Container was taken, so Containers it is). 
 * Mainly used via subclasses, but can be used standalone.
 * Instantiates an object that has a JLabel (the image of the container) and optionally an initially contained ingredient.
 * Allows the user to replace the item in the container, placing the supplied Ingredient in the container and returning the
 * old ingredient.
 * 
 * @author Nathan
 */
public class Containers
{
    private Ingredient contained; //contained Ingredient
    private JLabel thisLabel; //Label of the image of this container
    
    /**
     * Constructor of Containers, takes an Ingredient and ImageIcon (to be displayed).
     * 
     * @param i Initial Ingredient.
     * @param ii ImageIcon of this container.
     */
    public Containers(Ingredient i, ImageIcon ii){
        contained = i;
        thisLabel = new JLabel(ii);
    }
    
    /**
     * Constructor of a Containers, initializes with an EmptyIngredient as the contained ingredient.
     * 
     * @param ii ImageIcon of this Container
     */
    public Containers(ImageIcon ii){
        contained = new EmptyIngredient();
        thisLabel = new JLabel(ii);
    }
    
    /**
     * Takes the contained ingredient and returns it, and makes the param new contained Ingredient.
     * 
     * @param i Ingredient to replace the current contained ingredient.
     * @return Just replaced Ingredient.
     */
    public Ingredient replace(Ingredient i){
        Ingredient temp = contained;
        contained = i;
        return temp;
    }
    
    /**
     * Getter for current Ingredient.
     * 
     * @return contained Ingredient.
     */
    public Ingredient getIngredient(){
        return contained;
    }
    
    /**
     * Getter for this container's JLabel (the image of this container)
     * 
     * @return this container's JLabel
     */
    public JLabel getLabel(){
        return thisLabel;
    }
}
