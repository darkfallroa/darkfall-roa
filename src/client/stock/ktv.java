// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ktv
extends kay {
    final /* synthetic */ ktr cwyn;

    ktv(ktr ktr2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cwyn = ktr2;
        super(kbr2, string, sFPoint, sFSize);
    }

    @Override
    public SFCursor mpq() {
        return this.cwyn.atoh.own() ? this.axfv.axlb : super.mpq();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cwyn.cap(true);
    }

    @Override
    public void cne() {
        this.cwyn.cap(false);
        super.cne();
    }
}

