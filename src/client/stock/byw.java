// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class byw
extends byu {
    private Map nti = ner.rzk();
    private Map ntj = ner.rzk();
    private Map ntk = ner.rzk();
    private int jnd = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19201: {
                this.aaa((fpg)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 19203: {
                this.aaa((fpk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fpg fpg2) {
        assert (fpg2.getResourceType() > 0);
        if (fpg2.kqz() != null) assert (fpg2.kqg());
        this.ntk.put(new Integer(this.jnd), fpg2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = fpg2.kqz() == null ? this.GUID : fpg2.kqz();
        gnx2.ResourceType = fpg2.getResourceType();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        fpg fpg2 = (fpg)this.ntk.remove(gny2.hqo());
        assert (fpg2 != null);
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFGuardTowerManagerServer", "handleResourceCreateResponse() Couldn't create guardtower.");
            if (fpg2.kqg()) {
                this.aaa(fpg2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cvn);
        cvn cvn2 = (cvn)gny2.ajmn;
        this.aaa(cvn2, fpg2);
        if (fpg2.kqg()) {
            this.aaa(fpg2, cvn2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cvn2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(fpg fpg2, cvn cvn2) {
        fph fph2 = (fph)this.MessageDelegator.aap(19202, this.getGUID(), fpg2.aej());
        this.MessageDelegator.aab(fpg2, fph2);
        if (cvn2 == null) {
            fph2.bhn(null);
            fph2.aaa(null);
        } else {
            fph2.aaa(cvn2);
            fph2.bhn(cvn2.getGUID());
        }
        this.MessageDelegator.abd(fph2);
    }

    private void aaa(cvn cvn2, fpg fpg2) {
        cjc cjc2 = cvn2.gwc();
        cvn2.aae(cjc2);
        cjc2.ado(fpg2.getPosition());
        cjc2.aag(fpg2.getRotation());
        cvn2.gdz().ado(fpg2.getPosition());
        cvn2.gdz().aag(fpg2.getRotation());
        if (fpg2.kqz() == null) {
            this.MessageDelegator.aaa(cvn2);
            this.nti.put(cvn2.getGUID(), cvn2);
            cvn2.gxe();
        } else {
            this.ntj.put(cvn2.getGUID(), cvn2);
        }
    }

    private void aaa(fpk fpk2) {
        assert (fpk2.lcp() != null);
        cvn cvn2 = null;
        if (fpk2.lcr()) {
            cvn2 = (cvn)this.ntj.get(fpk2.lcp());
            if (cvn2 == null) {
                nhv.aav(5, "SFGuardTowerManagerServer", "handleGuardTowerRemoveMessage() Could NOT remove EXTERNAL guardtower: " + String.valueOf(fpk2.lcp()));
                return;
            }
        } else {
            cvn2 = (cvn)this.nti.get(fpk2.lcp());
            if (cvn2 == null) {
                nhv.aav(5, "SFGuardTowerManagerServer", "handleGuardTowerRemoveMessage() Could NOT remove guardtower: " + String.valueOf(fpk2.lcp()));
                return;
            }
            this.MessageDelegator.aoi(cvn2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cvn2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }
}

