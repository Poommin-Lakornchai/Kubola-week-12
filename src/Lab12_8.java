import java.util.ArrayList;
import java.util.Random;

class Property {
    private String name;
    private int price;
    private int rent;
    private Player owner;

    public Property(String name, int price, int rent) {
        this.name = name;
        this.price = price;
        this.rent = rent;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getRent() {
        return rent;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }
}
class Player {
    private String name;
    private int money;
    private int position;

    public Player(String name) {
        this.name = name;
        this.money = 1000;
        this.position = 0;
    }

    public String getName() { return name; }
    public int getMoney() { return money; }
    public int getPosition() { return position; }

    public void move(int steps, int boardSize) {
        position = (position + steps) % boardSize;
    }

    public void pay(int amount) {
        money -= amount;
    }

    public void receive(int amount) {
        money += amount;
    }
}
class Board {
    private ArrayList<Property> spaces;

    public Board() {
        spaces = new ArrayList<>();

        spaces.add(new Property("Start", 0, 0));
        spaces.add(new Property("Bangkok", 200, 50));
        spaces.add(new Property("Chiang Mai", 180, 40));
        spaces.add(new Property("Phuket", 220, 60));
        spaces.add(new Property("Khon Kaen", 150, 30));
        spaces.add(new Property("Hat Yai", 170, 35));
        spaces.add(new Property("Pattaya", 210, 55));
        spaces.add(new Property("Ayutthaya", 160, 30));
        spaces.add(new Property("Hua Hin", 190, 45));
        spaces.add(new Property("Samui", 230, 65));
    }

    public Property getSpace(int position) {
        return spaces.get(position);
    }

    public int getSize() {
        return spaces.size();
    }
}
class Game {

    private Player p1;
    private Player p2;
    private Board board;
    private Random random;

    public Game() {
        p1 = new Player("Alice");
        p2 = new Player("Bob");
        board = new Board();
        random = new Random();
    }

    public void play() {

        Player current = p1;

        while (p1.getMoney() > 0 && p2.getMoney() > 0) {

            int dice = random.nextInt(6) + 1;
            current.move(dice, board.getSize());

            Property land = board.getSpace(current.getPosition());

            System.out.println(current.getName() + " ทอยได้ " + dice + " ไปตกที่ " + land.getName());

            if (land.getPrice() > 0) {

                if (land.getOwner() == null) {
                    if (current.getMoney() >= land.getPrice()) {
                        current.pay(land.getPrice());
                        land.setOwner(current);
                        System.out.println("ซื้อที่ดินสำเร็จ");
                    }
                } else if (land.getOwner() != current) {
                    current.pay(land.getRent());
                    land.getOwner().receive(land.getRent());
                    System.out.println("จ่ายค่าเช่า " + land.getRent());
                }
            }

            System.out.println("เงินคงเหลือ: " + current.getMoney());
            System.out.println("--------------------");

            current = (current == p1) ? p2 : p1;
        }

        System.out.println("เกมจบ!");
        if (p1.getMoney() <= 0)
            System.out.println(p2.getName() + " ชนะ!");
        else
            System.out.println(p1.getName() + " ชนะ!");
    }
}

public class Lab12_8 {
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}

