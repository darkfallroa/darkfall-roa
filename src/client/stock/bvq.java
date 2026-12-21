// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class bvq
extends bvp {
    private Map lzr = ner.rzk();
    private Set ngg = ner.rzl();
    private Map ngh = ner.rzk();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24833: {
                this.aaa((fmx)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 7190: {
                this.aaa((ghm)sFMessageBase);
                break;
            }
            case 24849: {
                this.aaa((fne)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ghb ghb2) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        this.MessageDelegator.aab(ghb2, ghc2);
        ghc2.fid = ghb2.fid;
        if (!(ghb2.fus instanceof mbz)) {
            nhv.aav(5, "SFFortressSystemManagerServer", "handlePersistenceManagerApplyDataRequestMessage(): Storable is of wrong type: " + String.valueOf(ghb2.fus));
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            assert (false);
            return;
        }
        mbz mbz2 = (mbz)ghb2.fus;
        lua lua2 = new lua();
        bvn bvn2 = lua2.bhy(mbz2.bjcv.FileName);
        if (bvn2 == null) {
            nhv.aav(5, "SFFortressSystemManagerServer", "handlePersistenceManagerApplyDataRequestMessage(): Couldn't parse " + mbz2.bjcv.FileName);
            ghc2.agf = false;
            this.MessageDelegator.abd(ghc2);
            assert (false);
            return;
        }
        if (this.ngg.contains(bvn2.faw())) {
            nhv.aav(5, "SFFortressSystemManagerServer", "handlePersistenceManagerApplyDataRequestMessage(): Duplicate fortress " + bvn2.faw());
            ghc2.agf = false;
            this.MessageDelegator.abd(ghc2);
            assert (false);
            return;
        }
        bvt bvt2 = new bvt();
        bvt2.aaa(this);
        bvt2.apn(mbz2.bjcv.fid);
        bvt2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(bvt2);
        this.lzr.put(bvt2.getGUID(), bvt2);
        this.ngg.add(bvn2.faw());
        bvt2.aaa(mbz2.bjcv, bvn2.faw());
        bvt2.aaa(bvn2);
        this.aaa(bvt2);
        bvt2.fcc();
        ghc2.agf = true;
        ghc2.eer = bvt2.getGUID();
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(ghm ghm2) {
        SFGUID sFGUID = ghm2.ajcs;
        SFGUID sFGUID2 = ghm2.fux[0];
        nhz nhz2 = (nhz)this.ngh.remove(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFFortressSystemManagerServer", "handlePersistenceManagerGUIDAllocationResponseMessage(): No pending create request for " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        bvn bvn2 = (bvn)nhz2.bszv;
        fmx fmx2 = (fmx)nhz2.bszw;
        fmy fmy2 = (fmy)this.MessageDelegator.aap(24834, this.getGUID(), fmx2.aej());
        this.MessageDelegator.aab(fmx2, fmy2);
        fmy2.ahnk = fmx2.ahnk;
        fmy2.agf = true;
        this.MessageDelegator.abd(fmy2);
        bvt bvt2 = new bvt();
        bvt2.aaa(this);
        bvt2.apn(sFGUID2);
        bvt2.setGUID(sFGUID);
        this.MessageDelegator.aaa(bvt2);
        this.lzr.put(bvt2.getGUID(), bvt2);
        bvt2.aaa(bvn2);
        this.aaa(bvt2);
    }

    private void aaa(fmx fmx2) {
        fmy fmy2 = (fmy)this.MessageDelegator.aap(24834, this.getGUID(), fmx2.aej());
        this.MessageDelegator.aab(fmx2, fmy2);
        fmy2.ahnk = fmx2.ahnk;
        assert (fmx2.ahnk != null);
        if (fmx2.ahnk == null) {
            nhv.aav(5, "SFFortressSystemManagerServer", "handleFortressSystemCreateRequestMessage() FortressSystemFileName == null");
            fmy2.agf = false;
            this.MessageDelegator.abd(fmy2);
            return;
        }
        lua lua2 = new lua();
        bvn bvn2 = lua2.bhy(fmx2.ahnk);
        if (bvn2 == null) {
            assert (false);
            fmy2.agf = false;
            this.MessageDelegator.abd(fmy2);
            return;
        }
        if (this.ngg.contains(bvn2.faw())) {
            assert (false);
            fmy2.agf = false;
            this.MessageDelegator.abd(fmy2);
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.kbv();
        this.ngh.put(sFGUID, new nhz(bvn2, fmx2));
        if (SFDarkfallConfig.sah()) {
            ghm ghm2 = (ghm)this.MessageDelegator.aap(7190, this.GUID, this.GUID);
            ghm2.ajcs = sFGUID;
            ghm2.fux = new SFGUID[]{this.MessageDelegator.kbu()};
            this.MessageDelegator.abd(ghm2);
            return;
        }
        ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.getGUID(), net.tzr);
        ghl2.aae(SFPersistenceStorableCategory.FORTRESS);
        ghl2.ajcs = sFGUID;
        ghl2.kym = 1;
        this.MessageDelegator.abc(ghl2);
        this.ngg.add(bvn2.faw());
    }

    private bvr[] fbt() {
        if (this.lzr.isEmpty()) {
            return null;
        }
        bvr[] bvrArray = new bvr[this.lzr.size()];
        int n = 0;
        for (bvt bvt2 : this.lzr.values()) {
            if (bvrArray[n] == null) {
                bvrArray[n] = new bvr();
            }
            bvt2.aaa(bvrArray[n]);
            ++n;
        }
        return bvrArray;
    }

    private void aaa(bvt bvt2) {
        fnb fnb2 = (fnb)this.MessageDelegator.aap(24842, this.getGUID(), net.bpbe);
        fnb2.lzm = bvt2.getGUID();
        fnb2.lzn = bvt2.fca();
        fnb2.ahtt = bvt2.fcb().shq();
        fnb2.agoz = 1;
        this.MessageDelegator.abd(fnb2);
    }

    private void aaa(fne fne2) {
        fnf fnf2 = (fnf)this.MessageDelegator.aap(24850, this.getGUID(), fne2.aej());
        if (!this.lzr.isEmpty()) {
            fnf2.fux = new SFGUID[this.lzr.size()];
            fnf2.aghr = new String[this.lzr.size()];
            int n = 0;
            for (bvt bvt2 : this.lzr.values()) {
                fnf2.fux[n] = bvt2.getGUID();
                fnf2.aghr[n] = bvt2.fcg();
                ++n;
            }
        }
        this.MessageDelegator.abc(fnf2);
    }
}

