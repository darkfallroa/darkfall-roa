// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kab
extends kgj {
    private boolean jXy;

    public kab(SFGUID sFGUID, SFGUID sFGUID2, int n2, boolean bl2) {
        super(sFGUID, sFGUID2, n2, bl2);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.om();
    }

    public void bWg() {
        if (!this.kqw) {
            return;
        }
        if (!this.jXy) {
            jvc jvc2 = (jvc)this.MessageDelegator.a(8198, this.GUID, this.kT);
            jvc2.bcr = this.bcr;
            jvc2.RV = 1;
            jvc2.AttributeType = 1488;
            this.MessageDelegator.w(jvc2);
            this.jXy = true;
        }
    }

    public void bWh() {
        if (!this.kqw) {
            return;
        }
        if (this.jXy) {
            jvc jvc2 = (jvc)this.MessageDelegator.a(8198, this.GUID, this.kT);
            jvc2.bcr = this.bcr;
            jvc2.RV = 2;
            jvc2.AttributeType = 1488;
            this.MessageDelegator.w(jvc2);
            this.jXy = false;
        }
    }

    @Override
    public void terminate() {
        super.terminate();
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
            this.a(new dat(this.L, this.kT, this.Nr, this.Np));
        } else {
            this.a(new lve(bl2, this.Nr, this.Np));
        }
    }

    @Override
    protected void om() {
        if (this.kqw) {
            assert (false);
            return;
        }
        assert (this.kT != null);
        assert (this.GUID != null);
        if (this.kT == null) {
            return;
        }
        int[] nArray = new int[]{9840, 1136};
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

