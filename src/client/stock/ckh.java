// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ckh {
    private int pqo = -1;
    private SFGUID[] pqp = null;
    private SFGUID[] pqq = null;
    private SFGUID pqr = null;
    private cjc dhq = null;
    private ekm MessageDelegator = null;
    private int pqs = -1;
    private int pqt = -1;
    private int pqu = -1;
    private int pqv = 0;
    private int pqw = 0;
    private int pqx = 0;
    private int pqy = 0;

    public cjc gdz() {
        return this.dhq;
    }

    public void aad(cjc cjc2) {
        this.dhq = cjc2;
    }

    public void aak(String string, int n) {
        this.pqw = 0;
        if (string != null && n > 0) {
            this.pqy = afl.aca(string);
            this.pqw = afl.aaa(this.dhq.getFileName(), string, n, this.pqy);
            if (this.pqw > 0) {
                this.pqq = new SFGUID[this.pqw];
            }
        }
    }

    public void aal(String string, int n) {
        assert (string != null);
        this.pqv = 0;
        this.pqx = afl.aca(string);
        if (this.pqx < 0) {
            nhv.aav(5, "SFMeshObjectAnimatorEffectManager", "setupKillEffects() Could not get start for this: " + this.dhq.getFileName());
            assert (false);
            return;
        }
        this.pqv = afl.aaa(this.dhq.getFileName(), string, n, this.pqx);
        if (this.pqv > 0) {
            this.pqp = new SFGUID[this.pqv];
        }
    }

    public void aam(SFVector3 sFVector3, nir nir2) {
        SFGUID sFGUID;
        SFVector3 sFVector32;
        gsk gsk2;
        Comparable comparable;
        int n;
        nhv.aav(0, "SFMeshObjectAnimatorEffectManager", "startAnimating() Starting the animationeffects: " + this.pqv);
        Map map2 = null;
        map2 = afl.acb(this.dhq.getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        for (n = 0; n < this.pqv; ++n) {
            comparable = (afk)map2.get(stringArray[this.pqx + n]);
            assert (comparable != null);
            assert (this.pqs > 0);
            gsk2 = (gsk)this.MessageDelegator.aap(13057, this.dhq.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(this.pqs);
            gsk2.setSourceObjectGUID(null);
            gsk2.setTargetObjectGUID(null);
            sFVector32 = new SFVector3(((afk)comparable).amy());
            sFVector32 = nir2.akc(sFVector32);
            sFVector32.add(sFVector3);
            gsk2.adm(sFVector32);
            sFGUID = this.MessageDelegator.azx(net.bowk);
            gsk2.aix(sFGUID);
            this.MessageDelegator.abd(gsk2);
            this.pqp[n] = sFGUID;
        }
        for (n = 0; n < this.pqw; ++n) {
            comparable = (afk)map2.get(stringArray[this.pqy + n]);
            assert (comparable != null);
            assert (this.pqt > 0);
            gsk2 = (gsk)this.MessageDelegator.aap(13057, this.dhq.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(this.pqt);
            gsk2.setSourceObjectGUID(null);
            gsk2.setTargetObjectGUID(null);
            sFVector32 = new SFVector3(((afk)comparable).amy());
            sFVector32 = nir2.akc(sFVector32);
            sFVector32.add(sFVector3);
            gsk2.adm(sFVector32);
            sFGUID = this.MessageDelegator.azx(net.bowk);
            gsk2.aix(sFGUID);
            this.MessageDelegator.abd(gsk2);
            this.pqq[n] = sFGUID;
        }
        assert (this.pqu > 0);
        gsk gsk3 = (gsk)this.MessageDelegator.aap(13057, this.dhq.getGUID(), net.bpfw);
        gsk3.setSpecialEffectType(this.pqu);
        gsk3.setSourceObjectGUID(null);
        gsk3.setTargetObjectGUID(null);
        gsk3.adm(new SFVector3(sFVector3));
        comparable = this.MessageDelegator.azx(net.bowk);
        gsk3.aix((SFGUID)comparable);
        this.MessageDelegator.abd(gsk3);
        this.pqr = comparable;
    }

    public void cleanUp() {
        this.gei();
        this.gej();
        this.gek();
    }

    private void gei() {
        if (this.pqp == null) {
            return;
        }
        for (int i = 0; i < this.pqv; ++i) {
            assert (this.pqp != null);
            if (this.pqp[i] == null) continue;
            gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.dhq.getGUID(), net.bpfw);
            gsm2.ajtn = 1;
            gsm2.hjp = this.pqp[i];
            this.MessageDelegator.abd(gsm2);
        }
        this.pqp = null;
    }

    private void gej() {
        if (this.pqq == null) {
            return;
        }
        for (int i = 0; i < this.pqw; ++i) {
            assert (this.pqq != null);
            if (this.pqq[i] == null) continue;
            gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.dhq.getGUID(), net.bpfw);
            gsm2.ajtn = 1;
            gsm2.hjp = this.pqq[i];
            this.MessageDelegator.abd(gsm2);
        }
        this.pqq = null;
    }

    private void gek() {
        if (this.pqr == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.dhq.getGUID(), net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.pqr;
        this.MessageDelegator.abd(gsm2);
        this.pqr = null;
    }

    public void adz(SFVector3 sFVector3) {
        this.gei();
        this.gej();
        this.gek();
        if (this.pqo <= 0) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.dhq.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(this.pqo);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(null);
        gsk2.adm(new SFVector3(sFVector3));
        this.MessageDelegator.abd(gsk2);
    }

    public int gel() {
        return this.pqs;
    }

    public void bei(int n) {
        this.pqs = n;
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public int gem() {
        return this.pqo;
    }

    public void bej(int n) {
        this.pqo = n;
    }

    public int gen() {
        return this.pqu;
    }

    public void bek(int n) {
        this.pqu = n;
    }

    public int geo() {
        return this.pqt;
    }

    public void bel(int n) {
        this.pqt = n;
    }
}

