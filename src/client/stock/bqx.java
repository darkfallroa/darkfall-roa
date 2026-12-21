// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;

public class bqx
extends cgf {
    public static final String mii = bqx.class.getSimpleName();
    public static final int mij = 1;
    public static final int mik = 2;
    protected SFDuelStatus mil = SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS;
    protected int mim = -1;

    public bqx() {
        this.ObjectType = 160;
    }

    public static boolean aaa(SFDuelStatus sFDuelStatus, SFDuelMemberStatus sFDuelMemberStatus, int n) {
        SFDuelMemberStatus sFDuelMemberStatus2 = null;
        if (!bqx.axf(n)) {
            return false;
        }
        if (sFDuelMemberStatus == SFDuelMemberStatus.READY) {
            sFDuelMemberStatus2 = SFDuelMemberStatus.NOT_READY;
        } else if (sFDuelMemberStatus == SFDuelMemberStatus.NOT_READY) {
            sFDuelMemberStatus2 = SFDuelMemberStatus.READY;
        }
        if (sFDuelMemberStatus2 == null) {
            return false;
        }
        return bqx.aaa(sFDuelStatus, sFDuelMemberStatus, sFDuelMemberStatus2);
    }

    public static boolean axf(int n) {
        return !bqx.axg(n);
    }

    protected static boolean aaa(SFDuelStatus sFDuelStatus, SFDuelMemberStatus sFDuelMemberStatus, SFDuelMemberStatus sFDuelMemberStatus2) {
        nhv.acw(mii, String.format("isValidMemberStatusTransition() Old status: %s, new status: %s. Duel status: %s", sFDuelMemberStatus.name(), sFDuelMemberStatus2.name(), sFDuelStatus.name()));
        if (sFDuelMemberStatus == sFDuelMemberStatus2) {
            return false;
        }
        switch (sFDuelMemberStatus2) {
            case NOT_READY: {
                return sFDuelStatus == SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY || sFDuelStatus == SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS || sFDuelStatus == SFDuelStatus.COUNTING_DOWN;
            }
            case READY: {
                return sFDuelStatus == SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY;
            }
            case FIGHTING: {
                return sFDuelStatus == SFDuelStatus.FIGHTING && sFDuelMemberStatus == SFDuelMemberStatus.READY;
            }
            case KNOCKED_OUT: {
                return sFDuelStatus == SFDuelStatus.FIGHTING && sFDuelMemberStatus == SFDuelMemberStatus.FIGHTING;
            }
        }
        nhv.acz(mii, "isValidMemberStatusTransition() Unhandled new status: " + sFDuelMemberStatus2.name());
        return false;
    }

    public static boolean aaa(SFDuelStatus sFDuelStatus, SFDuelMemberStatus sFDuelMemberStatus, int n, int n2) {
        if (n == n2) {
            return false;
        }
        if (sFDuelStatus == SFDuelStatus.FIGHTING) {
            if (sFDuelMemberStatus == SFDuelMemberStatus.FIGHTING) {
                return false;
            }
            if (n2 != 1) {
                return false;
            }
        }
        return true;
    }

    public static boolean axg(int n) {
        return n < 2;
    }

    public static int abk(Collection collection) {
        int n = 0;
        for (bre bre2 : collection) {
            if (!bre2.isActive()) continue;
            if (n != 0) {
                return -1;
            }
            n = bre2.cav();
        }
        return n;
    }
}

