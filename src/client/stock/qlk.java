// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;

class qlk
implements ndk {
    final /* synthetic */ qkv cfpw;

    qlk(qkv qkv2) {
        this.cfpw = qkv2;
    }

    @Override
    public final void observeEvent() {
        int n = Arrays.hashCode(SFClientStateInfo.kaj().kas());
        if (n == this.cfpw.cuss) {
            return;
        }
        this.cfpw.cuss = n;
        this.cfpw.vaw();
    }
}

