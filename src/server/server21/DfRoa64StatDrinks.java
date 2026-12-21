
public final class DfRoa64StatDrinks {
    static boolean statDrink(int type) {
        switch(type) {
            case 103199: case 103550: case 103551: case 103552: case 103553: case 103554:
            case 103578: case 203199: case 203550: case 203551: case 203552: case 203553:
            case 203554: case 204199: case 204551: case 204552: case 204553: case 204554: case 204555:
                return true;
            default:return false;
        }
    }
    static float seconds(float original,boolean localProfile,int ownedItemType) {
        return localProfile&&statDrink(ownedItemType)?0:original;
    }
    public static float seconds(float original,kor skill) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile"))||!(skill instanceof dnv))return original;
        loa active=(loa)skill;
        if(active.cnW()==null||active.cnW().TargetObjectGUID==null||skill.aty()==null
                ||skill.aty().bWI()==null||skill.aty().bWI().atB()==null)return original;

        buk item=skill.aty().bWI().atB().e(active.cnW().TargetObjectGUID);
        return item==null?original:seconds(original,true,item.br());
    }
    public static boolean restart(boolean original,kor skill) {
        return original&&seconds(60,skill)!=0;
    }
    private DfRoa64StatDrinks(){}
}
