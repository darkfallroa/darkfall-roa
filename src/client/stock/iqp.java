// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iqp
extends kay {
    private final ndk arnf = new iqq(this);
    private final ndk arng = new iqr(this);
    private final kvo arnh;

    public iqp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        super(sFGuiDarkfall, string, sFPoint, SFSize.btwg);
        int n;
        SFGuiManagerDarkfall sFGuiManagerDarkfall = sFGuiDarkfall.mfz();
        ArrayList<iqs> arrayList = new ArrayList<iqs>();
        arrayList.add(new iqs(nfb.bqvs, sFGuiManagerDarkfall.aofz.aums.aome));
        arrayList.add(new iqs(nfb.bqwl, sFGuiDarkfall.antk.amma));
        arrayList.add(new iqs(nfb.cipy, sFGuiDarkfall.ciht.amma));
        arrayList.add(new iqs(nfb.bqvv, sFGuiDarkfall.ante.amma));
        arrayList.add(new iqs(nfb.bqvw, sFGuiDarkfall.antb.amma));
        arrayList.add(new iqs(nfb.bqvx, sFGuiDarkfall.ansl.amma));
        arrayList.add(new iqs(nfb.bqvy, sFGuiDarkfall.anur.anym));
        arrayList.add(new iqs(nfb.bqvz, sFGuiManagerDarkfall.aofz.aumr.aome));
        arrayList.add(new iqs(nfb.bqwa, sFGuiDarkfall.anry.amma));
        arrayList.add(new iqs(nfb.bqwc, sFGuiDarkfall.ansx.amma));
        arrayList.add(new iqs(nfb.bqwd, sFGuiDarkfall.anse.amma));
        arrayList.add(new iqs(nfb.bqwe, sFGuiDarkfall.ansy.amma));
        arrayList.add(new iqs(nfb.bqwg, sFGuiDarkfall.antu.amks));
        arrayList.add(new iqs(nfb.bqwh, sFGuiDarkfall.ansm.amma));
        arrayList.add(new iqs(nfb.bqwi, sFGuiDarkfall.anrw.amma));
        arrayList.add(new iqs(nfb.bqwj, sFGuiDarkfall.anrx.amma));
        arrayList.add(new iqs(nfb.bqwk, this.arng));
        if ((arrayList.size() & 1) != 0) {
            arrayList.add(new iqs(nly.bube, this.arnf));
        }
        int n2 = 2;
        int n3 = (arrayList.size() + (n2 - 1)) / n2;
        lfq lfq2 = sFGuiDarkfall.awyy;
        int n4 = 0;
        int n5 = 0;
        String[][] stringArray = new String[n3][n2];
        int n6 = 0;
        for (int i = 0; i < n3; ++i) {
            for (n = 0; n < n2 && n6 < arrayList.size(); ++n) {
                String string2;
                stringArray[i][n] = string2 = ((iqs)arrayList.get((int)n6++)).aoen.fjh();
                SFSize sFSize = this.axfv.aaa(lfq2.bbug.bapz, string2);
                n4 = Math.max(n4, sFSize.W);
                n5 = Math.max(n5, sFSize.H);
            }
        }
        SFSize sFSize = lfq2.aaq(new SFSize(n4, n5));
        this.ahm(sFSize.W * n2, sFSize.H * n3);
        jze cfr_ignored_0 = this.nhg().awtk;
        this.arnh = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, this.ovl(), jze.awjn);
        this.aal(this.arnh);
        n6 = 0;
        n = 0;
        for (int i = 0; i < n3; ++i) {
            int n7 = 0;
            for (int j = 0; j < n2 && n6 < arrayList.size(); ++j) {
                lfp lfp2 = new lfp(this.axfv, null, new SFPoint(n7, n), sFSize, SFControlButton$Mode.Click, lfq2, stringArray[i][j]);
                lfp2.pti().aaa(true, ((iqs)arrayList.get((int)n6++)).aori);
                this.aal(lfp2);
                n7 += sFSize.W;
            }
            n += sFSize.H;
        }
    }

    protected final SFGuiDarkfall nhg() {
        return (SFGuiDarkfall)this.axfv;
    }
}

