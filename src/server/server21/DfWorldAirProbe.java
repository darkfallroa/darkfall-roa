import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;


public final class DfWorldAirProbe {
    private static DfWorldSpawnpoint point;
    private static long started;
    private static boolean done;
    public static void tick()throws Exception {
        String position=System.getProperty("dfhost.worldEdit.airProbe");
        if(position==null || done)return;
        if(started==0)started=System.currentTimeMillis();
        String result=null;
        if(point==null) {
            try{point=DfWorldSpawns.create("temporary_air_probe",position+"|86400|r_Dragon Fire");}
            catch(dfhost.terrain.WorldEditNavigation.Preparing pending){if(System.currentTimeMillis()-started<=120000)return;result="FAIL: Aerial navigation preparation timed out";}
            catch(Exception error){result="FAIL: "+error;}
        }
        if(point!=null && point.combatReady()){
            if(!Boolean.getBoolean("dfhost.worldEdit.airProbeFlight"))result="PASS: Fire Dragon reached native combat-ready with aerial height map";
            else{
                long[] progress=dfhost.services.GmSpawnSupport.flightProgress(101545);
                if(progress[0]>=100 && progress[2]>0)result="PASS: Fire Dragon flight steps="+progress[0]+" waypoint="+progress[1]+" attached="+progress[2];
            }
        }
        if(result==null && System.currentTimeMillis()-started>120000)result="FAIL: Fire Dragon initialization timed out";
        if(result!=null) {
            if(point!=null)point.retire();
            File state=new File(System.getProperty("dfhost.worldEdit.file")).getAbsoluteFile().getParentFile();
            Files.write(new File(state,"air-probe-result.txt").toPath(),(result+"\nTemporary generator retired; saved world edits unchanged.\n").getBytes(StandardCharsets.UTF_8));
            dfhost.HostBridge.hostLog("world-edit: "+result+"; temporary probe retired");done=true;
        }
    }
    private DfWorldAirProbe(){}
}
