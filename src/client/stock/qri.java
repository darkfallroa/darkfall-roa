// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qri
extends kuh {
    private static final int cvsr = 20;
    private static final int cvss = 16;
    private static final int cvst = 68;
    private static final int cvsu = 80;
    private static final int cvsv = 100;
    private static final int cvsw = 40;
    private static final int cvsx = 16;
    private static final int cvsy = 105;
    private final SFComponentText cvsz;
    private final SFComponentText cvta;
    private final SFComponentText cvtb;
    private final qqu chgz;
    private final kvo cvtc;
    private final sia cvtd;
    private final SFComponentText cvte;
    private final let cvtf;
    private final lfp cvtg;
    private final SFComponentText cvth;
    private boolean Initialized;
    private final ndk chha = new qrj(this);
    private final ndk cvti = new shq(this);
    private final ndn cvtj = new shr(this);

    public qri(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvsz = sie.aaa(sFGuiDarkfall, this, sie.aax(sFGuiDarkfall), nfb.cxzo.fjh());
        this.cvta = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cxzp.fjh());
        this.cvtb = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cxzq.fjh());
        this.chgz = new qqu(sFGuiDarkfall, null, new SFPoint(8, 68), new SFSize(Math.max(1, sFSize.W - 16), 1));
        this.aal(this.chgz);
        this.cvtc = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        this.cvtd = new sia(sFGuiDarkfall, null, new SFSize(Math.max(1, sFSize.W - 16), 24), lll.cxdn, nfb.cxvm);
        this.aal(this.cvtd);
        this.cvte = sie.aaa(sFGuiDarkfall, this, sie.aba(sFGuiDarkfall), nfb.cxzx.fjh());
        this.cvtf = new let(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(100, 24), sFGuiDarkfall.axag, 40);
        this.aal(this.cvtf);
        this.cvtf.aaa(true, this.cvtj, 13, SFKeyModifier.SetOfNone);
        this.cvtg = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(100, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxzw.fjh());
        this.aal(this.cvtg);
        this.cvtg.pti().aaa(true, this.cvti);
        this.cvth = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cxzy.fjh());
        this.mrg();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.lyt().mfz().aogl.omt().aaa(true, this.chha);
        this.vhm();
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.lyt().mfz().aogl.omt().aaa(false, this.chha);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = Math.max(1, n - 16);
        int n4 = 8;
        this.cvsz.aaj(8, n4, n3, 20);
        this.cvta.aaj(8, n4 += 20, n3, 16);
        this.cvtb.aaj(8, n4 + 16, n3, 16);
        int n5 = Math.max(68, n2 - 105);
        this.chgz.aaj(8, 68, n3, Math.max(1, n5 - 68));
        n4 = n5 + 8;
        sie.aaa(this.cvtc, 8, n4, n3, 1);
        this.cvtd.aaj(8, n4 += 9, n3, 24);
        this.cvte.aaj(8, n4 += 32, 80, 24);
        int n6 = n - 8 - 100;
        this.cvtg.ahl(n6, n4);
        int n7 = 94;
        this.cvtf.aaj(n7, n4, Math.max(1, n6 - 6 - n7), 24);
        this.cvth.aaj(8, n4 += 32, n3, 16);
    }

    void ynj() {
        String string = this.cvtf.pvj().mvl();
        String string2 = string = string == null ? "" : string.trim().replaceAll("\\s+", " ");
        if (string.isEmpty()) {
            return;
        }
        this.lyt().mfz().aad("linkparty " + string, null, "");
        this.cvtf.pvj().bao("");
    }

    void vhm() {
        jpo jpo2 = this.lyt().mfz().aogl;
        List list = jpo2.vgy();
        boolean bl = jpo2.vgz();
        String string = null;
        int n = 0;
        if (!list.isEmpty()) {
            List list2 = jpo2.vgq();
            n = list2.size();
            SFGUID sFGUID = jpo2.vgr();
            for (hue hue2 : list2) {
                if (sFGUID == null || !sFGUID.equals(hue2.moa())) continue;
                string = hue2.aooe == null ? null : hue2.aooe.fjh();
                break;
            }
        }
        this.chgz.aaa(list, bl, string, n);
        boolean bl2 = jpo2.yme() && !jpo2.vha();
        this.cvte.bew(!bl2);
        this.cvtf.bew(!bl2);
        this.cvtg.bew(!bl2);
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

