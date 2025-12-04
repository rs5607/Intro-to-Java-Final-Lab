import org.junit.Test;
import static org.junit.Assert.*;
public abstract class TestLifeForm
{

    public abstract LifeForm createLifeForm(int points);

    @Test
    public void testHitHurtsRandomly()
    {
        int originalHealth = 50;
        int weaponStrength = 10;
        int[] damage = new int[weaponStrength + 1];
        int numOfHits = 10000;
        for (int i = 0; i < numOfHits; i++)
        {
            LifeForm deadFred = new Zombie(originalHealth);
            deadFred.takeHit(weaponStrength);
            damage[originalHealth - deadFred.getLifePoints()]++;
        }
        int hitsPerDamage = numOfHits / (weaponStrength + 1);
        int epsilon = (int) (hitsPerDamage * 0.15);
        for (int i = 0; i < damage.length; i++)
        {
            assertTrue("not enough examples of damage = " + i,
                    (hitsPerDamage - epsilon) < damage[i]);
            assertTrue("too many examples of damage = " + i,
                    (hitsPerDamage + epsilon) > damage[i]);
        }
    }
}
