import java.util.*;


public final class DfRoa64NewCharacter {
    static final int[] STATS={160,176,192,208,224,240};
    public static void equipment(){
        if(!DfRoa64SkillTiming.enabled())return;
        String[] names={"r_Dawnstaff","r_Wooden Buckler","r_Shearsword","r_Conscript Bow","r_Arrow_01","r_Gold","r_Steedgrass"};
        int[] quantities={1,1,1,1,100,100,2};
        ft[] kit=new ft[names.length];
        for(int i=0;i<kit.length;i++){
            int type=hsj.bvJ().getType(names[i]);
            if(type<=0)throw new IllegalStateException("Starter resource missing: "+names[i]);
            ft entry=new ft();entry.ResourceType=type;entry.jW=quantities[i];
            if(i==1){efr durability=new efr();durability.setType(1232);durability.cL(20f);entry.jZ=new dsy[]{durability};}
            kit[i]=entry;
        }
        hsj.bwo().put("new_char",kit);
    }
    public static void stats(gf saved){
        if(!DfRoa64SkillTiming.enabled())return;
        List<dsy> values=new ArrayList<dsy>();
        if(saved.jZ!=null)Collections.addAll(values,saved.jZ);
        for(int type:STATS){
            boolean found=false;
            for(dsy value:values)if(value.getType()==type){
                if(!(value instanceof efr))throw new IllegalStateException("Invalid starting stat type "+type);
                ((efr)value).cL(25f);found=true;break;
            }
            if(!found){efr value=new efr();value.setType(type);value.cL(25f);values.add(value);}
        }
        saved.jZ=values.toArray(new dsy[values.size()]);
    }
    private DfRoa64NewCharacter(){}
}
