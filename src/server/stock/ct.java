// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ct {
    private final ido eq;
    public final SFGUID dD;

    public ct(ido ido2, SFGUID sFGUID) {
        this.eq = ido2;
        this.dD = sFGUID;
    }

    public void w(int n2) {
        this.x(n2);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLifeModeListenerForWildlife: WildlifeObjectGUID=");
        stringBuilder.append(this.eq.getGUID());
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dD);
        return stringBuilder.toString();
    }

    private void x(int n2) {
        assert (n2 > 0);
        exv exv2 = this.eq.getMessageDelegator();
        edc edc2 = (edc)exv2.a(23554, this.eq.getGUID(), this.dD);
        edc2.aLj = n2;
        exv2.w(edc2);
    }
}

