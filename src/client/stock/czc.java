// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class czc {
    private final czd svl;
    public final SFGUID svm;

    public czc(czd czd2, SFGUID sFGUID) {
        this.svl = czd2;
        this.svm = sFGUID;
    }

    public void bij(int n) {
        this.bix(n);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLifeModeListenerForWildlife: WildlifeObjectGUID=");
        stringBuilder.append(this.svl.getGUID());
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.svm);
        return stringBuilder.toString();
    }

    private void bix(int n) {
        assert (n > 0);
        ekm ekm2 = this.svl.getMessageDelegator();
        fix fix2 = (fix)ekm2.aap(23554, this.svl.getGUID(), this.svm);
        fix2.haw = n;
        ekm2.abd(fix2);
    }
}

