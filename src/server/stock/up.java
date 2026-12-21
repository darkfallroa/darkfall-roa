// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class up
extends kgj {
    public up(SFGUID sFGUID, SFGUID sFGUID2, int n2, boolean bl2) {
        super(sFGUID, sFGUID2, n2, bl2);
    }

    @Override
    public void initialize() {
        this.om();
        super.initialize();
    }

    @Override
    protected void a(kpu kpu2) {
        kcj kcj2 = kpu2.kGu;
        if (kcj2 == null) {
            assert (false);
            return;
        }
        boolean bl2 = true;
        switch (kcj2.Type) {
            case 5: 
            case 6: 
            case 7: {
                break;
            }
            case 9: {
                bl2 = false;
                break;
            }
            default: {
                return;
            }
        }
        if (!bl2) {
            this.a(new rx(this.kqN, this.kqO, this.Nr, this.Np, this.kqR));
        } else {
            this.a(new lve(bl2, this.Nr, this.Np));
        }
    }

    @Override
    protected void om() {
        if (this.kqw) {
            return;
        }
        assert (this.kT != null);
        assert (this.GUID != null);
        if (this.kT == null) {
            return;
        }
        int[] nArray = new int[]{1296, 1312, 1136};
        this.bcr = this.MessageDelegator.DT();
        fdm fdm2 = new fdm();
        fdm2.setGUID(this.bcr);
        fdm2.gI(this.GUID);
        fdm2.x(nArray);
        ebv ebv2 = (ebv)this.MessageDelegator.a(8193, this.GUID, this.kT);
        ebv2.fdJ = fdm2;
        this.MessageDelegator.w(ebv2);
    }
}

