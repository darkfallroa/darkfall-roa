// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class bbm {
    private int hym = -1;
    private String hoi = "";
    private int hph = 0;
    private String hom = "";
    private int hpl = 0;
    private String hol = "";
    private int hyn = 0;
    private String hok = "";
    private int hpj = 0;
    private String hoj = "";
    private int hpi = 0;
    private String hyo = "";
    private int hyp = 0;
    private String hyq = "";
    private int hyr = 0;
    private String hys = "";
    private String hyt = "";
    private String hyu = "";
    private String hyv = "";
    private String hpa = null;
    private String hpb = null;
    private String hpc = null;
    private String hpd = null;
    private String hpe = null;
    private String hpf = null;
    private String hpg = null;
    private float hox;
    private float hoy;
    private float hoz;
    private float hyw = 0.1f;
    private float hyx = 0.1f;
    private float MaxVelocity = 0.1f;
    private float hyy = 0.1f;
    private float hyz = 0.1f;
    private float hza = 0.1f;
    private float hzb = 0.1f;
    private float hzc = 0.0f;
    private float hzd = 0.0f;
    private float hze = 0.0f;
    private float hzf = 0.0f;
    private int hzg = -1;
    private int hzh = -1;
    private int hzi = 1;

    public String cku() {
        return this.hom;
    }

    public void afl(String string) {
        this.hom = string;
    }

    public String ckv() {
        return this.hok;
    }

    public void afm(String string) {
        this.hok = string;
    }

    public String ckw() {
        return this.hoi;
    }

    public void afn(String string) {
        this.hoi = string;
    }

    public String clg() {
        return this.hol;
    }

    public void afx(String string) {
        this.hol = string;
    }

    public int cpa() {
        return this.hym;
    }

    public void are(int n) {
        this.hym = n;
    }

    public String cpb() {
        return SFGamelogicInfo.sby().dww(this.hym);
    }

    public String cpc() {
        return this.hyo;
    }

    public void agq(String string) {
        this.hyo = string;
    }

    public void clj() {
        this.cll();
        this.clk();
    }

    private int aad(String string, boolean bl) {
        int n;
        if (string == null || string.equals("")) {
            if (!bl) {
                return -1;
            }
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("getResourceType() Unknown ResourceName: " + string));
            assert (false);
        }
        if ((n = SFGamelogicInfo.sby().arm(string)) <= 0 && bl) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("getResourceType() Unknown ResourceName: " + string));
            assert (false);
        }
        return n;
    }

    private void cll() {
        this.hzg = this.aad(this.hys, false);
        this.hzh = this.aad(this.hyt, false);
    }

    private void clk() {
        this.hph = SFSpecialEffectConstants.ago((String)this.hoi);
        if (this.hph <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hoi));
            assert (false);
        }
        this.hyn = SFSpecialEffectConstants.ago((String)this.hol);
        if (this.hyn <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hol));
            assert (false);
        }
        this.hpi = SFSpecialEffectConstants.ago((String)this.hoj);
        if (this.hpi <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hoj));
            assert (false);
        }
        this.hpj = SFSpecialEffectConstants.ago((String)this.hok);
        if (this.hpj <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hok));
            assert (false);
        }
        this.hyp = SFSpecialEffectConstants.ago((String)this.hyo);
        if (this.hyp <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hyo));
            assert (false);
        }
        this.hpl = SFSpecialEffectConstants.ago((String)this.hom);
        if (this.hpl <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hom));
            assert (false);
        }
        this.hyr = SFSpecialEffectConstants.ago((String)this.hyq);
        if (this.hpl <= 0) {
            nhv.aav((int)5, (String)"SFWaterVesselInfo", (String)("checkEffectValues() Unknown Effect: " + this.hyq));
            assert (false);
        }
    }

    public int cln() {
        return this.hpj;
    }

    public int cpd() {
        return this.hyp;
    }

    public int clp() {
        return this.hph;
    }

    public int cpe() {
        return this.hyn;
    }

    public String clh() {
        return this.hoj;
    }

    public void afy(String string) {
        this.hoj = string;
    }

    public int clo() {
        return this.hpi;
    }

    public String cpf() {
        return this.hyv;
    }

    public void agr(String string) {
        this.hyv = string;
    }

    public String cpg() {
        return this.hyu;
    }

    public void ags(String string) {
        this.hyu = string;
    }

    public float cmh() {
        return this.hox;
    }

    public void acr(float f) {
        this.hox = f;
    }

    public float cmi() {
        return this.hoy;
    }

    public void acs(float f) {
        this.hoy = f;
    }

    public float cmj() {
        return this.hoz;
    }

    public void act(float f) {
        this.hoz = f;
    }

    public float cph() {
        return this.hyw * 1.2f;
    }

    public void adr(float f) {
        this.hyw = f;
    }

    public float cpi() {
        return this.hyx * 1.2f;
    }

    public void ads(float f) {
        this.hyx = f;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity * 1.2f;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }

    public float cpj() {
        return this.hyz * 1.2f;
    }

    public void adt(float f) {
        this.hyz = f;
    }

    public float cpk() {
        return this.hza * 1.2f;
    }

    public void adu(float f) {
        this.hza = f;
    }

    public float cpl() {
        return this.hzb;
    }

    public void adv(float f) {
        this.hzb = f;
    }

    public String cpm() {
        return this.hys;
    }

    public void agt(String string) {
        this.hys = string;
    }

    public String cpn() {
        return this.hyt;
    }

    public void agu(String string) {
        this.hyt = string;
    }

    public int cpo() {
        return this.hzg;
    }

    public void arf(int n) {
        this.hzg = n;
    }

    public int cpp() {
        return this.hzh;
    }

    public void arg(int n) {
        this.hzh = n;
    }

    public String cmb() {
        return this.hpa;
    }

    public void aga(String string) {
        this.hpa = string;
    }

    public String cma() {
        return this.hpb;
    }

    public void afz(String string) {
        this.hpb = string;
    }

    public String cmd() {
        return this.hpc;
    }

    public void agc(String string) {
        this.hpc = string;
    }

    public String cmf() {
        return this.hpd;
    }

    public void age(String string) {
        this.hpd = string;
    }

    public String cme() {
        return this.hpe;
    }

    public void agd(String string) {
        this.hpe = string;
    }

    public String cmg() {
        return this.hpf;
    }

    public void agf(String string) {
        this.hpf = string;
    }

    public String cmc() {
        return this.hpg;
    }

    public void agb(String string) {
        this.hpg = string;
    }

    public float cpq() {
        return this.hzc;
    }

    public void adw(float f) {
        this.hzc = f;
    }

    public float cpr() {
        return this.hzd;
    }

    public void adx(float f) {
        this.hzd = f;
    }

    public float cps() {
        return this.hze;
    }

    public void ady(float f) {
        this.hze = f;
    }

    public float cpt() {
        return this.hzf;
    }

    public void adz(float f) {
        this.hzf = f;
    }

    public int clm() {
        return this.hpl;
    }

    public float cpu() {
        return this.hyy * 1.2f;
    }

    public void aea(float f) {
        this.hyy = f;
    }

    public final int cpv() {
        return this.hyr;
    }

    public final String cpw() {
        return this.hyq;
    }

    public final void agv(String string) {
        this.hyq = string;
    }

    public int cpx() {
        return this.hzi;
    }

    public void arh(int n) {
        this.hzi = n;
    }
}

