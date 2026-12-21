// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public abstract class dlr
extends cgf {
    protected final dlo xmn;
    public dml xmo = null;
    private boolean siq = false;
    private boolean xmp = false;

    public dlr(dlo dlo2) {
        this.xmn = dlo2;
    }

    public abstract dly ixw();

    public final void ixx() {
        this.siq = true;
        if (this.xmp) {
            this.MessageDelegator.aoi(this.GUID);
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 11034: {
                this.aab((gxy)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, "SFSkillTargetManager", "receiveMessage() Unhandled message received: " + sFMessageBase.getClass().getName());
                assert (false);
                return;
            }
        }
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4865: {
                this.aaa((mrk)sFResponseBase);
                break;
            }
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            case 4867: {
                this.aaa((mrr)sFResponseBase);
                break;
            }
            default: {
                nhv.aav(5, "SFTargetHarvester", "receiveResponse() Unhandled response received: " + sFResponseBase.getClass().getName());
                assert (false);
                return;
            }
        }
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": AwaitingRemoval=");
        stringBuilder.append(this.siq);
        stringBuilder.append(" CanBeRemoved=");
        stringBuilder.append(this.xmp);
        stringBuilder.append(" CleanedUp=");
        stringBuilder.append(this.CleanedUp);
        return stringBuilder.toString();
    }

    protected final int aaa(float[] fArray, SFGUID[] sFGUIDArray, SFGUID[] sFGUIDArray2, int[] nArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n = -1;
        float f = 100000.0f;
        int n2 = fArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!(fArray[i] < f) || this.aah(sFGUIDArray[i], sFGUIDArray2[i], nArray[i])) continue;
            n = i;
            f = fArray[i];
        }
        return n;
    }

    protected void aaa(mrk mrk2) {
    }

    protected void handleLineContainmentResponse(mrn mrn2) {
    }

    protected abstract void baj(SFGUID var1);

    protected void aab(fcm fcm2) {
    }

    protected void aaa(erz erz2) {
    }

    protected void aaa(gdw gdw2) {
    }

    protected void aaa(mrr mrr2) {
    }

    protected final boolean ixy() {
        if (!this.xmn.ixu().isy().dpd()) {
            return false;
        }
        return this.xmn.ixu().isy().gvx().ada(10352);
    }

    protected final void aab(dog[] dogArray) {
        if (this.siq) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        this.ixw().iyk().aaa(dogArray);
        this.xmp = true;
    }

    protected final void ixz() {
        if (this.siq) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        this.ixw().iyk().can(this.ixw().iyj());
        this.xmp = true;
    }

    protected final void bbq(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.avf(true);
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
    }

    protected int bbr(SFGUID sFGUID) {
        if (sFGUID == null) {
            return 0;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            return 0;
        }
        if (sFObject instanceof cjc) {
            return ((cjc)sFObject).gba();
        }
        if (sFObject instanceof duw) {
            return ((duw)sFObject).getResourceType();
        }
        return 0;
    }

    protected final boolean aah(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        cub cub2;
        css css2;
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.siq) {
            return true;
        }
        int n2 = n;
        if (n2 <= 0 && (n2 = this.bbr(sFGUID2)) <= 0) {
            return true;
        }
        if (SFResourceConstants.egh(n2)) {
            return true;
        }
        if (sFGUID2.equals(net.boys)) {
            return false;
        }
        if (!SFDarkfallConfig.dwp(sFGUID2.getNodeID())) {
            if (SFResourceConstants.bqv(n2)) {
                return false;
            }
            if (SFDarkfallConfig.sah()) {
                return true;
            }
        }
        if ((css2 = this.xmn.ixu().isy()).gdz() == null) {
            return true;
        }
        if (sFGUID2.equals(css2.gdz().getGUID())) {
            return true;
        }
        return css2 instanceof cuu && (cub2 = ((cuu)css2).hfm()).hdn() != null && cub2.hdn().equals(sFGUID2);
    }

    protected final void iya() {
        if (this.siq) {
            this.ixz();
            return;
        }
        dog dog2 = new dog();
        dog2.nla = this.xmn.ixu().isy().getGUID();
        dog2.dho = this.xmn.ixu().isy().gdz().getGUID();
        dog2.ResourceType = this.xmn.ixu().isy().getResourceType();
        dog2.nev = this.xmn.ixu().isy().gdz().gav();
        dog2.paj = 1.0f;
        dog2.njz = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
        dog2.hjo = this.ixw().iyj();
        dly dly2 = this.ixw();
        this.aab(new dog[]{dog2});
    }

    private void aab(gxy gxy2) {
        nhv.aav(5, "SFTargetHarvester", "handleMessageSendingErrorMessage() " + String.valueOf(gxy2));
        this.baj(gxy2.akcl);
    }
}

