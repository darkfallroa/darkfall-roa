// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class bhm
extends bhk {
    private Map jna = ner.rzk();
    private Map jnb = ner.rzk();
    private Map jnc = ner.rzk();
    private int jnd = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17411: {
                this.aaa((eoq)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 17414: {
                this.aaa((epe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(eoq eoq2) {
        assert (eoq2.getResourceType() > 0);
        if (eoq2.kqh() != null) assert (eoq2.kqg());
        this.jnc.put(new Integer(this.jnd), eoq2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = eoq2.kqh() == null ? this.GUID : eoq2.kqh();
        gnx2.ResourceType = eoq2.getResourceType();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        eoq eoq2 = (eoq)this.jnc.remove(new Integer(gny2.hqo()));
        assert (eoq2 != null);
        if (gny2.ajmn == null) {
            if (eoq2.kqg()) {
                this.aaa(eoq2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cra);
        cra cra2 = (cra)gny2.ajmn;
        cra2.aeo(eoq2.bvv());
        this.aaa(cra2, eoq2);
        if (eoq2.kqg()) {
            this.aaa(eoq2, cra2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cra2.getResourceType();
        this.MessageDelegator.abd(gon2);
        if (SFGamelogicInfo.sby().adz(cra2.getResourceType(), SFResourceConstants.usu) || cra2.getResourceType() == SFResourceConstants.usb || cra2.getResourceType() == SFResourceConstants.urz) {
            qtb.aaa(this.MessageDelegator, this.getGUID(), cra2.getGUID(), 3, "City", "", true);
            if (cra2.gdz() != null) {
                qtb.aaa(this.MessageDelegator, cra2.getGUID(), cra2.gdz().gav());
            }
        }
    }

    private void aaa(eoq eoq2, cra cra2) {
        eor eor2 = (eor)this.MessageDelegator.aap(17412, this.getGUID(), eoq2.aej());
        this.MessageDelegator.aab(eoq2, eor2);
        if (cra2 != null) {
            eor2.alr(cra2.getGUID());
            eor2.aag(cra2);
        } else {
            eor2.aag(null);
            eor2.alr(null);
        }
        this.MessageDelegator.abd(eor2);
    }

    private void aaa(cra cra2, eoq eoq2) {
        cjc cjc2 = cra2.gwc();
        cra2.aae(cjc2);
        cjc2.aao(cra2);
        cra2.aej(eoq2.getPosition());
        cra2.gdz().ado(eoq2.getPosition());
        cra2.gdz().aag(eoq2.getRotation());
        if (cra2 instanceof crf) {
            ((crf)cra2).wzl();
        }
        if (eoq2.kqh() == null) {
            this.MessageDelegator.aaa(cra2);
            this.jna.put(cra2.getGUID(), cra2);
        } else {
            this.jnb.put(cra2.getGUID(), cra2);
        }
        cra2.gwx();
        if (cra2 instanceof crf) {
            ((crf)cra2).aaa(this);
        }
        this.aad(cra2);
    }

    private boolean aab(cra cra2) {
        return cra2.bvu() == 2 || cra2.bvu() == 1 || cra2.bvu() == 5 || cra2.bvu() == 6 || cra2.bvu() == 8;
    }

    private void aac(cra cra2) {
    }

    public void aad(cra cra2) {
        if (!this.aab(cra2)) {
            return;
        }
        epa epa2 = (epa)this.MessageDelegator.aap(17413, this.getGUID(), net.bpgq);
        epa2.avo(true);
        epa2.alr(cra2.getGUID());
        epa2.ajy(cra2.bvu());
        epa2.aeo(cra2.bvv());
        epa2.civ(cra2.getResourceType());
        epa2.aej(cra2.gwv());
        epa2.abu(cra2.gdz().gax());
        this.MessageDelegator.abd(epa2);
    }

    private void aae(cra cra2) {
        if (!this.aab(cra2)) {
            return;
        }
        epa epa2 = (epa)this.MessageDelegator.aap(17413, this.getGUID(), net.bpgq);
        epa2.avo(false);
        epa2.alr(cra2.getGUID());
        epa2.ajy(cra2.bvu());
        epa2.aeo(cra2.bvv());
        this.MessageDelegator.abd(epa2);
    }

    private void aaa(epe epe2) {
        assert (epe2.ehs() != null);
        cra cra2 = null;
        if (epe2.kqo()) {
            cra2 = (cra)this.jnb.remove(epe2.ehs());
            if (cra2 == null) {
                return;
            }
        } else {
            cra2 = (cra)this.jna.remove(epe2.ehs());
            if (cra2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cra2.getGUID());
        }
        if (this.aab(cra2)) {
            this.aae(cra2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cra2.getResourceType();
        this.MessageDelegator.abd(gon2);
        if (SFGamelogicInfo.sby().adz(cra2.getResourceType(), SFResourceConstants.usu) || cra2.getResourceType() == SFResourceConstants.usb || cra2.getResourceType() == SFResourceConstants.urz) {
            qtb.aaa(this.MessageDelegator, this.getGUID(), cra2.getGUID(), 3, "City", "", false);
        }
    }
}

