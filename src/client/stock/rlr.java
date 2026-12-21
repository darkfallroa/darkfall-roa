// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.util.SFGUID;

final class rlr
implements dfk {
    final /* synthetic */ crf cnwc;

    rlr(crf crf2) {
        this.cnwc = crf2;
    }

    @Override
    public void avo(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.cnwc.cnvf.add(sFGUID);
        }
    }

    @Override
    public void avp(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.cnwc.cnvf.remove(sFGUID);
        }
    }

    @Override
    public void aas(Collection collection) {
    }
}

