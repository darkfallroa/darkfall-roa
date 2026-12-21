// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFInputDeviceInfo;
import spenefett.input.SFInputDeviceObject;

class lld
implements ndf {
    static final /* synthetic */ boolean bdas;
    final /* synthetic */ lkv bdat;

    lld(lkv lkv2) {
        this.bdat = lkv2;
    }

    public final void aaa(lqi lqi2) {
        if (lqi2.lrj() != 0) {
            if (!bdas) {
                throw new AssertionError();
            }
            return;
        }
        if (lqi2.qlg() == null) {
            if (!bdas) {
                throw new AssertionError();
            }
            return;
        }
        SFInputDeviceInfo[] sFInputDeviceInfoArray = lqi2.qlg();
        this.bdat.bdac = new lpq[sFInputDeviceInfoArray.length];
        for (int i = 0; i < sFInputDeviceInfoArray.length; ++i) {
            SFInputDeviceInfo sFInputDeviceInfo = sFInputDeviceInfoArray[i];
            this.bdat.bdac[i] = new lpq();
            this.bdat.bdac[i].behg = sFInputDeviceInfo;
            if (sFInputDeviceInfo.getType() == 255) {
                this.bdat.bdac[i].behh = new SFInputDeviceObject[0];
                continue;
            }
            this.bdat.bczz.btqb.aah(lps.aax(this.bdat.bczz.btqa, sFInputDeviceInfo.getGUID()));
        }
        this.bdat.qfu();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lqi)object);
    }

    static {
        bdas = !lkv.class.desiredAssertionStatus();
    }
}

