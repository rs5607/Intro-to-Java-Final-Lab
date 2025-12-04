public final class Human extends LifeForm
{
    private int numOfWeapons;
    private final int[] backpack;
    public Human(int startingPoints)
    {
        super(startingPoints);
        numOfWeapons = 0;
        backpack = new int[10];
    }

    public  void pickUpWeapon(int weaponStrength)
    {
        if (weaponStrength < currentWeaponStrength
                && numOfWeapons < 10)
        {
            pickUpWeakerWeapon(weaponStrength);
        }
        else
        {
            if (weaponStrength > currentWeaponStrength
            && currentWeaponStrength != 0)
            {
                pickUpWeakerWeapon(currentWeaponStrength);
            }
            currentWeaponStrength = weaponStrength;
        }

    }

    public void pickUpWeakerWeapon(int weaponStrength)
    {
        if (numOfWeapons < 10)
        {
            backpack[numOfWeapons] = weaponStrength;
            numOfWeapons++;
        }
        else
        {
            int i = 0;
            int low = backpack[i];
            int position = 0;
            while (i < numOfWeapons)
            {
                if (backpack[i] > low)
                {
                    low = backpack[i];
                    position = i;
                }
                i++;
            }
            backpack[position] = weaponStrength;

        }
    }

    public int numberWeaponsInBackPack()
    {
        return numOfWeapons;
    }

    public void swapBestWeapon()
    {
        if (numOfWeapons == 0)
        {
            return;
        }
        int max = this.currentWeaponStrength;
        int i = 0;
        while (i < numOfWeapons)
        {
            if (backpack[i] > max)
            {
                int temp = currentWeaponStrength;
                currentWeaponStrength = backpack[i];
                backpack[i] = temp;

            }
        }
    }

    public boolean isCarryingWeapon(int strength)
    {
        boolean result = false;
        int i = 0;
        while (i < numOfWeapons)
        {
            if (backpack[i] == strength)
            {
                result = true;
                break;
            }
            i++;
        }
        return result;
    }
}
