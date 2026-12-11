import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ZagDokuTest {
	
	//Player Tests.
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
	//Cell Tests
	@Test
	public void testCellIsEmpty() {
		Cell cell = new Cell('A', null, false);
		
		assertTrue(cell.isEmpty());
		
	}
	@Test
	public void testCellHasSpike() {
        Cell cell = new Cell('B', new Spike(), false);

        assertTrue(cell.hasSpike());
        assertFalse(cell.isEmpty());
    }

    @Test
    public void testCellIsLocked() {
        Cell cell = new Cell('C', new Spike(), true);

        assertTrue(cell.isLocked());

        // Locked cells should not allow changes
        assertFalse(cell.removeObject());
        assertTrue(cell.hasSpike());
    }

    @Test
    public void testCellRegion() {
        Cell cell = new Cell('D', null, false);

        assertEquals('D', cell.getRegion());
    }
    //Board Tests
    @Test
    public void testBoardInitialization() {
        String[][] puzzle = {
            {"A1", "B0"},
            {"C0", "D1"}
        };

        Board board = new Board(puzzle);

        assertEquals(2, board.getSize());
        assertNotNull(board.getCell(0, 0));
    }

    @Test
    public void testGetCell() {
        String[][] puzzle = {
            {"A1", "B0"},
            {"C0", "D1"}
        };

        Board board = new Board(puzzle);

        assertNotNull(board.getCell(0, 0));
        assertNull(board.getCell(5, 5));
    }

    @Test
    public void testPlaceObject() {
        String[][] puzzle = {
            {"A0", "B0"},
            {"C0", "D0"}
        };

        Board board = new Board(puzzle);
        Spike spike = new Spike();

        assertTrue(board.placeObject(0, 0, spike));
        assertTrue(board.getCell(0, 0).hasSpike());
    }

    @Test
    public void testRemoveObject() {
        String[][] puzzle = {
            {"A0", "B0"},
            {"C0", "D0"}
        };

        Board board = new Board(puzzle);
        Spike spike = new Spike();

        board.placeObject(0, 0, spike);

        assertTrue(board.removeObject(0, 0));
        assertTrue(board.getCell(0, 0).isEmpty());
    }
    //GameRules Tests
    @Test
    public void testValidMove() {
        String[][] puzzle = {
            {"A0", "B0"},
            {"C0", "D0"}
        };

        Board board = new Board(puzzle);
        GameRules rules = new GameRules();

        assertTrue(rules.isValidMove(0, 0, board));
    }

    @Test
    public void testInvalidRowMove() {
        String[][] puzzle = {
            {"A1", "B0"},
            {"C0", "D0"}
        };

        Board board = new Board(puzzle);
        GameRules rules = new GameRules();

        assertFalse(rules.checkRow(0, 1, board));
    }

    @Test
    public void testInvalidColumnMove() {
        String[][] puzzle = {
            {"A1", "B0"},
            {"C0", "D0"}
        };

        Board board = new Board(puzzle);
        GameRules rules = new GameRules();

        assertFalse(rules.checkCol(1, 0, board));
    }

    @Test
    public void testAdjacentSpikes() {
        String[][] puzzle = {
            {"A1", "B0"},
            {"C0", "D0"}
        };

        Board board = new Board(puzzle);
        GameRules rules = new GameRules();

        assertFalse(rules.checkAdjacentandDiagonal(1, 1, board));
    }
    //Level Tests
    @Test
    public void testFirstPuzzle() {
        String[][] puzzle = Level.firstPuzzle();

        assertEquals(6, puzzle.length);
        assertEquals(6, puzzle[0].length);
        assertEquals("D1", puzzle[4][2]);
    }

    @Test
    public void testNormalPuzzle2() {
        String[][] puzzle = Level.normalPuzzle2();

        assertEquals(6, puzzle.length);
        assertEquals(6, puzzle[0].length);
        assertEquals("E1", puzzle[0][5]);
    }

    @Test
    public void testHardPuzzle1() {
        String[][] puzzle = Level.hardPuzzle1();

        assertEquals(8, puzzle.length);
        assertEquals(8, puzzle[0].length);
        assertEquals("C1", puzzle[3][2]);
    }

    @Test
    public void testUltraHardPuzzle1() {
        String[][] puzzle = Level.ultraHardPuzzle1();

        assertEquals(9, puzzle.length);
        assertEquals(9, puzzle[0].length);
        assertEquals("H0", puzzle[0][0]);
    }
}