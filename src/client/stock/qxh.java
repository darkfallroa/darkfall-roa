// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFGUID;

class qxh
implements ndk {
    final SFGUID cjtt;
    final float cjtu;
    final boolean cjtv;
    private final List cjtw = ner.rzj();
    lfp cjtx;
    final /* synthetic */ qxc cjty;

    qxh(qxc qxc2, SFGUID sFGUID, float f, boolean bl) {
        this.cjty = qxc2;
        this.cjtt = sFGUID;
        this.cjtu = f;
        this.cjtv = bl;
    }

    void abh(SFComponent sFComponent) {
        this.cjty.cjta.aal(sFComponent);
        this.cjtw.add(sFComponent);
    }

    void nmf() {
        int n = this.cjtw.size();
        for (int i = 0; i < n; ++i) {
            ((SFComponent)this.cjtw.get(i)).ous();
        }
        this.cjtw.clear();
        this.cjtx = null;
    }

    @Override
    public final void observeEvent() {
        this.cjty.abi(new SFGUID[]{this.cjtt});
    }

    void aak(BigDecimal bigDecimal) {
        if (this.cjtx == null) {
            return;
        }
        this.cjtx.bga(bigDecimal.compareTo(qxc.bei(this.cjtu)) < 0);
    }
}

