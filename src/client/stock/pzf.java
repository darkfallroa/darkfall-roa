// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFGameTime;

public class pzf
extends dvk
implements cgj {
    public static final int ccfc = 1;
    public static final int ccfd = 2;
    private boolean ccfe;
    private float ccff = 0.0f;

    public pzf() {
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM;
        this.ObjectType = 163;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.juy();
        }
    }

    public void juy() {
        if (this.znf == 0) {
            return;
        }
        this.bce(this.ccfe ? this.ccff : 0.0f);
        this.znf = 0;
    }

    private void bce(float f) {
        pzi pzi2 = (pzi)this.MessageDelegator.aae(1807);
        if (pzi2 == null) {
            nhv.aav(5, this.getClass().getName(), "sendIntensity() : request factory returned null for SEASTORM request");
            return;
        }
        pzi2.bmg(this.GUID);
        pzi2.blu(this.GUID);
        pzi2.een(2);
        pzi2.bci(f);
        SFGameTime sFGameTime = this.MessageDelegator.fcs();
        if (sFGameTime != null) {
            pzi2.bcj((float)sFGameTime.TotalTime);
        } else {
            nhv.aav(5, this.getClass().getName(), "sendIntensity() : no current time available for storm clock stamp");
            pzi2.bcj(0.0f);
        }
        pzi2.eeo(-1);
        pzi2.btd(false);
        this.MessageDelegator.aaa(pzi2);
    }

    @Override
    public Object aqk(int n) {
        switch (n) {
            case 1: {
                return this.ccfe;
            }
            case 2: {
                return Float.valueOf(this.ccff);
            }
        }
        nhv.aav(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n);
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
        switch (n) {
            case 1: {
                this.ccfe = (Boolean)object;
                this.znf |= 2;
                break;
            }
            case 2: {
                this.ccff = nhd.aax(((Float)object).floatValue(), 0.0f, 1.0f);
                this.znf |= 4;
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n);
            }
        }
    }

    public void bta(boolean bl) {
        this.ccfe = bl;
        this.znf |= 2;
    }
}

