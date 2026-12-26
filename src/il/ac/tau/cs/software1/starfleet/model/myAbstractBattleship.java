package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private final List<Weapon> weapons;

    protected myAbstractBattleship(String name, int commissionYear, float maximalSpeed,
            Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon(){
        return weapons;
    }

    @Override
    public int getFirePower(){
        int totalFirePower = super.getFirePower();
        for(Weapon weapon:this.weapons){
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }

    protected int getWeaponsCost(){
        int totalWeaponsCost = 0;
        for(Weapon weapon:this.weapons){
            totalWeaponsCost += weapon.getAnnualMaintenanceCost();
        }
        return totalWeaponsCost;
    }

    @Override
	public String toString(){
		String outputString = super.toString();
		outputString += "\n\tWeaponArray=" + getWeapon();
		return outputString;
	}
}
