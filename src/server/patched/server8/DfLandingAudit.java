import java.util.Map;
import java.util.WeakHashMap;
import java.util.Locale;
import spenefett.util.SFVector3;


public final class DfLandingAudit {
    static final class Sample { int count; SFVector3 position; }
    private static final Map<drx,Sample> samples=new WeakHashMap<drx,Sample>();
    public static synchronized void record(drx player,byb impact) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||!(player instanceof beo)||impact==null)return;
        Sample sample=samples.get(player);
        if(sample==null){sample=new Sample();samples.put(player,sample);}
        if(sample.count>=24||player.bu()==null||player.bu().getPosition()==null)return;
        SFVector3 p=player.bu().getPosition();float heading=Float.NaN;
        if(sample.position!=null) {
            float x=p.x-sample.position.x,z=p.z-sample.position.z;
            if(x*x+z*z>.01f)heading=(float)Math.toDegrees(Math.atan2(x,z));
        }
        sample.position=new SFVector3(p);sample.count++;
        System.out.println(String.format(Locale.ROOT,
                "[LandingAudit] char=%d sample=%d xyz=%.2f/%.2f/%.2f heading=%.1f drop=%.4f speed=%.4f water=%d band=%d",
                player.getGUID().getObjectSpaceGUID(),sample.count,p.x,p.y,p.z,heading,impact.dfc,impact.dfd,
                impact.brT,DfLandingImpact.band(impact.dfc,impact.dfd)));
    }
    private DfLandingAudit() { }
}
