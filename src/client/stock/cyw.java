// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cyw
extends cgf {
    private SFGUID sux = null;
    private HashSet suy = new HashSet();
    private final SFGUID suz;
    private SFVector3 sva = null;
    private float svb = 0.0f;
    private boolean svc = false;
    private boolean svd = false;
    private final cyy sve;

    public cyw(cyy cyy2, SFGUID sFGUID) {
        assert (cyy2 != null);
        assert (sFGUID != null);
        this.sve = cyy2;
        this.suz = sFGUID;
    }

    public void cqz() {
        if (this.sva == null) {
            this.svd = true;
            if (!this.svc) {
                this.hvb();
            }
            return;
        }
        this.edj();
    }

    public void cqy() {
        this.svd = false;
        this.edk();
    }

    public void bmc(int n) {
        assert (n > 0);
        this.suy.add(n);
    }

    public boolean bmd(int n) {
        return this.suy.remove(n);
    }

    public void hva() {
        this.suy.clear();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hvb();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 5386: {
                this.aaa((msg)sFResponseBase);
                break;
            }
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.edk();
    }

    private void aaa(mtm mtm2) {
        assert (mtm2.ple != null);
        if (mtm2.ple == null) {
            return;
        }
        this.sux = mtm2.ple;
    }

    private void aaa(mtn mtn2) {
        if (mtn2.bnel == null) {
            return;
        }
        if (mtn2.bnel.length <= 0) {
            return;
        }
        for (int i = 0; i < mtn2.bnel.length; ++i) {
            if (!this.suy.contains(mtn2.bnel[i])) continue;
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), mtn2.bngl[i]);
            gdv2.aiwq = 1;
            gdv2.blt(mtn2.bnel[i]);
            this.MessageDelegator.abd(gdv2);
        }
    }

    private void aaa(msg msg2) {
        this.svc = false;
        if (msg2.agn != 0) {
            if (this.svd) {
                this.hvb();
            }
            return;
        }
        switch (msg2.bnec) {
            case 2: 
            case 11: {
                assert (msg2.bmhb != null);
                assert (msg2.bmhb.length > 0);
                this.sva = msg2.bmhb[0].Center;
                this.svb = msg2.bmhb[0].Radius;
                break;
            }
            case 12: {
                assert (false);
                this.sva = msg2.bned.Center;
                this.svb = msg2.bned.btit.getMaxMember();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (this.svd) {
            this.edj();
            this.svd = false;
        }
    }

    private void aab(gdw gdw2) {
        if (this.sux == null) {
            return;
        }
        if (this.sve == null) {
            return;
        }
        if (gdw2.nla != null) {
            this.sve.aar(gdw2.hqo(), gdw2.nla);
        }
    }

    private void hvb() {
        mke mke2 = (mke)this.MessageDelegator.aae(3354);
        mke2.blmu = 1;
        mke2.eer = this.suz;
        mke2.blu(this.getGUID());
        this.MessageDelegator.aaa(mke2);
        this.svc = true;
    }

    private void edj() {
        mmh mmh2 = (mmh)this.MessageDelegator.aae(533);
        mmh2.nkl = this.suz;
        mmh2.bmlh = 0;
        mmh2.bmlk = false;
        mmh2.nkt = 0.01f;
        mmh2.bmli = this.svb;
        mmh2.bmlm = this.sva;
        mmh2.bmlj = true;
        mmh2.ajnu = false;
        mmh2.acom = false;
        int[] nArray = new int[this.suy.size()];
        int n = 0;
        for (Integer n2 : this.suy) {
            nArray[n] = n2;
            ++n;
        }
        mmh2.bmge = nArray;
        mmh2.njs = false;
        mmh2.dhk = this.sux = this.MessageDelegator.kbu();
        mmh2.afs = this.getGUID();
        this.MessageDelegator.aaa(mmh2);
    }

    private void edk() {
        if (this.sux == null) {
            return;
        }
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.acom = false;
        mmm2.ajnu = false;
        mmm2.afs = this.getGUID();
        mmm2.dhk = this.sux;
        this.MessageDelegator.aaa(mmm2);
        this.MessageDelegator.bel(this.sux);
        this.sux = null;
    }
}

