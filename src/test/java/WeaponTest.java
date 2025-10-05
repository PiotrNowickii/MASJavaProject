import model.ObjectPlus;
import model.Weapon;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WeaponTest {


    @Test
    void testCreateSuccessfully() throws Exception {
        Weapon weapon = new Weapon("gegro", 1);
        Weapon weapon2 = new Weapon("te", 32);
        ObjectPlus.showExtent(Weapon.class);

        Assertions.assertTrue(ObjectPlus.getExtent(Weapon.class).contains(weapon));
        ObjectPlus.getExtent(Weapon.class);
    }
    @Test
    void testCreateTwoWithSameName() throws Exception {
        Weapon weapon = new Weapon("gegro", 1);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Weapon weapon2 = new Weapon("gegro", 32);
        });
        ObjectPlus.showExtent(Weapon.class);
    }
}
