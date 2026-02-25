public class Character {

    private String name;
    private int healthPoints;
    private int maxHealth;
    private int level;
    private int experiencePoints;
    private double gold;
    private boolean isAlive;
    private char characterClass;

    Character(String name, int healthPoints, int maxHealth, int level, int experiencePoints, double gold, boolean isAlive, char characterClass) {
        this.name = name;
        this.healthPoints = healthPoints;
        this.maxHealth = maxHealth;
        this.level = level;
        this.experiencePoints = experiencePoints;
        this.gold = gold;
        this.isAlive = isAlive;
        this.characterClass = characterClass;

    }

    String getName(){
        return name;
    }

    void attack(Character target){
        int damage = 10 * level + 10;
        int updateHP = maxHealth - damage; //brugt de Maxhealthpoints istedet for tildelt healthpoints

        System.out.println(name + " attacks " + target.getName() + " for " + damage + "damage!" + "/ HP updated: " + updateHP);
    }

    double getHealthPercentage() {
        int damage = 10 * level + 10;
        int updateHP = maxHealth - damage; //brugt de Maxhealthpoints istedet for tildelt healthpoints
        double healthPercentage = ((updateHP * 100.0) / maxHealth);
        System.out.println(getName() + "'s health: " + (healthPercentage) + "%");

        return healthPercentage;
    }

    //Se fulde sheet nederst + weapon inventory
    void heroPrintCharactersheet() {
        System.out.println("===SpiderMoon (soldier)===");
        int level = 2;
        int maxHealth = 100;
        double goldStart = 0.0;
        System.out.println("Level: " + level + "|"+ "Health: "+ maxHealth+ "/"+ maxHealth + "|"+ "Gold: "+ goldStart);

    }


    void newHeroPrintCharactersheet() {
        System.out.println("===SpiderMoon (soldier)===");
        int level = 2;
        int maxHealth= 100;
        int healthPoints= 70; //kunne ikke få det til at fungere derfor tastet jeg healthpoints ind manuelt.
        double gold = 0.0; //Ingen Guld da enemy havde flere healthpoints og mindre damage.
        System.out.println("Level: " + level + "|"+ "Health: "+ healthPoints+ "/"+ maxHealth + "|"+ "Gold: "+ gold);

    }

    //Se fulde sheet nederst + weapon inventory
    void enemyPrintCharactersheet() {
        System.out.println("===Thanosy (Mage)===");
        int level = 1;
        int maxHealth = 100;
        double goldStart = 0.0;
        System.out.println("Level: " + level + "|" + "Health: " + maxHealth + "/" + maxHealth + "|" + "Gold: " + goldStart);

    }

    void newEnemyPrintCharactersheet() {

        System.out.println("===Thanosy (Mage)===");
        int level = 2; // Level op efter Win.
        int maxHealth = 100;
        int healthPoints= 80;
        double gold = 10.0; // Vundet 10 guld barrer pr. win.
        System.out.println("Level: " + level + "|" + "Health: " + healthPoints + "/" + maxHealth + "|" + "Gold: " + gold);

    }


    //int damage taget fra attack method: int damage = 10 * level + 10;

    void takeDamage(int damage) {
        System.out.println(name + " takes " + damage + " damage! " + "Health: " + healthPoints + "->" + (healthPoints - damage));
        healthPoints -= damage;


        if (healthPoints <= 0) {
            healthPoints = 0;
            isAlive = false;
            System.out.println(name + "has been eliminated!");
        }
    }

    void heal(int amount) {
        if (isAlive) {

            if (healthPoints > maxHealth) {
                healthPoints = maxHealth;
            }

            System.out.println(name + " heals for " + amount + " HP! " + "Health: " + healthPoints + "->" + (healthPoints + amount));
            healthPoints += amount;

        }

    }

    void addXP(int amount) {
        experiencePoints += amount;
        System.out.println(name + " gains " + amount + " XP! " + "Total: " + experiencePoints);


    }

    void addGold(double amount) {
        gold += amount;
        System.out.println("Gold amount added: " + gold);

    }

    boolean removeGold(double amount) {
        if (gold >= amount) {
            gold -= amount;
            return true;
        }
        return false;
    }


    boolean isHealthCritical() {
        return healthPoints < maxHealth * 0.25;
    }

    /*void printInventory() {
        String[] inventory = {"Knife", "Gun", "Bomb"};
        for (int i = 0; i < inventory.length; i++) {
            System.out.println("Inventory weapons: " + inventory[i]);
        }
    }*/


/*Hero Builder Character (old sheet)
        String name = "SpiderMoon";
        int healthPoints = 90;
        int maxHealth = 100;
        int level = 2;
        int experiencePoints = 550;
        double gold = 50.50;
        boolean isAlive = true;
        char characterClass = 'S'; // + 'M', 'R' = Soldier, Mage and Rogue.

        System.out.println("=== CHARACTER SHEET ===");
        System.out.println("Name:" + name);
        System.out.println("Class:" + characterClass);
        System.out.println("Level:" + level);
        System.out.println("Health:" + healthPoints + "/" + maxHealth);
        System.out.println("XP:" + experiencePoints);
        System.out.println("Gold:" + gold);
        System.out.println("Alive:" + isAlive);

        String[] inventory = {"Knife", "Gun", "Bomb"};
        for (int i = 0; i < inventory.length; i++) {
            System.out.println("Inventory weapons: " + inventory[i]);
        }
    }
*/
        /*
        String name = "Thanosy";
        int healthPoints = 85;
        int maxHealth = 100;
        int level = 1;
        int experiencePoints = 560;
        double gold = 45.0;
        boolean isAlive = true;
        char characterClass = 'M'; // "s", 'R' = Soldier, Mage and Rogue.

        System.out.println("=== CHARACTER SHEET ===");
        System.out.println("Name:" + name);
        System.out.println("Class:" + characterClass);
        System.out.println("Level:" + level);
        System.out.println("Health:" + healthPoints + "/" + maxHealth);
        System.out.println("XP:" + experiencePoints);
        System.out.println("Gold:" + gold);
        System.out.println("Alive:" + isAlive);

        String[] inventory = {"Knife", "Ax", "Bomb"};
        for (int i = 0; i < inventory.length; i++) {
            System.out.println("Inventory weapons: " + inventory[i]);
        }
    }*/


// Tilføjet det nederste da dataen skulle bruges til de forskellige methods (vidste ikke om det kunne flyttes globalt)

   /* String name = "SpiderMoon";
    int healthPoints = 90;
    int damage = 25;
    int experiencePoints = 550;
    int maxHealth = 100;
    int level = 2;
    boolean isAlive = true;
    double gold = 50.50;
*/

}