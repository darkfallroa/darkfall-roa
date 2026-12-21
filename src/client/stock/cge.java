// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cge
extends cgd {
    private Map oxi = ner.rzk();
    private Map oxj = ner.rzk();
    private Map oxk = ner.rzk();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25857: {
                this.aaa((gaa)sFMessageBase);
                break;
            }
            case 25859: {
                this.aaa((gae)sFMessageBase);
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

    private void aaa(gaa gaa2) {
        assert (gaa2.lgg() > 0);
        if (gaa2.lgk() != null) assert (gaa2.lgh());
        this.oxk.put(this.jnd, gaa2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = gaa2.lgk() == null ? this.GUID : gaa2.lgk();
        gnx2.ResourceType = gaa2.lgg();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gae gae2) {
        assert (gae2.aiqf != null);
        cwb cwb2 = null;
        if (gae2.lgn()) {
            cwb2 = (cwb)this.oxj.remove(gae2.lgo());
            if (cwb2 == null) {
                return;
            }
        } else {
            cwb2 = (cwb)this.oxi.remove(gae2.lgo());
            if (cwb2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cwb2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cwb2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(gny gny2) {
        gaa gaa2 = (gaa)this.oxk.remove(gny2.hqo());
        if (gaa2 == null) {
            nhv.aav(5, "SFLocalStorageObjectManagerServer", "handleResourceCreateResponse() Could not find CreateMessage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFLocalStorageObjectManagerServer", "handleResourceCreateResponse() Could not create LSO");
            if (gaa2.lgh()) {
                this.aaa(gaa2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cwd);
        cwd cwd2 = (cwd)gny2.ajmn;
        this.aaa(cwd2, gaa2);
        if (gaa2.lgh()) {
            this.aaa(gaa2, cwd2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cwd2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(gaa gaa2, cwd cwd2) {
        gab gab2 = (gab)this.MessageDelegator.aap(25858, this.getGUID(), gaa2.aej());
        this.MessageDelegator.aab(gaa2, gab2);
        if (cwd2 != null) {
            gab2.bhz(cwd2.getGUID());
            gab2.aab(cwd2);
        } else {
            gab2.bhz(null);
            gab2.aab(null);
        }
        this.MessageDelegator.abd(gab2);
    }

    private void aaa(cwd cwd2, gaa gaa2) {
        cjc cjc2 = cwd2.gwc();
        cwd2.aae(cjc2);
        cjc2.ado(gaa2.lgi());
        cjc2.aag(gaa2.lgj());
        cwd2.gdz().ado(gaa2.lgi());
        cwd2.gdz().aag(gaa2.lgj());
        if (gaa2.lgk() == null) {
            this.MessageDelegator.aaa(cwd2);
            this.oxi.put(cwd2.getGUID(), cwd2);
        } else {
            this.oxj.put(cwd2.getGUID(), cwd2);
        }
        if (SFResourceConstants.bto(cwd2.getResourceType())) {
            cwg cwg2 = (cwg)cwd2;
            cwg2.hkp();
        }
    }
}

