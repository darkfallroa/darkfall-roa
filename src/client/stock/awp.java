// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class awp
extends awo {
    public final aws gzu;
    public final int gzv;
    public final int gzw;

    public awp(aws aws2, int n) {
        assert (aws2 != null);
        assert (n > 160);
        this.gzu = aws2;
        this.gzv = SFAttributeTypes.aan(n, 2);
        this.gzw = n;
    }

    @Override
    public final awk ccx() {
        return this.gzu;
    }

    @Override
    public final void aam(awk awk2) {
    }

    public final boolean equals(Object object) {
        if (object instanceof awp) {
            awp awp2 = (awp)object;
            if (!this.gzu.cci().equals(awp2.gzu.cci())) {
                return false;
            }
            return this.gzw == awp2.gzw;
        }
        return false;
    }

    public final String getAttributeName() {
        return SFAttributeTypes.adx(this.gzw);
    }

    @Override
    public final void aax(List list) {
        aug aug2 = (aug)this.gzu.ane(this.gzv);
        aug aug3 = (aug)this.gzu.ane(this.gzw);
        assert (aug2 != null);
        assert (aug3 != null);
        ate ate2 = new ate();
        ate2.dhv = this.gzw;
        ate2.goz = 8;
        ate2.gnw = ((afu)aug2.bzx()).aom();
        ate2.cxp = ((afu)aug3.bzx()).aom();
        list.add(ate2);
    }

    @Override
    public final void aac(int n, List list) {
        aug aug2 = (aug)this.gzu.ane(this.gzv);
        aug aug3 = (aug)this.gzu.ane(this.gzw);
        assert (aug2 != null);
        assert (aug3 != null);
        boolean bl = false;
        if (aug2.alz(8) > this.gzt) {
            bl = true;
        } else if (aug3.alz(8) > this.gzt) {
            bl = true;
        }
        if (bl) {
            ate ate2 = new ate();
            ate2.dhv = this.gzw;
            ate2.goz = 8;
            ate2.gnw = ((afu)aug2.bzx()).aom();
            ate2.cxp = ((afu)aug3.bzx()).aom();
            list.add(ate2);
            this.gzt = n;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectLinkToAttribute: SO=");
        stringBuilder.append(this.gzu.cci());
        stringBuilder.append(" Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

