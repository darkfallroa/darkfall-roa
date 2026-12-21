// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class dqx
extends dqw {
    private Map mdh = ner.rzk();
    private Map ywi = ner.rzk();
    private Map ywj = ner.rzk();
    private int jnd = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 27137: {
                this.aaa((hbw)sFMessageBase);
                break;
            }
            case 27139: {
                this.aaa((hca)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hbw hbw2) {
        assert (hbw2.lqv() > 0);
        if (hbw2.lqz() != null) assert (hbw2.lqw());
        this.ywj.put(this.jnd, hbw2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = hbw2.lqz() == null ? this.GUID : hbw2.lqz();
        gnx2.ResourceType = hbw2.lqv();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(hca hca2) {
        assert (hca2.eer != null);
        cxz cxz2 = null;
        if (hca2.lrc()) {
            cxz2 = (cxz)this.ywi.remove(hca2.lrd());
            if (cxz2 == null) {
                assert (false);
                return;
            }
        } else {
            cxz2 = (cxz)this.mdh.remove(hca2.lrd());
            if (cxz2 == null) {
                assert (false);
                return;
            }
            this.MessageDelegator.aoi(cxz2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cxz2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(gny gny2) {
        hbw hbw2 = (hbw)this.ywj.remove(gny2.hqo());
        if (hbw2 == null) {
            nhv.aav(5, "SFTrackFlagManagerServer", "handleTrackFlagRemoveMessage() Could not find SFTrackFlagCreateRequestMessage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFTrackFlagManagerServer", "handleResourceCreateResponse() Could not create TrackFlag: " + SFGamelogicInfo.sby().dww(hbw2.ResourceType));
            if (hbw2.lqw()) {
                this.aaa(hbw2, null);
            }
            return;
        }
        if (!(gny2.ajmn instanceof cxz)) {
            // empty if block
        }
        assert (gny2.ajmn instanceof cxz);
        cxz cxz2 = (cxz)gny2.ajmn;
        this.aaa(cxz2, hbw2);
        if (hbw2.lqw()) {
            this.aaa(hbw2, cxz2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cxz2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(hbw hbw2, cxz cxz2) {
        hbx hbx2 = (hbx)this.MessageDelegator.aap(27138, this.getGUID(), hbw2.aej());
        this.MessageDelegator.aab(hbw2, hbx2);
        if (cxz2 != null) {
            hbx2.bjj(cxz2.getGUID());
            hbx2.aad(cxz2);
        } else {
            hbx2.bjj(null);
            hbx2.aad(null);
        }
        this.MessageDelegator.abd(hbx2);
    }

    private void aaa(cxz cxz2, hbw hbw2) {
        cjc cjc2 = cxz2.gdz();
        if (cjc2 == null) {
            cjc2 = cxz2.gwc();
            cxz2.aae(cjc2);
        }
        cjc2.ado(hbw2.lqx());
        cjc2.aag(hbw2.lqy());
        cxz2.gdz().ado(hbw2.lqx());
        cxz2.gdz().aag(hbw2.lqy());
        if (hbw2.lqz() == null) {
            this.MessageDelegator.aaa(cxz2);
            cxz2.gxe();
            this.mdh.put(cxz2.getGUID(), cxz2);
        } else {
            this.ywi.put(cxz2.getGUID(), cxz2);
        }
    }
}

