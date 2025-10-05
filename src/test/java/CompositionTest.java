import model.Area;
import model.EnemyType;
import model.ObjectPlus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CompositionTest {
    Area a1;
    Area a2;



    @Test
    void testCreateEnemy() throws ClassNotFoundException {
        a1 = new Area("Forest", 11, 1);
        a2 = new Area("Plains", 4,1);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {EnemyType.createEnemyType("Orc",11,54,null);});
        EnemyType enemy = EnemyType.createEnemyType("Orc",11,54,a1);
        Assertions.assertEquals(a1, enemy.getArea());
        Assertions.assertTrue(a1.getEnemyTypes().contains(enemy));
    }

    @Test
    void testRemoveEnemyFromArea() throws ClassNotFoundException {
        a1 = new Area("Forest", 11, 1);
        a2 = new Area("Plains", 4,1);
        EnemyType enemy = EnemyType.createEnemyType("Orc",11,54,a1);
        Assertions.assertEquals(a1, enemy.getArea());
        Assertions.assertTrue(a1.getEnemyTypes().contains(enemy));
        Assertions.assertTrue(ObjectPlus.getExtent(EnemyType.class).contains(enemy));
        a1.removeEnemyType(enemy);
        Assertions.assertNull(enemy.getArea());
        Assertions.assertFalse(a1.getEnemyTypes().contains(enemy));
        Assertions.assertFalse(ObjectPlus.getExtent(EnemyType.class).contains(enemy));
    }

    @Test
    void testSwitchAreaForEnemy() throws ClassNotFoundException {
        a1 = new Area("Forest", 11, 1);
        a2 = new Area("Plains", 4,1);
        EnemyType enemy = EnemyType.createEnemyType("Orc",11,54,a1);
        Assertions.assertEquals(a1, enemy.getArea());
        Assertions.assertTrue(a1.getEnemyTypes().contains(enemy));

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            a2.addEnemyType(enemy);
        });
    }
}
