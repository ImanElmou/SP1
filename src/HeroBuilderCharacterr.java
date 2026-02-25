import java.sql.SQLOutput;
public class HeroBuilderCharacterr {

    /* Weapons String Array: - Del 3
    static String[] inventory = {"Knife", "Gun", "Bomb"};
*/

    //Opgave del 4:
    void main(String[] args) {

//Navne er inspireret fra Marvel:

        Character soldier1 = new Character("SpiderMoon",90, 100, 2,340, 55, true, 'S');

        Character mage1 = new Character("Thanosy", 85,100,1, 560, 45, true,'M');

        soldier1.heroPrintCharactersheet(); //Inklusivt Weapon inventory
        System.out.println();
        mage1.enemyPrintCharactersheet(); //Inklusivt Weapon inventory
        System.out.println();


        System.out.println("===COMBAT===");
        soldier1.attack(mage1);
        mage1.attack(soldier1);

        System.out.println();


        System.out.println("===HEALTH STATUS===");
        soldier1.getHealthPercentage();
        mage1.getHealthPercentage();

        System.out.println();


        //updated Sheets
        soldier1.newHeroPrintCharactersheet();
        System.out.println();
        mage1.newEnemyPrintCharactersheet();


        //Har prøvet at få opgaven til at ligne det "forventet output", hvis der skulle være noget anderledes, så beklager jeg og misforståelse er på min side.
        //Fik lavet de andre klasser, men kunne ikke lige se hvad de skulle bruges til eftersom jeg fik lavet outputtet.








    /* DEL 3
printCharactersheet();
    System.out.println();

takeDamage(25);
heal(30);
addXP(250);


if (removeGold(55.0)){
    System.out.println("Bought a potion!");
}else{
    System.out.println("Not enough gold!");

}
    System.out.println("Health: " + getHealthPercentage() + "%");

if (isHealthCritical()){
    System.out.println("WARNING: Find a healer, health percentage is low!");
}

    System.out.println();
addGold(10);

    System.out.println();
    printCharactersheet();


  // printInventory(); - Ikke brugfor da det ikke ses på output
}

 void printCharactersheet() {
//Hero Builder Character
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

         System.out.println("Inventory (" + inventory.length + " " + "items):");
         System.out.println("-" + inventory[0]);
         System.out.println("-" + inventory[1]);
         System.out.println("-" + inventory[2]);

}

// Tilføjet det nederste da dataen skulle bruges til de forskellige methods (vidste ikke om det kunne flyttes globalt)

String name = "SpiderMoon";
int healthPoints = 90;
int damage = 25;
int experiencePoints = 550;
int maxHealth = 100;
int level = 2;
boolean isAlive = true;
double gold = 50.50;


void takeDamage (int damage) {
    System.out.println( name + " takes " + damage + " damage! " + "Health: " + healthPoints + "->" + (healthPoints-damage));
    healthPoints -=damage;


    if (healthPoints <=0){
        healthPoints = 0;
        isAlive = false;
        System.out.println(name + "has been eliminated!");
    }
}

void heal (int amount){
    if (isAlive){

        if (healthPoints > maxHealth) {
            healthPoints = maxHealth;
        }

        System.out.println(name + " heals for " + amount + " HP! " + "Health: " + healthPoints + "->"+ (healthPoints+ amount));
        healthPoints += amount;

    }

}
void addXP (int amount){
    experiencePoints += amount;
    System.out.println(name + " gains " + amount + " XP! "+ "Total: " + experiencePoints);


}

void addGold (double amount){
    gold+= amount;
    System.out.println("Gold amount added: " + gold);

}

boolean removeGold (double amount){
    if (gold >= amount) {
        gold -= amount;
        return true;
    }
    return false;
}

double getHealthPercentage (){
    return ((healthPoints * 100.0)/ maxHealth);
}

boolean isHealthCritical(){
    return healthPoints < maxHealth * 0.25;
}

void printInventory() {
    String[] inventory = {"Knife", "Gun", "Bomb"};
    for (int i = 0; i < inventory.length; i++) {
        System.out.println("Inventory weapons: " + inventory[i]);
    }
}*/


/*    DEL 1 og 2

     int health = 90;
     int damage = 25;


     System.out.println("=== STATUS ===");
     if (experiencePoints > 200 * level){
         System.out.println("Ready to level up!\n");
     }


     System.out.println("=== COMBAT ===");
     System.out.println("SpiderMoon takes" + " " + damage + " " + "damage!");

     int newHealth = health - damage;
     System.out.println("Health: " + " " + health + "->" + " "+ newHealth);

     if (health <= 0) {
         isAlive = false;
     }

     if (newHealth > 0 ) {
         System.out.println("SpiderMoon is still alive. ");

     }else if (health < maxHealth * 0.25){
         System.out.println("WARNING: Health is critical!");

     }else{
         System.out.println("SpiderMoon has been eliminated. ");

     }

     //Character Message
     switch (characterClass) {
         case 'S':
             System.out.println("Soldier is ready for battle");
             break;
         case 'M':
             System.out.println("Mage channels arcane power");
             break;
         case 'R':
             System.out.println("Rogue moves in the shadows");
             break;
         default:
             System.out.println("Unknown character");

     }

 }

 */
    }
}