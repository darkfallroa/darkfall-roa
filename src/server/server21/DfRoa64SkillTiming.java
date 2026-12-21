
public final class DfRoa64SkillTiming {
    public static boolean enabled(){return "roa64".equals(System.getProperty("dfhost.clientProfile"));}
    public static float revive(float wisdom,float speed,float level){
        float seconds=(4f-1.25f*50f/100f-.75f*wisdom/100f)*Math.max(.1f,1f-speed/100f);
        float reduction=level<20?.10f:level<40?.08f:level<60?.06f:level<80?.04f:level<100?.02f:0;
        return seconds-seconds*reduction;
    }
    public static float revive(float original,kor skill){
        if(!enabled())return original;
        return revive(skill.aty().bWI().aup().q(240),skill.aty().bWI().aup().q(6704),skill.cdw());
    }
    public static float rangedStep(float original,kor skill){
        if(!playerBow(skill))return original;
        float quickness=skill.aty().bWI().aup().q(192);
        float minimum=arc.fp(1);
        return 25f*(quickness-minimum)/(100f-minimum)+25f+skill.aty().bWI().aup().q(5984);
    }
    public static float charge(float original,kor skill){
        if(!playerBow(skill))return original;

        imm weapon=skill.aty().bWI().atA();
        return original*(1f-((weapon==null?0:weapon.D(624))-.5f));
    }
    static boolean playerBow(kor skill){
        if(!enabled()||skill==null||!(skill.aty().bWI() instanceof beo))return false;
        int type=skill.gQ();return type==hsj.bvK().getType("s_Archery")||type==hsj.bvK().getType("s_Archery_1");
    }
    private DfRoa64SkillTiming(){}
}
