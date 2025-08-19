import javax.swing.JPanel;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JLayeredPane;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Dimension;

/**
 * Placeholder for the scenes in the main class, has not much to do
 * as container and Ingredient handle most of it through the MouseListener.
 * 
 * Code for JLayeredPane from Java Docs: https://docs.oracle.com/javase/8/docs/api/javax/swing/JLayeredPane.html
 *
 * @author Nathan
 */
public class Scene extends JPanel
{
    private Containers c; //Scene's container
    private JLayeredPane pane;
    
    /**
     * Constructor for objects of class Scene
     * 
     * @param container This scene's container
     * @param i the inventory of the main runner
     */
    public Scene(Containers container, Inventory i)
    {
        pane = new JLayeredPane();
        pane.setPreferredSize(new Dimension(400, 400)); //400 x 400 Pane
        
        c = container;
        
        c.getIngredient().label().setBounds(150, 150, 100, 100); //100 x 100 image at the center
        c.getLabel().setBounds(0, 50, 400, 300); //400 x 300 image
        pane.add(c.getIngredient().label(), JLayeredPane.MODAL_LAYER); //Adds the ingredient's JLabel above the Container's JLabel
        pane.add(c.getLabel(), JLayeredPane.DEFAULT_LAYER);
        
        //Handles what should happen when the Ingredient is pressed (same as what happens when Container is pressed)
        c.getIngredient().label().addMouseListener(new MouseListener(){
            public void mouseExited(MouseEvent m){}
            public void mouseEntered(MouseEvent m){}
            public void mouseReleased(MouseEvent m){}
            public void mousePressed(MouseEvent m){}
            public void mouseClicked(MouseEvent m){i.replace(c.replace(i.getIngredient())); 
                                                   update();
                                                  }
        });
        
        //Handles what should happen when the Container is pressed (same as what happens when Ingredient is pressed)
        c.getLabel().addMouseListener(new MouseListener(){
            public void mouseExited(MouseEvent m){}
            public void mouseEntered(MouseEvent m){}
            public void mouseReleased(MouseEvent m){}
            public void mousePressed(MouseEvent m){}
            public void mouseClicked(MouseEvent m){i.replace(c.replace(i.getIngredient())); 
                                                   update();}
        });
        
        this.add(pane);
    }
    
    /**
     * Updates Scene's Graphics (remove and re-add)
     */
    public void update(){
        pane.removeAll();        
        if(c.getIngredient().getClass() != new EmptyIngredient().getClass()){
            c.getIngredient().label().setBounds(150, 150, 100, 100);
            pane.add(c.getIngredient().label(), JLayeredPane.MODAL_LAYER);}  
        pane.add(c.getLabel(), JLayeredPane.DEFAULT_LAYER);
    }
    
    /**
     * Gets the Scene's Container
     * 
     * @return This scene's Container
     */
    public Containers getContainer(){
        return c;
    }
}