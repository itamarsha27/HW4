package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends Fighter {

	private static final int BASE_ANNUAL_MAINTENANCE_COST = 4000;
	private static final int BASE_CREW_MEMBER_COST = 500;
	private static final int BASE_ENGINE_COST = 500;
	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return getCrewedShipCost(BASE_ANNUAL_MAINTENANCE_COST, BASE_CREW_MEMBER_COST, BASE_ENGINE_COST);
	}

}
