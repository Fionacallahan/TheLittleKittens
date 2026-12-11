
public class Player { 
    
    private String name;
    private String icon;
    private int mistakes;
    private int score;
    private int lives;
    
    public Player()
    {
    	name = "Player 1";
    	mistakes = 0;
    	score = 0;
    	lives = 3;
    	icon = "default";
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getMistakes()
    {
        return mistakes;
    }

    public void addMistake()
    {
        this.mistakes++;

        if (lives > 0) {
            this.lives--;
        }
    }

    public int getScore()
    {
        return score;
    }

    public void setScore(int score)
    {
        this.score = score;
    }
    public void addScore(int points)
    {
    	this.score += points;
    }

    public int getLives()
    {
        return lives;
    }

    public void setLives(int lives)
    {
        this.lives = lives;

    }

    public void loseLife()
    {
        this.lives--;
    }
    public String getIcon()
    {
    	return icon;
    }
    public void setIcon(String icon)
    {
    	this.icon = icon;
    }

}