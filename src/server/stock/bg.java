// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;

public class bg
extends esw {
    public static final boolean bX = false;
    private SFGameTime$DayPeriods bY;
    private Map bZ = kvs.cgz();
    private int ca = -1;
    private SFClientStateInfo$LocationTypes cb;
    private vx cc;
    private aih cd;
    private aih ce;
    public static final String cf = "moving some air.ogg";
    public static final String cg = "hell choir hit 1.ogg";
    private boolean ch = true;
    Random ci = new Random();

    public bg() {
        gyv gyv2 = new gyv();
        this.bZ = gyv2.bmi();
    }

    @Override
    public void initialize() {
        if (hip.idh) {
            ltp.cb = SFClientStateInfo$LocationTypes.CHARACTER_CREATOR;
        }
        this.cd = new aih();
        this.cd.setGUID(bvd.cYX);
        this.MessageDelegator.a(this.cd);
    }

    public void e(SFGameTime sFGameTime) {
        SFGameTime$DayPeriods sFGameTime$DayPeriods = sFGameTime.getDayPeriod();
        if (hip.idh) {
            if (this.cb != SFClientStateInfo$LocationTypes.CHARACTER_CREATOR) {
                this.cb = SFClientStateInfo$LocationTypes.CHARACTER_CREATOR;
                String string = cg;
                this.cd.cf(string);
            }
            return;
        }
        if (sFGameTime$DayPeriods != this.bY || this.cc == null) {
            this.bY = sFGameTime$DayPeriods;
            if (this.cc == null) {
                this.ar();
            } else {
                this.a(this.bY);
            }
        }
        if (this.cb != ltp.cb && this.bY != null) {
            this.cb = ltp.cb;
            if (this.cc == null) {
                this.ar();
            } else {
                this.a(this.bY);
            }
        }
        if (this.ch != hip.icR) {
            if (!hip.icR) {
                this.cd.aS(0.2f);
                this.cd.bd(true);
            } else {
                this.cd.aS(3.0f);
                this.cd.bd(false);
            }
            this.ch = hip.icR;
        }
    }

    public void ar() {
        if (this.ca == ltp.ca) {
            return;
        }
        this.ca = ltp.ca;
        vx vx2 = (vx)this.bZ.get(this.ca);
        if (vx2 == null) {
            return;
        }
        if (this.cc != vx2 || !this.cd.isStarted()) {
            // empty if block
        }
        this.cc = vx2;
        this.a(this.bY);
    }

    private void a(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
        if (this.cb == null) {
            return;
        }
        if (hip.idh && this.cb == SFClientStateInfo$LocationTypes.CHARACTER_CREATOR) {
            return;
        }
        switch (this.cb) {
            case CHARACTER_CREATOR: {
                String string = cg;
                this.cd.cf(string);
                return;
            }
            case DUNGEON: {
                String string = cf;
                this.cd.cf(string);
                return;
            }
        }
        assert (this.cc != null);
        List list = null;
        switch (sFGameTime$DayPeriods) {
            case MORNING: {
                list = this.cc.UC;
                break;
            }
            case DAY: {
                list = this.cc.UD;
                break;
            }
            case EVENING: {
                list = this.cc.UE;
                break;
            }
            case NIGHT: {
                list = this.cc.UF;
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
        String string = (String)list.get(this.ci.nextInt(list.size()));
        this.cd.cf(string);
    }
}

