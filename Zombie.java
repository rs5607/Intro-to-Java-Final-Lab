public final class Zombie extends LifeForm
{
    private int initialLifePoints;


    public Zombie(int startingLifePoints)
    {
        super(startingLifePoints);
        initialLifePoints = startingLifePoints;
    }

    public void recover()
    {

        int recoveryPoints = (int)((initialLifePoints - currentLifePoints) * 0.10);
        currentLifePoints = currentLifePoints + recoveryPoints;
    }
}
