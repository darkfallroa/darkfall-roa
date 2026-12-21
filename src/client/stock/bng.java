// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.util.SFGamelogicInfo;

public class bng
extends bnb
implements dub {
    private static final String lck = bng.class.getSimpleName();
    private final SFCityServer lcl;
    private dud lcm;
    private SFCityServer$InvulnerableState lcn = SFCityServer$InvulnerableState.Invulnerable;
    private static final int lco = 0;

    public bng(SFCityServer sFCityServer) {
        this.lcl = sFCityServer;
    }

    @Override
    public void initialize() {
        super.initialize();
        nhv.acv(lck, "Initializing. City: " + this.lcl.dxa());
        this.eeb();
    }

    @Override
    public long ebs() {
        List list = SFGamelogicInfo.sdx().buildSortedVulnerableTimeRanges();
        bmw bmw2 = (bmw)list.get(0);
        if (bmw2.ecn()) {
            list.remove(0);
        }
        int n = niu.six().ajx(0, list.size() - 1);
        bmw bmw3 = (bmw)list.get(n);
        return bmw3.ect();
    }

    @Override
    public boolean eby() {
        return SFGamelogicInfo.sdx().buildSortedVulnerableTimeRanges().size() > 0;
    }

    @Override
    public SFCityServer$InvulnerableState ecx() {
        return this.lcn;
    }

    @Override
    public boolean eca() {
        return this.lcn == SFCityServer$InvulnerableState.Invulnerable;
    }

    @Override
    public void agz(int n) {
        if (n == 0) {
            this.eeb();
        }
    }

    @Override
    public void edi() {
        this.eeb();
    }

    public void aad(SFCityServer$InvulnerableState sFCityServer$InvulnerableState) {
        nhv.aav(2, lck, "adminForceState(): " + this.lcl.dxa() + " forced from " + String.valueOf((Object)this.lcn) + " to " + String.valueOf((Object)sFCityServer$InvulnerableState));
        this.lcn = sFCityServer$InvulnerableState;
        this.lcl.ebb();
    }

    private void eeb() {
        nhv.acv(lck, "checkVulnerability(): Current state is " + String.valueOf((Object)this.lcn));
        List list = SFGamelogicInfo.sdx().buildSortedVulnerableTimeRanges();
        bmw bmw2 = (bmw)list.get(0);
        boolean bl = bmw2.ecn();
        nhv.acv(lck, "checkVulnerability(): First time range is " + String.valueOf(bmw2));
        long l = this.eec();
        nhv.acv(lck, "checkVulnerability(): secondsUntilPostTakeOverProtectionEnds: " + l);
        this.lcn = l <= 0L && bl ? SFCityServer$InvulnerableState.Active : SFCityServer$InvulnerableState.Invulnerable;
        nhv.acv(lck, "checkVulnerability(): New state is " + String.valueOf((Object)this.lcn));
        double d = bl ? (double)bmw2.ecq() * 0.001 : (double)bmw2.ecr() * 0.001;
        if (l > 0L) {
            d = Math.min((double)l, d);
        }
        nhv.acv(lck, "checkVulnerability(): Next check timer (seconds): " + d / 1.0);
        this.acx(d);
        this.lcl.ebb();
    }

    private void acx(double d) {
        if (d <= 0.0) {
            nhv.acz(lck, "startNextCheckTimer(): Time until next check invalid. Value (seconds): " + d + ". Setting to 10 seconds instead");
            d = 10.0;
        }
        if (this.lcm != null) {
            this.lcm.jod();
        }
        this.lcm = new dud(d, this, 0);
        this.lcm.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lcm);
    }

    private long eec() {
        long l = this.lcl.ecd();
        if (l == -1L) {
            return -1L;
        }
        long l2 = (System.currentTimeMillis() - l) / 1000L;
        return SFGamelogicInfo.sdx().getPostTakeOverProtectionPeriodSeconds() - l2;
    }

    @Override
    public int ecv() {
        if (this.lcn == SFCityServer$InvulnerableState.Active) {
            return 0;
        }
        if (this.lcm == null) {
            return 0;
        }
        int n = (int)(this.lcm.fyr() - this.MessageDelegator.fcs().TotalTime);
        long l = this.eec();
        if (l <= 0L) {
            return n;
        }
        long l2 = this.adx(l);
        return l2 > 0L ? (int)l2 : n;
    }

    private long adx(long l) {
        List list = SFGamelogicInfo.sdx().buildSortedVulnerableTimeRanges();
        if (list.isEmpty()) {
            return -1L;
        }
        long l2 = System.currentTimeMillis();
        long l3 = l2 + l * 1000L;
        long l4 = -1L;
        int n = (int)(l / 86400L) + 2;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            bmw bmw2;
            bmw bmw3 = bmw2 = (bmw)iterator.next();
            for (int i = 0; i <= n; ++i) {
                long l5 = bmw3.wqs().getTimeInMillis();
                long l6 = bmw3.wqt().getTimeInMillis();
                if (l5 <= l3 && l3 < l6) {
                    return l;
                }
                if (l5 > l3 && (l4 < 0L || l5 < l4)) {
                    l4 = l5;
                }
                bmw3 = bmw3.ecp();
            }
        }
        return l4 < 0L ? -1L : (l4 - l2) / 1000L;
    }

    public int why() {
        if (this.lcn != SFCityServer$InvulnerableState.Active) {
            return 0;
        }
        if (this.lcm == null) {
            return 0;
        }
        return (int)(this.lcm.fyr() - this.MessageDelegator.fcs().TotalTime);
    }

    public boolean wrq() {
        if (this.lcn == SFCityServer$InvulnerableState.Active) {
            return true;
        }
        List list = SFGamelogicInfo.sdx().buildSortedVulnerableTimeRanges();
        return !list.isEmpty() && ((bmw)list.get(0)).ecn();
    }

    public long wrr() {
        return Math.max(0L, this.eec());
    }
}

