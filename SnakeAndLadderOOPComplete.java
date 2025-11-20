import java.util.*;

abstract class MovingEntity {
    protected int start;
    protected int end;

    public MovingEntity(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    public abstract String getType();
}

class Snake extends MovingEntity {
    public Snake(int start, int end) {
        super(start, end);
    }

    @Override
    public String getType() {
        return "Snake";
    }
}

class Ladder extends MovingEntity {
    public Ladder(int start, int end) {
        super(start, end);
    }

    @Override
    public String getType() {
        return "Ladder";
    }
}

class Player {
    private String name;
    private int position;

    public Player(String name) {
        this.name = name;
        position = 1;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int pos) {
        position = pos;
    }
}

class Board {
    private final int size = 100;
    private Map<Integer, MovingEntity> entities;

    public Board() {
        entities = new HashMap<>();
    }

    public void addEntity(MovingEntity entity) {
        entities.put(entity.getStart(), entity);
    }

    public int checkPosition(int pos) {
        if (entities.containsKey(pos)) {
            MovingEntity entity = entities.get(pos);
            System.out.println(entity.getType() + " from " + entity.getStart() + " to " + entity.getEnd());
            return entity.getEnd();
        }
        return pos;
    }

    public int getSize() {
        return size;
    }
}

class Game {
    private List<Player> players;
    private Board board;
    private Random random;

    public Game(List<String> playerNames) {
        players = new ArrayList<>();
        for (String name : playerNames) players.add(new Player(name));
        board = new Board();
        random = new Random();
        initializeEntities();
    }

    private void initializeEntities() {
   
        board.addEntity(new Snake(16, 6));
        board.addEntity(new Snake(47, 26));
        board.addEntity(new Snake(49, 11));
        board.addEntity(new Snake(56, 53));
        board.addEntity(new Snake(62, 19));
        board.addEntity(new Snake(64, 60));
        board.addEntity(new Snake(87, 24));
        board.addEntity(new Snake(93, 73));
        board.addEntity(new Snake(95, 75));
        board.addEntity(new Snake(98, 78));

      
        board.addEntity(new Ladder(1, 38));
        board.addEntity(new Ladder(4, 14));
        board.addEntity(new Ladder(9, 31));
        board.addEntity(new Ladder(21, 42));
        board.addEntity(new Ladder(28, 84));
        board.addEntity(new Ladder(36, 44));
        board.addEntity(new Ladder(51, 67));
        board.addEntity(new Ladder(71, 91));
        board.addEntity(new Ladder(80, 100));
    }

    public void start() {
        boolean gameEnd = false;
        int currentPlayerIndex = 0;

        while (!gameEnd) {
            Player currentPlayer = players.get(currentPlayerIndex);
            int diceRoll = random.nextInt(6) + 1;
            System.out.println(currentPlayer.getName() + " rolled a " + diceRoll);

            int nextPos = currentPlayer.getPosition() + diceRoll;
            if (nextPos > board.getSize()) {
                System.out.println(currentPlayer.getName() + " rolled too high to move.");
            } else {
                nextPos = board.checkPosition(nextPos);
                currentPlayer.setPosition(nextPos);
                System.out.println(currentPlayer.getName() + " moved to " + nextPos);

                if (nextPos == board.getSize()) {
                    System.out.println(currentPlayer.getName() + " wins!");
                    gameEnd = true;
                    break;
                }
            }
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            System.out.println();
        }
    }
}

public class SnakeAndLadderOOPComplete {
    public static void main(String[] args) {
        List<String> players = Arrays.asList("Alice", "Bob");
        Game game = new Game(players);
        game.start();
    }
}
