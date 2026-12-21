package dfhost.quests;


public final class CharacterProgression {
    public static final int MAX_LEVEL=200;
    private static final long[] THRESHOLDS=new long[MAX_LEVEL+1];
    static {
        for(int level=1;level<MAX_LEVEL;level++)THRESHOLDS[level+1]=THRESHOLDS[level]+nextCost(level);
    }
    private CharacterProgression(){}
    public static long nextCost(int level){
        if(level<1||level>MAX_LEVEL)throw new IllegalArgumentException("Invalid character level");
        if(level==MAX_LEVEL)return 0;
        return level<100?10000L+1020L*(level-1):288000L+1920L*(level-100);
    }
    public static long threshold(int level){
        if(level<1||level>MAX_LEVEL)throw new IllegalArgumentException("Invalid character level");
        return THRESHOLDS[level];
    }
    public static int level(long xp){
        if(xp<0)throw new IllegalArgumentException("Negative character XP");
        int lo=1,hi=MAX_LEVEL;
        while(lo<hi){int mid=(lo+hi+1)/2;if(THRESHOLDS[mid]<=xp)lo=mid;else hi=mid-1;}
        return lo;
    }
    public static long award(long xp,int reward){
        if(xp<0||reward<0)throw new IllegalArgumentException("Negative XP");
        return xp>Long.MAX_VALUE-reward?Long.MAX_VALUE:xp+reward;
    }
    public static int skillCredits(int level){
        threshold(level);
        return level;
    }
    public static int attributePoints(int level){
        threshold(level);
        return 2*(level-1)+8*(level/10);
    }
    public static int skillPoints(int level){
        long xp=threshold(level);
        double maxPoints=82*(MAX_LEVEL-1)+86*(MAX_LEVEL/10);
        if(level>=100)return (int)Math.round(maxPoints*xp/threshold(MAX_LEVEL));
        double flat=(level-1)/99.0,relative=xp/(double)threshold(100);
        double share=(double)0.8f;
        return (int)Math.round(skillPoints(100)*((1-share)*relative+share*flat));
    }
}
