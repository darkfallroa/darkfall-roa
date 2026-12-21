// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class bih
extends bif {
    private Map jqe = ner.rzk();
    private Map jqf = ner.rzk();
    private Map jqg = ner.rzk();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19457: {
                this.aaa((eqj)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 19459: {
                this.aaa((eqp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(eqj eqj2) {
        assert (eqj2.getResourceType() > 0);
        if (eqj2.kqz() != null) assert (eqj2.kqg());
        this.jqg.put(new Integer(this.jnd), eqj2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = eqj2.kqz() == null ? this.GUID : eqj2.kqz();
        gnx2.ResourceType = eqj2.getResourceType();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        eqj eqj2 = (eqj)this.jqg.remove(gny2.hqo());
        if (eqj2 == null) {
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            if (eqj2.kqg()) {
                this.aaa(eqj2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cru);
        cru cru2 = (cru)gny2.ajmn;
        this.aaa(cru2, eqj2);
        if (eqj2.kqg()) {
            this.aaa(eqj2, cru2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cru2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(eqj eqj2, cru cru2) {
        eqk eqk2 = (eqk)this.MessageDelegator.aap(19458, this.getGUID(), eqj2.aej());
        this.MessageDelegator.aab(eqj2, eqk2);
        if (cru2 != null) {
            eqk2.awm(cru2.getGUID());
            eqk2.aae(cru2);
        } else {
            eqk2.aae(null);
            eqk2.awm(null);
        }
        this.MessageDelegator.abd(eqk2);
    }

    private void aaa(cru cru2, eqj eqj2) {
        cjc cjc2 = cru2.gwc();
        cru2.aae(cjc2);
        cjc2.ado(eqj2.getPosition());
        cjc2.aag(eqj2.getRotation());
        cru2.gdz().ado(eqj2.getPosition());
        cru2.gdz().aag(eqj2.getRotation());
        if (eqj2.kqz() == null) {
            this.MessageDelegator.aaa(cru2);
            cru2.gxe();
            this.jqe.put(cru2.getGUID(), cru2);
        } else {
            this.jqf.put(cru2.getGUID(), cru2);
        }
    }

    private void aaa(eqp eqp2) {
        assert (eqp2.gxz() != null);
        cru cru2 = null;
        if (eqp2.krb()) {
            cru2 = (cru)this.jqf.remove(eqp2.gxz());
            if (cru2 == null) {
                return;
            }
        } else {
            cru2 = (cru)this.jqe.remove(eqp2.gxz());
            if (cru2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cru2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cru2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }
}

