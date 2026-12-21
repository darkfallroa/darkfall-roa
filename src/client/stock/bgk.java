// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bgk
extends bgn {
    private boolean jgg;

    public bgk(SFGUID sFGUID, SFGUID sFGUID2, int n, boolean bl) {
        super(sFGUID, sFGUID2, n, bl);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dob();
    }

    public void dnz() {
        if (!this.dvk) {
            return;
        }
        if (!this.jgg) {
            hfx hfx2 = (hfx)this.MessageDelegator.aap(8198, this.GUID, this.jjg);
            hfx2.jih = this.jih;
            hfx2.afnn = 1;
            hfx2.AttributeType = 1488;
            this.MessageDelegator.abd(hfx2);
            this.jgg = true;
        }
    }

    public void doa() {
        if (!this.dvk) {
            return;
        }
        if (this.jgg) {
            hfx hfx2 = (hfx)this.MessageDelegator.aap(8198, this.GUID, this.jjg);
            hfx2.jih = this.jih;
            hfx2.afnn = 2;
            hfx2.AttributeType = 1488;
            this.MessageDelegator.abd(hfx2);
            this.jgg = false;
        }
    }

    @Override
    public void cww() {
        super.cww();
    }

    @Override
    protected void aaa(fme fme2) {
        bse bse2 = fme2.ahsd;
        if (bse2 == null) {
            assert (false);
            return;
        }
        boolean bl = true;
        switch (bse2.Type) {
            case 5: 
            case 6: 
            case 7: {
                break;
            }
            case 9: {
                bl = false;
                break;
            }
            default: {
                return;
            }
        }
        if (!bl) {
            this.aab(new bfr(this.jjb, this.jjc, this.esz, this.jjg, this.jje, this.izn, this.izq));
        } else {
            this.aab(new bft(bl, this.jje, this.izn));
        }
    }

    @Override
    protected void dob() {
        if (this.dvk) {
            assert (false);
            return;
        }
        assert (this.jjg != null);
        assert (this.GUID != null);
        if (this.jjg == null) {
            return;
        }
        int[] nArray = new int[]{1296, 1312, 9840, 1136, 11136};
        this.jih = this.MessageDelegator.kbu();
        dun dun2 = new dun();
        dun2.setGUID(this.jih);
        dun2.bdd(this.GUID);
        dun2.abi(nArray);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, this.jjg);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
    }
}

