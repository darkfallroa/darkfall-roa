// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jys
extends jrq {
    final /* synthetic */ String jVW;
    final /* synthetic */ jyb ejd;

    jys(jyb jyb2, String string) {
        this.ejd = jyb2;
        this.jVW = string;
        super(jyb2, null);
    }

    @Override
    public void a(imr imr2, boolean bl2, int n2) {
        if (imr2.getResourceName().toLowerCase().contains(this.jVW)) {
            this.jOE = true;
        }
    }
}

