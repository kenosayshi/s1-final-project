import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;

//parent, sheep, scientist, somthing, shadow government
public class Buildings{
    private String buildname = "";
    private int buildcost = 0;
    private int buildgen = 0;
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

    public int getNumber(){
        return number;
    }

    public int getGen(){
        return buildgen;
    }
}