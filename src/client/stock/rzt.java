// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class rzt
extends hry {
    final hsc ctnx;

    rzt(hsc hsc2) {
        super(hsc2.aobs.Type);
        this.ctnx = hsc2;
    }

    @Override
    public nlg mil() {
        nlg nlg2 = this.ctnx.mia();
        return nlg2 != null ? nlg2 : super.mil();
    }

    @Override
    public boolean equals(Object object) {
        return this == object;
    }

    @Override
    public int hashCode() {
        return ~this.Type;
    }
}

