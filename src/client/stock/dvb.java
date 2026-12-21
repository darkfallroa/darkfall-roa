// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dvb {
    private int pqo = -1;
    private SFGUID[] pqp = null;
    private duw znk = null;
    private ekm MessageDelegator = null;
    private int pqs = -1;
    private int pqv = 0;
    private int pqx = 0;

    public void aap(String string, int n) {
        afk afk2;
        this.pqv = 0;
        Map map2 = afl.acb(this.znk.getMeshXML());
        if (map2 == null) {
            nhv.aav(0, "SFWorldObjectDamageEffectManager", "setupKillEffects() NO attachpointmap for this: " + this.znk.getMeshXML());
            assert (false);
            return;
        }
        String[] stringArray = afl.and();
        this.pqx = afl.aca(string);
        if (this.pqx < 0) {
            nhv.aav(5, "SFWorldObjectDamageEffectManager", "setupKillEffects() Could not get start for this: " + this.znk.getMeshXML());
            assert (false);
            return;
        }
        for (int i = 0; i < n && (afk2 = (afk)map2.get(stringArray[this.pqx + i])) != null; ++i) {
            this.pqv = i + 1;
        }
        if (this.pqv > 0) {
            this.pqp = new SFGUID[this.pqv];
        }
    }

    public void agd(SFVector3 sFVector3) {
        nhv.aav(0, "SFWorldObjectAnimatorEffectManager", "startAnimating() Starting the animationeffects: " + this.pqv);
        Map map2 = null;
        map2 = afl.acb(this.znk.getMeshXML());
        assert (map2 != null);
        String[] stringArray = afl.and();
        for (int i = 0; i < this.pqv; ++i) {
            afk afk2 = (afk)map2.get(stringArray[this.pqx + i]);
            assert (afk2 != null);
            assert (this.pqs > 0);
            gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.znk.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(this.pqs);
            gsk2.setSourceObjectGUID(null);
            gsk2.setTargetObjectGUID(null);
            SFVector3 sFVector32 = new SFVector3(afk2.amy());
            sFVector32.add(sFVector3);
            gsk2.adm(sFVector32);
            nhv.aav(0, "SFWorldObjectAnimatorEffectManager", "startAnimating() Setting Up at this pos:" + String.valueOf(afk2.amy()));
            SFGUID sFGUID = this.MessageDelegator.azx(net.bowk);
            gsk2.aix(sFGUID);
            this.MessageDelegator.abd(gsk2);
            this.pqp[i] = sFGUID;
        }
    }

    public void cleanUp() {
        this.gei();
    }

    private void gei() {
        if (this.pqp == null) {
            return;
        }
        for (int i = 0; i < this.pqv; ++i) {
            assert (this.pqp != null);
            assert (this.pqp[i] != null);
            gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.znk.getGUID(), net.bpfw);
            gsm2.ajtn = 1;
            gsm2.hjp = this.pqp[i];
            this.MessageDelegator.abd(gsm2);
            if (this.pqp[i] == null) continue;
            this.MessageDelegator.bel(this.pqp[i]);
        }
        this.pqp = null;
    }

    public void adz(SFVector3 sFVector3) {
        this.gei();
        if (this.pqo <= 0) {
            return;
        }
        Map map2 = null;
        map2 = afl.acb(this.znk.getMeshXML());
        assert (map2 != null);
        String[] stringArray = afl.and();
        for (int i = 0; i < this.pqv; ++i) {
            afk afk2 = (afk)map2.get(stringArray[this.pqx + i]);
            assert (afk2 != null);
            assert (this.pqo > 0);
            gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.znk.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(this.pqo);
            gsk2.setSourceObjectGUID(null);
            gsk2.setTargetObjectGUID(null);
            SFVector3 sFVector32 = new SFVector3(afk2.amy());
            sFVector32.add(sFVector3);
            gsk2.adm(sFVector32);
            this.MessageDelegator.abd(gsk2);
        }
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

    public duw jta() {
        return this.znk;
    }

    public void aab(duw duw2) {
        this.znk = duw2;
    }
}

