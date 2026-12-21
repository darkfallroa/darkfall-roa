
public final class DfEnhancementRules {
    static final int BASE=103738, FIRST_ITEM=990480, FIRST_MOUNT=990483;
    static final int[] CAPS={70,40,25};
    static final String[] SUFFIX={"Gallop","Fortitude","Bulwark"};
    private static final String BLUETAIL_BONUSES="Gallop~20% faster movement for 5 seconds~70"
        +"|Fortify~Full heal; +20% max health for 10s~40"
        +"|Bulwark~20% damage reduction for 5 seconds~25";
    static int tier(int type){return type==BASE?0:type>=FIRST_ITEM&&type<FIRST_ITEM+3?type-FIRST_ITEM+1:-1;}
    static String bonuses(int type){return tier(type)<0?"":BLUETAIL_BONUSES;}
    static int maxSteps(int tier){check(tier);return (CAPS[tier]-5+7)/8;}
    static int chance(int tier,int steps){check(tier);if(steps<0||steps>maxSteps(tier))throw new IllegalArgumentException("Invalid gold contribution");return Math.min(CAPS[tier],5+8*steps);}
    static int cost(int tier,int steps){chance(tier,steps);return steps*5000;}
    static String item(int tier){if(tier<1||tier>3)throw new IllegalArgumentException("Invalid enhancement");return "r_Figurine Bluetail Runner "+SUFFIX[tier-1];}
    static String mount(int tier){return "r_"+item(tier).substring("r_Figurine ".length());}
    private static void check(int tier){if(tier<0||tier>=3)throw new IllegalArgumentException("This figurine has no further enhancements");}
    private DfEnhancementRules(){}
}
