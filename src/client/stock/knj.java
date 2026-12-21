// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class knj
extends kay {
    final ndk azhf = new knk(this);
    private final ndk azhg = new knl(this);
    SFGuiDarkfall amkp;
    kdw aqet;
    private kdw azhh;
    kdw azhi;
    static final kuw azhj = new kuw(nfb.bqla);
    static final kuw azhk = new kuw(nfb.bqlb);
    private static final kuw azhl = new kuw(nfb.bqlc);
    private final ndk azhm;
    private kvo aoyk;
    private SFComponentText azhn;
    private kuh azho;
    kxb azhp;
    private lfp azhq;
    private lfp ayzk;
    public static final nkh azhr = new nkh(360, 180, "gui/background/background.dds", true, true);

    public knj(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, ndk ndk2) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(360, 180));
        this.amkp = sFGuiDarkfall;
        this.azhm = ndk2;
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(360, 180), azhr);
        this.aal(this.aoyk);
        int n = 20;
        int n2 = 10;
        this.azhn = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, n), new SFSize(200, 20), sFGuiDarkfall.awwn, "New Clan Name:");
        this.aal(this.azhn);
        this.azho = new kuh(this.amkp, null, new SFPoint(20, n + 30), new SFSize(320, 80), sFGuiDarkfall.axas);
        this.aal(this.azho);
        this.azhp = new kxb(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(320, 22), sFGuiDarkfall.awzt, 100, 100);
        this.azhp.barz.mvn();
        this.azho.aal(this.azhp);
        this.ayzk = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() / 3, (n += this.azhp.ovu() + n2) + 90), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Accept");
        this.ayzk.pti().aaa(true, new knm(this));
        this.aal(this.ayzk);
    }

    private void bay(String string) {
        this.amkp.aaa(string, null, new kuw[]{azhl}, null, azhl, azhl, this.azhg);
    }

    void bcg(String string) {
        nhv.aav(0, "SFComponentNameChange", "Checking Clan Name: " + string);
        this.amkp.mfz().aohc.bcg(string);
        this.azhm.observeEvent();
    }
}

