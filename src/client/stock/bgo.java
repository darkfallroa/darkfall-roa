// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class bgo
extends bgn {
    private boolean jjj;
    private double jjk;

    public bgo(SFGUID sFGUID, SFGUID sFGUID2) {
        this(sFGUID, sFGUID2, SFResourceConstants.uen);
    }

    public bgo(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        super(sFGUID, sFGUID2, n, true);
    }

    @Override
    public void initialize() {
        this.dob();
        super.initialize();
    }

    public double getStartTime() {
        return this.jjk;
    }

    public void setStartTime(double d) {
        this.jjk = d;
    }

    public SFRaceAlliance unk() {
        if (this.fxw != null && this.fxw != SFRaceAlliance.UNKNOWN) {
            return this.fxw;
        }
        return SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aar(this.getResourceType()));
    }

    public boolean wht() {
        return this.clum == null || this.clum != false;
    }

    public boolean whu() {
        return this.jjc != null && this.jjc != false;
    }

    public void dnz() {
        if (!this.dvk) {
            nhv.acv("SFGlyphAttacker", "startWiretappingPosition() not wiretapped.");
            return;
        }
        if (this.jjj) {
            return;
        }
        hfx hfx2 = (hfx)this.MessageDelegator.aap(8198, this.GUID, this.jjg);
        hfx2.jih = this.jih;
        hfx2.afnn = 1;
        hfx2.AttributeType = 1488;
        this.MessageDelegator.abd(hfx2);
        this.jjj = true;
    }

    public void doa() {
        if (!this.dvk) {
            return;
        }
        if (!this.jjj) {
            return;
        }
        hfx hfx2 = (hfx)this.MessageDelegator.aap(8198, this.GUID, this.jjg);
        hfx2.jih = this.jih;
        hfx2.afnn = 2;
        hfx2.AttributeType = 1488;
        this.MessageDelegator.abd(hfx2);
        this.jjj = false;
    }

    public boolean unl() {
        return this.jjj;
    }

    @Override
    protected int[] unj() {
        return new int[]{2, 5, 6, 7, 9};
    }

    @Override
    protected void aaa(fme fme2) {
        bse bse2 = fme2.ahsd;
        if (bse2 == null) {
            nhv.acv("SFGlyphAttacker", "handleEventOccurredMessage() event == null");
            return;
        }
        boolean bl = true;
        switch (bse2.Type) {
            case 2: 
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
                nhv.acv("SFGlyphAttacker", "Wrong event received.");
            }
        }
        if (!bl) {
            this.aab(new bfq(this.jjb, this.jjc, this.jje, this.izn, this.jjh, this.izq));
        } else {
            this.aab(new bft(true, this.jje, this.izn));
        }
    }

    @Override
    protected void dob() {
        if (this.dvk) {
            nhv.acv("SFGlyphAttacker", "wiretapTarget() target is already wiretapped.");
            return;
        }
        if (this.jjg == null) {
            return;
        }
        int[] nArray = new int[]{1296, 1312, 9840, 11120, 1136, 11136};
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

