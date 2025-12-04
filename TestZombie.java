import junit.framework.TestCase;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestZombie extends TestLifeForm
{
    public LifeForm createLifeForm(int points)
    {
        return new Zombie(points);
    }

    @Test
    public void testCreation()
    {
        Zombie deadFred = new Zombie(50);
        assertEquals(50, deadFred.getLifePoints());
    }

}
