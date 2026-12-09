public class Upgrades {
    Buildings b = null;
    int d;
    int cost;
    String name;
    boolean isbought;
    boolean build = true;
    
    public Upgrades(Buildings b, int mult, int cost, String name, boolean isbought){
        this.d = mult;
        this.cost = cost;
        this.b = b;
        this.name = name;
        this.isbought = isbought;
    }//building constructor

    public Upgrades(int add, int cost, String name, boolean isbought){
        this.name = name;
        this.d = add;
        this.cost = cost;this.isbought = isbought;
        build = false;
    } //clicker upgrades

    public int getCost(){
        return this.cost;
    }

    public String getName(){
        return this.name;
    }

    public int purchase(){
        if(build){
            if (b.getNumber()<1){
                System.out.println("ERR: Can't buy upgrade without the building");
                return 0;
            }
            b.buildgen=b.getGen()*d;
        }
        isbought=true;
        return d; 
    }

    //returns the change, 

}
