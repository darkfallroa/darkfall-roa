// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;

public class brp
extends cgf {
    public static final boolean mnx = false;
    private SFGameTime$DayPeriods mny;
    protected boolean mnz = false;
    protected boolean moa = false;
    protected double mob = 0.0;
    private Map moc = ner.rzk();
    private int mod = -1;
    private SFClientStateInfo$LocationTypes moe;
    private brr mof;
    private dvl mog;
    private dvl moh;
    public static final String moi = "moving some air.ogg";
    public static final String moj = "hell choir hit 1.ogg";
    private boolean mok = true;
    Random mol = new Random();

    public brp() {
        ltx ltx2 = new ltx();
        this.moc = ltx2.qoy();
    }

    @Override
    public void initialize() {
        if (SFDarkfallConfig.bpix) {
            SFClientStateInfo.moe = SFClientStateInfo$LocationTypes.CHARACTER_CREATOR;
        }
        this.mog = new dvl();
        this.mog.setGUID(net.bpfs);
        this.MessageDelegator.aaa(this.mog);
    }

    public void abd(SFGameTime sFGameTime) {
        SFGameTime$DayPeriods sFGameTime$DayPeriods = sFGameTime.getDayPeriod();
        if (SFDarkfallConfig.bpix) {
            if (this.moe != SFClientStateInfo$LocationTypes.CHARACTER_CREATOR) {
                this.moe = SFClientStateInfo$LocationTypes.CHARACTER_CREATOR;
                String string = moj;
                this.mog.asc(string);
            }
            return;
        }
        if (this.moa) {
            if (this.mob == 0.0) {
                this.mob = sFGameTime.TotalTime;
            } else if (sFGameTime.TotalTime - this.mob > 180.0) {
                this.moa = false;
                if (this.mof != null) {
                    this.aab(this.mny);
                }
            }
        }
        if (sFGameTime$DayPeriods != this.mny || this.mof == null) {
            this.mny = sFGameTime$DayPeriods;
            if (this.mof == null) {
                this.exd();
            } else {
                this.aab(this.mny);
            }
        }
        if (this.moe != SFClientStateInfo.moe && this.mny != null) {
            this.moe = SFClientStateInfo.moe;
            if (this.mof == null) {
                this.exd();
            } else {
                this.aab(this.mny);
            }
        }
        if (this.mok != SFDarkfallConfig.bpih) {
            if (!SFDarkfallConfig.bpih) {
                this.mog.apn(0.2f);
                this.mog.atm(true);
            } else {
                this.mog.apn(3.0f);
                this.mog.atm(false);
            }
            this.mok = SFDarkfallConfig.bpih;
        }
    }

    public void exd() {
        if (this.mod == SFClientStateInfo.mod) {
            return;
        }
        this.mod = SFClientStateInfo.mod;
        brr brr2 = (brr)this.moc.get(this.mod);
        if (brr2 == null) {
            return;
        }
        if (this.mof != brr2 || !this.mog.jhe()) {
            // empty if block
        }
        this.mof = brr2;
        this.aab(this.mny);
    }

    private void aab(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
        if (this.moe == null) {
            return;
        }
        if (SFDarkfallConfig.bpix && this.moe == SFClientStateInfo$LocationTypes.CHARACTER_CREATOR) {
            return;
        }
        switch (this.moe) {
            case CHARACTER_CREATOR: {
                String string = moj;
                this.mog.asc(string);
                return;
            }
            case DUNGEON: {
                String string = moi;
                this.mog.asc(string);
                return;
            }
        }
        assert (this.mof != null);
        List list = null;
        String string = null;
        if (!this.mnz) {
            this.mnz = true;
            this.moa = true;
            list = this.mof.moq;
            for (String string2 : list) {
                if (!string2.toLowerCase().startsWith("starter_")) continue;
                string = string2;
                break;
            }
        }
        if (string == null) {
            this.moa = false;
            switch (sFGameTime$DayPeriods) {
                case MORNING: {
                    list = this.mof.mop;
                    break;
                }
                case DAY: {
                    list = this.mof.moq;
                    break;
                }
                case EVENING: {
                    list = this.mof.mor;
                    break;
                }
                case NIGHT: {
                    list = this.mof.mos;
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            int n = this.mol.nextInt(list.size());
            string = (String)list.get(n);
            if (string.toLowerCase().startsWith("starter_")) {
                string = (String)list.get((n + 1) % list.size());
            }
        }
        this.mog.asc(string);
    }
}

