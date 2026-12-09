import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PlayerTest {
	@Test
	public void testDefaultPlayer() {
        Player player = new Player();

        assertEquals("Player 1", player.getName());
        assertEquals(0, player.getMistakes());
        assertEquals(0, player.getScore());
        assertEquals(3, player.getLives());
        assertEquals("default", player.getIcon());
    }
	@Test
	public void testSetName() {
	    Player player = new Player();

	    player.setName("Aaliyah");

	    assertEquals("Aaliyah", player.getName());
	}

	@Test
	public void testSetIcon() {
	    Player player = new Player();

	    player.setIcon("spike");

	    assertEquals("spike", player.getIcon());
	}
	@Test
	public void testAddMistake()
	{
	    Player player = new Player();

	    player.addMistake();

	    assertEquals(1, player.getMistakes());
	    assertEquals(2, player.getLives());
	}

	@Test
	public void testLoseLife() {
	    Player player = new Player();

	    player.loseLife();

	    assertEquals(2, player.getLives());
	}
	@Test
	public void testSetScore() {
	    Player player = new Player();

	    player.setScore(100);

	    assertEquals(100, player.getScore());
	}
}