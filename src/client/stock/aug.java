// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class aug
extends auw {
    private afm gqd = null;

    public aug() {
        super(SFStateObjectConstants$EventPropertyTypes.ATTRIBUTE);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 8);
    }

    public afm bzx() {
        return this.gqd;
    }

    public void aaj(afm afm2) {
        this.gqd = afm2;
    }

    @Override
    public atj alf(int n) {
        asz asz2 = null;
        switch (this.gqd.ane()) {
            case 0: {
                asz2 = this.bzy();
                break;
            }
            case 1: {
                asz2 = this.bzz();
                break;
            }
            case 2: {
                asz2 = this.caa();
                break;
            }
            case 3: {
                asz2 = this.cab();
                break;
            }
            case 4: {
                asz2 = this.cac();
                break;
            }
            case 5: {
                asz2 = this.cad();
                break;
            }
            case 6: {
                asz2 = this.caf();
                break;
            }
            case 7: {
                asz2 = this.cag();
                break;
            }
            case 8: {
                asz2 = this.cae();
                break;
            }
            default: {
                return null;
            }
        }
        if (this.alz(1) > n && !this.gri) {
            asz2.goz = 1;
            return asz2;
        }
        if (this.alz(2) > n && !this.gri) {
            asz2.goz |= 1;
        }
        if (this.alz(8) > n) {
            asz2.goz |= 8;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            asz2.goz = 4;
        }
        return asz2;
    }

    private atd bzy() {
        atd atd2 = new atd();
        atd2.dhv = this.gqd.getType();
        atd2.cxf = ((afs)this.gqd).aoa();
        return atd2;
    }

    private ati bzz() {
        aft aft2 = (aft)this.gqd;
        ati ati2 = new ati();
        ati2.dhv = this.gqd.getType();
        ati2.EnchantmentType = aft2.aoc();
        ati2.cxh = aft2.aog();
        ati2.IngredientResourceTypes = aft2.aoh();
        ati2.SkillType = aft2.aod();
        ati2.cxk = aft2.aoe();
        ati2.Probability = aft2.aof();
        return ati2;
    }

    private atl caa() {
        atl atl2 = new atl();
        atl2.dhv = this.gqd.getType();
        atl2.cxp = ((afu)this.gqd).aom();
        atl2.cxq = ((afu)this.gqd).aol();
        return atl2;
    }

    private atn cab() {
        atn atn2 = new atn();
        atn2.dhv = this.gqd.getType();
        atn2.Value = ((afx)this.gqd).aop();
        return atn2;
    }

    private atm cac() {
        atm atm2 = new atm();
        atm2.dhv = this.gqd.getType();
        atm2.cxr = ((afw)this.gqd).aoo();
        return atm2;
    }

    private ats cad() {
        ats ats2 = new ats();
        ats2.dhv = this.gqd.getType();
        return ats2;
    }

    private att cae() {
        att att2 = new att();
        att2.dhv = this.gqd.getType();
        att2.cze = ((SFRuneBookPositions)this.gqd).aqa();
        return att2;
    }

    private aty caf() {
        aty aty2 = new aty();
        aty2.dhv = this.gqd.getType();
        aty2.czi = ((agj)this.gqd).aqe();
        return aty2;
    }

    private atx cag() {
        atx atx2 = new atx();
        atx2.dhv = this.gqd.getType();
        atx2.Value = ((agi)this.gqd).aqc();
        return atx2;
    }

    public String toString() {
        return "SFAttributeEventProperty: Attribute='" + this.gqd.anh() + "' AttributeValue=" + String.valueOf(this.gqd);
    }
}

