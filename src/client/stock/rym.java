// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;

class rym
implements ndk {
    final /* synthetic */ ryi ctgw;

    rym(ryi ryi2) {
        this.ctgw = ryi2;
    }

    @Override
    public final void observeEvent() {
        String string = this.ctgw.ctgf.crih.xsc().xsa();
        this.ctgw.ctgk.pvj().bao(string);
        this.ctgw.ctgk.pvj().mvn();
        try {
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(string), null);
            this.ctgw.ctgl.bdx(nfb.cxkt.fjh());
        }
        catch (Exception exception) {
            this.ctgw.ctgl.bdx(nfb.cxku.fjh());
        }
    }
}

