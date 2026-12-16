package level1.exercise1;

import java.util.Objects;

public class Month {
    private final String name;

    public Month(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o){
        if( this == o) return true;
        if(!(o instanceof Month other)) return false;

        return name != null && name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name == null ? null : name.toLowerCase());
    }

    @Override
    public String toString(){
        return name;
    }

}
