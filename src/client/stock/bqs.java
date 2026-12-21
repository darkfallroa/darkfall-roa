// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class bqs
extends bqq {
    private Map mhy = ner.rzk();
    private Map mhz = ner.rzk();
    private Map mia = ner.rzk();
    private int mib = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 29441: {
                this.aaa((fig)sFMessageBase);
                break;
            }
            case 6146: {
                this.aac((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fig fig2) {
        assert (fig2.ResourceType > 0);
        assert (fig2.afuh == null || fig2.afsg);
        this.mia.put(this.mib, fig2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.mib);
        gnx2.dpj = fig2.afuh == null ? this.GUID : fig2.afuh;
        gnx2.ResourceType = fig2.ResourceType;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.mib;
    }

    private void aac(gny gny2) {
        fig fig2 = (fig)this.mia.remove(gny2.hqo());
        if (fig2 == null) {
            nhv.aav(5, "SFControlPlatformManagerServer", "handleResourceCreateResponse() Could not find platform create message");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            if (fig2.afsg) {
                this.aaa(fig2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof csb);
        csb csb2 = (csb)gny2.ajmn;
        this.aaa(csb2, fig2);
        if (fig2.afsg) {
            this.aaa(fig2, csb2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = csb2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(csb csb2, fig fig2) {
        cjc cjc2 = csb2.gwc();
        csb2.aae(cjc2);
        cjc2.ado(fig2.Position);
        cjc2.aag(fig2.Rotation);
        csb2.gdz().ado(fig2.Position);
        csb2.gdz().aag(fig2.Rotation);
        if (fig2.afuh == null) {
            this.MessageDelegator.aaa(csb2);
            this.mhy.put(csb2.getGUID(), csb2);
        } else {
            this.mhz.put(csb2.getGUID(), csb2);
        }
    }

    private void aaa(fig fig2, csb csb2) {
        fih fih2 = (fih)this.MessageDelegator.aap(29442, this.getGUID(), fig2.aej());
        this.MessageDelegator.aab(fig2, fih2);
        if (csb2 != null) {
            fih2.ahlm = csb2.getGUID();
            fih2.swk = csb2;
        } else {
            fih2.ahlm = null;
            fih2.swk = null;
        }
        fih2.blt(fig2.hqo());
        this.MessageDelegator.abd(fih2);
    }
}

