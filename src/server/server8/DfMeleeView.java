
public final class DfMeleeView {
    public static void tag(jad request, gea harvester) {
        tagAction(request, harvester.hd(), harvester.hgh);
    }

    public static void tagAction(jad request, cmz skill, hpi harvester) {
        if (skill == null || !(skill.ahQ() instanceof dcm)) return;
        drx actor = harvester.bub().bWI();
        if (actor instanceof beo)
            dfhost.services.CastMotion.tagMelee(request, actor.getGUID(), skill.BO());
    }

    private DfMeleeView() { }
}
