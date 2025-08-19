import javax.swing.JLabel;

/**
 * Used to mark the lack of an ingredient in a pan, pot, chopping board,
 * or inventory.
 *
 * @author Nathan M
 */
public class EmptyIngredient extends Ingredient
{    
    /**
     * Instantiates an EmptyIngredient
     */
    public EmptyIngredient(){
        super();
    }
    
    @Override
    /**
     * @return "EMPTY_INGREDIENT"
     */
    public String toString(){
        return "EMPTY_INGREDIENT";
    }
    
    @Override
    /**
     * @return "EMPTY_INGREDIENT"
     */
    public String name(){
        return this.toString();
    }
    
    @Override
    public boolean equals(Object i){
        return !(i == null && i.getClass() == new EmptyIngredient().getClass());
    }
    
    /**
     * Returns an empty JLabel (displays nothing)
     * 
     * @return Empty JLabel
     */
    @Override 
    public JLabel label(){
        return new JLabel("");
    }
}
