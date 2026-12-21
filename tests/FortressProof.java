package dfhost.dbgate;
import dfhost.frontend.Guid;
import java.io.*;
import java.util.*;

public final class FortressProof {
    static Map<String,byte[]> records(File journal)throws Exception{
        ObjectStore store=new ObjectStore(journal);
        Map<String,byte[]> result=new TreeMap<>();
        try{
            for(Long key:store.range(Guid.make(63,0,0),Guid.make(63,-1,-1))){
                byte[] bytes=store.get(key);
                String content=new String(bytes,"ISO-8859-1").replace("\0","").toLowerCase(Locale.ROOT);
                for(String name:new String[]{"l27_sea_structure.xml","r04_sea_structure.xml","ubelenfau_land_tower.xml"})
                    if(content.contains(name)&&result.put(name,bytes)!=null)throw new AssertionError("duplicate fortress");
            }
        }finally{store.close();}
        return result;
    }
    public static void main(String[] args)throws Exception{
        File dir=new File(args[0]),journal=new File(dir,"objects.dat");
        Map<String,byte[]> before=records(journal);
        if(before.size()!=3)throw new AssertionError("Expected all three old records");
        before.remove("ubelenfau_land_tower.xml");
        for(int pass=0;pass<2;pass++){
            StockGate.migrate(dir,journal);
            Map<String,byte[]> after=records(journal);
            if(!after.keySet().equals(before.keySet()))throw new AssertionError("Unexpected fortress set");
            for(String key:before.keySet())if(!Arrays.equals(before.get(key),after.get(key)))throw new AssertionError(key);
        }
        System.out.println("Both sea records byte-identical after two migrations");
    }
}
