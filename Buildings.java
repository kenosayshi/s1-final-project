import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;

//parent, sheep, scientist, somthing, shadow government
public class Buildings{
    private String buildname = "";
    public int buildcost = 0;
    public int buildgen = 0;
    private int number = 0;
    public Buildings(String name, int cost, int gen){
        buildname = name;
        buildcost = cost;
        buildgen = gen;
    }
    
    public void purchase(){
        number++;
        buildcost*=1.1;
    }

    public int getCost(){
        return buildcost;
    }

    public int getNumber(){
        return number;
    }

    public int getGen(){
        return buildgen;
    }
}