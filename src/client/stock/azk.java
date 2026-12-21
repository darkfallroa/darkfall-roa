// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.util.SFGUID;

public class azk {
    public static final int cjap = 65528;
    public static final int cjaq = 48775;
    public int hfs = -1;
    public int cief;
    public SFGUID[] cmfa = new SFGUID[0];
    public SFGUID hft;
    public SFGUID hfu;
    public static final int cmfb = 65310;

    public boolean bug(SFGUID sFGUID) {
        if (sFGUID == null || this.cmfa == null) {
            return false;
        }
        for (SFGUID sFGUID2 : this.cmfa) {
            if (!sFGUID.equals(sFGUID2)) continue;
            return true;
        }
        return false;
    }

    public azk() {
    }

    public azk(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        this.hfs = n;
        this.hft = sFGUID;
        this.hfu = sFGUID2;
    }

    public boolean chd() {
        return this.hft != null && this.hfs == SFDuelMemberStatus.FIGHTING.ordinal();
    }

    public SFGUID che() {
        if (this.hft == null) {
            return null;
        }
        if (!this.chd()) {
            return null;
        }
        return this.hft;
    }

    public boolean vnn() {
        return azk.brg(this.hft);
    }

    public static SFGUID env(int n) {
        return new SFGUID(65528, 48775, n);
    }

    public static SFGUID ams(int n, int n2) {
        if (n < 0 || n2 <= 0) {
            return null;
        }
        return new SFGUID(65528, 65310, n * 32 + n2);
    }

    public static boolean buh(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return sFGUID.getNodeID() == 65528 && sFGUID.getObjectSpaceGUID() == 65310;
    }

    public boolean wnb() {
        return azk.buh(this.hft);
    }

    public static boolean aaa(azk azk2, SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        if (azk2 == null || !bl || !azk2.wnb()) {
            return false;
        }
        return azk2.hft.equals(sFGUID) || azk2.hft.equals(sFGUID2);
    }

    public boolean wnc() {
        return this.vnn() || this.wnb();
    }

    public static boolean brg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return sFGUID.getNodeID() == 65528 && sFGUID.getObjectSpaceGUID() == 48775;
    }

    public static SFGUID bui(SFGUID sFGUID) {
        if (sFGUID == null || azk.brg(sFGUID) || azk.buh(sFGUID)) {
            return null;
        }
        return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }

    public SFGUID evu(int n) {
        if (!this.chd() || !this.evv(n)) {
            return null;
        }
        return azk.bui(this.hft);
    }

    private boolean evv(int n) {
        if (this.cmfa == null) {
            return false;
        }
        for (SFGUID sFGUID : this.cmfa) {
            if (sFGUID == null || sFGUID.getObjectSpaceGUID() != n) continue;
            return true;
        }
        return false;
    }
}

