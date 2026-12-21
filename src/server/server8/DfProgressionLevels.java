
public final class DfProgressionLevels {
    public static boolean prevent(kor skill,float requested) {
        return DfExperience.enabled()&&skill!=null&&skill.aty()!=null
                &&skill.aty().bWI() instanceof beo
                &&(!Float.isFinite(requested)||requested<skill.NM());
    }
    private DfProgressionLevels() { }
}
