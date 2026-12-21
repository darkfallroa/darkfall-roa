
public final class DfNativeArrowReplay {
    private DfNativeArrowReplay() { }

    public static void tag(ddg missile, hrd skill) {
        if (!dfhost.services.ArrowReplay.ENABLED || skill.HM == null) return;
        drx actor = skill.HM.bWI();
        if (actor instanceof beo) dfhost.services.ArrowReplay.tag(missile.getGUID(), actor.getGUID(), skill.BO(), missile.qg());
    }
}
