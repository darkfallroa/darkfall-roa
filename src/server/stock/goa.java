// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class goa
extends alc
implements fzu {
    private final boolean cNQ;
    private final ixa cNP;
    private final att aEX;
    private final bcs aK;
    private final ajl hwp;
    private final fow hwq;
    private final aur hwr;

    public goa(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ixa ixa2, ajl ajl2, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize);
        this.aK = bcs2;
        this.cNP = ixa2;
        this.hwr = aur.gb(this.cNP.br());
        this.hwp = ajl2;
        this.cNQ = bl2;
        this.aEX = new att((hnf)bcs2, "Sprite", SFPoint.ZERO, SFSize.llm, this.hwr.kS());
        this.c(this.aEX);
        if (this.hwr.zu()) {
            this.hwq = new fow(bcs2, "Quantity", SFPoint.ZERO, SFSize.llm, this.aK.kDv, "" + ixa2.eo());
            this.c(this.hwq);
        } else {
            this.hwq = null;
        }
        this.bfg();
    }

    @Override
    public void cL() {
        super.cL();
        this.bfg();
    }

    @Override
    public void cK() {
        Object object;
        efr efr2;
        super.cK();
        ArrayList arrayList = kvs.cgy();
        this.aK.a(null, this.hwr, (List)arrayList);
        if (this.cNP.eo() != 1) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOd, new ezl(this.cNP.eo())).h()));
        }
        if ((efr2 = this.jt(1104)) != null) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOf, new hya(efr2.OX())).h()));
        }
        Object object2 = this.jt(1232);
        Object object3 = this.jt(1234);
        if (object2 != null && object3 != null) {
            object = eab.eOm.a(new jhx(((efr)object2).OX()), new jhx(((efr)object3).OX()));
            arrayList.add(new az(this.aK.dED, eab.eWg.a(new hbe[]{eab.eOl, object}).h()));
        }
        if ((object2 = this.jt(1088)) != null) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOn, new jhx(((efr)object2).OX())).h()));
        }
        if ((object2 = this.lE(1360)) != null) {
            object3 = new lns(((eme)object2).getStringValue());
            arrayList.add(new az(this.aK.dED, eab.eWg.a(new hbe[]{eab.eOe, object3}).h()));
        }
        if ((object2 = (fmy)hsj.bwd().get(this.cNP.getResourceName())) != null) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOp, new jhx(((fmy)object2).ghU)).h()));
        }
        if ((object2 = this.jt(640)) != null) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOo, new jhx(((efr)object2).OX())).h()));
        }
        if ((object2 = this.jt(624)) != null) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOq, new jhx(((efr)object2).OX())).h()));
        }
        if ((object2 = this.jt(768)) != null && ((efr)object2).OX() > 0.0f) {
            arrayList.add(new az(this.aK.dED, eab.eWg.a(new lns(((dsy)object2).getName()), new jhx(((efr)object2).OX())).h()));
        }
        if (hsj.bvJ().isDescendant(this.cNP.br(), lft.leW)) {
            object3 = this.lE(9632);
            object = object3 == null ? "" : ((eme)object3).getStringValue();
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOj, new lns((String)object)).h()));
            Object object4 = this.ju(1248);
            int n2 = object4 == null ? 0 : ((biu)object4).NS();
            arrayList.add(new az(this.aK.dED, eab.eWg.a(eab.eOJ, new vv(n2)).h()));
        }
        if (this.bgV()) {
            arrayList.add(new az(this.aK.kEC, new lns(" ").h()));
            arrayList.add(new az(this.aK.kED, new lns("Protections:").h()));
            arrayList.add(new az(this.aK.kED, new lns("-------------").h()));
            object3 = this.aK.dED;
            object2 = this.jt(1680);
            if (object2 != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOr, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(1744)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOB, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(6416)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOD, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(1936)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOs, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(2096)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOt, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(2704)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOu, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(3248)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOv, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(3280)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOw, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(4464)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOE, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(3536)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOx, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(3568)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOF, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(4016)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOC, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(4496)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOy, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(4912)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOz, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(5536)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOA, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
            if ((object2 = this.jt(4208)) != null && ((efr)object2).OX() != 0.0f) {
                object = eab.eWg.a(eab.eOG, new jhx(((efr)object2).OX()));
                arrayList.add(new az((ca)object3, ((hbe)object).h()));
            }
        }
        int n3 = 0;
        for (Object object4 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
            ca ca2 = this.aK.dED;
            bee bee2 = this.lG(((SFEnchantmentConstants$EnchantmentType)((Object)object4)).AttributeType);
            if (bee2 == null || bee2.getEnchantmentInfo() == null) continue;
            if (n3 == 0) {
                arrayList.add(new az(this.aK.kEC, new lns(" ").h()));
                arrayList.add(new az(this.aK.kED, new lns("Enchantments:").h()));
                arrayList.add(new az(this.aK.kED, new lns("----------------").h()));
            }
            ++n3;
            bhq bhq2 = new bhq(bee2.getEnchantmentName(), bee2.Kf());
            arrayList.add(new az(ca2, ((hbe)bhq2).h()));
        }
        this.aK.a(this.aEX.kS(), arrayList);
    }

    @Override
    protected gdn eF() {
        return this.aK.iqs;
    }

    private biu ju(int n2) {
        if (this.cNP == null || this.cNP.ey() == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.cNP.ey().length; ++i2) {
            if (this.cNP.ey()[i2].getType() != n2 || !(this.cNP.ey()[i2] instanceof biu)) continue;
            return (biu)this.cNP.ey()[i2];
        }
        return null;
    }

    private eme lE(int n2) {
        if (this.cNP == null || this.cNP.ey() == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.cNP.ey().length; ++i2) {
            if (this.cNP.ey()[i2].getType() != n2 || !(this.cNP.ey()[i2] instanceof eme)) continue;
            return (eme)this.cNP.ey()[i2];
        }
        return null;
    }

    private efr jt(int n2) {
        if (this.cNP == null || this.cNP.ey() == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.cNP.ey().length; ++i2) {
            if (this.cNP.ey()[i2].getType() != n2 || !(this.cNP.ey()[i2] instanceof efr)) continue;
            return (efr)this.cNP.ey()[i2];
        }
        return null;
    }

    private bee lG(int n2) {
        if (this.cNP == null || this.cNP.ey() == null) {
            return null;
        }
        for (int i2 = 0; i2 < this.cNP.ey().length; ++i2) {
            if (this.cNP.ey()[i2].getType() != n2 || !(this.cNP.ey()[i2] instanceof bee)) continue;
            return (bee)this.cNP.ey()[i2];
        }
        return null;
    }

    private boolean bgV() {
        if (this.jt(1680) != null) {
            return true;
        }
        if (this.jt(1744) != null) {
            return true;
        }
        if (this.jt(6416) != null) {
            return true;
        }
        if (this.jt(1936) != null) {
            return true;
        }
        if (this.jt(2096) != null) {
            return true;
        }
        if (this.jt(2704) != null) {
            return true;
        }
        if (this.jt(3248) != null) {
            return true;
        }
        if (this.jt(3280) != null) {
            return true;
        }
        if (this.jt(4464) != null) {
            return true;
        }
        if (this.jt(3536) != null) {
            return true;
        }
        if (this.jt(3568) != null) {
            return true;
        }
        if (this.jt(4016) != null) {
            return true;
        }
        if (this.jt(4496) != null) {
            return true;
        }
        if (this.jt(4912) != null) {
            return true;
        }
        if (this.jt(5536) != null) {
            return true;
        }
        return this.jt(4208) != null;
    }

    private void bfg() {
        int n2 = this.getWidth();
        int n3 = this.getHeight();
        if (n2 > 4 && n3 > 4) {
            int n4 = this.aEX.kS().ang.W;
            int n5 = this.aEX.kS().ang.H;
            float f2 = 1.0f;
            if (n4 > n2 || n4 > n3) {
                float f3 = (float)n2 / (float)n4;
                float f4 = (float)n3 / (float)n5;
                f2 = f3 < f4 ? f3 : f4;
                n4 = (int)((float)n4 * f2);
                n5 = (int)((float)n5 * f2);
            }
            int n6 = (n2 - n4) / 2;
            int n7 = (n3 - n5) / 2;
            this.aEX.f(n6, n7, n4, n5);
            this.aEX.d(f2, f2);
            if (this.hwq != null) {
                this.hwq.f(n2 - 48, n3 - 12, 48, 12);
            }
        }
    }

    @Override
    protected void G() {
        super.G();
        if (!this.fvt.btn()) {
            this.aK.bAE.b(this, this.aK.bsZ());
        }
    }

    @Override
    public void df() {
    }

    @Override
    public void dh() {
        this.aEX.b(SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    public boolean a(alc alc2, boolean bl2) {
        if (!this.cNQ) {
            return false;
        }
        if (!(alc2 instanceof eio)) {
            return false;
        }
        eio eio2 = (eio)alc2;
        if (eio2.fhC.fnS != SFInventoryConstants$InventoryType.INVENTORY_BACKPACK) {
            return false;
        }
        if (bl2) {
            return true;
        }
        this.hwp.a(this.cNP);
        return false;
    }

    @Override
    public void dg() {
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.aK.bAE.acF() && !this.aK.bAE.acz()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aK.byg.kbh);
        }
        this.aEX.b(sFColorRGBA);
    }
}

