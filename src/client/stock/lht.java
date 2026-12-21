// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class lht
implements ndf {
    static final /* synthetic */ boolean bcbh;
    final /* synthetic */ lhs bcbi;

    lht(lhs lhs2) {
        this.bcbi = lhs2;
    }

    public void aaa(mfk mfk2) {
        if (!bcbh && !this.bcbi.amkw) {
            throw new AssertionError();
        }
        if (mfk2.qzg().equals(this.bcbi.bcau)) {
            boolean bl = !mfk2.qzf();
            SFRectangle sFRectangle = new SFRectangle(mfk2.qzc(), mfk2.qze(), mfk2.qzd() - mfk2.qzc(), mfk2.qzb() - mfk2.qze());
            this.bcbi.aaa(bl, sFRectangle);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((mfk)object);
    }

    static {
        bcbh = !lhs.class.desiredAssertionStatus();
    }
}

