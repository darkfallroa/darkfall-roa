// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class bnh
extends esw {
    public static final int cFt = 1;
    public static final int cFu = 2;
    protected cxa cFv = null;
    protected gkl cFw = null;
    protected int State = 0;
    protected boolean cFx = false;
    protected boolean cFy = false;

    public final void a(cxa cxa2) {
        this.cFv = cxa2;
    }

    public final gkl Ta() {
        return this.cFw;
    }

    public final void a(gkl gkl2) {
        this.cFw = gkl2;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        this.cFy = false;
        if (this.State == 2) {
            this.vx();
        } else {
            this.vw();
        }
    }

    @Override
    public final void initialize() {
        assert (this.cFv != null);
        assert (this.cFw != null);
        super.initialize();
        this.State = 1;
        this.cFx = this.cFw.bfj();
        this.vy();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.c((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final String toString() {
        assert (this.cFw != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(this.cFw.bfi());
        stringBuilder.append("' GUID=");
        stringBuilder.append(this.GUID);
        return stringBuilder.toString();
    }

    protected abstract void vw();

    protected abstract void vx();

    protected final jot[] a(ng ng2, boolean bl2) {
        ArrayList arrayList = kvs.cgy();
        this.a(ng2, bl2, arrayList);
        return arrayList.toArray(new jot[arrayList.size()]);
    }

    protected void a(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        this.cFv.b(this, this.cFw);
    }

    protected abstract void vy();

    protected final void a(SFGUID sFGUID, hnk hnk2) {
        assert (sFGUID != null);
        assert (hnk2.GUID != null);
        assert (hnk2.rZ != null);
        assert (hnk2.GU >= 0);
        if (hyk.iFV && this.cFy) {
            this.c(7984, sFGUID);
            return;
        }
        lbn lbn2 = (lbn)this.MessageDelegator.a(7984, this.GUID, sFGUID);
        lbn2.jse = true;
        lbn2.Mb = hnk2.GUID;
        lbn2.ahZ = hnk2.rZ;
        lbn2.GU = hnk2.GU;
        this.MessageDelegator.w(lbn2);
    }

    protected final void a(SFGUID sFGUID, lm lm2, int n2) {
        assert (sFGUID != null);
        assert (lm2 != null);
        assert (lm2.GUID != null);
        assert (lm2.rZ != null);
        assert (n2 != 0);
        if (hyk.iFV && this.cFy) {
            this.c(7939, sFGUID);
            return;
        }
        fhe fhe2 = (fhe)this.MessageDelegator.a(7939, this.GUID, sFGUID);
        fhe2.jse = true;
        fhe2.Mb = lm2.GUID;
        fhe2.ahZ = lm2.rZ;
        fhe2.gcq = n2;
        this.MessageDelegator.w(fhe2);
    }

    protected final void a(SFGUID sFGUID, ft ft2) {
        assert (sFGUID != null);
        assert (ft2 != null);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, sFGUID.getOSGUID());
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = sFGUID;
        itz2.ctM = new ft[]{ft2};
        itz2.jhq = true;
        this.MessageDelegator.w(itz2);
    }

    protected final void a(SFGUID sFGUID, lm lm2) {
        assert (sFGUID != null);
        assert (lm2 != null);
        this.a(sFGUID, new SFGUID[]{lm2.GUID}, new ajo[]{lm2.rZ});
    }

    protected final void a(SFGUID sFGUID, SFGUID[] sFGUIDArray, ajo[] ajoArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (ajoArray != null);
        fnm fnm2 = (fnm)this.MessageDelegator.a(7952, this.GUID, sFGUID);
        fnm2.ie = sFGUIDArray;
        fnm2.eJx = ajoArray;
        this.MessageDelegator.w(fnm2);
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, int n2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (sFGUID4 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7973, sFGUID);
            return;
        }
        dao dao2 = (dao)this.MessageDelegator.a(7973, this.GUID, sFGUID);
        dao2.jse = true;
        dao2.dZf = sFGUID2;
        dao2.dZi = sFGUID3;
        dao2.Mb = sFGUID4;
        dao2.GU = n2;
        this.MessageDelegator.w(dao2);
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2, jyq jyq2) {
        ng ng2 = new ng();
        ng2.GT = jyq2;
        this.a(sFGUID, sFGUID2, new ng[]{ng2});
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2, ng[] ngArray) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (ngArray != null);
        if (hyk.iFV && this.cFy) {
            this.c(7974, sFGUID);
            return;
        }
        ikh ikh2 = (ikh)this.MessageDelegator.a(7974, this.GUID, sFGUID);
        ikh2.jse = true;
        ikh2.Mc = sFGUID2;
        ikh2.gZk = ngArray;
        this.MessageDelegator.w(ikh2);
    }

    protected final void a(SFGUID sFGUID, int n2, ban ban2, boolean bl2) {
        assert (sFGUID != null);
        assert (ban2 != null);
        if (hyk.iFV && this.cFy) {
            this.b(n2, 7953, sFGUID);
            return;
        }
        gyo gyo2 = (gyo)this.MessageDelegator.a(7953, this.GUID, sFGUID);
        gyo2.jse = true;
        gyo2.bu = n2;
        gyo2.Mb = ban2.GUID;
        gyo2.ahZ = ban2.rZ;
        gyo2.hNM = ban2.jW;
        gyo2.hNN = bl2;
        this.MessageDelegator.w(gyo2);
    }

    protected final void a(SFGUID sFGUID, bio bio2, int n2, boolean bl2) {
        assert (sFGUID != null);
        assert (bio2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7953, sFGUID);
            return;
        }
        gyo gyo2 = (gyo)this.MessageDelegator.a(7953, this.GUID, sFGUID);
        gyo2.jse = true;
        gyo2.Mb = bio2.GUID;
        gyo2.ahZ = bio2.rZ;
        gyo2.hNM = n2;
        gyo2.hNN = bl2;
        this.MessageDelegator.w(gyo2);
    }

    protected final void a(SFGUID sFGUID, ban ban2) {
        assert (sFGUID != null);
        assert (ban2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7995, sFGUID);
            return;
        }
        cks cks2 = (cks)this.MessageDelegator.a(7995, this.GUID, sFGUID);
        cks2.Mb = ban2.GUID;
        cks2.ahZ = ban2.rZ;
        cks2.dHQ = ban2.jW;
        this.MessageDelegator.w(cks2);
    }

    protected final void a(SFGUID sFGUID, lm lm2, lm lm3) {
        assert (sFGUID != null);
        assert (lm2 != null);
        assert (lm3 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7990, sFGUID);
            return;
        }
        ers ers2 = (ers)this.MessageDelegator.a(7990, this.GUID, sFGUID);
        ers2.jse = true;
        ers2.fzc = lm2.GUID;
        ers2.fzd = lm2.rZ;
        ers2.Mb = lm3.GUID;
        ers2.ahZ = lm3.rZ;
        this.MessageDelegator.w(ers2);
    }

    protected final void a(SFGUID sFGUID, buk buk2, lm lm2) {
        assert (sFGUID != null);
        assert (buk2 != null);
        assert (lm2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7966, sFGUID);
            return;
        }
        gnb gnb2 = (gnb)this.MessageDelegator.a(7966, this.GUID, sFGUID);
        gnb2.jse = true;
        gnb2.huo = buk2;
        gnb2.Mb = lm2.GUID;
        gnb2.ahZ = lm2.rZ;
        this.MessageDelegator.w(gnb2);
    }

    protected final void dv(SFGUID sFGUID) {
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
        this.MessageDelegator.w(aon2);
    }

    protected final void a(SFGUID sFGUID, lm lm2, boolean bl2, boolean bl3) {
        this.a(sFGUID, lm2, bl2, false, bl3, false);
    }

    protected final void a(SFGUID sFGUID, lm lm2, boolean bl2, boolean bl3, boolean bl4) {
        this.a(sFGUID, lm2, bl2, bl3, bl4, false);
    }

    protected final void a(SFGUID sFGUID, lm lm2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        assert (sFGUID != null);
        assert (lm2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7940, sFGUID);
            return;
        }
        acy acy2 = (acy)this.MessageDelegator.a(7940, this.GUID, sFGUID);
        acy2.jse = true;
        acy2.Mb = lm2.GUID;
        acy2.ahZ = lm2.rZ;
        acy2.aia = bl2;
        acy2.aib = bl3;
        acy2.aic = bl4;
        acy2.aid = bl5;
        this.MessageDelegator.w(acy2);
    }

    protected final void d(SFGUID sFGUID, int n2, int n3) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (n3 > 0);
        if (hyk.iFV && this.cFy) {
            this.c(7993, sFGUID);
            return;
        }
        knv knv2 = (knv)this.MessageDelegator.a(7993, this.GUID, sFGUID);
        knv2.jse = true;
        knv2.ResourceType = n2;
        knv2.jW = n3;
        knv2.Mc = null;
        this.MessageDelegator.w(knv2);
    }

    protected final void a(SFGUID sFGUID, int n2, int n3, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (n3 > 0);
        assert (sFGUID2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7993, sFGUID);
            return;
        }
        knv knv2 = (knv)this.MessageDelegator.a(7993, this.GUID, sFGUID);
        knv2.jse = true;
        knv2.ResourceType = n2;
        knv2.jW = n3;
        knv2.Mc = sFGUID2;
        this.MessageDelegator.w(knv2);
    }

    protected final void a(int n2, SFGUID sFGUID, SFGUID sFGUID2, int n3) {
        assert (n2 > 0);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.jse = true;
        gzg2.ResourceType = n2;
        gzg2.aJF = 1;
        gzg2.UG = sFGUID == null ? this.GUID.getOSGUID() : sFGUID;
        gzg2.mG = sFGUID2;
        gzg2.jW = n3;
        this.MessageDelegator.w(gzg2);
    }

    protected final void a(SFGUID sFGUID, dyw dyw2, lm lm2) {
        assert (sFGUID != null);
        assert (dyw2 != null);
        assert (lm2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7991, sFGUID);
            return;
        }
        gnn gnn2 = (gnn)this.MessageDelegator.a(7991, this.GUID, sFGUID);
        gnn2.jse = true;
        gnn2.hvf = dyw2.GUID;
        gnn2.hvg = dyw2.rZ;
        gnn2.eKO = dyw2.eKO;
        gnn2.Mb = lm2.GUID;
        gnn2.ahZ = lm2.rZ;
        this.MessageDelegator.w(gnn2);
    }

    protected final void a(SFGUID sFGUID, lrw lrw2, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (sFGUID != null);
        assert (lrw2 != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7992, sFGUID);
            return;
        }
        fah fah2 = (fah)this.MessageDelegator.a(7992, this.GUID, sFGUID);
        fah2.jse = true;
        fah2.Mb = lrw2.GUID;
        fah2.ahZ = lrw2.rZ;
        fah2.Mc = sFGUID2;
        fah2.fTy = sFGUID3;
        fah2.eKO = lrw2.eKO;
        fah2.fTz = lrw2.GU;
        this.MessageDelegator.w(fah2);
    }

    protected final void a(SFGUID sFGUID, dyw dyw2, boolean bl2) {
        this.a(sFGUID, dyw2, bl2, false);
    }

    protected final void a(SFGUID sFGUID, dyw dyw2, boolean bl2, boolean bl3) {
        assert (sFGUID != null);
        assert (dyw2 != null);
        if (hyk.iFV && this.cFy) {
            this.c(7967, sFGUID);
            return;
        }
        ggo ggo2 = (ggo)this.MessageDelegator.a(7967, this.GUID, sFGUID);
        ggo2.jse = true;
        ggo2.Mb = dyw2.GUID;
        ggo2.ahZ = dyw2.rZ;
        ggo2.eKO = dyw2.eKO;
        ggo2.hko = bl2;
        ggo2.hkp = bl3;
        this.MessageDelegator.w(ggo2);
    }

    protected final void a(SFGUID sFGUID, jot[] jotArray) {
        assert (sFGUID != null);
        assert (jotArray != null);
        assert (jotArray.length > 0);
        aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.GUID, sFGUID);
        aaa2.abF = jotArray;
        this.MessageDelegator.w(aaa2);
    }

    private void a(ng ng2, boolean bl2, List list) {
        jot jot2 = ((buk)ng2.GT).dI(bl2);
        list.add(jot2);
        if (ng2 instanceof fbe) {
            fbe fbe2 = (fbe)ng2;
            if (fbe2.fUk == null) {
                return;
            }
            int n2 = fbe2.fUk.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a(fbe2.fUk[i2], bl2, list);
            }
        }
    }

    private void c(lpv lpv2) {
        dkh.c(5, "SFTransactionPerformer", "handleMessageSendingErrorMessage() Failed to deliver a message with MessagType=" + lpv2.lqO);
        dkh.c(5, "SFTransactionPerformer", "handleMessageSendingErrorMessage() FromGUID=" + lpv2.lqQ + " ToGUID=" + lpv2.lqR);
        dkh.c(5, "SFTransactionPerformer", "handleMessageSendingErrorMessage() TransactionObject " + this.GUID + " is in state " + this.State);
        this.a(lpv2.lqP, lpv2.lqO, lpv2.lqQ, lpv2.lqR);
    }

    private void c(int n2, SFGUID sFGUID) {
        this.b(-1, n2, sFGUID);
    }

    private void b(int n2, int n3, SFGUID sFGUID) {
        lpv lpv2 = (lpv)this.MessageDelegator.a(11034, this.GUID, this.GUID);
        lpv2.aXI = 1;
        lpv2.lqP = n2;
        lpv2.lqO = n3;
        lpv2.lqQ = this.GUID;
        lpv2.lqR = sFGUID;
        this.MessageDelegator.w(lpv2);
    }
}

