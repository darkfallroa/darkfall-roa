
public final class DfSlayerResources {
    static final int conk=type("r_Mastery Orb"),conl=type("r_Ancient Orb"),conm=type("r_Slayer Cache Key"),
        conn=type("r_Slayer Contract Slot"),cono=type("r_Slayer Extra Talisman Slot"),conp=type("r_Slayer Slow Recall");
    static int type(String name){return hsj.bvJ().getType(name);}
    public static float bry(int type){return type>0?lft.cg(type,352):0;}
    private DfSlayerResources(){}
}
