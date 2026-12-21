import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentVitalstats;
import spenefett.gui.darkfall.components.SFComponentVitalstats$TextType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

/** Native mount window, populated from the ridden mount's server snapshot. */
public class jaz extends SFComponentVitalstats {
    private float shown=-1,maximum=-1;
    private int shownType=-1;
    private SFComponentVitalstats$TextType shownStyle;

    public jaz(SFGuiDarkfall gui,String name,SFPoint position,SFSize size){
        super(gui,name,position,size);
    }

    @Override public void nrt(){
        hop options=nrz();
        atce.bew(!options.mel().sse());
        atcf.bew(options.meq().sss()==SFComponentVitalstats$TextType.Blank||!options.mem().sse());
        atcg.bew(true);
        atcj.bew(!options.mem().sse());
        atck.bew(true);
        atcl.bew(true);
        atcm.bew(true);
        nrs();
    }

    // The character manager does not receive this host's legacy mount-name and HP attributes.
    @Override public void aaa(SFManagerForCharacter ignored){}
    @Override public void aab(SFManagerForCharacter ignored){}

    void localHealth(float health,float max,int resourceType){
        if(!Initialized||ovj()==null)return;
        if(max<=0){
            if(!ovj().ovr())ovj().bew(true);
            return;
        }
        boolean reveal=ovj().ovr()||maximum<0;
        boolean renamed=shownType!=resourceType;
        var style=(SFComponentVitalstats$TextType)nrz().meq().sss();
        if(reveal||renamed){
            var resource=resourceType>0?SFGamelogicInfo.sby().dxj(resourceType):null;
            String name=resource==null?null:resource.getDisplayName();
            if((name==null||name.isBlank())&&resource!=null){
                name=resource.getName();
                if(name!=null&&name.startsWith("r_"))name=name.substring(2);
            }
            atce.bdx(name==null||name.isBlank()?"Mount Health":name);
        }
        if(maximum!=max)atcj.abh(0,max);
        if(shown!=health||maximum!=max)atcj.ahn(health);
        if(shown!=health||maximum!=max||shownStyle!=style)
            atcf.bdx(style==SFComponentVitalstats$TextType.ValueOnly?hitpoints(health,max):aaa(health,max,style));
        shown=health;maximum=max;shownStyle=style;shownType=resourceType;
        if(reveal)ovj().bew(false);
        if(reveal||renamed)System.out.println("Mount Health HUD: "+atce.pqo()+" "+hitpoints(health,max));
    }
    private static String hitpoints(float health,float max){return Math.round(health)+" / "+Math.round(max);}
}
