import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestHuman extends TestLifeForm
{
    public LifeForm createLifeForm(int points)
    {
        return new Human(points);
    }

    @Test
    public void pickUpWeakerWeapon()
    {
        Human wellington = new Human(100);
        assertEquals(0, wellington.numberWeaponsInBackPack());
        wellington.pickUpWeapon(15);
        wellington.pickUpWeapon(14);
        assertEquals(15, wellington.getCurrentWeaponStrength());
        assertEquals(1, wellington.numberWeaponsInBackPack());
    }
}
