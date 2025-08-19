import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * The runner for the GUI
 *
 * @author Nathan
 */
public class Runner
{
    private JFrame frame; //Main JFrame
    private JButton buttonLeft;
    private JButton buttonRight;
    private ArrayList<JPanel> scenes; //The Scenes/Panels that make up the game
    private int sceneNum;
    private Inventory inventory;
    private final int INTERVAL = 9;
    private final int DEFAULT_WIDTH = 600;
    private final int DEFAULT_LENGTH = 500;

    /**
     * Currently only creates a frame that can switch between "scenes".
     * Houses the main frame and all of the scenes that make up the game.
     */
    public Runner()
    {
        frame = new JFrame();
        frame.setSize(DEFAULT_WIDTH, DEFAULT_LENGTH);
        scenes = new ArrayList<>();
        
        //Allows the JLabel to track the score stored in Score
        JLabel score = new JLabel();
        Score.setLabel(score);
        
        inventory = new Inventory();
        
        //Welcome message
        ChefMessage.sendMessage(
        "Welcome! I am the head chef here. You are our newest hire! Some brief instructions: \n use the buttons on either side of the screen to navigate around, \nclick on a container to pick up the item in it, and click on another container to put the item in any pan, pot, or cutting board in order to cut, boil, or cook it. \nClick the container again to pick it up \nWhen all that is done, you can serve the food on the plate. Serve the required order (Presented in [double/single] [cooked/boiled/chopped] (NOT SINGLE/DOUBLE OF AN ITEM) [Item name]) in time \nand I give you money! Miss one, and I take money. \nThat should be it! Have fun, and dont mess up... or else. \n The orders should start coming in soon, and they come in quick (every " + INTERVAL + " seconds), so be prepared!",
        "Welcome!");
                
        //Create lists of ImageIcons for the tomato.
        ImageIcon[] cIcons = new ImageIcon[]{new ImageIcon("Tomato.png"), new ImageIcon("CookedTomato.png"), new ImageIcon("CharredTomato.png")};
        ImageIcon[] miniCIcons = new ImageIcon[]{new ImageIcon("MiniTomato.png"), new ImageIcon("MiniCookedTomato.png"), new ImageIcon("MiniCharredTomato.png")};
        ImageIcon[] chIcons = new ImageIcon[]{new ImageIcon("Tomato.png"), new ImageIcon("ChoppedTomato.png"), new ImageIcon("DicedTomato.png")};
        ImageIcon[] miniCHIcons = new ImageIcon[]{new ImageIcon("MiniTomato.png"), new ImageIcon("MiniChoppedTomato.png"), new ImageIcon("MiniDicedTomato.png")};
        ImageIcon[] bIcons = new ImageIcon[]{new ImageIcon("Tomato.png"), new ImageIcon("Ketchup.png"), new ImageIcon("TomatoSoup.png")};
        ImageIcon[] miniBIcons = new ImageIcon[]{new ImageIcon("MiniTomato.png"), new ImageIcon("MiniKetchup.png"), new ImageIcon("MiniTomatoSoup.png")};
        
        //Adds a cooking container, a boiling container, a chopping container, and a trashcan
        scenes.add(new Scene(new IngredientBox(new ImageIcon("Trashcan.png")), inventory));
        scenes.add(new Scene(new BoilingContainer(new ImageIcon("BoilingPot.png")), inventory));
        scenes.add(new Scene(new ChoppingContainer(new ImageIcon("cuttingBoard.png")), inventory));
        scenes.add(new Scene(new CookingContainer(new ImageIcon("FryingPan.png")), inventory));
        
        //Instantiates a box that allows the user to grab tomatoes
        scenes.add(new Scene(new IngredientBox(new Ingredient("Tomato", cIcons, chIcons, bIcons, miniCIcons, miniCHIcons, miniBIcons, 1000, 1000, 1000), new ImageIcon("Box.jpg")), inventory));
        
        //redefines the ImageIcons to fit chicken.
        cIcons = new ImageIcon[]{new ImageIcon("Chicken.png"), new ImageIcon("CookedChicken.png"), new ImageIcon("FriedChicken.png")};
        miniCIcons = new ImageIcon[]{new ImageIcon("MiniChicken.png"), new ImageIcon("MiniCookedChicken.png"), new ImageIcon("MiniFriedChicken.png")};
        chIcons = new ImageIcon[]{new ImageIcon("Chicken.png"), new ImageIcon("SlicedChicken.png"), new ImageIcon("DicedChicken.png")};
        miniCHIcons = new ImageIcon[]{new ImageIcon("MiniChicken.png"), new ImageIcon("MiniSlicedChicken.png"), new ImageIcon("MiniDicedChicken.png")};
        bIcons = new ImageIcon[]{new ImageIcon("Chicken.png"), new ImageIcon("BoiledChicken.png"), new ImageIcon("ChickenSoup.png")};
        miniBIcons = new ImageIcon[]{new ImageIcon("MiniChicken.png"), new ImageIcon("MiniBoiledChicken.png"), new ImageIcon("MiniChickenSoup.png")};
        
        //Instantiates a box that allows the user to grab chicken
        scenes.add(new Scene(new IngredientBox(new Ingredient("Chicken", cIcons, chIcons, bIcons, miniCIcons, miniCHIcons, miniBIcons, 1500, 1500, 1500), new ImageIcon("Box.jpg")), inventory));
        
        //Instantiate FinalPlate with a refresh time of 8 seconds.
        Containers tempC = new FinalPlate(INTERVAL);
        Scene s = new Scene(tempC, inventory);
        ((FinalPlate)(s.getContainer())).addScene(s);
        ChefMessage.addTimer(((FinalPlate)tempC).getTimer());
        scenes.add(s);
        
        InventoryScene is =  new InventoryScene(inventory);
        
        frame.add(scenes.get(sceneNum));

        frame.add(score, BorderLayout.NORTH);
        buttonLeft = new JButton("<-");
        buttonLeft.hide();
        buttonRight = new JButton("->");
        
        //Allow movement between "scenes" and makes buttons dissapear when you reach the limits of the scenes.
        buttonRight.addActionListener(e -> {sceneNum++; 
                                            if(sceneNum >= scenes.size() - 1){
                                                buttonRight.hide();
                                            } //Hides the button if the scene is the last one
                                            buttonLeft.show();
                                            frame.remove(scenes.get(sceneNum-1));
                                            frame.add(scenes.get(sceneNum));
                                            frame.revalidate(); //taken from stack overflow (Accreditation in Readme)
                                            frame.repaint(); //taken from stack overflow (Accreditation in Readme)
                                            //making ubtton disappear taking so much time aaaaaaaaaaaaaaaaaaaa
                                        });
        buttonLeft.addActionListener(e ->  {sceneNum--; 
                                            if(sceneNum <= 0){
                                                buttonLeft.hide();
                                            } //Hides the button if the scene is the first one
                                            buttonRight.show();
                                            frame.remove(scenes.get(sceneNum+1));
                                            frame.add(scenes.get(sceneNum));
                                            frame.revalidate(); //taken from stack overflow (Accreditation in Readme)
                                            frame.repaint(); //taken from stack overflow (Accreditation in Readme)
                                        });
        
        frame.add(is, BorderLayout.SOUTH); // add inventory
        frame.add(buttonLeft, BorderLayout.WEST); // add buttons
        frame.add(buttonRight, BorderLayout.EAST);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setVisible(true);
    }
}
