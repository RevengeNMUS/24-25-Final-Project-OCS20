import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.Timer;

/**
 * An ingredient that can be cooked, sliced, boiled and changes art!
 * 
 * @author Nathan
 */
public class Ingredient
{
    //Name of this ingredient
    private String name;
    
    //Vars for timing
    private int cookTime;
    private int chopTime;
    private int boilTime;
    private Timer boilTimer;
    private Timer cookTimer;
    private Timer chopTimer;
    
    //Vars for preventing an ingredient from being more than one thing (ex. it cant be chopped *and* boiled, only one or the other)
    private boolean isBoiled;
    private boolean isCooked;
    private boolean isChopped;
    
    //Var the current stage of cooking/chopping/boiling
    private int stage;
    
    //Main images (100x100)
    private ImageIcon[] cookedStages;
    private ImageIcon[] boiledStages;
    private ImageIcon[] choppedStages;
    private JLabel thisLabel;
    
    //Images for inventory (30x30)
    private ImageIcon[] miniCookedIcons;
    private ImageIcon[] miniChoppedIcons;
    private ImageIcon[] miniBoiledIcons;
    private JLabel miniIcon;
    
    /**
     * Constructor for EmptyIngredient. DO NOT USE IN ANY OTHER PROGRAM.
     * Instatiates NOTHING.
     */
    public Ingredient(){
    }
    
    /**
     * Copy-Constructor for Ingredient.
     * 
     * @param i Ingredient to be copied.
     */
    public Ingredient(Ingredient i){
        cookTime = i.getCookTime();
        boilTime = i.getBoilTime();
        chopTime = i.getChopTime();
        
        cookedStages = i.cookedStages();
        miniCookedIcons = i.miniCookedStages();
        choppedStages = i.choppedStages();
        miniChoppedIcons = i.miniChoppedStages();
        boiledStages = i.boiledStages();
        miniBoiledIcons = i.miniBoiledStages();
        
        name = i.name();
        stage = i.getStage();
        
        isBoiled = i.isBoiled();
        isCooked = i.isCooked();
        isChopped = i.isChopped();
        
        if(!(isCooked()||isBoiled()||isChopped)){
            thisLabel = new JLabel(cookedStages[0]); // how to display images gotten from Stack Overflow: [INSERT URL HERE DO NOT FORGET]
        }
        if(isCooked()){
            thisLabel = new JLabel(cookedStages[stage]); // how to display images gotten from Stack Overflow: [INSERT URL HERE DO NOT FORGET]
        }
        if(isBoiled()){
            thisLabel = new JLabel(boiledStages[stage]); // how to display images gotten from Stack Overflow: [INSERT URL HERE DO NOT FORGET]
        }
        if(isChopped()){
            thisLabel = new JLabel(choppedStages[stage]); // how to display images gotten from Stack Overflow: [INSERT URL HERE DO NOT FORGET]
        }
        
        
        miniIcon = new JLabel();
        miniIcon.setIcon(miniCookedIcons[stage]);
        
        //dependant on vars
        boilTimer = new Timer(boilTime, e -> addBoilStage());
        cookTimer = new Timer(cookTime, e -> addCookStage());
        chopTimer = new Timer(chopTime, e -> addChopStage());
        
        ChefMessage.addTimer(boilTimer);
        ChefMessage.addTimer(cookTimer);
        ChefMessage.addTimer(chopTimer);
    }
    
    /**
     * Base Constructor
     * 
     * @param n the name of this Ingredient.
     * @param cookedicons Image Icons for cooked stages (100x100) (cookedicons.length - 1 should equal INGREDIENTS.STAGES)
     * @param choppedicons Image Icons for chopped stages (100x100) (choppedicons.length - 1 should equal INGREDIENTS.STAGES)
     * @param boiledicons Image Icons for boiled stages (100x100) (boiledicons.length - 1 should equal INGREDIENTS.STAGES)
     * @param minicooked Image Icons for inventory's cooked stages (30x30) (minicooked.length - 1 should equal INGREDIENTS.STAGES)
     * @param minichopped Image Icons for inventory's chopped stages (30x30) (minichopped.length - 1 should equal INGREDIENTS.STAGES)
     * @param miniboiled Image Icons for inventory's boiled stages (30x30) (miniboiled.length - 1 should equal INGREDIENTS.STAGES)
     * @param cookt Amount of time to cook this ingredient one stage.
     * @param chopt Amount of time to chop this ingredient one stage.
     * @param boilt Amount of time to boil this ingredient one stage.
     */
    public Ingredient(String n, ImageIcon[] cookedicons, ImageIcon[] choppedicons, ImageIcon[] boiledicons, ImageIcon[] minicooked, ImageIcon[] minichopped, ImageIcon[] miniboiled, int cookt, int chopt, int boilt)
    {
        cookTime = cookt;
        boilTime = boilt;
        chopTime = chopt;
        cookedStages = cookedicons;
        choppedStages = choppedicons;
        boiledStages = boiledicons;
        name = n;
        
        isBoiled = false;
        isCooked = false;
        isChopped = false;
        
        miniCookedIcons = minicooked;
        miniChoppedIcons = minichopped;
        miniBoiledIcons = miniboiled;
        
        thisLabel = new JLabel(cookedStages[stage]); // how to display images gotten from Stack Overflow: [INSERT URL HERE DO NOT FORGET]
        
        miniIcon = new JLabel(miniCookedIcons[stage]);
        
        //dependant on vars
        boilTimer = new Timer(boilt, e -> addBoilStage());
        cookTimer = new Timer(cookt, e -> addCookStage());
        chopTimer = new Timer(chopt, e -> addChopStage());
        
        ChefMessage.addTimer(boilTimer);
        ChefMessage.addTimer(cookTimer);
        ChefMessage.addTimer(chopTimer);
    }
    
    /**
     * OBJECTS INSTANTIATED USING THIS NOT TO BE USED AS NORMAL INGREDIENT!!!
     * 
     * Constructor for a Ingredient that can be compared with a normal ingredient (Namely used in FinalPlate).
     * 
     * @param n name of the Ingredient
     * @param s The Stage of Boiling, Cooking, or Chopping this Ingredient has undergone
     * @param boiled Whether this is boiled or not
     * @param cooked name of the Ingredient
     * @param chopped name of the Ingredient
     * (Should only be either boiled, cooked, or chopped, not mutliple of them)
     */
    public Ingredient(String n, int s, boolean boiled, boolean cooked, boolean chopped)
    {
        stage = s;
        name = n;
        isBoiled = boiled;
        isCooked = cooked;
        isChopped = chopped;
    }
    
    /**
     * Returns the list of images this Ingredient can undergo when being chopped
     */
    private ImageIcon[] choppedStages(){
        return choppedStages;
    }
    
    /**
     * Returns the list of images this Ingredient can undergo when being cooked
     */
    private ImageIcon[] cookedStages(){
        return cookedStages;
    }
    
    /**
     * Returns the list of images this Ingredient can undergo when being boiled
     */
    private ImageIcon[] boiledStages(){
        return boiledStages;
    }
    
    /**
     * Returns the list of Inventory images this Ingredient can undergo when being boiled
     */
    private ImageIcon[] miniBoiledStages(){
        return miniBoiledIcons;
    }
    
    /**
     * Returns the list of Inventory images this Ingredient can undergo when being cooked
     */
    private ImageIcon[] miniCookedStages(){
        return miniCookedIcons;
    }
    
    /**
     * Returns the list of Inventory images this Ingredient can undergo when being chopped
     */
    private ImageIcon[] miniChoppedStages(){
        return miniChoppedIcons;
    }
    
    /**
     * Makes the current Ingredient only be able to be chopped.
     */
    public void chop(){
        isChopped = true;
    }
    
    /**
     * Makes the current Ingredient only be able to be boiled.
     */
    public void boil(){
        isBoiled = true;
    }
    
    /**
     * Makes the current Ingredient only be able to be cooked.
     */
    public void cook(){
        isCooked = true;
    }
    
    /**
     * Returns whether the ingredient has been boiled before.
     */
    public boolean isBoiled(){
        return isBoiled;
    }
    
    /**
     * Returns whether the ingredient has been cooked before.
     */
    public boolean isCooked(){
        return isCooked;
    }
    
    /**
     * Returns whether the ingredient has been chopped before.
     */
    public boolean isChopped(){
        return isChopped;
    }
    
    /**
     * Returns the Ingredient's current stage of cooking/chopping/boiling
     */
    public int getStage(){
        return stage;
    }
    
    /**
     * Returns the time taken to cook this Ingredient by one stage
     */
    public int getCookTime()
    {
        return cookTime;
    }
    
    /**
     * Returns the time taken to chop this Ingredient by one stage
     */
    public int getChopTime()
    {
        return cookTime;
    }
    
    /**
     * Returns the time taken to boil this Ingredient by one stage
     */
    public int getBoilTime()
    {
        return cookTime;
    }
    
    /**
     * Increases the cook/boil/chop stage by one
     * 
     * @return the new stage
     */
    public int addStage(){
        if(stage < INGREDIENTS.STAGES-1){
                stage++;
        }
        return stage;
    }
    
    /**
     * Adds the cook stage of this Ingredient. Makes this Ingredient unable to be boiled or chopped. Updates the JLabels.
     * 
     * @return The new stage.
     */
    public int addCookStage()
    {
        cook();
        addStage();
        miniIcon.setIcon(miniCookedIcons[stage]);
        thisLabel.setIcon(cookedStages[stage]);
        return stage;
    }
    
    /**
     * Adds the cook stage of this Ingredient. Makes this Ingredient unable to be boiled or cooked. Updates the JLabels.
     * 
     * @return The new stage.
     */
    public int addChopStage()
    {
        chop();
        addStage();
        miniIcon.setIcon(miniChoppedIcons[stage]);
        thisLabel.setIcon(choppedStages[stage]);
        return stage;
    }
    
    /**
     * Adds the cook stage of this Ingredient. Makes this Ingredient unable to be cooked or chopped. Updates the JLabels.
     * 
     * @return The new stage.
     */
    public int addBoilStage()
    {
        boil();
        addStage();
        miniIcon.setIcon(miniBoiledIcons[stage]);
        thisLabel.setIcon(boiledStages[stage]);
        return stage;
    }
    
    /**
     * Returns a copy of the name of this Ingredient
     */
    public String name(){
        return new String(name);
    }
    
    /**
     * Starts boiling (the boiling timer) this Ingredient
     */
    public void startBoiling(){
        boilTimer.start();
    }
    
    /**
     * Starts cooking (the cooking timer) this Ingredient
     */
    public void startCooking(){
        cookTimer.start();
    }
    
    /**
     * Starts chopping (the chopping timer) this Ingredient
     */
    public void startChopping(){
        chopTimer.start();
    }
    
    /**
     * Stops boiling (the boiling timer) this Ingredient
     */
    public void stopBoiling(){
        boilTimer.stop();
    }
    
    /**
     * Stops cooking (the cooking timer) this Ingredient
     */
    public void stopCooking(){
        cookTimer.stop();
    }
    
    /**
     * Stops chopping (the chopping timer) this Ingredient
     */
    public void stopChopping(){
        chopTimer.stop();
    }
    
    /**
     * Returns this Ingredient's JLabel (its image)
     * 
     * @return A JLabel of the Ingredient in its current form.
     */
    public JLabel label(){
        return thisLabel;
    }
    
    /**
     * Returns this Ingredient's mini JLabel (its image)
     * 
     * @return A (30x30) JLabel of the Ingredient in its current form.
     */
    public JLabel miniLabel(){
        return miniIcon;
    }
    
    @Override
    public String toString(){
        return name + ": Level is " + stage + ", is chopped " + isChopped() + ", is cooked " + isCooked() + ", is boiled " + isBoiled() + ".";
    }
    
    @Override
    /**
     * Checks if the name, stage, and type of cooking are equal (nothing more in order to make FinalPlate work)
     */
    public boolean equals(Object i){        
        if(i == null){
            return false;
        }
        if(i.getClass() == this.getClass()){
            if((((((Ingredient)i).name).equals(this.name) && ((Ingredient)i).stage == this.stage) && ((Ingredient)i).isBoiled() == this.isBoiled()) && ((Ingredient)i).isChopped() == this.isChopped() && ((Ingredient)i).isCooked() == this.isCooked()){
                return true;
            }
        }
        return false;
    }
}