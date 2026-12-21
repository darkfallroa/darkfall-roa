// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.util.SFGamelogicInfo$TileRating;

public class ait
extends cgf
implements dua,
dub {
    public static final double dwm = 20.0;
    public static final double dwn = 120.0;
    private static final double dwo = 20.0;
    private static final double dwp = 120.0;
    private static final int dwq = 1;
    private static final int dwr = 2;
    private static final int dws = 3;
    private static final String dwt = "SFPlayerAlignmentSuspiciousManager";
    private static boolean dwu = true;
    private final aiq dwv;
    private dud dww;
    private dud dwx;
    private duc dwy;

    public ait(aiq aiq2) {
        this.dwv = aiq2;
    }

    public void aaa(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating, SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating2, boolean bl) {
        boolean bl2;
        nhv.acv(dwt, String.format("notifyTileRatingChanged() Previous: %s New: %s SpawnOrTeleport: %s", new Object[]{sFGamelogicInfo$TileRating, sFGamelogicInfo$TileRating2, bl}));
        if (this.bbs()) {
            nhv.acv(dwt, "notifyTileRatingChanged() In a permanent suspicious PVP flag, nothing to do here.");
            return;
        }
        if (sFGamelogicInfo$TileRating2 == null) {
            nhv.acz(dwt, "notifyTileRatingChanged() New tile rating is null!");
            return;
        }
        nhv.acv(dwt, String.format("notifyTileRatingChanged(): Previous %s, new %s", new Object[]{sFGamelogicInfo$TileRating, sFGamelogicInfo$TileRating2}));
        boolean bl3 = bl2 = !sFGamelogicInfo$TileRating2.isSameColor(sFGamelogicInfo$TileRating);
        if (!bl2 && !bl) {
            return;
        }
        boolean bl4 = this.aae(sFGamelogicInfo$TileRating2);
        if (bl4) {
            this.bbn();
        } else {
            this.adg(bl);
        }
    }

    @Override
    public void agz(int n) {
        nhv.acv(dwt, "onTimerFinished() Timer tag: " + n);
        switch (n) {
            case 1: {
                this.dww = null;
                nhv.acv(dwt, "onTimerFinished() Illegal area entry grace period timer ended");
                this.bbm();
                break;
            }
            case 2: {
                this.dwx = null;
                nhv.acv(dwt, "onTimerFinished() Illegal area vacation buffer period timer ended");
                double d = this.dwv.awl();
                if (d > 0.0) {
                    nhv.acv(dwt, "onTimerFinished() In combat, starting combat timer.");
                    this.aai(d);
                    break;
                }
                this.bbm();
                break;
            }
            default: {
                nhv.acz(dwt, "onTimerFinished() Unexpected timer tag " + n);
            }
        }
    }

    @Override
    public void aha(int n) {
        nhv.acv(dwt, "onInterval() Timer tag: " + n);
        switch (n) {
            case 3: {
                double d = this.dwv.awl();
                if (d > 0.0) {
                    this.dwy.afw(d * 1.0);
                    break;
                }
                this.bbq();
                this.bbm();
                break;
            }
            default: {
                nhv.acz(dwt, "onInterval() Unexpected timer tag " + n);
            }
        }
    }

    private void bbm() {
        boolean bl;
        if (this.bbr()) {
            nhv.acz(dwt, "updateSuspiciousValue() Something was unexpectedly null.");
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(this.dwv.axp().adj(9843));
        nhv.acv(dwt, "updateSuspiciousValue() Evaluating. TILE_RATING attribute=" + String.valueOf((Object)sFGamelogicInfo$TileRating) + " isLawless=" + sFGamelogicInfo$TileRating.isLawless());
        boolean bl2 = this.bbt();
        boolean bl3 = dwu && this.dwv.azx() != null && this.dwv.azx().isGM() ? false : this.bbs() || this.aae(sFGamelogicInfo$TileRating);
        boolean bl4 = bl = !bl3 && bl2;
        if (bl && !this.dwv.axi().fnf()) {
            nhv.acv(dwt, "updateSuspiciousValue() Cannot lose suspicious value while dead, will wait for life mode change.");
            return;
        }
        nhv.acv(dwt, "updateSuspiciousValue() Old value: " + bl2 + " new value: " + bl3);
        this.bbu().acc(bl3);
    }

    private void bbn() {
        nhv.acv(dwt, "onIllegalAreaEntered() Stopping all timers");
        this.bbo();
        this.bbp();
        this.bbq();
        if (this.bbt()) {
            return;
        }
        nhv.acv(dwt, "onIllegalAreaEntered() Starting or resetting grace period");
        this.dww = new dud(20.0, this, 1);
        this.dww.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.dww);
    }

    private void adg(boolean bl) {
        nhv.acv(dwt, "onIllegalAreaLeft() Stopping all timers");
        this.bbo();
        this.bbp();
        this.bbq();
        if (!this.bbt()) {
            return;
        }
        if (bl) {
            nhv.acv(dwt, "onIllegalAreaLeft() Spawn or teleport, removing rogue immediately");
            this.bbm();
            return;
        }
        nhv.acv(dwt, "onIllegalAreaLeft() Starting or resetting buffer time");
        this.dwx = new dud(120.0, this, 2);
        this.dwx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.dwx);
    }

    private void aai(double d) {
        nhv.acv(dwt, "startCombatTimer() Starting combat timer: " + d);
        this.bbq();
        this.dwy = new duc(d * 1.0, this, 3);
        this.dwy.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.dwy);
    }

    private void bbo() {
        if (this.dwx == null) {
            return;
        }
        this.dwx.jod();
        this.dwx = null;
    }

    private void bbp() {
        if (this.dww == null) {
            return;
        }
        this.dww.jod();
        this.dww = null;
    }

    private void bbq() {
        if (this.dwy == null) {
            return;
        }
        this.dwy.stop();
        this.dwy = null;
    }

    private boolean bbr() {
        if (this.dwv == null) {
            return true;
        }
        if (this.dwv.axi() == null) {
            return true;
        }
        if (this.dwv.axi().gdz() == null) {
            return true;
        }
        if (this.dwv.axp() == null) {
            return true;
        }
        if (this.dwv.ayx() == null) {
            return true;
        }
        return this.bbu() == null;
    }

    private boolean bbs() {
        return this.dwv.ayu() == SFDarkfallConstants$PvpFlag.red.ordinal();
    }

    boolean aae(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        nhv.acv(dwt, "isIllegalTileOrElseFalse() Tile rating: " + String.valueOf((Object)sFGamelogicInfo$TileRating));
        if (sFGamelogicInfo$TileRating == null) {
            return false;
        }
        return sFGamelogicInfo$TileRating.isLawless();
    }

    public boolean bbt() {
        afs afs2 = this.bbv();
        if (afs2 == null) {
            nhv.acv(dwt, "isSuspicious() Expected to be able to check alignment suspicious, but something was null.");
            return false;
        }
        return afs2.aoa();
    }

    private afs bbu() {
        return this.dwv.axp().acz(1312);
    }

    private afs bbv() {
        if (this.dwv == null) {
            return null;
        }
        if (this.dwv.axp() == null) {
            return null;
        }
        return this.dwv.axp().acz(1312);
    }

    public void ahb(int n) {
        nhv.acv(dwt, "onPvpFlagChanged() PVP flag changed: " + String.valueOf((Object)SFDarkfallConstants$PvpFlag.getFlag(n)));
        this.bbm();
    }

    public void adh(boolean bl) {
        nhv.acv(dwt, "forceNewSuspiciousValueSafe() New value: " + bl);
        if (this.dwv == null) {
            nhv.acz(dwt, "forceNewSuspiciousValueSafe() PSO was null");
            return;
        }
        if (this.dwv.axp() == null) {
            nhv.acz(dwt, "forceNewSuspiciousValueSafe() Attribute manager was null");
            return;
        }
        this.bbq();
        this.bbp();
        this.bbo();
        this.bbu().acc(bl);
    }

    public void adi(boolean bl) {
        dwu = bl;
        if (this.dwv.azx() != null && this.dwv.azx().isGM()) {
            this.bbm();
        }
    }

    public boolean arf() {
        return dwu;
    }

    public void bbw() {
        if (this.dwx != null) {
            nhv.acv(dwt, "onLifeModeChanged() Will not update status because illegal area left timer is still running.");
            return;
        }
        if (!this.bbt()) {
            nhv.acv(dwt, "onLifeModeChanged() Will not update status because player is already not rogue");
            return;
        }
        nhv.acv(dwt, "onLifeModeChanged() Checking if player should lose rogue");
        this.bbm();
    }

    public void bbx() {
        if (this.dwv == null || this.dwv.axp() == null) {
            nhv.acz(dwt, "notifyTeleportBegun() PVP flag could not be determined, will force rogue false");
        } else if (this.bbs()) {
            nhv.acv(dwt, "notifyTeleportBegun() Will not force rogue removal, in permanent rogue flag");
            return;
        }
        nhv.acv(dwt, "Forcing PVP flag to false because teleporting started");
        this.adh(false);
    }

    public void bby() {
    }
}

