import model.*;
import model.Character;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssociationTest {

    Party p1;
    Party p2;
    Warrior w1;
    Area a1;
    Area a2;

   @Test
    void testSetParty() throws ClassNotFoundException {
       p1 = new Party("PartyOne", 15);
       p2 = new Party("PartyTwo", 13);
       w1 = new Warrior("Greg", 1, 1,1,1,1,1,new Weapon("Sword", 4), 14);
       a1 = new Area("Forest", 1,1);
       a2 = new Area("Desert", 1,1);

       w1.setParty(p1);
       Assertions.assertEquals(p1, w1.getParty());
       Assertions.assertTrue(p1.getCharacters().contains(w1));
   }

   @Test
    void testAddWarrior() throws ClassNotFoundException {
       p1 = new Party("PartyOne", 15);
       p2 = new Party("PartyTwo", 13);
       w1 = new Warrior("Greg", 1, 1,1,1,1,1,new Weapon("Sword", 4), 14);
       a1 = new Area("Forest", 1,1);
       a2 = new Area("Desert", 1,1);

       Assertions.assertThrows(IllegalArgumentException.class, () -> {
           p1.addCharacter(null);
       });
       p1.addCharacter(w1);
       Assertions.assertEquals(p1, w1.getParty());
       Assertions.assertTrue(p1.getCharacters().contains(w1));
   }

   @Test
    void testSetAndRemoveParty() throws ClassNotFoundException {
       p1 = new Party("PartyOne", 15);
       p2 = new Party("PartyTwo", 13);
       w1 = new Warrior("Greg", 1, 1,1,1,1,1,new Weapon("Sword", 4), 14);
       a1 = new Area("Forest", 1,1);
       a2 = new Area("Desert", 1,1);

       w1.setParty(p1);
       Assertions.assertEquals(p1, w1.getParty());
       Assertions.assertTrue(p1.getCharacters().contains(w1));
       w1.setParty(null);
       Assertions.assertNull(w1.getParty());
       Assertions.assertFalse(p1.getCharacters().contains(w1));
   }

   @Test
    void testAddAndRemoveFromParty() throws ClassNotFoundException{
       p1 = new Party("PartyOne", 15);
       p2 = new Party("PartyTwo", 13);
       w1 = new Warrior("Greg", 1, 1,1,1,1,1,new Weapon("Sword", 4), 14);
       a1 = new Area("Forest", 1,1);
       a2 = new Area("Desert", 1,1);

       p1.addCharacter(w1);
       Assertions.assertEquals(p1, w1.getParty());
       Assertions.assertTrue(p1.getCharacters().contains(w1));
       p1.removeCharacter(w1);
       Assertions.assertNull(w1.getParty());
       Assertions.assertFalse(p1.getCharacters().contains(w1));
   }

   @Test
    void testReplaceParty() throws ClassNotFoundException {
       p1 = new Party("PartyOne", 15);
       p2 = new Party("PartyTwo", 13);
       w1 = new Warrior("Greg", 1, 1,1,1,1,1,new Weapon("Sword", 4), 14);
       a1 = new Area("Forest", 1,1);
       a2 = new Area("Desert", 1,1);

       w1.setParty(p1);
       Assertions.assertEquals(p1, w1.getParty());
       Assertions.assertTrue(p1.getCharacters().contains(w1));
       w1.setParty(p2);
       Assertions.assertFalse(p1.getCharacters().contains(w1));
       Assertions.assertEquals(p2, w1.getParty());
       Assertions.assertTrue(p2.getCharacters().contains(w1));

       int tmp = w1.getHP();
      System.out.println(tmp);
      System.out.println(w1.getHP());
      tmp--;
      System.out.println(tmp);
      System.out.println(w1.getHP());
   }
   @Test
   void testComparator() throws Exception {
      w1 = new Warrior("Greg",1,1,1,1,1,1,new Weapon("Sword",1), 1);
      Warrior w2 = new Warrior("Albert",2,1,1,1,1,1,new Weapon("Axe",1), 1);
      Warrior w3 = new Warrior("Frank",3,1,1,1,1,1,new Weapon("Knife",1), 1);
      Archer archer = new Archer("Grog",3,1,1,1,1,1,new Weapon("Bow",1), 0.1f);

      System.out.println(ObjectPlus.getExtent(Character.class));
   }
}
