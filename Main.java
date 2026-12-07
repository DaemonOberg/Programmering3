public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("I am learning Java!");
        System.out.println("This is my first Java program.");
        String playerName = "Daemon";
        int playerLevel = 1;
        int playerHealth = 100;
        int playerStrength = 10;
        double movementSpeed = 5.5;
        boolean isAlive = true;
        char classRank = 'S';
        String playerInfo = "Player Info: " + playerName + ", Level: " + playerLevel + ", Health: " + playerHealth + ", Strength: " + playerStrength + ", Speed: " + movementSpeed + ", Alive: " + isAlive + ", Rank: " + classRank;
        String enemyName = "Goblin";
        int enemyLevel = 2;
        int enemyHealth = 50;
        int enemyStrength = 5;
        double enemyMovementSpeed = 3.0;
        boolean enemyIsAlive = true;
        char enemyClassRank = 'C';
        String enemyInfo = "Enemy Info: " + enemyName + ", Level: " + enemyLevel + ", Health: " + enemyHealth + ", Strength: " + enemyStrength + ", Speed: " + enemyMovementSpeed + ", Alive: " + enemyIsAlive + ", Rank: " + enemyClassRank;
        System.out.println(playerInfo);
        System.out.println(enemyInfo);
    }
}
