public class LifeForm
{
    int currentLifePoints;
    int currentWeaponStrength;
    int numHitsTaken;

    public LifeForm(int startingLifePoints)
    {
        currentLifePoints = startingLifePoints;
        currentWeaponStrength = 0;
        numHitsTaken = 0;
    }

    public final int getLifePoints()
    {
        return currentLifePoints;
    }

    public final void takeHit(int weaponStrength)
    {
        int randomDamage = (int) (Math.random() * (weaponStrength + 1));
        if (randomDamage > currentLifePoints)
        {
            randomDamage = currentLifePoints;
        }
        currentLifePoints = currentLifePoints - randomDamage;
        numHitsTaken++;
    }

    public void pickUpWeapon(int weaponStrength)
    {
        if (weaponStrength > currentWeaponStrength)
        {
            currentWeaponStrength = weaponStrength;
        }
    }

    public final void shoot(LifeForm target)
    {
        if (currentWeaponStrength > 0)
        {
            target.takeHit(currentWeaponStrength);
            currentWeaponStrength--;
        }

    }

    public final int getNumberHitsTaken()
    {
        return numHitsTaken;
    }

   public final int getCurrentWeaponStrength()
   {
       return currentWeaponStrength;
   }

}
