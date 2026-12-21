// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class czi
extends czh {
    private Map swc = ner.rzk();
    private Map swd = ner.rzk();
    private Map swe = ner.rzk();
    private int jnd = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 29185: {
                this.aaa((gks)sFMessageBase);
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

    private void aaa(gks gks2) {
        assert (gks2.ResourceType > 0);
        if (gks2.pdx != null) assert (gks2.afsg);
        this.swe.put(this.jnd, gks2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = gks2.pdx == null ? this.GUID : gks2.pdx;
        gnx2.ResourceType = gks2.ResourceType;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        gks gks2 = (gks)this.swe.remove(gny2.hqo());
        assert (gks2 != null);
        if (gny2.ajmn == null) {
            if (gks2.afsg) {
                this.aaa(gks2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cwk);
        cwk cwk2 = (cwk)gny2.ajmn;
        cwk2.alg(gks2.gct);
        this.aaa(cwk2, gks2);
        if (gks2.afsg) {
            this.aaa(gks2, cwk2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cwk2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(gks gks2, cwk cwk2) {
        gkt gkt2 = (gkt)this.MessageDelegator.aap(29186, this.GUID, gks2.aej());
        this.MessageDelegator.aab(gks2, gkt2);
        if (cwk2 != null) {
            gkt2.ajgj = cwk2;
            gkt2.vtm = cwk2.getGUID();
        }
        this.MessageDelegator.abd(gkt2);
    }

    private void aaa(cwk cwk2, gks gks2) {
        cjc cjc2 = cwk2.gwc();
        cwk2.aae(cjc2);
        cjc2.aao(cwk2);
        cwk2.aes(gks2.Position);
        cwk2.gdz().ado(gks2.Position);
        cwk2.gdz().aag(gks2.Rotation);
        if (gks2.pdx == null) {
            this.MessageDelegator.aaa(cwk2);
            this.swc.put(cwk2.getGUID(), cwk2);
        } else {
            this.swd.put(cwk2.getGUID(), cwk2);
        }
        cwk2.hlm();
    }
}

