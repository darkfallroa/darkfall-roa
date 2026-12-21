// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoBaneful;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;

public class geu {
    private final jua hgW;
    private int aPE = 1;

    public geu(jua jua2) {
        this.hgW = jua2;
    }

    public void a(buk buk2, bee bee2) {
        assert (buk2 != null);
        assert (bee2 != null);
        if (bee2.getType() == 1616) {
            return;
        }
        if (bee2.Kh() != null) {
            return;
        }
        this.b(buk2, bee2);
    }

    public void u(buk buk2) {
        assert (buk2 != null);
        bee bee2 = (bee)buk2.js(1440);
        if (bee2 != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1456)) != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1568)) != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1584)) != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1600)) != null) {
            this.b(buk2, bee2);
        }
    }

    public void o(buk buk2) {
        assert (buk2 != null);
        bee bee2 = (bee)buk2.js(1440);
        if (bee2 != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1456)) != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1568)) != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1584)) != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1600)) != null) {
            this.c(buk2, bee2);
        }
    }

    public void v(buk buk2) {
        assert (buk2 != null);
        bee bee2 = (bee)buk2.js(1440);
        if (bee2 != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1456)) != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1568)) != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1584)) != null) {
            this.c(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1600)) != null) {
            this.c(buk2, bee2);
        }
    }

    public void w(buk buk2) {
        assert (buk2 != null);
        bee bee2 = (bee)buk2.js(1440);
        if (bee2 != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1456)) != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1568)) != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1584)) != null) {
            this.b(buk2, bee2);
        }
        if ((bee2 = (bee)buk2.js(1600)) != null) {
            this.b(buk2, bee2);
        }
    }

    private void b(buk buk2, bee bee2) {
        assert (buk2 != null);
        assert (bee2 != null);
        drx drx2 = (drx)this.hgW.aKg();
        hek hek2 = bee2.getEnchantmentInfo();
        if (hek2 instanceof SFEnchantmentInfoAddEffect) {
            SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect = (SFEnchantmentInfoAddEffect)hek2;
            drx2.atU().boB().a(sFEnchantmentInfoAddEffect, bee2.Kf());
        } else if (hek2 instanceof SFEnchantmentInfoBaneful) {
            SFEnchantmentInfoBaneful sFEnchantmentInfoBaneful = (SFEnchantmentInfoBaneful)hek2;
            drx2.atA().ResourceTypes = sFEnchantmentInfoBaneful.ResourceTypes;
            if (bee2.getType() == 1600) {
                drx2.atA().iXn = bee2.Kf();
            } else {
                drx2.atA().iXm = bee2.Kf();
            }
            drx2.atV();
        } else if (hek2 instanceof SFEnchantmentInfoCreatureAlteration) {
            assert (bee2.Kh() == null);
            SFEnchantmentInfoCreatureAlteration sFEnchantmentInfoCreatureAlteration = (SFEnchantmentInfoCreatureAlteration)hek2;
            bei bei2 = (bei)hsj.bvG().pi(sFEnchantmentInfoCreatureAlteration.EffectType);
            abm[] abmArray = bei2.Kl();
            if (abmArray == null || abmArray.length == 0) {
                dkh.c(5, "SFEnchantmentManager", "createEnchantment() Effect '" + bei2.getName() + "' has no attributealterations.");
                return;
            }
            float f2 = bee2.Kf();
            if (abmArray[0].ado < 0.0f && f2 > 0.0f) {
                f2 *= -1.0f;
            }
            int n2 = 0;
            if (bee2.Kj()) {
                n2 = 1;
            } else if (hsj.bvG().isDescendant(bei2.getType(), mk.ue)) {
                if (f2 < 0.0f) {
                    dkh.c(5, "SFEnchantmentManager", "createEnchantment() Modifier for effect '" + sFEnchantmentInfoCreatureAlteration.getEffectName() + "' has positive layer but negative modifiervalue.");
                    n2 = 3;
                } else {
                    n2 = 2;
                }
            } else if (f2 > 0.0f) {
                dkh.c(5, "SFEnchantmentManager", "createEnchantment() Modifier for effect '" + sFEnchantmentInfoCreatureAlteration.getEffectName() + "' has negative layer but positive modifiervalue.");
                n2 = 2;
            } else {
                n2 = 3;
            }
            dsr dsr2 = new dsr();
            dsr2.setGUID(this.hgW.getMessageDelegator().DT());
            dsr2.bm(-2.0);
            dsr2.Cb(n2);
            dsr2.kF(0);
            dsr2.Cc(0);
            dsr2.jU(drx2.getGUID());
            dsr2.Cd(drx2.br());
            dsr2.Ce(arc.aSM);
            dsr2.ab(sFEnchantmentInfoCreatureAlteration.EffectType);
            dsr2.lR(this.aPE++);
            dsr2.fU(sFEnchantmentInfoCreatureAlteration.AttributeType);
            dsr2.fd(f2);
            dsr2.fe(0.0f);
            dsr2.ff(f2);
            bee2.cJ(dsr2.getGUID());
            drx2.baZ().a(dsr2);
            if (bee2.getType() == 1440) {
                drx2.c(bee2);
            }
        } else if (!(hek2 instanceof SFEnchantmentInfoItemAlteration)) {
            dkh.c(5, "SFEnchantmentManager", "createEnchantment() Invalid enchantmentinfo found: " + hek2);
            dkh.c(5, "SFEnchantmentManager", "createEnchantment() " + buk2);
            dkh.c(5, "SFEnchantmentManager", "createEnchantment() " + bee2);
            assert (false);
        }
    }

    private void c(buk buk2, bee bee2) {
        assert (buk2 != null);
        assert (bee2 != null);
        drx drx2 = (drx)this.hgW.aKg();
        hek hek2 = bee2.getEnchantmentInfo();
        if (hek2 instanceof SFEnchantmentInfoAddEffect) {
            drx2.atU().boB().a((SFEnchantmentInfoAddEffect)hek2);
        } else if (hek2 instanceof SFEnchantmentInfoBaneful) {
            drx2.atA().ResourceTypes = null;
            if (bee2.getType() == 1600) {
                drx2.atA().iXn = 0.0f;
            } else {
                drx2.atA().iXm = 0.0f;
            }
        } else if (hek2 instanceof SFEnchantmentInfoCreatureAlteration) {
            assert (bee2.Kh() != null);
            drx2.baZ().gu(bee2.Kh());
            bee2.cJ(null);
            if (bee2.getType() == 1440) {
                drx2.d(bee2);
            }
        } else if (!(hek2 instanceof SFEnchantmentInfoItemAlteration)) {
            dkh.c(5, "SFEnchantmentManager", "removeEnchantment() Invalid enchantmentinfo found: " + hek2);
            assert (false);
        }
    }
}

