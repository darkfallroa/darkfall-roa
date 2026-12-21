// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eik
implements aps {
    final /* synthetic */ ibo fnj;

    eik(ibo ibo2) {
        this.fnj = ibo2;
    }

    public void a(fyf fyf2) {
        if (fyf2.aeo) {
            iww iww2 = new iww(fyf2.gZt, ibo.a(this.fnj));
            this.fnj.iII.a(fyf2.Name, iww2, null);
        } else {
            this.fnj.iII.removeField(fyf2.Name);
        }
    }
}

