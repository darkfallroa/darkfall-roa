// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qre
extends kuh {
    private static final int chfz = 4;
    private static final int chga = 4;
    private static final int chgb = 4;
    private static final int chgc = 70;
    private static final int cvri = 60;
    private final kvo cvrj;
    private final SFComponentText chgd;
    private final SFComponentText chge;
    private final SFComponentText cvrk;
    private hue chgf;
    private boolean cvrl;
    private boolean cvrm;

    public qre(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvrj = sie.aaa(sFGuiDarkfall, this, sjj.cwck);
        sie.aaa(this.cvrj, 0, 0, sFSize.W, sFSize.H);
        this.cvrj.bew(true);
        int n = sFSize.W - 4 - 70;
        int n2 = n - 4 - 60;
        int n3 = Math.max(0, n2 - 4 - 4);
        this.chgd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(4, 2), new SFSize(n3, sFSize.H - 4), sie.aaz(sFGuiDarkfall), "");
        this.aal(this.chgd);
        this.chge = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 2), new SFSize(70, sFSize.H - 4), sie.abb(sFGuiDarkfall), "");
        this.aal(this.chge);
        this.cvrk = sie.aaa(sFGuiDarkfall, this, sie.aac(sFGuiDarkfall, sjj.cwby), "");
        this.cvrk.aaj(n2, 2, 60, sFSize.H - 4);
    }

    public void aad(hue hue2) {
        this.chgf = hue2;
        this.chgd.bdx(hue2.aooe.fjh());
    }

    public void abb(Integer n) {
        if (n == null) {
            this.chge.bdx("");
            return;
        }
        int n2 = rli.ezi(n);
        int n3 = rli.ezj(n);
        this.chge.bdx(n2 == 3 ? nfb.cybq.fjh() : (n2 == 1 ? nfb.cybo : nfb.cybp).fjh().replace("%1", String.valueOf(n3)));
    }

    public void cac(boolean bl) {
        this.cvrl = bl;
        this.yng();
    }

    public void abo(boolean bl, boolean bl2) {
        this.cvrm = bl;
        this.cvrk.bdx(!bl ? "" : (bl2 ? nfb.cybv.fjh() : nfb.cybk.fjh()));
        this.yng();
    }

    private void yng() {
        this.cvrj.abw(this.cvrm ? sjj.cwck : sjj.cwcl);
        this.cvrj.bew(!this.cvrm && !this.cvrl);
    }

    public void clear() {
        this.chgf = null;
        this.cvrl = false;
        this.cvrm = false;
        this.cvrk.bdx("");
        this.cvrj.bew(true);
        this.chgd.bdx("");
        this.chge.bdx("");
    }

    public hue vhl() {
        return this.chgf;
    }
}

