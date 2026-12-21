// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jwe
extends jvy {
    private static final int awar = isb.artf;
    private final jwg[] awas;
    public ndk awat = new jwf(this);

    public jwe(SFGuiDarkfall sFGuiDarkfall) {
        this(sFGuiDarkfall, jwe.aad(sFGuiDarkfall));
    }

    private jwe(SFGuiDarkfall sFGuiDarkfall, jwg[] jwgArray) {
        super(sFGuiDarkfall, null, "MINIMAP", 319, lll.bdcy, jwe.aaa(jwgArray));
        this.awas = jwgArray;
        this.bat(true);
    }

    @Override
    protected void lxh() {
        this.bat(false);
        super.lxh();
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = this.amlx.annr.amuf;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfx, sFSize);
        jwg jwg2 = this.awas[this.awae.sti()];
        hwh hwh2 = new hwh(this.amlx, null, sFPoint, sFSize, new hpi(this), this.cxe(256), this.awat, this.aaa(jwg2));
        ire ire2 = new ire(this.amlx, null, SFPoint.ZERO, sFSize.aav(hwh2.mpd().aorp.axdw.axud.piq()), jwg2.awaw, jwg2.awax);
        hwh2.aaz(ire2);
        return hwh2;
    }

    @Override
    protected void bet(boolean bl) {
        if (this.mfm()) {
            jwg jwg2 = this.awas[this.awae.sti()];
            hus hus2 = this.mfl();
            irc irc2 = (irc)hus2.pcu();
            hus2.aah(this.aaa(jwg2));
            irc2.aaa(jwg2.awaw, jwg2.awax, null);
        }
    }

    private final nlg aaa(jwg jwg2) {
        nlg nlg2 = nfb.bqtd.aad(jwg2.awav);
        return nlg2;
    }

    private static jwg[] aad(SFGuiDarkfall sFGuiDarkfall) {
        int n = awar + SFDarkfallConfig.bpkf.W + awar;
        int n2 = awar + SFDarkfallConfig.bpkf.H + awar;
        ncs ncs2 = new ncs(n2, n);
        for (int i = 0; i < n2; ++i) {
            for (int j = 0; j < n; ++j) {
                nkh nkh2 = jwe.aaa(sFGuiDarkfall, j, i);
                ncs2.aaa(i, j, nkh2);
            }
        }
        return new jwg[]{jwe.aaa(0.6f, ncs2), jwe.aaa(0.65f, ncs2), jwe.aaa(0.7f, ncs2), jwe.aaa(0.75f, ncs2), jwe.aaa(0.8f, ncs2), jwe.aaa(0.85f, ncs2), jwe.aaa(0.9f, ncs2), jwe.aaa(1.0f, ncs2), jwe.aaa(1.1f, ncs2), jwe.aaa(1.2f, ncs2), jwe.aaa(1.3f, ncs2), jwe.aaa(1.4f, ncs2), jwe.aaa(1.6f, ncs2), jwe.aaa(1.8f, ncs2), jwe.aaa(2.0f, ncs2), jwe.aaa(2.25f, ncs2), jwe.aaa(2.5f, ncs2), jwe.aaa(2.75f, ncs2), jwe.aaa(3.0f, ncs2)};
    }

    private static jwg aaa(float f, ncs ncs2) {
        return new jwg(new nlw(f), f, ncs2);
    }

    private static nkh aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        if (n < awar || n >= awar + SFDarkfallConfig.bpkf.W || n2 < awar || n2 >= awar + SFDarkfallConfig.bpkf.H) {
            if (n == awar - 1) {
                if (n2 == awar - 1) {
                    return sFGuiDarkfall.annr.amvp;
                }
                if (n2 == awar + SFDarkfallConfig.bpkf.H) {
                    return sFGuiDarkfall.annr.amvk;
                }
                if (n2 >= awar && n2 < awar + SFDarkfallConfig.bpkf.H) {
                    return sFGuiDarkfall.annr.amvm;
                }
            } else if (n == awar + SFDarkfallConfig.bpkf.W) {
                if (n2 == awar - 1) {
                    return sFGuiDarkfall.annr.amvn;
                }
                if (n2 == awar + SFDarkfallConfig.bpkf.H) {
                    return sFGuiDarkfall.annr.amvi;
                }
                if (n2 >= awar && n2 < awar + SFDarkfallConfig.bpkf.H) {
                    return sFGuiDarkfall.annr.amvl;
                }
            } else if (n >= awar && n < awar + SFDarkfallConfig.bpkf.W) {
                if (n2 == awar - 1) {
                    return sFGuiDarkfall.annr.amvo;
                }
                if (n2 == awar + SFDarkfallConfig.bpkf.H) {
                    return sFGuiDarkfall.annr.amvj;
                }
            }
            return sFGuiDarkfall.annr.amvq;
        }
        return (nkh)sFGuiDarkfall.annr.anlg.ajm(n2 -= awar, n -= awar);
    }

    private static nra aaa(jwg[] jwgArray) {
        nrd nrd2 = new nrd(0, jwgArray.length - 1, 1);
        nrc nrc2 = nrd2.stq();
        nrc2.eag(jwe.aab(jwgArray));
        return nrc2;
    }

    private static int aab(jwg[] jwgArray) {
        for (int i = 0; i < jwgArray.length; ++i) {
            if (jwgArray[i].awaw != 2.5f) continue;
            return i;
        }
        return -1;
    }

    private void bat(boolean bl) {
        this.amlx.mfz().bcat.aaa(bl, lll.bdds, this.awah);
        this.amlx.mfz().bcat.aaa(bl, lll.bddt, this.awai);
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.MINIMAP.triggerEvent();
    }
}

