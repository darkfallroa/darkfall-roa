// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivq
extends laz {
    private boolean Initialized;

    public ivq(SFGuiDarkfall sFGuiDarkfall, String string, int n, cbi cbi2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, SFSize.btwg, laz.bbdj);
        int n2 = 0;
        int n3 = 8;
        int n4 = n2;
        kwy kwy2 = sFGuiDarkfall.awwg;
        String string2 = cba.aaa(cbi2.fiz());
        string2 = string2.replaceAll("\r\n", "\n");
        string2 = string2.replaceAll("\r", "\n");
        int n5 = sFGuiDarkfall.aaa(kwy2.bapz, string2, true, n, true);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(n, n5), kwy2, string2);
        this.aal(sFComponentText);
        n4 += n5;
        n4 += n2;
        this.aak(new SFSize(n3 + n + n3, n4 += n2));
    }

    protected final SFGuiDarkfall nnt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

