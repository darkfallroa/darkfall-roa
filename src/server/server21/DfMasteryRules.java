
final class DfMasteryRules {
    private static final int[] AURA_COST={20,80,200,500,1000};
    private static final int[] CAP_COST={20,40,60,100,200};
    private static final int[] DURATION={10,12,15,17,20};
    private static final int[] RESTART={180,170,160,145,135};
    private static final int[] BASE={1,4,6,8,10};
    static final float[] DRAW={.2f,.25f,.3f,.35f,.4f};
    static final float[] FRENZY={.2f,.22f,.25f,.27f,.3f};
    static final float[] FRENZY_HEAL={.08f,.1f,.12f,.14f,.16f};
    static final float[] BLOODTHIRST={.4f,.45f,.5f,.55f,.6f};
    static final float[] ONSLAUGHT={0,.04f,.08f,.12f,.15f};
    static final float[] GORE={.012f,.015f,.018f,.021f,.024f};
    static final float[] MOMENTUM={.16f,.20f,.22f,.26f,.30f};
    static final float[] LINE={.60f,.64f,.67f,.71f,.75f};
    static final float[] SHELTER={10,11.5f,13,14.5f,16};
    static final float[] BREACH={4,4.75f,5.5f,6.25f,7};
    static final float[] BINDING={.25f,.44f,.62f,.81f,1f};
    static final int[] PURIFY_CATEGORIES={2,3,3,4,4};
    static final int[] PURIFY_COUNT={1,1,2,2,3};

    static int base(int slot){return slot==5?2:BASE[slot];}
    static int unlockedRank(int slot,int level){
        if(slot<0||slot>5||level<base(slot))return -1;
        return Math.min(4,(level-(slot==5?1:base(slot)))/10);
    }
    static int chosen(String choices,int path,int slot){
        if(choices==null||path<1||path>7||slot<0||slot>5)return -1;
        for(String row:choices.split("\\|")){
            if(row.length()!=8||row.charAt(0)!='0'+path||row.charAt(1)!=':')continue;
            char value=row.charAt(2+slot);
            return value>='0'&&value<='4'?value-'0':-1;
        }
        return -1;
    }
    static String select(String choices,int path,int slot,int rank){
        StringBuilder output=new StringBuilder();
        for(int p=1;p<=7;p++){
            char[] row=new char[6];boolean nonDefault=false;
            for(int s=0;s<6;s++){
                int selected=p==path&&s==slot?rank:chosen(choices,p,s);
                row[s]=selected<0?'-':(char)('0'+selected);
                nonDefault|=selected>=0;
            }
            if(nonDefault){if(output.length()>0)output.append('|');output.append(p).append(':').append(row);}
        }
        return output.toString();
    }
    static int rank(String choices,int path,int slot,int level){
        int max=unlockedRank(slot,level),selected=chosen(choices,path,slot);
        return selected<0?max:Math.min(selected,max);
    }
    static int auraLevel(int level,int rank){return Math.min(level,(rank+1)*10);}
    static int cost(boolean aura,int rank){return (aura?AURA_COST:CAP_COST)[rank];}
    static int duration(int path,int rank){return path==2?10:DURATION[rank];}
    static int cooldown(int rank){return RESTART[rank];}
    static float onslaught(float healthFraction,int rank){
        return Math.max(ONSLAUGHT[rank],.2f*Math.max(0,Math.min(1,(healthFraction-.3f)/.5f)));
    }
    private DfMasteryRules(){}
}
