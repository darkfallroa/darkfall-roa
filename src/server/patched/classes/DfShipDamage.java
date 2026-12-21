// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class DfShipDamage {
    public static boolean blocked(gcu gcu2, dsr dsr2) {
        return "roa64".equals(System.getProperty("dfhost.clientProfile")) && gcu2 instanceof feg && dsr2 != null && dsr2.DY() == 352 && mk.aU((int)dsr2.es()) && hsj.bvK().isDescendant(dsr2.bDE(), arc.aSL);
    }

    private DfShipDamage() {
    }
}

