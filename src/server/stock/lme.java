// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class lme
extends fui {
    private dsy dF = null;

    public lme() {
        super(SFStateObjectConstants$EventPropertyTypes.ATTRIBUTE);
        this.gUr = new hyr[4];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
        this.gUr[3] = new hyr(this, 8);
    }

    public dsy cnq() {
        return this.dF;
    }

    public void j(dsy dsy2) {
        this.dF = dsy2;
    }

    @Override
    public all cl(int n2) {
        fpy fpy2 = null;
        switch (this.dF.getDataType()) {
            case 0: {
                fpy2 = this.cnr();
                break;
            }
            case 1: {
                fpy2 = this.cns();
                break;
            }
            case 2: {
                fpy2 = this.cnt();
                break;
            }
            case 3: {
                fpy2 = this.cnu();
                break;
            }
            case 4: {
                fpy2 = this.cnv();
                break;
            }
            case 5: {
                fpy2 = this.cnw();
                break;
            }
            case 6: {
                fpy2 = this.cnx();
                break;
            }
            case 7: {
                fpy2 = this.cny();
                break;
            }
            default: {
                return null;
            }
        }
        if (this.ur(1) > n2 && !this.gUq) {
            fpy2.aGI = 1;
            return fpy2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            fpy2.aGI |= 1;
        }
        if (this.ur(8) > n2) {
            fpy2.aGI |= 8;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            fpy2.aGI = 4;
        }
        return fpy2;
    }

    private hgw cnr() {
        hgw hgw2 = new hgw();
        hgw2.tj = this.dF.getType();
        hgw2.dYy = ((exf)this.dF).getBooleanValue();
        return hgw2;
    }

    private fyr cns() {
        bee bee2 = (bee)this.dF;
        fyr fyr2 = new fyr();
        fyr2.tj = this.dF.getType();
        fyr2.EnchantmentType = bee2.Ke();
        fyr2.Q = bee2.Kf();
        fyr2.IngredientResourceTypes = bee2.Kg();
        return fyr2;
    }

    private jph cnt() {
        jph jph2 = new jph();
        jph2.tj = this.dF.getType();
        jph2.ake = ((efr)this.dF).OX();
        jph2.fiI = ((efr)this.dF).aBR();
        return jph2;
    }

    private zj cnu() {
        zj zj2 = new zj();
        zj2.tj = this.dF.getType();
        zj2.Value = ((biu)this.dF).NS();
        return zj2;
    }

    private lzp cnv() {
        lzp lzp2 = new lzp();
        lzp2.tj = this.dF.getType();
        lzp2.jxj = ((jeh)this.dF).bOW();
        return lzp2;
    }

    private jcs cnw() {
        jcs jcs2 = new jcs();
        jcs2.tj = this.dF.getType();
        return jcs2;
    }

    private fpv cnx() {
        fpv fpv2 = new fpv();
        fpv2.tj = this.dF.getType();
        fpv2.blw = ((avv)this.dF).FD();
        return fpv2;
    }

    private del cny() {
        del del2 = new del();
        del2.tj = this.dF.getType();
        del2.Value = ((eme)this.dF).getStringValue();
        return del2;
    }

    public String toString() {
        return "SFAttributeEventProperty: Attribute='" + this.dF.getName() + "' AttributeValue=" + this.dF;
    }
}

