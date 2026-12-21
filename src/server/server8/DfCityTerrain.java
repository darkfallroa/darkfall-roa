import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import spenefett.util.SFVector3;


public final class DfCityTerrain {
    public static void align(alr saved, alr authored) {
        if(saved==null||authored==null||!Objects.equals(saved.pe(),authored.pe()))return;
        Path path=Paths.get(System.getProperty("dfhost.dataRoot","data/dev/dfdata"),
            "xml-files/server/city/worldbuilder-terrain-moves.tsv");
        if(!Files.isRegularFile(path))return;
        try {
            apply(saved,authored,Files.readAllLines(path,StandardCharsets.UTF_8));
        } catch(IOException e) { throw new IllegalStateException("Cannot read city terrain relocations",e); }
    }
    static void apply(alr saved,alr authored,List<String> lines) {
        for(String line:lines) {
            String[] f=line.split("\t");
            if(f.length!=8)throw new IllegalArgumentException("Invalid city terrain relocation");
            if(!f[0].equals(saved.pe()))continue;
            SFVector3 from=point(f,2),to=point(f,5);
            int matches=0;
            gfh destination=null;
            for(Object item:authored.zk()) {
                gfh e=(gfh)item;
                if(f[1].equalsIgnoreCase(e.bcM())&&near(e.getPosition(),to)) { matches++;destination=e; }
            }
            if(matches!=1)continue;
            for(Object item:saved.zk()) {
                gfh e=(gfh)item;
                if(f[1].equalsIgnoreCase(e.bcM())&&(near(e.getPosition(),from)||near(e.getPosition(),to))) {
                    if(destination.bdb()==null)destination.hP(e.bdb());
                    e.setPosition(new SFVector3(to));
                }
            }
        }
    }
    private static SFVector3 point(String[] f,int i) {
        float x=Float.parseFloat(f[i]),y=Float.parseFloat(f[i+1]),z=Float.parseFloat(f[i+2]);
        if(!Float.isFinite(x)||!Float.isFinite(y)||!Float.isFinite(z))
            throw new IllegalArgumentException("Invalid city terrain position");
        return new SFVector3(x,y,z);
    }
    private static boolean near(SFVector3 a,SFVector3 b) {
        return Math.abs(a.x-b.x)<.01f&&Math.abs(a.y-b.y)<.01f&&Math.abs(a.z-b.z)<.01f;
    }
}
