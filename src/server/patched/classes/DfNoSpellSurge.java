// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class DfNoSpellSurge {
    private static final boolean ENABLED = Boolean.getBoolean("dfhost.combat.noSpellSurge");

    public static boolean canSurge(int n) {
        return (!ENABLED || !DfNoSpellSurge.spell(n)) && arc.fm(n);
    }

    public static float magnitudePower(kor kor2) {
        return DfNoSpellSurge.effectPower(kor2.cdw(), kor2);
    }

    public static float effectPower(float f, kor kor2) {
        return DfNoSpellSurge.cap(f, ENABLED && f == 100.0f && DfNoSpellSurge.spell(kor2.gQ()) && kor2.aty() != null && kor2.aty().bWI() instanceof beo);
    }

    static float cap(float f, boolean bl) {
        return bl && f == 100.0f ? 99.9f : f;
    }

    private static boolean spell(int n) {
        return n > 0 && arc.aSL > 0 && hsj.bvK().isDescendant(n, arc.aSL);
    }

    private DfNoSpellSurge() {
    }
}

