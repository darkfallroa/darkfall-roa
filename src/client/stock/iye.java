// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iye
extends kay {
    List ocb = ner.dwb(15);
    private SFGuiDarkfall amkp;
    private SFSize erd;

    iye(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.erd = sFSize;
        int n = 0;
        for (int i = 0; i < 5; ++i) {
            iyf iyf2 = new iyf(sFGuiDarkfall, null, new SFPoint(0, n), new SFSize(sFSize.W, 26), null, 0, 0);
            this.aal(iyf2);
            iyf2.bew(true);
            this.ocb.add(iyf2);
            n += 26;
        }
    }

    public final void aaa(eaj[] eajArray) {
        int n;
        int[] nArray = new int[eajArray.length];
        int[] nArray2 = new int[eajArray.length];
        for (n = 0; n < eajArray.length; ++n) {
            nArray[n] = SFGamelogicInfo.sby().arm(eajArray[n].ResourceName);
            nArray2[n] = eajArray[n].Amount;
        }
        for (iyf iyf2 : this.ocb) {
            iyf2.arjc.aag(nkh.btxu);
            iyf2.asrr.bdx("");
            iyf2.asrs.bdx("");
            iyf2.bew(true);
        }
        for (n = 0; n < nArray.length && n < this.ocb.size(); ++n) {
            hry hry2 = hry.cxk(nArray[n]);
            ((iyf)this.ocb.get((int)n)).arjc.aag(hry2.fja());
            ((iyf)this.ocb.get((int)n)).asrr.bdx(hry2.miq().fjh());
            ((iyf)this.ocb.get((int)n)).asrs.bdx(String.valueOf(nArray2[n]));
            ((iyf)this.ocb.get(n)).bew(false);
        }
    }
}

