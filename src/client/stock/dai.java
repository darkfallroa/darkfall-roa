// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageVulnerabilityState;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig;

public class dai
extends cgf
implements dub {
    private static final String tbw = dai.class.getSimpleName();
    private final csj tbx;
    private dud tby;
    private SFPlayerVillageVulnerabilityState tbz = SFPlayerVillageVulnerabilityState.Invulnerable;
    private SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig tca;
    private final int tcb;
    private final boolean tcc;
    private static final int tcd = 0;

    public dai(csj csj2, SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig sFDamageBasedPlayerVillageVulnerableTimeWindowsConfig, int n) {
        this.tbx = csj2;
        this.tca = sFDamageBasedPlayerVillageVulnerableTimeWindowsConfig;
        this.tcb = n;
        this.tcc = this.hyy();
    }

    private boolean hyy() {
        if (this.tca == null) {
            return false;
        }
        if (!this.tca.isRotationEnabled()) {
            return false;
        }
        boolean bl = dag.aab(this.tca.getVulnerableTimeRanges(), this.tca.getRotationSubSlotMinutes(), this.tca.getNumberOfGroups());
        if (!bl) {
            nhv.acz(tbw, "computeRotationActive(): Rotation enabled but config invalid (windows must be non-wrapping and exact multiples of the sub-slot length). Falling back to non-rotation.");
        }
        return bl;
    }

    @Override
    public void initialize() {
        super.initialize();
        nhv.acv(tbw, "Initializing. VCP: " + this.tbx.gzk().hvp().hyc());
        this.eeb();
    }

    public boolean eca() {
        return this.tbz == SFPlayerVillageVulnerabilityState.Invulnerable;
    }

    @Override
    public void agz(int n) {
        if (n == 0) {
            this.eeb();
        }
    }

    private void eeb() {
        if (this.tca == null) {
            nhv.acz(tbw, this.tbx.gzm() + " will stay invulnerable because no vulnerable time windows config was provided!");
            return;
        }
        if (this.tcc) {
            this.hyz();
            return;
        }
        nhv.acv(tbw, "checkVulnerability(): Current state is " + String.valueOf((Object)this.tbz));
        List list = this.tca.buildSortedVulnerableTimeRanges();
        if (list.isEmpty()) {
            nhv.acz(tbw, this.tbx.gzm() + " will stay invulnerable because no time ranges could be built!");
            return;
        }
        bmw bmw2 = (bmw)list.get(0);
        boolean bl = bmw2.ecn();
        nhv.acv(tbw, "checkVulnerability(): First time range is " + String.valueOf(bmw2));
        SFPlayerVillageVulnerabilityState sFPlayerVillageVulnerabilityState = bl ? SFPlayerVillageVulnerabilityState.Vulnerable : SFPlayerVillageVulnerabilityState.Invulnerable;
        nhv.acv(tbw, "checkVulnerability(): New state will be " + String.valueOf((Object)sFPlayerVillageVulnerabilityState));
        double d = bl ? (double)bmw2.ecq() * 0.001 : (double)bmw2.ecr() * 0.001;
        nhv.acv(tbw, "checkVulnerability(): Next check timer (seconds): " + d / 1.0);
        this.acx(d);
        this.aaa(sFPlayerVillageVulnerabilityState);
    }

    private void hyz() {
        double d;
        SFPlayerVillageVulnerabilityState sFPlayerVillageVulnerabilityState;
        long l;
        int n;
        int n2;
        List list = this.tca.getVulnerableTimeRanges();
        int n3 = dag.aaa(list, n2 = this.tca.getRotationSubSlotMinutes(), n = this.tca.getNumberOfGroups(), l = ntt.sxb().getTimeInMillis());
        if (n3 == -1) {
            sFPlayerVillageVulnerabilityState = SFPlayerVillageVulnerabilityState.Invulnerable;
            List list2 = this.tca.buildSortedVulnerableTimeRanges();
            d = (double)((bmw)list2.get(0)).ecr() * 0.001;
            nhv.acv(tbw, String.format("checkVulnerabilityWithRotation(): %s outside all windows, invulnerable, next check in %.0f s", this.tbx.gzm(), d / 1.0));
        } else {
            boolean bl = n3 == this.tcb;
            sFPlayerVillageVulnerabilityState = bl ? SFPlayerVillageVulnerabilityState.Vulnerable : SFPlayerVillageVulnerabilityState.Invulnerable;
            long l2 = dag.aaa(list, n2, l);
            d = (double)l2 * 0.001;
            nhv.acv(tbw, String.format("checkVulnerabilityWithRotation(): %s activeGroup=%d myGroup=%d -> %s, next sub-slot boundary in %.0f s", new Object[]{this.tbx.gzm(), n3, this.tcb, sFPlayerVillageVulnerabilityState, d / 1.0}));
        }
        this.acx(d);
        this.aaa(sFPlayerVillageVulnerabilityState);
    }

    private void aaa(SFPlayerVillageVulnerabilityState sFPlayerVillageVulnerabilityState) {
        nhv.acv(tbw, String.format("changeState() old: %s, new: %s", new Object[]{this.tbz, sFPlayerVillageVulnerabilityState}));
        this.tbz = sFPlayerVillageVulnerabilityState;
        if (this.tbz == SFPlayerVillageVulnerabilityState.Vulnerable) {
            this.tbx.gxo();
        } else {
            this.tbx.gyq();
        }
    }

    private void acx(double d) {
        if (d <= 0.0) {
            nhv.acz(tbw, "startNextCheckTimer(): Time until next check invalid. Value (seconds): " + d + ". Setting to 10 seconds instead");
            d = 10.0;
        }
        if (this.tby != null) {
            this.tby.jod();
        }
        this.tby = new dud(d, this, 0);
        this.tby.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.tby);
    }

    public int ecv() {
        long l;
        if (this.tbz == SFPlayerVillageVulnerabilityState.Vulnerable) {
            return 0;
        }
        if (this.tcc && (l = this.hzb()) >= 0L) {
            return (int)((double)l * 0.001);
        }
        if (this.tby == null) {
            return 0;
        }
        return (int)(this.tby.fyr() - this.MessageDelegator.fcs().TotalTime);
    }

    public double hza() {
        long l;
        if (this.tcc && (l = this.hzb()) >= 0L) {
            return (double)l * 0.001;
        }
        if (this.tby == null) {
            return 0.0;
        }
        return this.tby.fyr() - this.MessageDelegator.fcs().TotalTime;
    }

    private long hzb() {
        return dag.aaa(this.tca.getVulnerableTimeRanges(), this.tca.getRotationSubSlotMinutes(), this.tca.getNumberOfGroups(), this.tcb, ntt.sxb().getTimeInMillis());
    }

    public int hzc() {
        int n;
        int n2 = this.tca.getTotalVulnerableSecondsPerDay();
        if (this.tcc && (n = this.tca.getNumberOfGroups()) > 0) {
            n2 /= n;
        }
        return n2;
    }
}

