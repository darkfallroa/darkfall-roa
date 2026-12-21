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

public class lhc {
    private String bk;
    private String liO;
    private List liP = kvs.cgy();

    public void a(dgm dgm2) {
        this.liP.add(dgm2);
    }

    public List aOy() {
        ArrayList arrayList = kvs.cgy();
        for (dgm dgm2 : this.liP) {
            gms gms2 = dgm2.apB();
            if (gms2 == null) continue;
            arrayList.add(gms2);
        }
        return arrayList;
    }

    public final void bp(List list) {
        this.liP = list;
    }

    public final String X() {
        return this.bk;
    }

    public final void i(String string) {
        this.bk = string;
    }

    public final String clD() {
        return this.liO;
    }

    public final void rD(String string) {
        this.liO = string;
    }

    public final Calendar cvU() {
        if (this.liO == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm:ss");
            Date date = simpleDateFormat.parse(this.liO);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(10, calendar.get(10));
            calendar2.set(12, calendar.get(12));
            calendar2.set(13, calendar.get(13));
            return calendar2;
        }
        catch (ParseException parseException) {
            return null;
        }
    }
}

