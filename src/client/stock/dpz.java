// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class dpz
extends dpy {
    private Map yqq = ner.rzk();
    private Map yqr = ner.rzk();
    private Map yqs = ner.rzk();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25089: {
                this.aaa((gsq)sFMessageBase);
                break;
            }
            case 25091: {
                this.aaa((gsw)sFMessageBase);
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

    private void aaa(gsq gsq2) {
        assert (gsq2.lnk() > 0);
        if (gsq2.lno() != null) assert (gsq2.lnl());
        this.yqs.put(new Integer(this.jnd), gsq2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = gsq2.lno() == null ? this.GUID : gsq2.lno();
        gnx2.ResourceType = gsq2.lnk();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        gsq gsq2 = (gsq)this.yqs.remove(gny2.hqo());
        if (gsq2 == null) {
            nhv.aav(5, "SFStationManagerServer", "handleResourceCreateResponse() Could not find StationCreateMessage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFStationManagerServer", "handleResourceCreateResponse() Could not create station");
            if (gsq2.lnl()) {
                this.aaa(gsq2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cxa);
        cxa cxa2 = (cxa)gny2.ajmn;
        this.aaa(cxa2, gsq2);
        if (gsq2.lnl()) {
            this.aaa(gsq2, cxa2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cxa2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(cxa cxa2, gsq gsq2) {
        cjc cjc2 = cxa2.gwc();
        cxa2.aae(cjc2);
        cjc2.ado(gsq2.lnm());
        cjc2.aag(gsq2.lnn());
        cxa2.gdz().ado(gsq2.lnm());
        cxa2.gdz().aag(gsq2.lnn());
        if (gsq2.lno() == null) {
            this.MessageDelegator.aaa(cxa2);
            this.yqq.put(cxa2.getGUID(), cxa2);
        } else {
            this.yqr.put(cxa2.getGUID(), cxa2);
        }
    }

    private void aaa(gsq gsq2, cxa cxa2) {
        gsr gsr2 = (gsr)this.MessageDelegator.aap(25090, this.getGUID(), gsq2.aej());
        this.MessageDelegator.aab(gsq2, gsr2);
        if (cxa2 != null) {
            gsr2.biu(cxa2.getGUID());
            gsr2.aaa(cxa2);
        } else {
            gsr2.biu(null);
            gsr2.aaa(null);
        }
        this.MessageDelegator.abd(gsr2);
    }

    private void aaa(gsw gsw2) {
        assert (gsw2.ajts != null);
        cxa cxa2 = null;
        if (gsw2.lnr()) {
            cxa2 = (cxa)this.yqr.remove(gsw2.lns());
            if (cxa2 == null) {
                return;
            }
        } else {
            cxa2 = (cxa)this.yqq.remove(gsw2.lns());
            if (cxa2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cxa2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cxa2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }
}

