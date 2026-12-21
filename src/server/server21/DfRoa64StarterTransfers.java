import java.util.Arrays;


public final class DfRoa64StarterTransfers {
    static final int[] TYPES={680197032,423394073,343336022,1073538612};
    private DfRoa64StarterTransfers() { }
    public static void prepare(gf character) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")) || character==null)return;
        DfRoa64Wallet.prepare(character);
        ajb saved=character.ez();
        if(saved==null){saved=new ajb();saved.aCq=new int[0];saved.aCr=new float[0];character.a(saved);}
        if(saved.aCq==null || saved.aCr==null || saved.aCq.length!=saved.aCr.length)
            throw new IllegalStateException("Invalid saved skill arrays; refusing starter migration");
        int size=0;while(size<saved.aCq.length && saved.aCq[size]!=0)size++;
        int[] types=Arrays.copyOf(saved.aCq,size+TYPES.length);
        float[] levels=Arrays.copyOf(saved.aCr,size+TYPES.length);int added=0;
        for(int type:TYPES) {
            int index=0;while(index<size && types[index]!=type)index++;
            if(index==size){types[size]=type;levels[size]=1.0f;size++;added++;}
            else if(levels[index]<=0){levels[index]=1.0f;added++;}
        }
        saved.aCq=Arrays.copyOf(types,size);saved.aCr=Arrays.copyOf(levels,size);
        if(added>0)dkh.c(3,"Roa64StarterTransfers","Granted "+added+" missing starter transfer spells for character "+character.M);
    }
}
