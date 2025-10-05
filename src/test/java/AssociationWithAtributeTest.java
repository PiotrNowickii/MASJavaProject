import model.Area;
import model.EnemyType;
import model.FightHistory;
import model.Party;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssociationWithAtributeTest {


    EnemyType e1;
    EnemyType e2;
    Party p1;
    Party p2;

    @Test
    void testCreate() throws ClassNotFoundException {
        Area a1 = new Area("Forest", 11, 1);
        e1 = EnemyType.createEnemyType("Orc",11,54,a1);
        e2 = EnemyType.createEnemyType("Orc",16,34,a1);
        p1 = new Party("TeamOne", 15);
        p2 = new Party("TeamTwo", 124);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new FightHistory(true, 1,1,null,p1);
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new FightHistory(true, 1,1,e1,null);
        });

        FightHistory fight = new FightHistory(true, 1,1,e1,p1);
        Assertions.assertEquals(e1, fight.getEnemyType());
        Assertions.assertEquals(p1, fight.getParty());
        Assertions.assertTrue(e1.getFights().contains(fight));
        Assertions.assertTrue(p1.getFights().contains(fight));
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            e2.addFight(fight);
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            p2.addFight(fight);
        });

        e1.removeFight(fight);
        Assertions.assertNull(fight.getEnemyType());
        Assertions.assertNull(fight.getParty());
        Assertions.assertFalse(e1.getFights().contains(fight));
        Assertions.assertFalse(p1.getFights().contains(fight));
    }

}
