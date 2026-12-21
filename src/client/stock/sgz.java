// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sgz
extends kuh {
    private static final int cvnn = 8;
    private static final int cvno = 20;
    private static final int cvnp = 70;
    private static final int cvnq = 70;
    private static final int cvnr = 6;
    private static final int cvns = 6;
    private static final String[] cvnt = new String[]{null, "berserker", "cutthroat", "vanguard", "elementalist", "oracle", "blightcaller", "deadeye"};
    private static final boolean[] cvnu = new boolean[]{false, true, true, true, false, true, false, true};
    private final kvo cvnv;
    private final SFComponentText cvnw;
    private final kvp cvnx;
    private final lfp ayzk;
    private final lfp cvny;
    private String cqwi;
    private final ndk cvnz = new sha(this);
    private final ndk cvoa = new shb(this);

    public sgz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvnv = sie.aaa(sFGuiDarkfall, this, sjj.cwcw);
        this.cvnw = sie.aaa(sFGuiDarkfall, this, sie.aaz(sFGuiDarkfall), "");
        this.cvnx = new kvp(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(20, 20), nkh.btxu, "", sFGuiDarkfall.axba);
        this.aal(this.cvnx);
        this.cvnx.bew(true);
        this.ayzk = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(70, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cyan.fjh());
        this.aal(this.ayzk);
        this.ayzk.pti().aaa(true, this.cvnz);
        this.cvny = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(70, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cyao.fjh());
        this.aal(this.cvny);
        this.cvny.pti().aaa(true, this.cvoa);
        this.mrg();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = (n2 - 20) / 2;
        sie.aaa(this.cvnv, 0, 0, n, n2);
        int n4 = n - 6 - 70;
        int n5 = n4 - 6 - 70;
        this.cvny.ahl(n4, n3);
        this.ayzk.ahl(n5, n3);
        int n6 = n5 - 6 - 20;
        this.cvnx.ahl(n6, (n2 - 20) / 2);
        this.cvnw.aaj(8, 0, Math.max(1, n6 - 6 - 8), n2);
    }

    public void aaa(sgk sgk2) {
        int n;
        this.cqwi = sgk2.cvlh;
        this.cvnw.bdx(sgk2.cvlh);
        int n2 = n = qsz.elf(sgk2.cvlj) ? sgk2.cvlj : 0;
        if (n == 0) {
            this.cvnx.bew(true);
            return;
        }
        boolean bl = cvnu[n];
        int n3 = bl ? 32 : 64;
        this.cvnx.aag(new nkh(n3, n3, "gui//resources//mastery_emblem_" + cvnt[n] + (bl ? "_32" : "") + ".dds"));
        this.cvnx.abi(20.0f / (float)n3, 20.0f / (float)n3);
        this.cvnx.aab(hhp.akxx.ayf(qsz.elj(n)), ((SFGuiDarkfall)this.axfv).axba);
        this.cvnx.bew(false);
    }

    public void clear() {
        this.cqwi = null;
        this.cvnw.bdx("");
        this.cvnx.bew(true);
    }

    void cqx(String string) {
        if (this.cqwi == null || this.cqwi.trim().isEmpty()) {
            return;
        }
        ((SFGuiDarkfall)this.axfv).mfz().aad(string + " " + this.cqwi.trim(), null, "");
    }
}

