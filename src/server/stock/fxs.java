// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFInputDeviceInfo;
import spenefett.input.SFInputDeviceObject;

class fxs
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ewc gYQ;

    fxs(ewc ewc2) {
        this.gYQ = ewc2;
    }

    public final void a(dlk dlk2) {
        if (dlk2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (dlk2.aqF() == null) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        SFInputDeviceInfo[] sFInputDeviceInfoArray = dlk2.aqF();
        ewc.a(this.gYQ, new gbe[sFInputDeviceInfoArray.length]);
        for (int i2 = 0; i2 < sFInputDeviceInfoArray.length; ++i2) {
            SFInputDeviceInfo sFInputDeviceInfo = sFInputDeviceInfoArray[i2];
            ewc.k((ewc)this.gYQ)[i2] = new gbe();
            ewc.k((ewc)this.gYQ)[i2].hcD = sFInputDeviceInfo;
            if (sFInputDeviceInfo.getType() == 255) {
                ewc.k((ewc)this.gYQ)[i2].hcE = new SFInputDeviceObject[0];
                continue;
            }
            ewc.l((ewc)this.gYQ).kyU.l(jtw.r(ewc.l((ewc)this.gYQ).kyT, sFInputDeviceInfo.getGUID()));
        }
        ewc.m(this.gYQ);
    }

    static {
        s = !ewc.class.desiredAssertionStatus();
    }
}

