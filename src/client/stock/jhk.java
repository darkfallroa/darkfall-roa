// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhk
extends hpd {
    private final ndk atxc = new jhl(this);
    public jgp atxd;
    private final jze atxe = new jze();
    hus amme;

    public jhk(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "MARKETACTION", 276, null);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = new SFSize(400, 400);
        int n = SFDarkfallConfig.bpja / 2;
        int n2 = SFDarkfallConfig.bpjb / 2;
        SFPoint sFPoint = new SFPoint(n - sFSize.W / 2, n2 - sFSize.H / 2);
        this.amme = new hus(this.amlx, null, sFPoint, sFSize, this.amlx.anoz, new jzq(true), new kec(this.atxc), new hvc(nfb.brnj), new hvd(false), new hva(this.cxe(256)));
        this.atxd = new jgp(this.amlx, null, SFPoint.ZERO, sFSize);
        this.amme.aaz(this.atxd);
        return this.amme;
    }

    public void aaa(String string, int n, SFSize sFSize) {
        this.amme.aah(nfb.brme.aad(new nly(string)));
        this.amme.aak(sFSize);
        this.atxd.aaa(n, sFSize);
    }
}

