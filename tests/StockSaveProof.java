package dfhost.dbgate;
import java.util.*;
public class StockSaveProof {
    static class Item {
        String lzY;
        Item[] lAa;
        Item(String n,Item... child){lzY=n;lAa=child;}
    }
    public static void main(String[] args)throws Exception{
        Item kept=new Item("kept"),nested=new Item("nested");
        Item bag=new Item("bag",kept,new Item("retired",nested),new Item("RETIRED"));
        Set<String> names=Collections.singleton(StockGate.digest("retired"));
        if(StockGate.prune(bag,names)!=2 || bag.lAa.length!=2 || bag.lAa[0]!=kept
           || bag.lAa[1]!=nested || StockGate.prune(bag,names)!=0)throw new AssertionError();
        System.out.println("Retired item removal, retained contents and repeated migration verified");
    }
}
