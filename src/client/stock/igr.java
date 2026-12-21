// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class igr
extends kay {
    private static final int aqec = 5;
    static final kuw aqed = new kuw(nfb.bqla);
    private static final kuw aqee = new kuw(nfb.bqlb);
    final SFGuiDarkfall aqef;
    private final ndk aqeg;
    private kvo aoyk;
    private SFComponentText aqeh;
    private SFComponentText aqei;
    private kxb aqej;
    private final lfp aqek;
    private final lfp aqel;
    private SFComponentText aqem;
    private kxb aqen;
    private final lfp aqeo;
    private laz aqep;
    private kvy aqeq;
    private final List aqer = new ArrayList();
    private int[] aqes = new int[0];
    kdw aqet;
    int aqeu = -1;
    private final ndk aqev = new igs(this);
    private final ndt aqew = new igt(this);
    private final ndk aqex = new igu(this);

    public igr(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, ndk ndk2) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(560, 480));
        this.aqef = sFGuiDarkfall;
        this.aqeg = ndk2;
        nkh nkh2 = new nkh(SFPoint.ZERO, this.ovl(), "gui/background/background.dds");
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, this.ovl(), nkh2);
        this.aal(this.aoyk);
        this.aqeh = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, 16), new SFSize(520, 36), sFGuiDarkfall.awxj, "- Dynamic Portal Manager -");
        this.aal(this.aqeh);
        this.aqei = new SFComponentText(sFGuiDarkfall, null, new SFPoint(20, 66), new SFSize(110, 28), sFGuiDarkfall.awwp, "Destination:");
        this.aal(this.aqei);
        this.aqej = new kxb(sFGuiDarkfall, null, new SFPoint(130, 62), new SFSize(230, 28), sFGuiDarkfall.awzt, 64, 230);
        this.aal(this.aqej);
        this.aqek = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(368, 60), new SFSize(82, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Use mine");
        this.aqek.pti().aaa(true, new igv(this));
        this.aal(this.aqek);
        this.aqel = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(458, 60), new SFSize(82, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Create");
        this.aqel.pti().aaa(true, new igw(this));
        this.aal(this.aqel);
        this.aqeo = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(368, 104), new SFSize(82, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Refresh");
        this.aqeo.pti().aaa(true, new igx(this));
        this.aal(this.aqeo);
        this.aqep = new laz(sFGuiDarkfall, null, new SFPoint(20, 150), new SFSize(520, 310), sFGuiDarkfall.axac);
        this.aal(this.aqep);
        this.aqeq = new kvy(sFGuiDarkfall, this.aqep, null, SFPoint.ZERO, new SFSize(520, 38), sFGuiDarkfall.awwp);
        this.aqeq.aaa(new lbe[]{new lbe("Id", 50), new lbe("Origin"), new lbe("Origin Tile"), new lbe("Destination"), new lbe("Dest Tile"), new lbe("", 70)});
        this.aqep.aal(this.aqeq);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aqef.mfz().aogs.oiv().aaa(true, this.aqev);
        this.mxv();
    }

    @Override
    public void cne() {
        this.aqef.mfz().aogs.oiv().aaa(false, this.aqev);
        super.cne();
    }

    void mzn() {
        SFVector3 sFVector3 = this.aqef.mfz().aofz.obb();
        if (sFVector3 == null) {
            return;
        }
        this.aqej.barz.bao(igr.ahv(sFVector3));
    }

    void mzo() {
        String string = this.aqej.barz.mvl();
        if (string == null || string.trim().length() == 0) {
            return;
        }
        float[] fArray = igr.bau(string);
        if (fArray == null) {
            return;
        }
        String string2 = "portal_create 0 " + fArray[0] + " " + fArray[1] + " " + fArray[2];
        this.aqef.mfz().aad(string2, null, "");
    }

    void mxv() {
        this.aqef.mfz().aogs.oix();
    }

    void cyu(int n) {
        if (n < 0 || n >= this.aqes.length) {
            return;
        }
        this.aqeu = this.aqes[n];
        this.aqet = this.aqef.aaa("Destroy dynamic portal #" + this.aqeu + "?", null, new kuw[]{aqed, aqee}, null, aqed, aqee, this.aqex);
    }

    void mzp() {
        for (int i = 0; i < this.aqer.size(); ++i) {
            kwe kwe2 = (kwe)this.aqer.get(i);
            kwe2.ppy().aaa(false, this.aqew);
            kwe2.ous();
        }
        this.aqer.clear();
        hba hba2 = this.aqef.mfz().aogs.oiw();
        if (hba2 == null || hba2.akfl == null) {
            this.aqes = new int[0];
            this.aqeq.aaa(new kwe[0]);
            return;
        }
        int n = hba2.akfl.length;
        this.aqes = new int[n];
        int n2 = this.aqeq.ovt();
        for (int i = 0; i < n; ++i) {
            this.aqes[i] = hba2.akfl[i];
            SFVector3 sFVector3 = hba2.akfm != null && i < hba2.akfm.length ? hba2.akfm[i] : null;
            SFVector3 sFVector32 = hba2.dns != null && i < hba2.dns.length ? hba2.dns[i] : null;
            kwe kwe3 = new kwe(this.aqef, null, new SFSize(n2, 38), this.aqef.awwp);
            kwe3.aab(new lbe[]{new lbe("" + hba2.akfl[i], 50, false), new lbe(igr.ahw(sFVector3), -1, false), new lbe(igr.ahu(sFVector3), -1, false), new lbe(igr.ahw(sFVector32), -1, false), new lbe(igr.ahu(sFVector32), -1, false), new lbe("Delete", 70, true)});
            kwe3.ppy().aaa(true, this.aqew);
            kwe3.dhn(i);
            this.aqer.add(kwe3);
        }
        this.aqeq.aaa(this.aqer.toArray(new kwe[0]));
    }

    private static String ahu(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return "";
        }
        String string = SFGamelogicInfo.ajs(sFVector3);
        return string != null ? string : "";
    }

    private static String ahv(SFVector3 sFVector3) {
        return sFVector3.x + " " + sFVector3.y + " " + sFVector3.z;
    }

    private static String ahw(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return "";
        }
        return (int)sFVector3.x + ", " + (int)sFVector3.y + ", " + (int)sFVector3.z;
    }

    private static float[] bau(String string) {
        String[] stringArray = string.trim().split("[\\s,;]+");
        if (stringArray.length < 3) {
            return null;
        }
        try {
            return new float[]{Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2])};
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }
}

