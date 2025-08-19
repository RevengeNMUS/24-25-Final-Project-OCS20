import javax.swing.JFrame;
import javax.swing.ImageIcon;

/**
 * Inventory Container that has custom art (eventually) for
 * being a JPanel at the bottom of the JFrame, acts as a container
 * for moving objects between scenes
 * 
 * @author Nathan
 */
public class Inventory extends Containers
{   
    private InventoryScene scene;
    
    /**
     * Construtor for Inventory. Instantiates it with an EmptyIngredient and Inventory.jpg
     */
    public Inventory(){
        super(new EmptyIngredient(), new ImageIcon("Inventory.jpg"));
    }
    
    /**
     * Sets the Inventory Scene that contains this object (in order to update the Inventory's GUI whenever something is placed into it)
     * 
     * @param is The InventoryScene
     */
    public void setPanel(InventoryScene is){
        scene = is;
    }
    
    /**
     * Gets this Inventory's InventoryScene
     * 
     * @return this Inventoy InventoryScene
     */
    public InventoryScene getPanel(){
        return scene;
    }
    
    /**
     * Replaces the contained ingredient and updates the GUI.
     * 
     * @param the new ingredient
     * @return old ingredient
     */
    @Override
    public Ingredient replace(Ingredient i){
        Ingredient temp = super.replace(i);
        scene.update(); //Update GUI
        return temp;
    }
}
