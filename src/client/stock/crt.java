// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class crt {
    private ekm MessageDelegator = null;
    private bbg qzb = null;
    private float qzc = 0.0f;
    private float qzd = 0.0f;
    private SFGUID qze = null;
    private double cbd = -1.0;
    private dqd kwe;
    private SFGUID ccoo = null;

    public void aab(dqd dqd2) {
        this.kwe = dqd2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.cbd > sFGameTime.TotalTime) {
            return;
        }
        if (this.qzb.cnv()) {
            return;
        }
        this.qzc += this.qzb.cnp() * this.qzb.cnm();
        if (this.qzc > this.qzb.cns()) {
            this.qzc = this.qzb.cns();
        }
        this.cbd = sFGameTime.TotalTime + 1.0;
    }

    private boolean ajd(float f) {
        if (f <= 0.0f) {
            return false;
        }
        if (this.qzb.cnv()) {
            return false;
        }
        return !(this.qzc < 1.0f);
    }

    private int aan(int n, boolean bl) {
        if (bl) {
            if ((float)n > this.qzd) {
                n = (int)this.qzd;
                this.qzd = 0.0f;
                this.qzc = 0.0f;
                return n;
            }
            this.qzd -= (float)n;
        } else {
            if ((float)n > this.qzc) {
                n = (int)this.qzc;
                this.qzc = 0.0f;
                return n;
            }
            this.qzc -= (float)n;
        }
        return n;
    }

    public void aab(SFCityServer$InvulnerableState sFCityServer$InvulnerableState) {
        float f = 1.0f;
        if (sFCityServer$InvulnerableState.equals((Object)SFCityServer$InvulnerableState.Invulnerable)) {
            f = 0.75f;
        }
        this.qzb.adi(f);
    }

    public void bow(SFGUID sFGUID) {
        this.ccoo = sFGUID;
    }

    private boolean aac(eqn eqn2) {
        if (eqn2 == null || eqn2.dbz == null || this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return false;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(eqn2.dbz);
        return sFObject instanceof aiq && ((aiq)sFObject).bas();
    }

    public void aaa(eqn eqn2) {
        eqo eqo2 = (eqo)this.MessageDelegator.aap(19461, this.qze, eqn2.aej());
        this.MessageDelegator.aab(eqn2, eqo2);
        float f = eqn2.SkillLevel / 100.0f;
        SFGUID sFGUID = this.ccoo;
        this.ccoo = null;
        if (sFGUID != null && this.qzb.cnv()) {
            int[] nArray;
            pzz pzz2 = pzz.uqs();
            int n = eqn2.ccrd || this.aac(eqn2) ? 1 : Integer.MAX_VALUE;
            int[] nArray2 = nArray = pzz2 != null ? pzz2.aab(sFGUID, f, n) : null;
            if (nArray != null) {
                ddr ddr2;
                if (nArray[0] > 0 && nArray[1] > 0) {
                    ddr2 = new ddr();
                    ddr2.ResourceType = nArray[0];
                    ddr2.gjm = nArray[1];
                    eqo2.afuj = ddr2;
                }
                if (nArray[2] > 0 && nArray[3] > 0) {
                    ddr2 = new ddr();
                    ddr2.ResourceType = nArray[2];
                    ddr2.gjm = nArray[3];
                    eqo2.afuk = ddr2;
                }
            }
            this.MessageDelegator.abd(eqo2);
            return;
        }
        eqo2.afuj = this.aje(f);
        if (eqo2.afuj != null) {
            eqo2.afuk = this.ajf(f);
        }
        if (eqo2.afuj != null && this.qzb.cnv()) {
            eqo2.aful = this.ajg(f);
        }
        this.MessageDelegator.abd(eqo2);
    }

    public ddr aje(float f) {
        if (!this.ajd(f)) {
            return null;
        }
        float f2 = 0.5f + 0.5f * (float)Math.random();
        float f3 = this.qzb.cno() * f * f2;
        int n = (int)Math.ceil(f3);
        if (n < 1) {
            return null;
        }
        int n2 = this.qzb.cnl();
        if (n2 <= 0) {
            return null;
        }
        if ((n = this.aan(n, false)) < 1) {
            return null;
        }
        ddr ddr2 = new ddr();
        ddr2.gjm = n;
        ddr2.ResourceType = n2;
        return ddr2;
    }

    public ddr ajf(float f) {
        if (!this.ajd(f)) {
            return null;
        }
        List list = this.qzb.cnq();
        int n = -1;
        int n2 = 0;
        for (Float f2 : list) {
            if ((double)f2.floatValue() > Math.random()) {
                n = n2;
            }
            ++n2;
        }
        if (n == -1) {
            return null;
        }
        if (this.qzb.cnr().isEmpty()) {
            return null;
        }
        int n3 = (Integer)this.qzb.cnr().get(n);
        assert (n3 > 0);
        float f3 = 0.5f + 0.5f * (float)Math.random();
        float f4 = this.qzb.aqm(n).floatValue() * f * f3;
        int n4 = (int)Math.ceil(f4);
        if (n4 < 1) {
            return null;
        }
        ddr ddr2 = new ddr();
        ddr2.gjm = n4;
        ddr2.ResourceType = n3;
        return ddr2;
    }

    public ddr ajg(float f) {
        if (!this.ajd(f) && !this.qzb.cnv()) {
            return null;
        }
        float f2 = this.qzb.cnx();
        boolean bl = false;
        if ((double)f2 > Math.random()) {
            bl = true;
        }
        if (!bl) {
            return null;
        }
        if (this.qzb.cnw() <= 0) {
            return null;
        }
        int n = this.qzb.cnw();
        assert (n > 0);
        float f3 = 0.5f + 0.5f * (float)Math.random();
        float f4 = this.qzb.cny() * f * f3;
        int n2 = (int)Math.ceil(f4);
        if (n2 < 1) {
            return null;
        }
        this.aan(n2, true);
        ddr ddr2 = new ddr();
        ddr2.gjm = n2;
        ddr2.ResourceType = n;
        return ddr2;
    }

    public SFGUID gxz() {
        return this.qze;
    }

    public void awm(SFGUID sFGUID) {
        this.qze = sFGUID;
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public bbg gya() {
        return this.qzb;
    }

    public void aaa(bbg bbg2) {
        assert (bbg2 != null);
        this.qzb = bbg2;
        this.qzc = this.qzb.cnn();
    }

    public float gyb() {
        return this.qzc;
    }
}

