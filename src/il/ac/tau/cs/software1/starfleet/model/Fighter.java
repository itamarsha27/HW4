package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends myAbstractBattleship {

	// You may change the type of the parameter crewMembers to Set<? extends
	// CrewMember>
	private static final int BASE_ANNUAL_MAINTENANCE_COST = 2500;
	private static final float BASE_ENGINE_COST = 1000;
	public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int totalAnnualMaintenanceCost = BASE_ANNUAL_MAINTENANCE_COST;
		totalAnnualMaintenanceCost += getWeaponsCost();
		totalAnnualMaintenanceCost += getEnginesCost(BASE_ENGINE_COST);
		return totalAnnualMaintenanceCost;
	}

	protected int getEnginesCost(float costPerSpeed){
		return (int) (costPerSpeed * getMaximalSpeed());
	}

	protected int getCrewedShipCost(int baseCost, int crewCost, float engineCost){
		int totalAnnualMaintenanceCost = baseCost;
		totalAnnualMaintenanceCost += crewCost * getCrewMembers().size();
		totalAnnualMaintenanceCost += getWeaponsCost();
		totalAnnualMaintenanceCost += getEnginesCost(engineCost);
		return totalAnnualMaintenanceCost;
	}

}
