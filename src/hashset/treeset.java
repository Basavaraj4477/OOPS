package hashset;

public class treeset implements Comparable<treeset> {
    int cost;
    treeset(int cost){
        this.cost=cost;
    }
    @Override
    public String toString(){
        return "Cost"+" "+cost;
    }
    @Override
    public int compareTo(treeset ts){
        return this.cost-ts.cost;
    }

}
