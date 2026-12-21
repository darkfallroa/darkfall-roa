// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule$State;

public final class SFClanActivitySchedule {
    private final int cmwn;
    private final int cmwo;

    public SFClanActivitySchedule(int n, int n2) {
        this.cmwn = n;
        this.cmwo = n2;
    }

    public boolean dws() {
        return this.cmwn >= 0 && this.cmwo >= 0 && this.cmwn != this.cmwo;
    }

    public int wsf() {
        return this.cmwo;
    }

    public int wsg() {
        return (this.cmwo + 6) % 24;
    }

    public int wsh() {
        return this.cmwn;
    }

    public int wsi() {
        return (this.cmwn + 6) % 24;
    }

    public static boolean abr(int n, int n2, int n3) {
        return n2 >= 0 && (n - n2 + 24) % 24 < n3;
    }

    public static boolean aaa(Date date, int n, int n2) {
        return SFClanActivitySchedule.abr(SFClanActivitySchedule.aae(date), n, n2);
    }

    public boolean ewz(int n) {
        return this.dws() && SFClanActivitySchedule.abr(n, this.cmwo, 6);
    }

    public boolean exa(int n) {
        return this.dws() && SFClanActivitySchedule.abr(n, this.cmwn, 6);
    }

    public SFClanActivitySchedule$State exb(int n) {
        if (this.exa(n)) {
            return SFClanActivitySchedule$State.PROTECTED;
        }
        if (this.ewz(n)) {
            return SFClanActivitySchedule$State.ACTIVE;
        }
        return SFClanActivitySchedule$State.INACTIVE;
    }

    public SFClanActivitySchedule$State aab(Date date) {
        return this.exb(SFClanActivitySchedule.aae(date));
    }

    public boolean aac(Date date) {
        return this.exa(SFClanActivitySchedule.aae(date));
    }

    public boolean aad(Date date) {
        return this.ewz(SFClanActivitySchedule.aae(date));
    }

    public static int aae(Date date) {
        Calendar calendar = Calendar.getInstance(ntt.bvrh);
        calendar.setTime(date);
        return calendar.get(11);
    }

    public List wsj() {
        ArrayList<rht> arrayList = new ArrayList<rht>();
        SFClanActivitySchedule$State sFClanActivitySchedule$State = this.exb(0);
        int n = 0;
        for (int i = 1; i <= 24; ++i) {
            SFClanActivitySchedule$State sFClanActivitySchedule$State2;
            SFClanActivitySchedule$State sFClanActivitySchedule$State3 = sFClanActivitySchedule$State2 = i < 24 ? this.exb(i) : null;
            if (sFClanActivitySchedule$State2 == sFClanActivitySchedule$State) continue;
            arrayList.add(new rht(sFClanActivitySchedule$State, n, i - n));
            sFClanActivitySchedule$State = sFClanActivitySchedule$State2;
            n = i;
        }
        return arrayList;
    }

    public List aaa(SFClanActivitySchedule$State sFClanActivitySchedule$State) {
        int n;
        ArrayList<rht> arrayList = new ArrayList<rht>();
        boolean[] blArray = new boolean[24];
        int n2 = 0;
        for (n = 0; n < 24; ++n) {
            blArray[n] = this.exb(n) == sFClanActivitySchedule$State;
            if (!blArray[n]) continue;
            ++n2;
        }
        if (n2 == 0) {
            return arrayList;
        }
        if (n2 == 24) {
            arrayList.add(new rht(sFClanActivitySchedule$State, 0, 24));
            return arrayList;
        }
        for (n = 0; n < 24; ++n) {
            int n3;
            if (!blArray[n] || blArray[(n + 23) % 24]) continue;
            for (n3 = 0; blArray[(n + n3) % 24] && n3 < 24; ++n3) {
            }
            arrayList.add(new rht(sFClanActivitySchedule$State, n, n3));
        }
        return arrayList;
    }

    public static String exc(int n) {
        int n2 = (n % 24 + 24) % 24;
        int n3 = n2 % 12 == 0 ? 12 : n2 % 12;
        return n3 + ":00 " + (n2 < 12 ? "AM" : "PM");
    }

    public static String ana(int n, int n2) {
        return SFClanActivitySchedule.exc(n) + " - " + SFClanActivitySchedule.exc(n + n2);
    }
}

