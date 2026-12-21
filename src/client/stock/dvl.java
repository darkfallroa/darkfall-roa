// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dvl
extends cgf
implements cgj {
    public static final float zpg = 3.0f;
    private final boolean zph = false;
    public static final int zpi = 1;
    public static final int zpj = 2;
    public static final int zpk = 3;
    private int znf;
    private String zlr;
    private static final float zpl = 1.0f;
    private float zpm = 3.0f;
    private final float zpn = 2.0f;
    private boolean ypm;
    private SFGUID zpo;
    private int zpp = SFEnvironment.mlb;
    private String zpq;
    private nkj zpr;
    private boolean zps;

    public dvl() {
        this.ObjectType = 126;
        this.zlr = "ambience/adagio fairissisimo.ogg";
    }

    @Override
    public void initialize() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.zpr != null && this.zpr.aip(sFGameTime.TotalTime)) {
            this.zpr = null;
            this.asa(this.zpq);
            this.zpq = null;
            this.asj(true);
            this.jtp();
            return;
        }
        if (this.zpr == null && this.zpp != SFEnvironment.mlb) {
            this.znf |= 8;
            this.zpp = SFEnvironment.mlb;
        }
        if (this.znf != 0) {
            this.jtp();
        }
    }

    private void jtp() {
        mgv mgv2 = (mgv)this.MessageDelegator.aae(1282);
        mgv2.blu(this.GUID);
        if (this.zpo == null) {
            if (!this.ypm) {
                return;
            }
            this.jtq();
            return;
        }
        if ((this.znf & 2) != 0) {
            this.jtr();
            this.jtq();
            this.znf = 0;
            return;
        }
        float f = 1.0f * ((float)SFEnvironment.mlb / 100.0f);
        if (this.zps) {
            f = 0.0f;
        }
        f = nhd.aax(f, 0.0f, 1.0f);
        int n = 0;
        if ((this.znf & 4) != 0) {
            if (this.ypm) {
                n |= 2;
            } else {
                n |= 4;
                f = 0.0f;
            }
        }
        if ((this.znf & 8) != 0) {
            n |= 8;
        }
        mgv2.bme(this.zpo);
        mgv2.bkku = n;
        mgv2.ResourceName = this.zlr;
        mgv2.bkkv = f;
        mgv2.zpm = this.zpm;
        this.MessageDelegator.aaa(mgv2);
        this.znf = 0;
    }

    private void jtq() {
        if (this.zpo != null) {
            return;
        }
        this.zpo = this.MessageDelegator.kbu();
        mgv mgv2 = (mgv)this.MessageDelegator.aae(1282);
        mgv2.blu(this.GUID);
        mgv2.bme(this.zpo);
        mgv2.bkku = 3;
        mgv2.ResourceName = this.zlr;
        mgv2.bkkv = this.zps ? 0.0f : 1.0f * ((float)SFEnvironment.mlb / 100.0f);
        mgv2.zpm = this.zpm;
        this.MessageDelegator.aaa(mgv2);
    }

    private void jtr() {
        if (this.zpo == null) {
            return;
        }
        mgp mgp2 = (mgp)this.MessageDelegator.aae(1287);
        mgp2.blu(this.GUID);
        mgp2.bme(this.zpo);
        mgp2.dov(1);
        this.MessageDelegator.aaa(mgp2);
        this.zpo = null;
    }

    public String jqz() {
        return this.zlr;
    }

    public void asa(String string) {
        this.zlr = string;
        this.znf |= 2;
    }

    public void asc(String object) {
        if (object == null) {
            return;
        }
        if (!((String)object).startsWith("ambience/")) {
            object = "ambience/" + (String)object;
        }
        if (this.zpr != null) {
            this.zpq = object;
            return;
        }
        this.zpq = object;
        this.asj(false);
        double d = this.zpm + 2.0f;
        this.zpr = new nkj(this.MessageDelegator.fcs().TotalTime, d);
    }

    public void asj(boolean bl) {
        this.ypm = bl;
        this.znf |= 4;
    }

    public boolean jhe() {
        return this.ypm;
    }

    public void apn(float f) {
        this.zpm = f;
    }

    public boolean jts() {
        return this.zps;
    }

    public void atm(boolean bl) {
        if (bl == this.zps) {
            return;
        }
        this.zps = bl;
        this.znf |= 8;
    }
}

