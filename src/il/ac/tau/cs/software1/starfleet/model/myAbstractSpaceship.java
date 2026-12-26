package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.Objects;

public abstract class myAbstractSpaceship implements Spaceship {
    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final Set<? extends CrewMember> crewMembers;
    private static final int BASE_FIRE_POWER = 10;

    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName(){
        return this.name;
    }

    @Override
    public int getCommissionYear(){
        return this.commissionYear;
    }

    @Override
    public float getMaximalSpeed(){
        return this.maximalSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers(){
        return this.crewMembers;
    }

    @Override
    public int getFirePower(){
        return BASE_FIRE_POWER;
    }

    @Override
    public boolean equals(Object o){
        if (o instanceof myAbstractSpaceship other){
            return this.name.equals(other.getName());
        }
        return false;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.name);
    }

    @Override
    public String toString(){
        return getClass().getSimpleName()
                + "\n\tName=" + getName()
                + "\n\tCommissionYear=" + getCommissionYear()
                + "\n\tMaximalSpeed=" + getMaximalSpeed()
                + "\n\tFirePower=" + getFirePower()
                + "\n\tCrewMembers=" + getCrewMembers().size()
                + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
