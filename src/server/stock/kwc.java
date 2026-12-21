// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kwc
implements aps {
    final /* synthetic */ hwv kMO;

    kwc(hwv hwv2) {
        this.kMO = hwv2;
    }

    public void a(evi evi2) {
        if (evi2.fDp >= 10000) {
            hwv.a(this.kMO, evi2.fDp - 10000, evi2.fDq);
        } else {
            this.kMO.a(evi2.fDp, evi2.fDq, evi2.bmb);
        }
    }
}

