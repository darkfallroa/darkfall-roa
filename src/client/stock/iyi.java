// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyi
extends kay {
    List asrv = ner.dwb(5);
    private SFGuiDarkfall amkp;
    private SFSize erd;

    iyi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.erd = sFSize;
        int n = 0;
        for (int i = 0; i < 5; ++i) {
            iyh iyh2 = new iyh(sFGuiDarkfall, null, new SFPoint(0, n), new SFSize(sFSize.W, 24));
            this.aal(iyh2);
            iyh2.bew(true);
            this.asrv.add(iyh2);
            n += 26;
        }
    }

    public final void adr(List list) {
        String[] stringArray = new String[list.size()];
        int n = 0;
        for (Object object : list) {
            stringArray[n] = object;
            ++n;
        }
        for (Object object : this.asrv) {
            ((iyh)object).asru.bdx("");
        }
        for (n = 0; n < stringArray.length; ++n) {
            ((iyh)this.asrv.get((int)n)).asru.bdx(stringArray[n]);
            ((iyh)this.asrv.get(n)).bew(false);
        }
    }
}

