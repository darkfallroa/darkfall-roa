// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iya
extends kay {
    private static final int ciut = 60;
    private static final int ciuu = 6;
    kwt asrf;
    private List asrg = ner.dwb(6);
    private List ofy;
    List asrh = ner.rzj();
    private SFSize erd;
    SFGuiDarkfall amkp;
    int asri = -1;

    public iya(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwt kwt2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.asrf = kwt2;
        this.erd = sFSize;
        this.amkp = sFGuiDarkfall;
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < 6; ++i) {
            iyc iyc2 = new iyc(this.amkp, null, new SFPoint(n, n2), new SFSize(this.erd.W, 60));
            this.asrg.add(iyc2);
            this.aal(iyc2);
            iyc2.ova().aaa(true, new iyb(this, iyc2));
            n2 += 60;
        }
    }

    public void dah(int n) {
        this.asri = n;
        this.mag();
    }

    public void acd(List list) {
        this.ofy = list;
        this.asrh = ner.dwb(list.size());
        for (cce cce2 : this.ofy) {
            if (cce2 == null) continue;
            this.asrh.add(cce2.ID);
        }
        this.mag();
    }

    void mag() {
        for (Object object : this.asrg) {
            ((iyc)object).npk();
        }
        for (int i = 0; i < this.ofy.size() && i < this.asrg.size(); ++i) {
            Object object;
            object = (cce)this.ofy.get(i);
            if (object == null) continue;
            int n = ((cce)object).AvailabilityTimeWindow > 0L ? qbc.aai(((cce)object).ID, ((cce)object).ofp) : -1;
            ((iyc)this.asrg.get(i)).aaa((cce)object, this.asri == ((cce)object).ID, n);
        }
    }
}

