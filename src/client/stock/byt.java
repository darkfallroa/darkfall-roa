// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class byt
extends bys {
    private Map ntd = ner.rzk();
    private Map nte = ner.rzk();
    private Map ntf = ner.rzk();
    private Map ntg = ner.rzk();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        for (cvk cvk2 : this.ntd.values()) {
            if (!cvk2.hih() || cvk2.hig() != 0.0) continue;
            fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), this.getGUID());
            fpe2.ahmv = false;
            fpe2.ahxc = cvk2.getGUID();
            this.MessageDelegator.abd(fpe2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25345: {
                this.aaa((fpa)sFMessageBase);
                break;
            }
            case 25347: {
                this.aaa((fpe)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 25348: {
                this.aaa((fpf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aqf(SFGUID sFGUID) {
        return false;
    }

    private void aaa(fpa fpa2) {
        assert (fpa2.lcc() > 0);
        if (fpa2.lcg() != null) assert (fpa2.lcd());
        this.ntg.put(this.jnd, fpa2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = fpa2.lcg() == null ? this.GUID : fpa2.lcg();
        gnx2.ResourceType = fpa2.lcc();
        gnx2.Scale = fpa2.lci();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(fpe fpe2) {
        Cloneable cloneable;
        assert (fpe2.ahxc != null);
        cvk cvk2 = null;
        if (fpe2.lcl()) {
            cvk2 = (cvk)this.ntf.remove(fpe2.lcm());
            if (cvk2 == null) {
                assert (false);
                return;
            }
        } else {
            cloneable = (SFGUID)this.nte.remove(fpe2.lcm());
            if (cloneable != null) {
                cvk2 = (cvk)this.ntd.remove(cloneable);
            } else {
                cvk2 = (cvk)this.ntd.remove(fpe2.lcm());
                if (cvk2 != null) {
                    this.nte.remove(cvk2.gwd());
                }
            }
            if (cvk2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cvk2.getGUID());
        }
        cloneable = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        ((gon)cloneable).ajmv = false;
        ((gon)cloneable).ResourceType = cvk2.getResourceType();
        this.MessageDelegator.abd((SFMessageBase)cloneable);
    }

    private void aaa(fpf fpf2) {
        cvk cvk2 = (cvk)this.ntd.get(fpf2.lcn());
        if (cvk2 == null) {
            return;
        }
        if (fpf2.lco() == 0.0) {
            // empty if block
        }
        cvk2.aes(fpf2.lco());
    }

    private void aaa(gny gny2) {
        fpa fpa2 = (fpa)this.ntg.remove(gny2.hqo());
        if (fpa2 == null) {
            nhv.aav(5, "SFGenericPhysicalObjectManagerServer", "handleResourceCreateResponse() Could not find StationCreateMessage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFGenericPhysicalObjectManagerServer", "handleResourceCreateResponse() Could not create GPO: " + SFGamelogicInfo.sby().dww(fpa2.ResourceType));
            if (fpa2.lcd()) {
                this.aaa(fpa2, null);
            }
            return;
        }
        if (!(gny2.ajmn instanceof cvk)) {
            // empty if block
        }
        assert (gny2.ajmn instanceof cvk);
        cvk cvk2 = (cvk)gny2.ajmn;
        this.aaa(cvk2, fpa2);
        if (fpa2.lcd()) {
            this.aaa(fpa2, cvk2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cvk2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(fpa fpa2, cvk cvk2) {
        fpb fpb2 = (fpb)this.MessageDelegator.aap(25346, this.getGUID(), fpa2.aej());
        this.MessageDelegator.aab(fpa2, fpb2);
        if (cvk2 != null) {
            fpb2.bhk(cvk2.getGUID());
            fpb2.aae(cvk2);
        } else {
            fpb2.bhk(null);
            fpb2.aae(null);
        }
        this.MessageDelegator.abd(fpb2);
    }

    private void aaa(cvk cvk2, fpa fpa2) {
        cjc cjc2 = cvk2.gdz();
        if (cjc2 == null) {
            cjc2 = cvk2.gwc();
            cvk2.aae(cjc2);
        }
        cjc2.ado(fpa2.lce());
        cjc2.aag(fpa2.lcf());
        cjc2.ahv(fpa2.lci());
        cvk2.gdz().ado(fpa2.lce());
        cvk2.gdz().aag(fpa2.lcf());
        cvk2.gdz().ahv(fpa2.lci());
        if (fpa2.lcg() == null) {
            this.MessageDelegator.aaa(cvk2);
            if (fpa2.ahxb > 0.0) {
                cvk2.aes(fpa2.ahxb);
            }
            this.ntd.put(cvk2.getGUID(), cvk2);
            this.nte.put(cvk2.gwd(), cvk2.getGUID());
        } else {
            this.ntf.put(cvk2.getGUID(), cvk2);
        }
    }
}

