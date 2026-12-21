// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rwu
implements rww {
    rwu() {
    }

    @Override
    public rwv flm(int n) {
        rwv rwv2 = null;
        for (int i = 0; i < rwt.csoa.length; ++i) {
            if (rwt.csoa[i].csrx != n) continue;
            rwv2 = rwt.csoa[i];
        }
        return rwv2;
    }

    @Override
    public String fln(int n) {
        return "Step " + n + " of 7";
    }
}

