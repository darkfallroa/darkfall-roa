import java.util.function.Predicate;

final class DfPrismaticScarab {
    static final int RESOURCE = 990458;
    static final int LIMIT = 10000;

    private DfPrismaticScarab() {}

    private static boolean consumesReagent(lfn c) {
        if (!(c instanceof fx) || c.ckU() || !c.ckZ() || !c.cla()) return false;
        fx f = (fx)c;
        return f.br() != RESOURCE && f.eo() > 0 && f.RW().name().equals("ITEM_DETACHED")
                && f.RX().name().equals("LOCK_ITEMS_FOR_CONSUME") && f.bjw() != null;
    }

    public static lfn[] select(loa skill, lfn[] normal) {
        if (normal == null || !skill.cdE() || !kor.Xl.isDescendant(skill.gQ(), arc.aSL)
                || skill.aty() == null || !(skill.aty().bWI() instanceof knc)) return normal;
        return select(skill, normal, first -> {
            fec supply = skill.aty().bWI().eR().rK().ccY();
            return supply != null && supply.a(RESOURCE, 1, first.RW(), false) != null;
        });
    }

    static lfn[] select(loa skill, lfn[] normal, Predicate<fx> available) {
        fx first = null;
        int count = 0;
        for (lfn c : normal) {
            if (!consumesReagent(c)) continue;
            if (first == null) first = (fx)c;
            count++;
        }
        if (first == null || !available.test(first)) return normal;
        fx scarab = (fx)first.ckX();
        scarab.n(skill);
        scarab.S(RESOURCE);
        scarab.aa(1);
        lfn[] cast = new lfn[normal.length - count + 1];
        int i = 0;
        for (lfn c : normal) {
            if (c == first) cast[i++] = scarab;
            else if (!consumesReagent(c)) cast[i++] = c;
        }
        return cast;
    }

    public static boolean fits(int resource, int current, int added) {
        return resource != RESOURCE || (added >= 0 && (long)current + added <= LIMIT);
    }

    public static boolean fits(buk item, int added) {
        return item == null || fits(item.br(), item.eo(), added);
    }
}
