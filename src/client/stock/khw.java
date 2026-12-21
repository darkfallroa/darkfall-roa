// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class khw
implements ndq {
    final /* synthetic */ khs ayit;

    khw(khs khs2) {
        this.ayit = khs2;
    }

    public void aaa(cii cii2) {
        if (this.ayit.ayih == null) {
            return;
        }
        if (cii2 == null) {
            this.ayit.ayih.aae(false, "");
            return;
        }
        this.ayit.ayih.aae(cii2.phq, cii2.phr);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((cii)object);
    }
}

