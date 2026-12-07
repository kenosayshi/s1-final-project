public class Upgrades {
    Buildings b = null;
    int d;
    int cost;
    
    public Upgrades(Buildings b, int mult, int cost){
        this.d = mult;
        this.cost = cost;
        this.b = b;
    }//building constructor

    public Upgrades(int add, int cost){
        this.d = add;
        this.cost = cost;
    } //clicker upgrades

    public int getCost(){
        return this.cost;
    }

    public int purchase(){
        if(!b.equals(null))
            b.buildgen=b.getGen()*d;
        return d;
    }

    //returns the change, 

}
