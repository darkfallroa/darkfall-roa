// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import spenefett.util.SFGamelogicInfo;

public class bvu {
    private String nfh;
    private String nhi;
    private List nhj = ner.rzj();
    private List cnir = ner.rzj();
    private List nhk = ner.rzj();
    private List nhl = ner.rzj();
    private int cnis = 0;

    public void aaa(bvs bvs2) {
        this.nhj.add(bvs2);
    }

    public List fcm() {
        nhz nhz2;
        ArrayList arrayList = ner.rzj();
        for (Object object : this.nhj) {
            nhz2 = ((bvs)object).fbu();
            if (nhz2 == null) continue;
            arrayList.add(nhz2);
        }
        for (Object object : this.cnir) {
            nhz2 = ((rkg)object).fbu();
            if (nhz2 == null) continue;
            arrayList.add(nhz2);
        }
        return arrayList;
    }

    public void aaa(rkg rkg2) {
        this.cnir.add(rkg2);
    }

    public final List wva() {
        return this.cnir;
    }

    public final void aby(List list) {
        this.nhj = list;
    }

    public final String fcn() {
        return this.nfh;
    }

    public final void ala(String string) {
        this.nfh = string;
    }

    public final String fco() {
        return this.nhi;
    }

    public final void alb(String string) {
        this.nhi = string;
    }

    public final Calendar fcp() {
        if (this.nhi == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            Date date = simpleDateFormat.parse(this.nhi);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(11, calendar.get(11));
            calendar2.set(12, calendar.get(12));
            calendar2.set(13, calendar.get(13));
            return calendar2;
        }
        catch (ParseException parseException) {
            return null;
        }
    }

    public List fcq() {
        return this.nhk;
    }

    public void abz(List list) {
        this.nhk = list;
    }

    public void ayo(int n) {
        this.nhk.add(n);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(n);
        assert (nfl2 != null);
        assert (nfl2.sau() != null);
        assert (nfl2.sau().length == 1);
        if (nfl2 != null && nfl2.sau() != null) {
            for (int i = 0; i < nfl2.sau().length; ++i) {
                nhv.aav(0, "SFFortressSystemTypeInfo", "addFortressSystemAttributeType() index: " + i);
                nhv.aav(0, "SFFortressSystemTypeInfo", "addFortressSystemAttributeType() alteration: " + nfl2.sau()[i].getAttributeName());
            }
        }
    }

    public List fcr() {
        return this.nhl;
    }

    public void aca(List list) {
        this.nhl = list;
    }

    public void agt(float f) {
        this.nhl.add(Float.valueOf(f));
    }

    public final int wvb() {
        return this.cnis;
    }

    public final void eyk(int n) {
        this.cnis = n;
    }
}

