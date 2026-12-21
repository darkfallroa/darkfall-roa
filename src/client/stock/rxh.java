// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class rxh {
    private static hus csxf;
    private static rxl csxg;

    private rxh() {
    }

    public static void aaa(SFGuiDarkfall sFGuiDarkfall, ipi ipi2, SFPoint sFPoint) {
        if (csxf == null) {
            csxg = new rxl(sFGuiDarkfall);
            csxf = rxh.aaa(sFGuiDarkfall, csxg, rxl.csxq, sFPoint, nfb.cyby, new rxi());
        }
        if (ipi2 != null) {
            csxg.aah(ipi2);
        }
    }

    public static void aaa(SFGuiDarkfall sFGuiDarkfall, ipi ipi2) {
        if (ipi2 == null || ipi2.ngb() == null || ipi2.ngb().aobr == null) {
            return;
        }
        SFGUID sFGUID = sFGuiDarkfall.mfz().aohg.vcd();
        if (sFGUID != null) {
            sFGuiDarkfall.mfz().cezh.aac(sFGUID, ipi2.ngb().aobr, new ArrayList());
        }
    }

    public static void mxx() {
        rxh.ybe();
    }

    static void ybe() {
        if (csxf != null) {
            csxf.ous();
        }
        csxf = null;
        csxg = null;
    }

    private static hus aaa(SFGuiDarkfall sFGuiDarkfall, SFComponent sFComponent, SFSize sFSize, SFPoint sFPoint, nlg nlg2, ndk ndk2) {
        SFSize sFSize2 = sFSize.aau(sFGuiDarkfall.anoz.aorp.axdw.axud.piq());
        SFPoint sFPoint2 = sFPoint != null ? sFPoint : new SFPoint(Math.max(0, (sFGuiDarkfall.anux.ovl().W - sFSize2.W) / 2), Math.max(0, (sFGuiDarkfall.anux.ovl().H - sFSize2.H) / 3));
        hus hus2 = new hus(sFGuiDarkfall, null, sFPoint2, sFSize2, sFGuiDarkfall.anoz, new hvc(nlg2), new kec(ndk2));
        hus2.aaz(sFComponent);
        sFGuiDarkfall.anux.aal(hus2);
        return hus2;
    }
}

