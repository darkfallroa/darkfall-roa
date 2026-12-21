// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sia
extends kuh {
    private static final int cvwn = 70;
    private static final int cvwo = 110;
    final lmi cvwp;
    private final SFComponentText cvwq;
    private final SFComponentText cvwr;
    private final lfp cvws;
    hla cvwt;
    private boolean Initialized;
    private final ndk cvwu = new sib(this);
    static final ndk cvwv = new sic();
    private final ndk cvww = new sid(this);

    public sia(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, lmi lmi2, nlg nlg2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize, sFGuiDarkfall.axar);
        this.cvwp = lmi2;
        this.cvwq = sie.aaa(sFGuiDarkfall, this, sie.aba(sFGuiDarkfall), nlg2.fjh());
        this.cvwr = sie.aaa(sFGuiDarkfall, this, sie.abe(sFGuiDarkfall), "");
        this.cvws = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(70, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxvn.fjh());
        this.aal(this.cvws);
        this.cvws.pti().aaa(true, this.cvww);
        this.mrg();
        this.yno();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        if (SFGuiDarkfall.anuk != null) {
            SFGuiDarkfall.anuk.sqw().aaa(true, this.cvwu);
        }
        this.yno();
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        if (SFGuiDarkfall.anuk != null) {
            SFGuiDarkfall.anuk.sqw().aaa(false, this.cvwu);
        }
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    void yno() {
        lmn lmn2;
        String string = nfb.bqdr.fjh();
        if (SFGuiDarkfall.anuk != null && (lmn2 = SFGuiDarkfall.anuk.aaj(this.cvwp)) != null) {
            string = lmn2.qgx().fjh();
        }
        this.cvwr.bdx(string);
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        this.cvws.ahl(Math.max(0, n - 70), Math.max(0, (n2 - 24) / 2));
        int n3 = Math.max(0, n - 70 - 8);
        this.cvwr.aaj(Math.max(0, n3 - 110), 0, Math.min(110, n3), n2);
        this.cvwq.aaj(0, 0, Math.max(1, n3 - 110 - 8), n2);
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

