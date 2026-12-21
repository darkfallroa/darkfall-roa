// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kuc
extends kay {
    final ndk baei = new kud(this);
    private final ndk baej = new kue(this);
    SFGuiDarkfall amkp;
    kdw aqet;
    private kdw azhh;
    kdw azhi;
    static final kuw baek = new kuw(nfb.bqla);
    static final kuw bael = new kuw(nfb.bqlb);
    private static final kuw baem = new kuw(nfb.bqlc);
    private final ndk baen;
    private kvo aoyk;
    private SFComponentText baeo;
    kxb baep;
    private SFComponentText baeq;
    kxb baer;
    private lfp azhq;
    private lfp ayzk;
    public static final nkh baes = new nkh(240, 120, "gui/background/background.dds", true, true);

    public kuc(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, ndk ndk2) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(240, 120));
        this.amkp = sFGuiDarkfall;
        this.baen = ndk2;
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, null, baes);
        this.aal(this.aoyk);
        int n = 10;
        int n2 = 10;
        this.baeo = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, n), new SFSize(130, 20), sFGuiDarkfall.awwn, "First Name:");
        this.aal(this.baeo);
        this.baep = new kxb(sFGuiDarkfall, null, new SFPoint(120, n), new SFSize(150, 20), sFGuiDarkfall.awzs, 15, 100);
        this.baep.barz.mvn();
        this.aal(this.baep);
        this.baeq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, n += this.baep.ovu() + n2), new SFSize(130, 16), sFGuiDarkfall.awwn, "Last Name: ");
        this.aal(this.baeq);
        this.baer = new kxb(sFGuiDarkfall, null, new SFPoint(120, n), new SFSize(100, 20), sFGuiDarkfall.awzs, 15, 100);
        this.aal(this.baer);
        this.ayzk = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() / 3, n += this.baer.ovu() + n2), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Accept");
        this.ayzk.pti().aaa(true, new kuf(this));
        this.aal(this.ayzk);
    }

    private void bay(String string) {
        this.amkp.aaa(string, null, new kuw[]{baem}, null, baem, baem, this.baej);
    }

    void abp(String string, String string2) {
        nhv.aav(0, "SFComponentNameChange", "Checking First Name: " + string + " Last Name: " + string2);
        this.amkp.mfz().aohb.abp(string, string2);
        this.baen.observeEvent();
    }
}

