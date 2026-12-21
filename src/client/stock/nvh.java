// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class nvh {
    private static final int cyol = 512;
    Map bvzl = new snp(this);
    ekm MessageDelegator = null;
    SFGUID beiz;

    public nvh(ekm ekm2, SFGUID sFGUID) {
        this.MessageDelegator = ekm2;
        this.beiz = sFGUID;
    }

    public boolean aaf(SFResponseBase sFResponseBase) {
        nvj nvj2 = (nvj)this.bvzl.remove(sFResponseBase.qvs());
        if (nvj2 == null) {
            return false;
        }
        nvj2.bvzm.aaa(sFResponseBase, nvj2.aknu);
        return true;
    }

    public void aaa(mfr mfr2) {
        this.aaa(mfr2, null, null);
    }

    public void aaa(mfr mfr2, nvi nvi2, Object object) {
        if (nvi2 != null) {
            this.bvzl.put(mfr2.getGUID(), new nvj(this, nvi2, object));
        }
        mfr2.blu(this.beiz);
        this.MessageDelegator.aaa(mfr2);
    }

    public void aaa(mpu mpu2) {
        mpu2.blu(this.beiz);
        this.MessageDelegator.aaa(mpu2);
    }
}

