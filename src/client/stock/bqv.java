// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class bqv
extends bqt {
    private Map lzk = ner.rzk();
    private Map mid = ner.rzk();
    private Map mie = ner.rzk();
    private int jnd = 1;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24065: {
                this.aaa((fir)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 24067: {
                this.aaa((fiv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fir fir2) {
        assert (fir2.lal() > 0);
        if (fir2.lap() != null) assert (fir2.lam());
        this.mie.put(new Integer(this.jnd), fir2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = fir2.lap() == null ? this.GUID : fir2.lap();
        gnx2.ResourceType = fir2.lal();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(gny gny2) {
        fir fir2 = (fir)this.mie.remove(gny2.hqo());
        if (fir2 == null) {
            nhv.aav(5, "SFControlPointManagerServer", "handleResourceCreateResponse() Could not find controlpointcreatemssage");
            assert (false);
            return;
        }
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFControlPointManagerServer", "handleResourceCreateResponse() Could not create controlpoint");
            if (fir2.lam()) {
                this.aaa(fir2, null);
            }
            return;
        }
        assert (gny2.ajmn instanceof csj);
        csj csj2 = (csj)gny2.ajmn;
        this.aaa(csj2, fir2);
        if (fir2.lam()) {
            this.aaa(fir2, csj2);
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = csj2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaa(fir fir2, csj csj2) {
        fis fis2 = (fis)this.MessageDelegator.aap(24066, this.getGUID(), fir2.aej());
        this.MessageDelegator.aab(fir2, fis2);
        if (csj2 != null) {
            fis2.bhh(csj2.getGUID());
            fis2.aaa(csj2);
        } else {
            fis2.bhh(null);
            fis2.aaa(null);
        }
        this.MessageDelegator.abd(fis2);
    }

    private void aaa(csj csj2, fir fir2) {
        cjc cjc2 = csj2.gwc();
        csj2.aae(cjc2);
        cjc2.ado(fir2.lan());
        cjc2.aag(fir2.lao());
        csj2.gdz().ado(fir2.lan());
        csj2.gdz().aag(fir2.lao());
        if (fir2.lap() == null) {
            this.MessageDelegator.aaa(csj2);
            this.lzk.put(csj2.getGUID(), csj2);
        } else {
            this.mid.put(csj2.getGUID(), csj2);
        }
    }

    private void aaa(fiv fiv2) {
        assert (fiv2.lat() != null);
        csj csj2 = null;
        if (fiv2.las()) {
            csj2 = (csj)this.mid.remove(fiv2.lat());
            if (csj2 == null) {
                return;
            }
        } else {
            csj2 = (csj)this.lzk.remove(fiv2.lat());
            if (csj2 == null) {
                return;
            }
            this.MessageDelegator.aoi(csj2.getGUID());
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = csj2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }
}

