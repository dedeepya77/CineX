package cinex.multiplex;

import java.util.*;

public abstract class Multiplex {
    protected String name;
    protected String location;
    protected String brandColor;
    protected String emoji;
    protected List<Screen> screens;
    
    public Multiplex() { screens = new ArrayList<>(); }
    
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getBrandColor() { return brandColor; }
    public String getEmoji() { return emoji; }
    public List<Screen> getScreens() { return screens; }
    
    public abstract void setupScreens();
}