// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class rqc {
    public static final List cpqo = Collections.unmodifiableList(Arrays.asList("rune_prep_time", "rune_battle_time", "rune_overtime_max", "rune_conquest_protection", "rune_defence_protection", "rune_defence_protection_stability_fraction", "rune_stability_max", "rune_drain_two", "rune_drain_three", "rune_regen", "rune_regen_two", "rune_regen_three", "rune_capture_points", "rune_capture_speed_1", "rune_capture_speed_2", "rune_capture_speed_3", "rune_altar_radius", "rune_declare_radius", "rune_declare_min_players", "rune_tick_rate", "rune_max_step", "rune_progress_send_interval", "rune_restart_regroup", "rune_restart_void_after", "rune_ally_refresh", "rune_nearing_completion_fraction", "rune_exclude_staff", "rune_overcharge_max", "rune_overcharge_rate", "rune_overcharge_pay_cooldown"));
    private double cpqp = 300.0;
    private double cpqq = 1800.0;
    private double cpqr = 180.0;
    private double cpqs = 43200.0;
    private double cpqt = 21600.0;
    private double cpqu = 0.75;
    private double cpqv = 9000.0;
    private double cpqw = 10.0;
    private double cpqx = 15.0;
    private double cpqy = 5.0;
    private double cpqz = 10.0;
    private double cpra = 15.0;
    private double cprb = 100.0;
    private double cprc = 1.0;
    private double cprd = 1.5;
    private double cpre = 2.0;
    private double cprf = 12.0;
    private double cprg = 30.0;
    private int cprh = 3;
    private double cpri = 5.0;
    private double cprj = 2.0;
    private double cprk = 0.5;
    private double cprl = 120.0;
    private double cprm = 1800.0;
    private double cprn = 60.0;
    private double cpro = 0.25;
    private boolean cprp = true;
    private double cprq = 12000.0;
    private double cprr = 7.5;
    private double cprs = 21600.0;

    public static boolean cnf(String string) {
        return string != null && cpqo.contains(string);
    }

    public boolean aae(String string, double d) {
        if (!rqc.cnf(string) || Double.isNaN(d) || Double.isInfinite(d)) {
            return false;
        }
        switch (string) {
            case "rune_exclude_staff": {
                if (d != 0.0 && d != 1.0) {
                    return false;
                }
                this.cprp = d == 1.0;
                return true;
            }
            case "rune_defence_protection_stability_fraction": {
                if (!(d > 0.0) || !(d <= 1.0)) {
                    return false;
                }
                this.cpqu = d;
                return true;
            }
            case "rune_nearing_completion_fraction": {
                if (!(d > 0.0) || !(d <= 1.0)) {
                    return false;
                }
                this.cpro = d;
                return true;
            }
            case "rune_declare_min_players": {
                if (!(d >= 1.0) || d != Math.rint(d) || d > 2.147483647E9) {
                    return false;
                }
                this.cprh = (int)d;
                return true;
            }
        }
        if (!(d > 0.0)) {
            return false;
        }
        switch (string) {
            case "rune_prep_time": {
                this.cpqp = d;
                return true;
            }
            case "rune_battle_time": {
                this.cpqq = d;
                return true;
            }
            case "rune_overtime_max": {
                this.cpqr = d;
                return true;
            }
            case "rune_conquest_protection": {
                this.cpqs = d;
                return true;
            }
            case "rune_defence_protection": {
                this.cpqt = d;
                return true;
            }
            case "rune_stability_max": {
                this.cpqv = d;
                return true;
            }
            case "rune_drain_two": {
                this.cpqw = d;
                return true;
            }
            case "rune_drain_three": {
                this.cpqx = d;
                return true;
            }
            case "rune_regen": {
                this.cpqy = d;
                return true;
            }
            case "rune_regen_two": {
                this.cpqz = d;
                return true;
            }
            case "rune_regen_three": {
                this.cpra = d;
                return true;
            }
            case "rune_capture_points": {
                this.cprb = d;
                return true;
            }
            case "rune_capture_speed_1": {
                this.cprc = d;
                return true;
            }
            case "rune_capture_speed_2": {
                this.cprd = d;
                return true;
            }
            case "rune_capture_speed_3": {
                this.cpre = d;
                return true;
            }
            case "rune_altar_radius": {
                this.cprf = d;
                return true;
            }
            case "rune_declare_radius": {
                this.cprg = d;
                return true;
            }
            case "rune_tick_rate": {
                this.cpri = d;
                return true;
            }
            case "rune_max_step": {
                this.cprj = d;
                return true;
            }
            case "rune_progress_send_interval": {
                this.cprk = d;
                return true;
            }
            case "rune_restart_regroup": {
                this.cprl = d;
                return true;
            }
            case "rune_restart_void_after": {
                this.cprm = d;
                return true;
            }
            case "rune_ally_refresh": {
                this.cprn = d;
                return true;
            }
            case "rune_overcharge_max": {
                this.cprq = d;
                return true;
            }
            case "rune_overcharge_rate": {
                this.cprr = d;
                return true;
            }
            case "rune_overcharge_pay_cooldown": {
                this.cprs = d;
                return true;
            }
        }
        return false;
    }

    public double cng(String string) {
        if (string == null) {
            return Double.NaN;
        }
        switch (string) {
            case "rune_prep_time": {
                return this.cpqp;
            }
            case "rune_battle_time": {
                return this.cpqq;
            }
            case "rune_overtime_max": {
                return this.cpqr;
            }
            case "rune_conquest_protection": {
                return this.cpqs;
            }
            case "rune_defence_protection": {
                return this.cpqt;
            }
            case "rune_defence_protection_stability_fraction": {
                return this.cpqu;
            }
            case "rune_stability_max": {
                return this.cpqv;
            }
            case "rune_drain_two": {
                return this.cpqw;
            }
            case "rune_drain_three": {
                return this.cpqx;
            }
            case "rune_regen": {
                return this.cpqy;
            }
            case "rune_regen_two": {
                return this.cpqz;
            }
            case "rune_regen_three": {
                return this.cpra;
            }
            case "rune_capture_points": {
                return this.cprb;
            }
            case "rune_capture_speed_1": {
                return this.cprc;
            }
            case "rune_capture_speed_2": {
                return this.cprd;
            }
            case "rune_capture_speed_3": {
                return this.cpre;
            }
            case "rune_altar_radius": {
                return this.cprf;
            }
            case "rune_declare_radius": {
                return this.cprg;
            }
            case "rune_declare_min_players": {
                return this.cprh;
            }
            case "rune_tick_rate": {
                return this.cpri;
            }
            case "rune_max_step": {
                return this.cprj;
            }
            case "rune_progress_send_interval": {
                return this.cprk;
            }
            case "rune_restart_regroup": {
                return this.cprl;
            }
            case "rune_restart_void_after": {
                return this.cprm;
            }
            case "rune_ally_refresh": {
                return this.cprn;
            }
            case "rune_nearing_completion_fraction": {
                return this.cpro;
            }
            case "rune_exclude_staff": {
                return this.cprp ? 1.0 : 0.0;
            }
            case "rune_overcharge_max": {
                return this.cprq;
            }
            case "rune_overcharge_rate": {
                return this.cprr;
            }
            case "rune_overcharge_pay_cooldown": {
                return this.cprs;
            }
        }
        return Double.NaN;
    }

    public rqp xld() {
        return new rqp(rqc.anl(this.cpqp), rqc.anl(this.cpqq), rqc.anl(this.cpqr), rqc.anl(this.cpqs), rqc.anl(this.cpqt), this.cpqu, this.cpqv, this.cpqw, this.cpqx, this.cpqy, this.cpqz, this.cpra, this.cprb, this.cprc, this.cprd, this.cpre, this.cprj, rqc.anl(this.cprl), rqc.anl(this.cprm), this.cpro, this.cprq, this.cprr, rqc.anl(this.cprs));
    }

    public float xle() {
        return (float)this.cprf;
    }

    public float xlf() {
        return (float)this.cprg;
    }

    public int xlg() {
        return this.cprh;
    }

    public double xlh() {
        return 1.0 / this.cpri;
    }

    public double xli() {
        return this.cprk;
    }

    public double xlj() {
        return this.cprn;
    }

    public boolean xlk() {
        return this.cprp;
    }

    private static long anl(double d) {
        return Math.round(d * 1000.0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("SFRuneConquestConfig[");
        for (int i = 0; i < cpqo.size(); ++i) {
            if (i > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append((String)cpqo.get(i)).append('=').append(this.cng((String)cpqo.get(i)));
        }
        return stringBuilder.append(']').toString();
    }
}

