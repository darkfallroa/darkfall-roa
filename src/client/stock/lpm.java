// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.spenefett.SFDeviceDirectInput;

class lpm
implements ndf {
    static final /* synthetic */ boolean beha;
    final /* synthetic */ lpe behb;

    lpm(lpe lpe2) {
        this.behb = lpe2;
    }

    public final void aaa(lqf lqf2) {
        lop lop2 = (lop)this.behb.befp.get(lqf2.qks());
        if (lqf2.lrj() != 0) {
            if (!beha) {
                throw new AssertionError();
            }
            return;
        }
        if (!beha && lop2 == null) {
            throw new AssertionError(lqf2.qks());
        }
        if (!beha && !(lop2 instanceof SFDeviceDirectInput)) {
            throw new AssertionError();
        }
        int n = lqf2.qle();
        switch (n) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                if (!beha) {
                    throw new AssertionError();
                }
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                ((SFDeviceDirectInput)lop2).aaz(lqf2.qkz(), lqf2.getValue(), lqf2.qlf(), lqf2.qla());
                break;
            }
            case 7: {
                if (!beha) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lqf)object);
    }

    static {
        beha = !lpe.class.desiredAssertionStatus();
    }
}

