// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public abstract class gea
extends esw {
    protected final hpi hgh;
    private boolean vP = false;
    private boolean hgi = false;

    public gea(hpi hpi2) {
        this.hgh = hpi2;
    }

    public abstract cmz hd();

    public final void bcl() {
        this.vP = true;
        if (this.hgi) {
            this.MessageDelegator.bv(this.GUID);
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.b((apm)sFMessageBase);
                break;
            }
            case 11034: {
                this.c((lpv)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, "SFSkillTargetManager", "receiveMessage() Unhandled message received: " + sFMessageBase.getClass().getName());
                assert (false);
                return;
            }
        }
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4865: {
                this.a((cfi)sFResponseBase);
                break;
            }
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            case 4867: {
                this.a((gtz)sFResponseBase);
                break;
            }
            default: {
                dkh.c(5, "SFTargetHarvester", "receiveResponse() Unhandled response received: " + sFResponseBase.getClass().getName());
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
        stringBuilder.append(this.vP);
        stringBuilder.append(" CanBeRemoved=");
        stringBuilder.append(this.hgi);
        stringBuilder.append(" CleanedUp=");
        stringBuilder.append(this.CleanedUp);
        return stringBuilder.toString();
    }

    protected final int a(float[] fArray, SFGUID[] sFGUIDArray, SFGUID[] sFGUIDArray2, int[] nArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n2 = -1;
        float f2 = 100000.0f;
        int n3 = fArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!(fArray[i2] < f2) || this.e(sFGUIDArray[i2], sFGUIDArray2[i2], nArray[i2])) continue;
            n2 = i2;
            f2 = fArray[i2];
        }
        return n2;
    }

    protected void a(cfi cfi2) {
    }

    protected void handleLineContainmentResponse(bpi bpi2) {
    }

    protected abstract void z(SFGUID var1);

    protected void b(apm apm2) {
    }

    protected void a(gtz gtz2) {
    }

    protected final boolean bcm() {
        if (!this.hgh.bub().bWI().KL()) {
            return false;
        }
        return this.hgh.bub().bWI().aup().pr(10352);
    }

    protected final void a(lrp[] lrpArray) {
        if (this.vP) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        this.hd().ahQ().a(lrpArray);
        this.hgi = true;
    }

    protected final void bcn() {
        if (this.vP) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        this.hd().ahQ().hN(this.hd().BO());
        this.hgi = true;
    }

    protected final void hN(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, sFGUID);
        ggn2.mP(true);
        ggn2.wb(1);
        this.MessageDelegator.w(ggn2);
    }

    protected final boolean e(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        dhv dhv2;
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.vP) {
            return true;
        }
        if (n2 <= 0) {
            return true;
        }
        if (sFGUID2.equals(bvd.cVR)) {
            return false;
        }
        if (hip.bqA() && !hip.zl(sFGUID2.getNodeID())) {
            return true;
        }
        drx drx2 = this.hgh.bub().bWI();
        if (drx2.bu() == null) {
            return true;
        }
        if (sFGUID2.equals(drx2.bu().getGUID())) {
            return true;
        }
        return drx2 instanceof knc && (dhv2 = ((knc)drx2).cde()).QD() != null && dhv2.QD().equals(sFGUID2);
    }

    protected final void bco() {
        if (this.vP) {
            this.bcn();
            return;
        }
        lrp lrp2 = new lrp();
        lrp2.aau = this.hgh.bub().bWI().getGUID();
        lrp2.bp = this.hgh.bub().bWI().bu().getGUID();
        lrp2.ResourceType = this.hgh.bub().bWI().br();
        lrp2.brV = this.hgh.bub().bWI().bu().getPosition();
        lrp2.bcp = 1.0f;
        lrp2.IV = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
        lrp2.hQ = this.hd().BO();
        cmz cmz2 = this.hd();
        this.a(new lrp[]{lrp2});
    }

    private void c(lpv lpv2) {
        dkh.c(5, "SFTargetHarvester", "handleMessageSendingErrorMessage() " + lpv2);
        this.z(lpv2.lqR);
    }
}

