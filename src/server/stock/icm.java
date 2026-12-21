// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class icm
extends dun {
    protected boolean iKk = false;
    private boolean iKl = false;
    private static final float iKm = 20.0f;
    private static final float iKn = 20.0f;
    private static final int iKo = 10;
    private SFGUID fWH = null;
    private SFVector3 cuh = null;
    private String cug = null;
    private SFVector3 fWI = null;
    private int aJU = -1;
    private boolean cui = false;
    private SFVector3 cmy = null;
    private static final int iKp = 1;
    private static final int iKq = 2;
    private static final int iKr = 3;
    private eto iKs = null;
    private ikk iKt = null;
    private ded iKu = null;
    private ifw iKv = null;
    private igf dMV = null;
    private static final int exN = 1;
    private static final int exO = 2;

    public icm(jis jis2) {
        super(jis2);
    }

    public boolean bBm() {
        return this.fWH != null && !this.cui;
    }

    public boolean bBn() {
        return this.fWH != null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.b((apm)sFMessageBase);
                break;
            }
            case 11034: {
                this.c((lpv)sFMessageBase);
                break;
            }
            case 23815: {
                this.a((fcu)sFMessageBase);
                break;
            }
            case 23819: {
                this.a((lis)sFMessageBase);
                break;
            }
            case 23822: {
                this.a((ekh)sFMessageBase);
                break;
            }
            case 23824: {
                this.a((bbc)sFMessageBase);
                break;
            }
            case 23836: {
                this.a((ffw)sFMessageBase);
                break;
            }
            case 23835: {
                this.a((ifw)sFMessageBase);
                break;
            }
            case 23833: {
                this.a((ioj)sFMessageBase);
                break;
            }
            case 23832: {
                this.a((lrk)sFMessageBase);
                break;
            }
            case 23839: {
                this.a((ixz)sFMessageBase);
                break;
            }
            case 23841: {
                this.a((ded)sFMessageBase);
                break;
            }
            case 23842: {
                this.a((fjq)sFMessageBase);
                break;
            }
            case 23827: {
                this.a((dft)sFMessageBase);
                break;
            }
            case 23828: {
                this.a((bai)sFMessageBase);
                break;
            }
            case 23816: {
                this.a((iqy)sFMessageBase);
                break;
            }
            case 22788: {
                this.a((fnn)sFMessageBase);
                break;
            }
            case 23846: {
                this.a((bby)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void s(SFVector3 sFVector3, jei jei2) {
        if (this.gT.IM()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_OWN_HOUSE, new hbe[]{null});
            return;
        }
        if (this.bBm()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_OWN, new hbe[]{null});
            return;
        }
        if (this.iKk) {
            return;
        }
        this.iKk = true;
        this.t(sFVector3, jei2);
    }

    public void h(int n2, SFVector3 sFVector3) {
        if (this.gT.bQL()) {
            return;
        }
        if (!this.bBm()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_DOES_NOT_OWN, new hbe[]{null});
            return;
        }
        if (this.iKl) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_CURRENTLY_UPGRADING, new hbe[]{null});
            return;
        }
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.subtract(this.cuh);
        float f2 = sFVector32.length();
        if (f2 > 20.0f) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_TOO_FAR_AWAY_FOR_UPGRADE, new hbe[]{null});
            return;
        }
        assert (this.fWH != null);
        this.iKl = true;
        hgc hgc2 = (hgc)this.MessageDelegator.a(23818, this.getGUID(), this.fWH);
        hgc2.hWL = n2;
        hgc2.ano = this.gT.uD();
        hgc2.jse = true;
        hgc2.mD = this.gT.getGUID();
        hgc2.j(10);
        this.MessageDelegator.w(hgc2);
    }

    private void a(lis lis2) {
        this.iKl = false;
        switch (lis2.cW) {
            case 0: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UNKNOWN_ERROR, new hbe[]{null});
                break;
            }
            case 7: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UPGRADE_ALREADY_IN_PROCESS, new hbe[]{null});
                break;
            }
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_COULD_NOT_GET_REQUIRED_BUILDABLE, new hbe[]{null});
                break;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SAME_UPGRADE_EXISTS, new hbe[]{null});
                break;
            }
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UPGRADE_NOT_AVAILABLE, new hbe[]{null});
                break;
            }
            case 4: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_NOT_OWNER, new hbe[]{null});
                break;
            }
            case 5: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PRE_REQS_NOT_SATISFIED, new hbe[]{null});
                break;
            }
            case 6: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_NOT_ACCEPT_REPLACEMENT, new hbe[]{null});
                break;
            }
            case 8: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UPGRADE_SUCCESSFULLY_INSTALLED, new hbe[]{null});
                break;
            }
            default: {
                assert (false) : "Unknown result";
                break;
            }
        }
    }

    private void t(SFVector3 sFVector3, jei jei2) {
        this.cmy = sFVector3;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector33 = jei.a(jei2, sFVector32);
        sFVector33.normalize();
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(sFVector33);
        dho2.setLength(20.0f);
        this.MessageDelegator.a(dho2);
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (this.cmy == null) {
            this.iKk = false;
            return;
        }
        float f2 = Float.MAX_VALUE;
        int n2 = -1;
        if (bpi2.ResourceTypes != null && bpi2.ResourceTypes.length > 0) {
            for (int i2 = 0; i2 < bpi2.ResourceTypes.length; ++i2) {
                float f3;
                if (!hsj.bvJ().isDescendant(bpi2.ResourceTypes[i2], lft.lfC) || SFGUID.RESERVED_GUID.equals(bpi2.cKq[i2]) || hip.bqA() && !hip.zl(bpi2.cKq[i2].getNodeID()) || !((f3 = bpi2.cKr[i2]) < f2)) continue;
                f2 = f3;
                n2 = i2;
            }
        }
        if (n2 < 0) {
            this.iKk = false;
            return;
        }
        if (bpi2.cKq == null || bpi2.cKq.length <= n2 || bpi2.cKq[n2] == null) {
            this.iKk = false;
            return;
        }
        this.hN(bpi2.cKq[n2]);
    }

    private final void hN(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, sFGUID);
        ggn2.mP(true);
        ggn2.wb(1);
        this.MessageDelegator.w(ggn2);
    }

    private void b(apm apm2) {
        if (apm2.aau == null) {
            this.iKk = false;
            return;
        }
        iiw iiw2 = (iiw)this.MessageDelegator.a(23814, this.getGUID(), apm2.aau);
        iiw2.mD = this.gT.getGUID();
        iiw2.kV = this.gT.us();
        iiw2.kW = this.gT.ut();
        iiw2.jse = true;
        this.MessageDelegator.w(iiw2);
    }

    private void a(fcu fcu2) {
        this.iKk = false;
        switch (fcu2.cW) {
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NO_DEED_IN_BACKPACK, new hbe[]{null});
                break;
            }
            case 2: 
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_ALREDY_CLAIMED, new hbe[]{null});
                break;
            }
            case 0: 
            case 4: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UNKNOWN_ERROR, new hbe[]{null});
                break;
            }
            case 5: {
                this.b(fcu2);
                break;
            }
            default: {
                assert (false) : "Update code for error handling";
                break;
            }
        }
    }

    private void b(fcu fcu2) {
        assert (fcu2.fWH != null);
        assert (fcu2.cuh != null);
        assert (fcu2.fWI != null);
        assert (fcu2.aJU > 0);
        if (this.fWH != null) {
            assert (this.cui);
            ifw ifw2 = (ifw)this.MessageDelegator.a(23835, this.getGUID(), this.fWH);
            ifw2.gkX = this.gT.getGUID();
            ifw2.j(1);
            this.MessageDelegator.w(ifw2);
        }
        this.fWH = fcu2.fWH;
        this.co(fcu2.cuh);
        this.fWI = fcu2.fWI;
        this.aJU = fcu2.aJU;
        this.cui = false;
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_CLAIM_SUCCESSFUL, new hbe[]{null});
        this.bBt();
    }

    private void c(lpv lpv2) {
        this.iKk = false;
        this.iKl = false;
    }

    private void a(ekh ekh2) {
        if (!this.bBn()) {
            return;
        }
        if (ekh2.bso == null) {
            return;
        }
        if (!ekh2.bso.equals(this.fWH)) {
            return;
        }
        ekh2.hD(this.fWH);
        ekh2.l(this.gT.getGUID());
        this.MessageDelegator.w(ekh2);
    }

    public void jI(SFGUID sFGUID) {
        guu guu2 = (guu)this.MessageDelegator.a(23823, this.getGUID(), sFGUID);
        guu2.kV = this.gT.us();
        guu2.kW = this.gT.ut();
        guu2.mD = this.gT.getGUID();
        this.MessageDelegator.w(guu2);
    }

    private void a(bbc bbc2) {
        switch (bbc2.cW) {
            case 5: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_PLAYER_OWNED, new hbe[]{null});
                break;
            }
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NO_TAX_TO_PAY, new hbe[]{null});
                break;
            }
            case 4: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_HOT_A_HOUSE, new hbe[]{null});
                break;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_ENOUGH_GOLD_IN_BACKPACK, new fsj(Integer.toString(bbc2.Amount)));
                break;
            }
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAXES_PAID_OK, new fsj(Integer.toString(bbc2.Amount)));
                break;
            }
        }
    }

    public void jJ(SFGUID sFGUID) {
        if (!this.bBm()) {
            return;
        }
        if (this.iKt == null) {
            this.iKt = new ikk(this);
            this.iKt.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.iKt);
        }
        this.iKt.jJ(sFGUID);
    }

    public void go(SFGUID sFGUID) {
        if (!this.bBm()) {
            return;
        }
        if (this.iKs == null) {
            this.iKs = new eto(this);
            this.iKs.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.iKs);
        }
        this.iKs.go(sFGUID);
    }

    private void a(ffw ffw2) {
        if (ffw2.ac() == 1) {
            assert (ffw2.cW == 2);
            return;
        }
        if (ffw2.ac() == 2) {
            assert (ffw2.cW == 2);
            return;
        }
        if (ffw2.ac() == 3) {
            assert (this.iKv != null);
            ffw ffw3 = (ffw)this.MessageDelegator.a(23836, this.getGUID(), this.iKv.cC());
            this.MessageDelegator.a(this.iKv, ffw3);
            ffw3.cW = ffw2.cW;
            this.MessageDelegator.w(ffw3);
            if (ffw2.cW == 2) {
                this.bBo();
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_SUCCESSFULLY_LEFT, new hbe[]{null});
            }
            this.iKv = null;
        }
    }

    private void a(ifw ifw2) {
        if (this.iKv != null) {
            ffw ffw2 = (ffw)this.MessageDelegator.a(23836, this.getGUID(), ifw2.cC());
            this.MessageDelegator.a(ifw2, ffw2);
            ffw2.cW = 3;
            this.MessageDelegator.w(ffw2);
            return;
        }
        if (this.fWH == null) {
            ffw ffw3 = (ffw)this.MessageDelegator.a(23836, this.getGUID(), ifw2.cC());
            this.MessageDelegator.a(ifw2, ffw3);
            ffw3.cW = 1;
            this.MessageDelegator.w(ffw3);
            return;
        }
        if (!this.cui) {
            ffw ffw4 = (ffw)this.MessageDelegator.a(23836, this.getGUID(), ifw2.cC());
            this.MessageDelegator.a(ifw2, ffw4);
            ffw4.cW = 1;
            this.MessageDelegator.w(ffw4);
            return;
        }
        this.iKv = ifw2;
        ifw ifw3 = (ifw)this.MessageDelegator.a(23835, this.getGUID(), this.fWH);
        ifw3.gkX = this.gT.getGUID();
        ifw3.j(3);
        this.MessageDelegator.w(ifw3);
    }

    protected void jK(SFGUID sFGUID) {
        if (this.bBn()) {
            return;
        }
        if (this.iKk) {
            return;
        }
        fpb fpb2 = (fpb)this.MessageDelegator.a(23831, this.getGUID(), sFGUID);
        fpb2.gkY = this.gT.us();
        fpb2.gkZ = this.gT.ut();
        fpb2.gkX = this.gT.getGUID();
        this.MessageDelegator.w(fpb2);
    }

    private void a(ioj ioj2) {
        if (this.bBn() || this.iKk) {
            kwz kwz2 = (kwz)this.MessageDelegator.a(23834, this.getGUID(), ioj2.cC());
            this.MessageDelegator.a(ioj2, kwz2);
            kwz2.cW = 1;
            this.MessageDelegator.w(kwz2);
            return;
        }
        if (!this.gT.bQJ()) {
            kwz kwz3 = (kwz)this.MessageDelegator.a(23834, this.getGUID(), ioj2.cC());
            this.MessageDelegator.a(ioj2, kwz3);
            kwz3.cW = 2;
            this.MessageDelegator.w(kwz3);
            return;
        }
        if (this.iKt == null) {
            this.iKt = new ikk(this);
            this.iKt.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.iKt);
        }
        this.iKt.a(ioj2);
    }

    private void a(lrk lrk2) {
        if (lrk2.cW == 2) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_FULL, new hbe[]{null});
            return;
        }
        if (lrk2.cW == 3) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_OWNED, new hbe[]{null});
            return;
        }
        if (lrk2.cW == 4) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_ALREADY_A_TENANT, new hbe[]{null});
            return;
        }
        if (lrk2.cW != 1) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UNKNOWN_ERROR, new hbe[]{null});
            return;
        }
        assert (lrk2.fWH != null);
        assert (lrk2.cuh != null);
        assert (lrk2.aJU > 0);
        assert (lrk2.fWI != null);
        if (this.bBn()) {
            assert (false);
            ifw ifw2 = (ifw)this.MessageDelegator.a(23835, this.getGUID(), lrk2.fWH);
            ifw2.gkX = this.gT.getGUID();
            ifw2.j(2);
            this.MessageDelegator.w(ifw2);
            return;
        }
        this.fWH = lrk2.fWH;
        this.co(lrk2.cuh);
        this.fWI = lrk2.fWI;
        this.aJU = lrk2.aJU;
        this.cui = true;
        this.bBt();
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SUCCESSFULLY_BECAME_A_TENANT, new fsj(this.cug));
    }

    private void a(ixz ixz2) {
        bik bik2 = (bik)this.MessageDelegator.a(23840, this.gT.getGUID(), ixz2.cC());
        this.MessageDelegator.a(ixz2, bik2);
        bik2.bso = this.fWH;
        bik2.cuh = this.cuh;
        bik2.cug = this.cug;
        bik2.aJU = this.aJU;
        bik2.cui = this.cui;
        bik2.kV = this.gT.us();
        bik2.kW = this.gT.ut();
        this.MessageDelegator.w(bik2);
    }

    private void a(ded ded2) {
        if (this.bBm() || this.iKk) {
            if (this.iKk) {
                // empty if block
            }
            fjq fjq2 = (fjq)this.MessageDelegator.a(23842, this.getGUID(), ded2.cC());
            this.MessageDelegator.a(ded2, fjq2);
            fjq2.cW = 1;
            this.MessageDelegator.w(fjq2);
            return;
        }
        if (this.gT.IM()) {
            fjq fjq3 = (fjq)this.MessageDelegator.a(23842, this.getGUID(), ded2.cC());
            this.MessageDelegator.a(ded2, fjq3);
            fjq3.cW = 4;
            this.MessageDelegator.w(fjq3);
            return;
        }
        this.iKk = true;
        this.iKu = ded2;
        ded ded3 = (ded)this.MessageDelegator.a(23841, this.getGUID(), ded2.bso);
        ded3.bso = ded2.bso;
        ded3.eph = ded2.eph;
        ded3.epj = this.gT.us();
        ded3.epk = this.gT.ut();
        ded3.epi = this.gT.getGUID();
        this.MessageDelegator.w(ded3);
    }

    private void a(fjq fjq2) {
        assert (this.iKu != null);
        this.MessageDelegator.a(this.iKu, fjq2);
        fjq2.hD(this.iKu.cC());
        this.MessageDelegator.w(fjq2);
        this.iKu = null;
        this.iKk = false;
        if (fjq2.cW != 5) {
            return;
        }
        if (this.fWH != null && !this.fWH.equals(fjq2.fWH)) {
            assert (this.cui);
            ifw ifw2 = (ifw)this.MessageDelegator.a(23835, this.getGUID(), this.fWH);
            ifw2.gkX = this.gT.getGUID();
            ifw2.j(1);
            this.MessageDelegator.w(ifw2);
        }
        this.fWH = fjq2.fWH;
        this.co(fjq2.cuh);
        this.fWI = fjq2.fWI;
        this.aJU = fjq2.aJU;
        this.cui = false;
        this.bBt();
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SUCCESSFUL_PLAYER_TRANSFER, new fsj(this.cug));
    }

    private void a(dft dft2) {
        assert (this.bBm());
        assert (this.fWH.equals(dft2.bso));
        if (this.cug == null) {
            this.cug = "Unknown";
        }
        switch (dft2.LZ) {
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_LOST_DUE_TO_NO_TAX_PAYMENT, new fsj(this.cug));
                break;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_LOST_DUE_TO_TRANSFER, new fsj(this.cug));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.bBo();
    }

    private void a(bai bai2) {
        assert (this.cui);
        assert (this.bBn());
        if (this.cug == null) {
            this.cug = "Unknown";
        }
        switch (bai2.LZ) {
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_NO_TAX_PAYMENT, new fsj(this.cug));
                break;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_TRANSFER, new fsj(this.cug));
                break;
            }
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_KICKED_BY_PLAYER, new fsj(this.cug));
                break;
            }
            case 4: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_UPGRADE_REMOVED, new fsj(this.cug));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.bBo();
    }

    private void a(iqy iqy2) {
        lwn lwn2 = (lwn)this.MessageDelegator.a(23817, this.getGUID(), iqy2.cC());
        this.MessageDelegator.a(iqy2, lwn2);
        lwn2.kV = this.gT.us();
        lwn2.kW = this.gT.ut();
        lwn2.mD = this.gT.getGUID();
        if (!iqy2.jeg) {
            if (this.bBm()) {
                lwn2.cW = 2;
                this.MessageDelegator.w(lwn2);
                return;
            }
            if (this.fWH != null) {
                assert (false) : "Already owning a house?";
                assert (this.cui);
                ifw ifw2 = (ifw)this.MessageDelegator.a(23835, this.getGUID(), this.fWH);
                ifw2.gkX = this.gT.getGUID();
                ifw2.j(1);
                this.MessageDelegator.w(ifw2);
            }
            this.fWH = iqy2.fWH;
            this.co(iqy2.cuh);
            this.fWI = iqy2.fWI;
            this.aJU = iqy2.aJU;
            this.cui = false;
            lwn2.cW = 1;
            this.MessageDelegator.w(lwn2);
        } else {
            if (this.bBm()) {
                lwn2.cW = 2;
                this.MessageDelegator.w(lwn2);
                return;
            }
            if (this.fWH != null) {
                assert (false) : "Already a tenant";
                assert (this.cui);
                lwn2.cW = 3;
                this.MessageDelegator.w(lwn2);
                return;
            }
            this.fWH = iqy2.fWH;
            this.co(iqy2.cuh);
            this.fWI = iqy2.fWI;
            this.aJU = iqy2.aJU;
            this.cui = true;
            lwn2.cW = 1;
            this.MessageDelegator.w(lwn2);
        }
    }

    private void bBo() {
        this.fWH = null;
        this.co(null);
        this.fWI = null;
        this.aJU = -1;
        this.cui = false;
        this.arP();
    }

    public final SFVector3 bBp() {
        return this.fWI;
    }

    public final void cn(SFVector3 sFVector3) {
        this.fWI = sFVector3;
    }

    public final SFGUID bBq() {
        return this.fWH;
    }

    public final SFVector3 bBr() {
        return this.cuh;
    }

    public final void co(SFVector3 sFVector3) {
        this.cuh = sFVector3;
        if (this.cuh != null) {
            o o2 = hip.bX(this.cuh);
            this.cug = hip.i(o2);
            this.cug = (String)hsj.bwC().get(this.cug.toLowerCase());
        }
    }

    public final String bBs() {
        return this.cug;
    }

    private void bBt() {
        if (!this.gT.bQJ()) {
            return;
        }
        if (this.fWH == null || this.cuh == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        this.arP();
        assert (this.MessageDelegator != null) : "MessageDelegator is null!. GUID = " + this.GUID;
        assert (this.gT != null);
        cfw cfw2 = (cfw)this.MessageDelegator.a(22785, this.getGUID(), this.gT.getGUID());
        cfw2.Position = this.cuh;
        cfw2.bD = this.cug;
        cfw2.ResourceType = lft.lfV;
        cfw2.dCB = false;
        cfw2.bu = 1;
        this.gT.receiveMessage(cfw2);
    }

    private void arP() {
        if (this.dMV == null) {
            return;
        }
        fky fky2 = (fky)this.MessageDelegator.a(22786, this.getGUID(), this.gT.getGUID());
        fky2.ggu = this.dMV.ID;
        fky2.bu = 2;
        this.gT.receiveMessage(fky2);
        this.dMV = null;
    }

    private void a(fnn fnn2) {
        if (fnn2.ac() == 2) {
            if (fnn2.TQ != 3) {
                return;
            }
            return;
        }
        if (fnn2.ac() == 1) {
            this.arP();
            if (fnn2.TQ != 2) {
                assert (false);
                return;
            }
            if (fnn2.gjr == null) {
                dkh.c(5, "SFPlayerHousePersistenceInfo", "handleAnnotationResponseMessage() Annotations == null");
                assert (false);
                return;
            }
            if (fnn2.gjr.length != 1) {
                dkh.c(5, "SFPlayerHousePersistenceInfo", "handleAnnotationResponseMessage() Annotations.length != 1: " + fnn2.gjr.length);
                assert (false);
                return;
            }
            this.dMV = fnn2.gjr[0];
            return;
        }
        assert (false);
    }

    public void amR() {
        this.dMV = null;
    }

    public void amQ() {
        this.bBt();
    }

    private void bBu() {
    }

    public void aIt() {
        if (this.fWH == null) {
            this.bBu();
            return;
        }
        if (this.MessageDelegator == null) {
            this.bBu();
            return;
        }
        agb agb2 = (agb)this.MessageDelegator.a(23845, this.getGUID(), this.fWH);
        agb2.mD = this.gT.getGUID();
        this.MessageDelegator.w(agb2);
    }

    private void a(bby bby2) {
        switch (bby2.cW) {
            case 1: {
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
        }
        this.bBu();
    }
}

