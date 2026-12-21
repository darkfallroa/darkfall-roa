// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule;

public final class rht {
    public final SFClanActivitySchedule.State cmwp;
    public final int cmwq;
    public final int cmwr;

    public rht(SFClanActivitySchedule.State state, int n, int n2) {
        this.cmwp = state;
        this.cmwq = n;
        this.cmwr = n2;
    }

    public int getEndHour() {
        return (this.cmwq + this.cmwr) % 24;
    }
}

