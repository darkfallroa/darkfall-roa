// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jqg
extends ebb {
    private Map izX = kvs.cgz();
    private Set jNW = kvs.cgA();
    private Map jNX = kvs.cgz();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24833: {
                this.a((hss)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 7190: {
                this.a((esm)sFMessageBase);
                break;
            }
            case 24849: {
                this.a((drb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(asf asf2) {
        clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
        this.MessageDelegator.a(asf2, clz2);
        clz2.jR = asf2.jR;
        if (!(asf2.aH instanceof gbz)) {
            dkh.c(5, "SFFortressSystemManagerServer", "handlePersistenceManagerApplyDataRequestMessage(): Storable is of wrong type: " + asf2.aH);
            clz2.fm = false;
            this.MessageDelegator.d(clz2);
            assert (false);
            return;
        }
        gbz gbz2 = (gbz)asf2.aH;
        iwu iwu2 = new iwu();
        au au2 = iwu2.oO(gbz2.hcY.FileName);
        if (au2 == null) {
            dkh.c(5, "SFFortressSystemManagerServer", "handlePersistenceManagerApplyDataRequestMessage(): Couldn't parse " + gbz2.hcY.FileName);
            clz2.fm = false;
            this.MessageDelegator.w(clz2);
            assert (false);
            return;
        }
        if (this.jNW.contains(au2.X())) {
            dkh.c(5, "SFFortressSystemManagerServer", "handlePersistenceManagerApplyDataRequestMessage(): Duplicate fortress " + au2.X());
            clz2.fm = false;
            this.MessageDelegator.w(clz2);
            assert (false);
            return;
        }
        jnz jnz2 = new jnz();
        jnz2.a(this);
        jnz2.ln(gbz2.hcY.jR);
        jnz2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(jnz2);
        this.izX.put(jnz2.getGUID(), jnz2);
        this.jNW.add(au2.X());
        jnz2.a(gbz2.hcY, au2.X());
        jnz2.a(au2);
        this.a(jnz2);
        clz2.fm = true;
        clz2.bT = jnz2.getGUID();
        this.MessageDelegator.d(clz2);
    }

    private void a(esm esm2) {
        SFGUID sFGUID = esm2.fzX;
        SFGUID sFGUID2 = esm2.aCu[0];
        gms gms2 = (gms)this.jNX.remove(sFGUID);
        if (gms2 == null) {
            dkh.c(5, "SFFortressSystemManagerServer", "handlePersistenceManagerGUIDAllocationResponseMessage(): No pending create request for " + sFGUID);
            assert (false);
            return;
        }
        au au2 = (au)gms2.fGI;
        hss hss2 = (hss)gms2.fGJ;
        jux jux2 = (jux)this.MessageDelegator.a(24834, this.getGUID(), hss2.cC());
        this.MessageDelegator.a(hss2, jux2);
        jux2.iyy = hss2.iyy;
        jux2.fm = true;
        this.MessageDelegator.w(jux2);
        jnz jnz2 = new jnz();
        jnz2.a(this);
        jnz2.ln(sFGUID2);
        jnz2.setGUID(sFGUID);
        this.MessageDelegator.a(jnz2);
        this.izX.put(jnz2.getGUID(), jnz2);
        jnz2.a(au2);
        this.a(jnz2);
    }

    private void a(hss hss2) {
        jux jux2 = (jux)this.MessageDelegator.a(24834, this.getGUID(), hss2.cC());
        this.MessageDelegator.a(hss2, jux2);
        jux2.iyy = hss2.iyy;
        assert (hss2.iyy != null);
        if (hss2.iyy == null) {
            dkh.c(5, "SFFortressSystemManagerServer", "handleFortressSystemCreateRequestMessage() FortressSystemFileName == null");
            jux2.fm = false;
            this.MessageDelegator.w(jux2);
            return;
        }
        iwu iwu2 = new iwu();
        au au2 = iwu2.oO(hss2.iyy);
        if (au2 == null) {
            assert (false);
            jux2.fm = false;
            this.MessageDelegator.w(jux2);
            return;
        }
        if (this.jNW.contains(au2.X())) {
            assert (false);
            jux2.fm = false;
            this.MessageDelegator.w(jux2);
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.aKl();
        this.jNX.put(sFGUID, new gms(au2, hss2));
        if (hip.bqA()) {
            esm esm2 = (esm)this.MessageDelegator.a(7190, this.GUID, this.GUID);
            esm2.fzX = sFGUID;
            esm2.aCu = new SFGUID[]{this.MessageDelegator.DT()};
            this.MessageDelegator.w(esm2);
            return;
        }
        lrr lrr2 = (lrr)this.MessageDelegator.a(7189, this.getGUID(), bvd.cEh);
        lrr2.a(SFPersistenceStorableCategory.FORTRESS);
        lrr2.fzX = sFGUID;
        lrr2.cxD = 1;
        this.MessageDelegator.d(lrr2);
        this.jNW.add(au2.X());
    }

    private aaf[] bTy() {
        if (this.izX.isEmpty()) {
            return null;
        }
        aaf[] aafArray = new aaf[this.izX.size()];
        int n2 = 0;
        for (jnz jnz2 : this.izX.values()) {
            if (aafArray[n2] == null) {
                aafArray[n2] = new aaf();
            }
            jnz2.a(aafArray[n2]);
            ++n2;
        }
        return aafArray;
    }

    private void a(jnz jnz2) {
        ggm ggm2 = (ggm)this.MessageDelegator.a(24842, this.getGUID(), bvd.cWU);
        ggm2.adm = jnz2.getGUID();
        ggm2.dHD = jnz2.bSS();
        ggm2.hkb = jnz2.bST().bPb();
        ggm2.LZ = 1;
        this.MessageDelegator.w(ggm2);
    }

    private void a(drb drb2) {
        bkj bkj2 = (bkj)this.MessageDelegator.a(24850, this.getGUID(), drb2.cC());
        if (!this.izX.isEmpty()) {
            bkj2.aCu = new SFGUID[this.izX.size()];
            bkj2.csK = new String[this.izX.size()];
            int n2 = 0;
            for (jnz jnz2 : this.izX.values()) {
                bkj2.aCu[n2] = jnz2.getGUID();
                bkj2.csK[n2] = jnz2.bAw();
                ++n2;
            }
        }
        this.MessageDelegator.d(bkj2);
    }
}

