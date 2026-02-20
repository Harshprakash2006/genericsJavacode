package genericclass;

import java.util.List;

public class print {
     public <T> void setvalue(T obj){
        //do something --generic method 
    } 
    public void setprintvalue(List<vehichle> vehiclelist){
//we can't take list of child class obj of vihicle as arg
    }
    public void setvalue(List<? extends vehichle> vehiclelist){
        //upperbound wildcard --now we ca take list of any child class of vehicle as argument

    }
    //wildcard method
    public void computelist(List<? super Number> source, List <? extends Number> destination){

    }
    // generic type method 
    public<T extends Number>void computelist2(List<T> source,List<T> destination){

    } 
}
