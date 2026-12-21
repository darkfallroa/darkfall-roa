// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class bbd {
    private int hoh;
    private String hoi;
    private String hoj;
    private String hok;
    private String hol;
    private String hom;
    private String hon;
    private String hoo;
    private String hop;
    private String hoq;
    private String hor;
    private String hos;
    private String hot;
    private String hou;
    private String hov;
    private String how;
    private float hox;
    private float hoy;
    private float hoz;
    private String hpa = null;
    private String hpb = null;
    private String hpc = null;
    private String hpd = null;
    private String hpe = null;
    private String hpf = null;
    private String hpg = null;
    private int hph;
    private int hpi;
    private int hpj;
    private int hpk;
    private int hpl;
    private int hpm;
    private int hpn;
    private int hpo;
    private int hpp;
    private int hpq;
    private int hpr;
    private int hps;
    private int hpt;
    private int hpu;
    private float hpv;
    private int hpw;
    private float hpx;
    private float hpy;
    private float hpz;
    private float hqa;
    private float hqb;
    private float hqc;
    private float hqd;
    private float hqe;
    private float hqf;
    private float hqg;
    private float hqh;
    private float hqi;
    private float hqj;
    private List hqk = ner.dwb(20);

    public void afk(String string) {
        int n = this.aac(string, true);
        this.hqk.add(new Integer(n));
    }

    public String ckt() {
        return SFGamelogicInfo.sby().dww(this.hoh);
    }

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

    public String ckx() {
        return this.hoo;
    }

    public void afo(String string) {
        this.hoo = string;
    }

    public String cky() {
        return this.hop;
    }

    public void afp(String string) {
        this.hop = string;
    }

    public String ckz() {
        return this.hoq;
    }

    public void afq(String string) {
        this.hoq = string;
    }

    public String cla() {
        return this.hor;
    }

    public void afr(String string) {
        this.hor = string;
    }

    public String clb() {
        return this.hos;
    }

    public void afs(String string) {
        this.hos = string;
    }

    public String clc() {
        return this.hot;
    }

    public void aft(String string) {
        this.hot = string;
    }

    public String cld() {
        return this.hou;
    }

    public void afu(String string) {
        this.hou = string;
    }

    public String cle() {
        return this.hov;
    }

    public void afv(String string) {
        this.hov = string;
    }

    public String clf() {
        return this.hon;
    }

    public void afw(String string) {
        this.hon = string;
    }

    public String clg() {
        return this.hol;
    }

    public void afx(String string) {
        this.hol = string;
    }

    public String clh() {
        return this.hoj;
    }

    public void afy(String string) {
        this.hoj = string;
    }

    public int cli() {
        return this.hoh;
    }

    public void aps(int n) {
        this.hoh = n;
    }

    public void clj() {
        this.cll();
        this.clk();
    }

    private void clk() {
        this.hph = this.aac(this.hoi, true);
        this.hpi = this.aac(this.hoj, true);
        this.hpj = this.aac(this.hok, true);
        this.hpk = this.aac(this.hol, true);
        this.hpl = this.aac(this.hom, true);
    }

    private void cll() {
        this.hpm = this.aad(this.hon, false);
        this.hpn = this.aad(this.hoo, false);
        this.hpo = this.aad(this.hop, false);
        this.hpp = this.aad(this.hoq, false);
        this.hpq = this.aad(this.hor, false);
        this.hpr = this.aad(this.hos, false);
        this.hps = this.aad(this.hot, false);
        this.hpt = this.aad(this.hou, false);
        this.hpu = this.aad(this.hov, false);
        this.hpw = this.aad(this.how, false);
    }

    private int aac(String string, boolean bl) {
        int n;
        if (string == null || string.equals("")) {
            if (!bl) {
                return -1;
            }
            assert (false);
        }
        if ((n = SFSpecialEffectConstants.ago(string)) <= 0 && bl) assert (false);
        return n;
    }

    private int aad(String string, boolean bl) {
        int n;
        if (string == null || string.equals("")) {
            if (!bl) {
                return -1;
            }
            assert (false);
        }
        if ((n = SFGamelogicInfo.sby().arm(string)) <= 0 && bl) assert (false);
        return n;
    }

    public int clm() {
        return this.hpl;
    }

    public void apt(int n) {
        this.hpl = n;
    }

    public int cln() {
        return this.hpj;
    }

    public void apu(int n) {
        this.hpj = n;
    }

    public int clo() {
        return this.hpi;
    }

    public void apv(int n) {
        this.hpi = n;
    }

    public int clp() {
        return this.hph;
    }

    public void apw(int n) {
        this.hph = n;
    }

    public int clq() {
        return this.hpn;
    }

    public void apx(int n) {
        this.hpn = n;
    }

    public int clr() {
        return this.hpo;
    }

    public void apy(int n) {
        this.hpo = n;
    }

    public int cls() {
        return this.hpp;
    }

    public void apz(int n) {
        this.hpp = n;
    }

    public int clt() {
        return this.hpq;
    }

    public void aqa(int n) {
        this.hpq = n;
    }

    public int clu() {
        return this.hpr;
    }

    public void aqb(int n) {
        this.hpr = n;
    }

    public int clv() {
        return this.hps;
    }

    public void aqc(int n) {
        this.hps = n;
    }

    public int clw() {
        return this.hpt;
    }

    public void aqd(int n) {
        this.hpt = n;
    }

    public int clx() {
        return this.hpu;
    }

    public void aqe(int n) {
        this.hpu = n;
    }

    public int cly() {
        return this.hpm;
    }

    public void aqf(int n) {
        this.hpm = n;
    }

    public int clz() {
        return this.hpk;
    }

    public void aqg(int n) {
        this.hpk = n;
    }

    public String cma() {
        return this.hpb;
    }

    public void afz(String string) {
        this.hpb = string;
    }

    public String cmb() {
        return this.hpa;
    }

    public void aga(String string) {
        this.hpa = string;
    }

    public String cmc() {
        return this.hpg;
    }

    public void agb(String string) {
        this.hpg = string;
    }

    public String cmd() {
        return this.hpc;
    }

    public void agc(String string) {
        this.hpc = string;
    }

    public String cme() {
        return this.hpe;
    }

    public void agd(String string) {
        this.hpe = string;
    }

    public String cmf() {
        return this.hpd;
    }

    public void age(String string) {
        this.hpd = string;
    }

    public String cmg() {
        return this.hpf;
    }

    public void agf(String string) {
        this.hpf = string;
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

    public String cmk() {
        return this.how;
    }

    public void agg(String string) {
        this.how = string;
    }

    public int cml() {
        return this.hpw;
    }

    public void aqh(int n) {
        this.hpw = n;
    }

    public float cmm() {
        return this.hpv;
    }

    public void acu(float f) {
        this.hpv = f;
    }

    public void acv(float f) {
        this.hpx = f;
    }

    public float cmn() {
        return this.hpx;
    }

    public void acw(float f) {
        this.hpy = f;
    }

    public float cmo() {
        return this.hpy;
    }

    public void acx(float f) {
        this.hpz = f;
    }

    public float cmp() {
        return this.hpz;
    }

    public void acy(float f) {
        this.hqa = f;
    }

    public float cmq() {
        return this.hqa;
    }

    public void acz(float f) {
        this.hqb = f;
    }

    public float cmr() {
        return this.hqb;
    }

    public void ada(float f) {
        this.hqc = f;
    }

    public float cms() {
        return this.hqc;
    }

    public void adb(float f) {
        this.hqd = f;
    }

    public float cmt() {
        return this.hqd;
    }

    public void adc(float f) {
        this.hqe = f;
    }

    public float cmu() {
        return this.hqe;
    }

    public void add(float f) {
        this.hqf = f;
    }

    public float cmv() {
        return this.hqf;
    }

    public void ade(float f) {
        this.hqg = f;
    }

    public float cmw() {
        return this.hqg;
    }

    public void adf(float f) {
        this.hqh = f;
    }

    public float cmx() {
        return this.hqh;
    }

    public void adg(float f) {
        this.hqi = f;
    }

    public float cmy() {
        return this.hqi;
    }

    public void adh(float f) {
        this.hqj = f;
    }

    public float cmz() {
        return this.hqj;
    }
}

