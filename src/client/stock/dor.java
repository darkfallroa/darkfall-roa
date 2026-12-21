// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class dor
extends doq {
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
            case 26113: {
                this.aaa((grt)sFMessageBase);
                break;
            }
            case 26115: {
                this.aaa((gsc)sFMessageBase);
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

    private void aaa(grt grt2) {
        assert (grt2.lmx() > 0);
        if (grt2.lnb() != null) assert (grt2.lmy());
        this.oxk.put(this.jnd, grt2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = grt2.lnb() == null ? this.GUID : grt2.lnb();
        gnx2.ResourceType = grt2.lmx();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gsc gsc2) {
        assert (gsc2.ajta != null);
        cwx cwx2 = null;
        if (gsc2.lne()) {
            cwx2 = (cwx)this.oxj.remove(gsc2.lnf());
            if (cwx2 == null) {
                return;
            }
        } else {
            cwx2 = (cwx)this.oxi.remove(gsc2.lnf());
            if (cwx2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cwx2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cwx2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(gny gny2) {
        grt grt2 = (grt)this.oxk.remove(gny2.hqo());
        if (grt2 == null) {
            nhv.aav(5, "SFSlotMachineManagerServer", "handleResourceCreateResponse() Could not find CreateMessage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFSlotMachineManagerServer", "handleResourceCreateResponse() Could not create Obj");
            if (grt2.lmy()) {
                this.aaa(grt2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cwx);
        cwx cwx2 = (cwx)gny2.ajmn;
        this.aaa(cwx2, grt2);
        if (grt2.lmy()) {
            this.aaa(grt2, cwx2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cwx2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(grt grt2, cwx cwx2) {
        gru gru2 = (gru)this.MessageDelegator.aap(26114, this.getGUID(), grt2.aej());
        this.MessageDelegator.aab(grt2, gru2);
        if (cwx2 != null) {
            gru2.biq(cwx2.getGUID());
            gru2.aab(cwx2);
        } else {
            gru2.biq(null);
            gru2.aab(null);
        }
        this.MessageDelegator.abd(gru2);
    }

    private void aaa(cwx cwx2, grt grt2) {
        cjc cjc2 = cwx2.gwc();
        cwx2.aae(cjc2);
        cjc2.ado(grt2.lmz());
        cjc2.aag(grt2.lna());
        cwx2.gdz().ado(grt2.lmz());
        cwx2.gdz().aag(grt2.lna());
        if (grt2.lnb() == null) {
            this.MessageDelegator.aaa(cwx2);
            this.oxi.put(cwx2.getGUID(), cwx2);
        } else {
            this.oxj.put(cwx2.getGUID(), cwx2);
        }
    }
}

