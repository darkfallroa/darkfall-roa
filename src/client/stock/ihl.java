// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ihl
extends kay {
    private final ndk aqgu = new ihm(this);
    SFGuiDarkfall amkp;
    private final ndk aqgv;
    kdw aqgw;
    private kvo aoyk;
    static final kuw aqgx = new kuw(nfb.bqla);
    static final kuw aqgy = new kuw(nfb.bqlb);
    private static final kuw aqgz = new kuw(nfb.bqlc);
    kdw aqet;
    private final lfp aqha;
    private final lfp aqhb;
    private SFComponentText aqhc;
    private SFComponentText aqhd;
    private SFComponentText aqhe;
    kxb aqhf;
    private final SFComponentText aqhg;
    private final kuh aqhh;
    final ndk aqhi = new ihn(this);
    final ndk aqhj = new iho(this);

    public static boolean bax(String string) {
        return string != null && !"".equals(string.trim());
    }

    protected final SFGuiDarkfall mzw() {
        return this.amkp;
    }

    public ihl(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, ndk ndk2) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(400, 432));
        this.amkp = sFGuiDarkfall;
        this.aqgv = ndk2;
        nkh nkh2 = new nkh(SFPoint.ZERO, new SFSize(400, 432), "gui/background/background.dds");
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, this.ovl(), nkh2);
        this.aal(this.aoyk);
        this.aqhc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(30, 30), new SFSize(380, 40), sFGuiDarkfall.awxj, "- Send a message to the Game Master Team -");
        this.aal(this.aqhc);
        this.aqhd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(40, 70), new SFSize(330, 40), sFGuiDarkfall.awts, "To request help, use the 'GM Help' button, for reporting issues and TOS violating behaviour, use the 'GM Report' button please.");
        this.aal(this.aqhd);
        this.aqhe = new SFComponentText(sFGuiDarkfall, null, new SFPoint(50, 140), new SFSize(330, 40), sFGuiDarkfall.awwp, "Please explain your issue as detailed as possible:");
        this.aal(this.aqhe);
        this.aqhh = new kuh(this.amkp, null, new SFPoint(50, 160), new SFSize(300, 100), sFGuiDarkfall.axas);
        this.aal(this.aqhh);
        this.aqhf = new kxb(sFGuiDarkfall, null, new SFPoint(5, 5), new SFSize(290, 90), sFGuiDarkfall.awzt, 252, 300);
        this.aqhf.barz.mvn();
        this.aqhh.aal(this.aqhf);
        this.aqhg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(65, 270), new SFSize(280, 40), sFGuiDarkfall.awts, "After sending your request, a Game Master will be with you asap if necessary.");
        this.aal(this.aqhg);
        this.aqha = new lfp((kbr)this.amkp, null, new SFPoint(150, 340), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmu.fjh());
        this.aqha.pti().aaa(true, new ihp(this));
        this.aal(this.aqha);
        this.aqhb = new lfp((kbr)this.amkp, null, new SFPoint(150, 380), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmv.fjh());
        this.aqhb.pti().aaa(true, new ihq(this));
        this.aal(this.aqhb);
    }

    void bay(String string) {
        this.amkp.aaa(string, null, new kuw[]{aqgz}, null, aqgz, aqgz, this.aqgu);
    }

    void abi(String string, String string2) {
        nhv.aav(0, "SFComponentGmCall", "Checking Help Message: " + string);
        this.mzw().mfz().aad("gm_" + string2 + " " + string, null, "");
        this.aqgv.observeEvent();
    }
}

