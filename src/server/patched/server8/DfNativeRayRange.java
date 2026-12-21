
public final class DfNativeRayRange {
    private static final float RANGE_MULTIPLIER=1.30f;
    private static final java.util.Set<String> TARGETED = new java.util.HashSet<String>(java.util.Arrays.asList(
        "s_Acid Ward", "s_Arrow Ward", "s_Bless Other", "s_Cold Ward", "s_Fire Ward", "s_Haste",
        "s_Heal Mount", "s_Heal Other", "s_Holy Ward", "s_Hymn of Intellect", "s_Hymn of Might",
        "s_Hymn of Skill", "s_Hymn of Swiftness", "s_Hymn of Vigor", "s_Infernal Ward",
        "s_Infliction Ward", "s_Ironskin", "s_Lay on Hands", "s_Lend Mana", "s_Lightning Ward", "s_Magic Ward",
        "s_Mana Leech", "s_Mystic Ward", "s_Pungent Mist", "s_Rapid Shot", "s_Sacrifice", "s_Stamina Leech",
        "s_Vampiric Touch", "s_Water Breathing"));
    static boolean ray(String name) {
        return "s_Impale".equalsIgnoreCase(name)||"s_Lightning Bolt".equalsIgnoreCase(name)
                ||"s_Dragonbreath".equalsIgnoreCase(name)||"s_Unholy Caress".equalsIgnoreCase(name)
                ||"s_Frostbite".equalsIgnoreCase(name)||"s_Insect Swarm".equalsIgnoreCase(name);
    }
    private static boolean targetedHeal(String name) {
        return "s_Heal Other".equalsIgnoreCase(name)||"s_Sacrifice".equalsIgnoreCase(name)
                ||"s_Heal Mount".equalsIgnoreCase(name);
    }
    public static float length(float original,cmz skill) {
        if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&skill!=null&&skill.ahQ()!=null&&skill.Nc() instanceof idw) {
            String name=skill.ahQ().getSkillName();
            if(!ray(name)&&!targetedHeal(name))return original;
            float authored=((idw)skill.Nc()).Length;
            float extended=authored*RANGE_MULTIPLIER;
            if(Float.isFinite(extended)&&extended>0)return extended;
        }
        return original;
    }
    public static void tag(dho request, cmz skill, hpi harvester) {
        if (skill == null || skill.ahQ() == null) return;
        String name = skill.ahQ().getSkillName();
        if (ray(name)) {
            dfhost.services.CastMotion.tagRay(request, harvester.bub().bWI().getGUID(), skill.BO());
        } else if (skill.Nc() instanceof idw && TARGETED.contains(name) && harvester.bub().bWI() instanceof beo) {
            dfhost.services.CastMotion.tagTargeted(request, harvester.bub().bWI().getGUID(), skill.BO());
        } else DfMeleeView.tagAction(request, skill, harvester);
    }

    public static spenefett.util.SFVector3 mobOrigin(bhl skill, spenefett.util.SFVector3 original) {
        drx actor = skill.HM.bWI();
        if (actor == null || actor instanceof beo || actor.bu() == null) return original;


        if (Boolean.getBoolean("dfhost.ai.projectileReleaseAim") && skill.loN.hS) return original;
        return dfhost.services.CastMotion.mobOrigin(actor.bu().getGUID(), original, lft.JJ(actor.br()));
    }
    private DfNativeRayRange() { }
}
