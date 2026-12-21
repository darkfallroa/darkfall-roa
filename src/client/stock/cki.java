// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cki {
    private int pra = 0;
    private int prb = 0;
    private int prc = 0;
    private SFGUID[] prd = null;
    private int pre = 0;
    private boolean prf = false;
    private cjc dhq = null;
    private ekm MessageDelegator = null;
    private boolean prg = false;
    private int prh = -1;
    private int pri = 0;
    private int prj = 0;
    private final boolean prk;

    public cki(boolean bl) {
        this.prk = bl;
    }

    public void aae(String string, int n, int n2) {
        afk afk2;
        assert (this.dhq != null);
        this.prj = 0;
        this.prh = n2;
        if (this.prh <= 0) {
            return;
        }
        assert (this.prh > 0);
        this.prg = true;
        Map map2 = afl.acb(this.dhq.getFileName());
        if (map2 == null) {
            this.prj = 0;
            return;
        }
        String[] stringArray = afl.and();
        this.pri = afl.aca(string);
        if (this.pri < 0) {
            this.prj = 0;
            return;
        }
        for (int i = 0; i < n && (afk2 = (afk)map2.get(stringArray[this.pri + i])) != null; ++i) {
            this.prj = i + 1;
        }
    }

    public void aaf(String string, int n, int n2) {
        afk afk2;
        assert (this.dhq != null);
        this.pre = n2;
        this.prb = 0;
        Map map2 = afl.acb(this.dhq.getFileName());
        if (map2 == null) {
            this.prb = 0;
            return;
        }
        String[] stringArray = afl.and();
        this.prc = afl.aca(string);
        if (this.prc < 0) {
            this.prb = 0;
            return;
        }
        for (int i = 0; i < n && (afk2 = (afk)map2.get(stringArray[this.prc + i])) != null; ++i) {
            this.prb = i + 1;
        }
    }

    private int aid(float f) {
        return this.pre;
    }

    public void aab(afu afu2, float f) {
        if (this.prb <= 0) {
            return;
        }
        if (this.dhq == null) {
            return;
        }
        float f2 = afu2.aom();
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > f) {
            f2 = f;
        }
        float f3 = f2 / f;
        float f4 = 1.0f - f3;
        float f5 = this.prb;
        int n = (int)(f5 * f4);
        int n2 = this.pra;
        if (n > this.prb) {
            n = this.prb;
        }
        if (n2 == n) {
            return;
        }
        int n3 = 0;
        int n4 = 0;
        boolean bl = true;
        if (n > n2) {
            n3 = n - n2;
            n4 = n2 + n3;
            assert (n4 <= this.prb);
        } else {
            n3 = n2 - n;
            n4 = n2 - n3;
            assert (n4 >= 0);
            bl = false;
        }
        assert (n3 != 0);
        if (bl) {
            int n5 = 0;
            for (int i = this.pra; i < n4; ++i) {
                ++n5;
                this.aaq(i, f3);
            }
            this.pra += n5;
        } else {
            int n6 = 0;
            for (int i = this.pra; i > 0 && i > n4; --i) {
                ++n6;
                this.bem(i - 1);
            }
            this.pra -= n6;
        }
    }

    private void aaq(int n, float f) {
        SFGUID sFGUID = this.MessageDelegator.azx(net.bowk);
        if (this.prd == null) {
            this.prd = new SFGUID[this.prb];
            for (int i = 0; i < this.prb; ++i) {
                this.prd[i] = null;
            }
        }
        SFGUID sFGUID2 = null;
        Map map2 = null;
        sFGUID2 = this.dhq.getGUID();
        map2 = afl.acb(this.dhq.getFileName());
        this.prd[n] = sFGUID;
        assert (map2 != null);
        assert (sFGUID2 != null);
        String[] stringArray = afl.and();
        int n2 = this.prc;
        afk afk2 = (afk)map2.get(stringArray[n2 + n]);
        assert (afk2 != null);
        int n3 = this.aid(f);
        assert (n3 > 0);
        SFGUID sFGUID3 = net.bpfw;
        if (this.ger()) {
            sFGUID3 = net.bpfx;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.dhq.getGUID(), sFGUID3);
        gsk2.setSpecialEffectType(n3);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(sFGUID2);
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        gsk2.adm(sFVector3);
        gsk2.aix(sFGUID);
        this.MessageDelegator.abd(gsk2);
    }

    private void bem(int n) {
        assert (this.prd != null);
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        sFGUID = this.prd[n];
        assert (sFGUID != null);
        this.prd[n] = null;
        sFGUID2 = this.dhq.getGUID();
        SFGUID sFGUID3 = net.bpfw;
        if (this.ger()) {
            sFGUID3 = net.bpfx;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.dhq.getGUID(), sFGUID3);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.MessageDelegator.abd(gsm2);
    }

    public void gep() {
        if (!this.prg) {
            return;
        }
        if (this.prj <= 0) {
            return;
        }
        if (this.dhq == null) {
            return;
        }
        Map map2 = null;
        map2 = afl.acb(this.dhq.getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        for (int i = 0; i < this.prj; ++i) {
            afk afk2 = (afk)map2.get(stringArray[this.pri + i]);
            assert (afk2 != null);
            assert (this.prh > 0);
            SFGUID sFGUID = net.bpfw;
            if (this.ger()) {
                sFGUID = net.bpfx;
            }
            gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.dhq.getGUID(), sFGUID);
            gsk2.setSpecialEffectType(this.prh);
            gsk2.setSourceObjectGUID(null);
            gsk2.setTargetObjectGUID(null);
            SFVector3 sFVector3 = new SFVector3(afk2.amy());
            sFVector3.add(this.dhq.gaw());
            gsk2.adm(sFVector3);
            this.MessageDelegator.abd(gsk2);
        }
    }

    public void cleanUp() {
        if (this.prd != null) {
            for (int i = 0; i < this.prd.length; ++i) {
                if (this.prd[i] == null) continue;
                SFGUID sFGUID = net.bpfw;
                if (this.ger()) {
                    sFGUID = net.bpfx;
                }
                gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.dhq.getGUID(), sFGUID);
                gsm2.ajtn = 1;
                gsm2.hjp = this.prd[i];
                this.MessageDelegator.abd(gsm2);
                this.prd[i] = null;
            }
            this.prd = null;
        }
        this.gep();
    }

    public cjc gdz() {
        return this.dhq;
    }

    public void aad(cjc cjc2) {
        this.dhq = cjc2;
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public boolean geq() {
        return this.prf;
    }

    public void amu(boolean bl) {
        this.prf = bl;
    }

    public final boolean ger() {
        return this.prk;
    }
}

