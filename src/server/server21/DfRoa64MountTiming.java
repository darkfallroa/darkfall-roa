
public final class DfRoa64MountTiming {
    private DfRoa64MountTiming() { }
    public static boolean applies(kor skill) {
        return "roa64".equals(System.getProperty("dfhost.clientProfile")) && skill instanceof loa
                && ((loa)skill).cnW()!=null
                && (hsj.bvJ().isDescendant(((loa)skill).cnW().TargetResourceType,lft.kYe)
                    || hsj.bvJ().isDescendant(((loa)skill).cnW().TargetResourceType,lft.ldi));
    }
    public static float duration(kor skill) {
        if(skill instanceof loa&&((loa)skill).cnW()!=null
                &&hsj.bvJ().isDescendant(((loa)skill).cnW().TargetResourceType,lft.ldi))return 3.0f;
        return duration(skill.cdw());
    }
    static float duration(float level) {
        float time=5.0f*(1.0f-0.25f*100.0f/100.0f);
        if(level<20)time-=time*(0.02f*5);
        else if(level<40)time-=time*(0.02f*4);
        else if(level<60)time-=time*(0.02f*3);
        else if(level<80)time-=time*(0.02f*2);
        else if(level<100)time-=time*0.02f;
        return time*0.30f;
    }
}
