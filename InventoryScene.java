import javax.swing.JPanel;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JLayeredPane;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Dimension;
import javax.swing.JFrame;

/**
 * The Scene/Panel of the Inventory icon at the bottom of the screen.
 * 
 * Code for JLayeredPane from Java Docs: https://docs.oracle.com/javase/8/docs/api/javax/swing/JLayeredPane.html
 *
 * @author Nathan 
 */
public class InventoryScene extends JPanel
{
    private JLayeredPane pane; 
    private Inventory inv;
    
    /**
     * Constructor for objects of class Scene
     */
    public InventoryScene(Inventory i)
    {
        pane = new JLayeredPane();
        pane.setPreferredSize(new Dimension(50, 50));
        
        inv = i;
        inv.setPanel(this); //allows inventory to refresh the GUI
        
        update();
        this.add(pane);
    }
    
    /**
     * Updates the inventory GUI. Removes and re-adds all the items
     */
    public void update(){
        pane.removeAll(); 
                
        if(!inv.getIngredient().equals(new EmptyIngredient().getClass())){
            inv.getIngredient().miniLabel().setBounds(10, 10, 30, 30);
            pane.add(inv.getIngredient().miniLabel(), JLayeredPane.MODAL_LAYER);}
            
        inv.getLabel().setBounds(5, 5, 40, 40);
        pane.add(inv.getLabel(), JLayeredPane.DEFAULT_LAYER);
    }
}