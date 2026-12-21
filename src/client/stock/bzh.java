// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class bzh
extends bzf {
    private Map nun = ner.rzk();
    private Map nuo = ner.rzk();
    private Map nup = ner.rzk();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23809: {
                this.aaa((fqt)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 23811: {
                this.aaa((frk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fqt fqt2) {
        assert (fqt2.ldc() > 0);
        if (fqt2.ldg() != null) assert (fqt2.ldd());
        this.nup.put(new Integer(this.jnd), fqt2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = fqt2.ldg() == null ? this.GUID : fqt2.ldg();
        gnx2.ResourceType = fqt2.ldc();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        fqt fqt2 = (fqt)this.nup.remove(gny2.hqo());
        if (fqt2 == null) {
            nhv.aav(5, "SFHouseManagerServer", "handleResourceCreateResponse() Could not find housecreatemessage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            if (fqt2.ldd()) {
                this.aaa(fqt2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof cvu);
        cvu cvu2 = (cvu)gny2.ajmn;
        this.aaa(cvu2, fqt2);
        if (fqt2.ldd()) {
            this.aaa(fqt2, cvu2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cvu2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(frk frk2) {
        assert (frk2.ldk() != null);
        cvu cvu2 = null;
        if (frk2.afum) {
            cvu2 = (cvu)this.nuo.remove(frk2.ldk());
            if (cvu2 == null) {
                assert (false);
                return;
            }
        } else {
            cvu2 = (cvu)this.nun.remove(frk2.ldk());
            if (cvu2 == null) {
                return;
            }
            this.MessageDelegator.aoi(cvu2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cvu2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(fqt fqt2, cvu cvu2) {
        fqu fqu2 = (fqu)this.MessageDelegator.aap(23810, this.getGUID(), fqt2.aej());
        this.MessageDelegator.aab(fqt2, fqu2);
        if (cvu2 != null) {
            fqu2.bhp(cvu2.getGUID());
            fqu2.aaa(cvu2);
        } else {
            fqu2.bhp(null);
            fqu2.aaa(null);
        }
        this.MessageDelegator.abd(fqu2);
    }

    private void aaa(cvu cvu2, fqt fqt2) {
        cjc cjc2 = cvu2.gwc();
        cvu2.aae(cjc2);
        cjc2.ado(fqt2.lde());
        cjc2.aag(fqt2.ldf());
        cvu2.gdz().ado(fqt2.lde());
        cvu2.gdz().aag(fqt2.ldf());
        if (fqt2.ldg() == null) {
            this.MessageDelegator.aaa(cvu2);
            this.nun.put(cvu2.getGUID(), cvu2);
        } else {
            this.nuo.put(cvu2.getGUID(), cvu2);
        }
    }
}

