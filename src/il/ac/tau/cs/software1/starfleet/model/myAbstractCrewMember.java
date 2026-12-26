package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember{
    private final String name;
    private final int age;
    private final int yearsInService;

    protected myAbstractCrewMember(String name, int age, int yearsInService){
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }
    @Override
    public String getName(){
        return this.name;
    }
    @Override
    public int getAge(){
        return this.age;
    }
    @Override
    public int getYearsInService(){
        return this.yearsInService;
    }
    @Override
    public boolean equals(Object o){
        if(o instanceof myAbstractCrewMember other){
            return this.name.equals(other.name);
        }
        return false;
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.name);
    }
}
