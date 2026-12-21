// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoArmorEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoBaneful;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoProcEffect;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;

public class ccv {
    private final cdx ohm;
    private int ohn = 1;

    public ccv(cdx cdx2) {
        this.ohm = cdx2;
    }

    public void aaa(cdi cdi2, aft aft2) {
        assert (cdi2 != null);
        assert (aft2 != null);
        if (aft2.getType() == 1616) {
            return;
        }
        if (aft2.aoi() != null) {
            return;
        }
        this.aab(cdi2, aft2);
    }

    public void aag(cdi cdi2) {
        assert (cdi2 != null);
        aft aft2 = (aft)cdi2.acx(1440);
        if (aft2 != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1456)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1568)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1467)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1450)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1451)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1468)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1482)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1483)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1584)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1600)) != null) {
            this.aab(cdi2, aft2);
        }
    }

    public void aah(cdi cdi2) {
        assert (cdi2 != null);
        aft aft2 = (aft)cdi2.acx(1440);
        if (aft2 != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1456)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1568)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1467)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1450)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1451)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1468)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1482)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1483)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1584)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1600)) != null) {
            this.aac(cdi2, aft2);
        }
    }

    public void aai(cdi cdi2) {
        assert (cdi2 != null);
        aft aft2 = (aft)cdi2.acx(1440);
        if (aft2 != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1456)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1568)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1482)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1483)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1584)) != null) {
            this.aac(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1600)) != null) {
            this.aac(cdi2, aft2);
        }
    }

    public void aaj(cdi cdi2) {
        assert (cdi2 != null);
        aft aft2 = (aft)cdi2.acx(1440);
        if (aft2 != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1456)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1568)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1482)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1483)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1584)) != null) {
            this.aab(cdi2, aft2);
        }
        if ((aft2 = (aft)cdi2.acx(1600)) != null) {
            this.aab(cdi2, aft2);
        }
    }

    private void aab(cdi cdi2, aft aft2) {
        assert (cdi2 != null);
        assert (aft2 != null);
        css css2 = (css)this.ohm.fmd();
        azm azm2 = aft2.getEnchantmentInfo();
        if (azm2 instanceof SFEnchantmentInfoProcEffect) {
            dyh dyh2 = new dyh(aft2.aod(), aft2.aoe(), aft2.aof());
            css2.hbg().itz().aaa(dyh2);
        } else if (azm2 instanceof SFEnchantmentInfoAddEffect) {
            SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect = (SFEnchantmentInfoAddEffect)azm2;
            css2.hbg().itz().aaa(sFEnchantmentInfoAddEffect, aft2.aog());
        } else if (azm2 instanceof SFEnchantmentInfoBaneful) {
            SFEnchantmentInfoBaneful sFEnchantmentInfoBaneful = (SFEnchantmentInfoBaneful)azm2;
            css2.haf().ResourceTypes = sFEnchantmentInfoBaneful.ResourceTypes;
            if (aft2.getType() == 1600) {
                css2.haf().xuq = aft2.aog();
            } else {
                css2.haf().xup = aft2.aog();
            }
            css2.hbh();
        } else if (azm2 instanceof SFEnchantmentInfoCreatureAlteration) {
            assert (aft2.aoi() == null);
            SFEnchantmentInfoCreatureAlteration sFEnchantmentInfoCreatureAlteration = (SFEnchantmentInfoCreatureAlteration)azm2;
            nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(sFEnchantmentInfoCreatureAlteration.EffectType);
            neh[] nehArray = nfl2.sau();
            if (nehArray == null || nehArray.length == 0) {
                nhv.aav(5, "SFEnchantmentManager", "createEnchantment() Effect '" + nfl2.getName() + "' has no attributealterations.");
                return;
            }
            float f = aft2.aog();
            if (nehArray[0].bopc < 0.0f && f > 0.0f) {
                f *= -1.0f;
            }
            int n = 0;
            if (aft2.aok()) {
                n = 1;
            } else if (SFGamelogicInfo.sbv().adz(nfl2.getType(), bsb.mpp)) {
                if (f < 0.0f) {
                    nhv.aav(5, "SFEnchantmentManager", "createEnchantment() Modifier for effect '" + sFEnchantmentInfoCreatureAlteration.getEffectName() + "' has positive layer but negative modifiervalue.");
                    n = 3;
                } else {
                    n = 2;
                }
            } else if (f > 0.0f) {
                nhv.aav(5, "SFEnchantmentManager", "createEnchantment() Modifier for effect '" + sFEnchantmentInfoCreatureAlteration.getEffectName() + "' has negative layer but positive modifiervalue.");
                n = 2;
            } else {
                n = 3;
            }
            azz azz2 = new azz();
            azz2.aiu(this.ohm.getMessageDelegator().kbu());
            azz2.abc(-2.0);
            azz2.aou(n);
            azz2.aov(0);
            azz2.aow(0);
            azz2.aiv(css2.getGUID());
            azz2.aox(css2.getResourceType());
            azz2.aoy(SFSkillConstants.wdp);
            azz2.aoz(sFEnchantmentInfoCreatureAlteration.EffectType);
            azz2.apa(this.ohn++);
            azz2.aot(sFEnchantmentInfoCreatureAlteration.AttributeType);
            azz2.ack(f);
            azz2.acl(0.0f);
            azz2.acm(f);
            aft2.abj(azz2.cik());
            css2.gvz().aaa((azx)azz2);
            if (aft2.getType() == 1440) {
                css2.aac(aft2);
            }
        } else if (!(azm2 instanceof SFEnchantmentInfoItemAlteration)) {
            nhv.aav(5, "SFEnchantmentManager", "createEnchantment() Invalid enchantmentinfo found: " + String.valueOf(azm2));
            nhv.aav(5, "SFEnchantmentManager", "createEnchantment() " + String.valueOf(cdi2));
            nhv.aav(5, "SFEnchantmentManager", "createEnchantment() " + String.valueOf(aft2));
            assert (false);
        }
    }

    private void aac(cdi cdi2, aft aft2) {
        assert (cdi2 != null);
        assert (aft2 != null);
        css css2 = (css)this.ohm.fmd();
        azm azm2 = aft2.getEnchantmentInfo();
        if (azm2 instanceof SFEnchantmentInfoArmorEffect) {
            css2.aca(cdi2);
        } else if (azm2 instanceof SFEnchantmentInfoProcEffect) {
            dyh dyh2 = new dyh(aft2.aod(), aft2.aoe(), aft2.aof());
            css2.hbg().itz().aab(dyh2);
        } else if (azm2 instanceof SFEnchantmentInfoAddEffect) {
            css2.hbg().itz().aaa((SFEnchantmentInfoAddEffect)azm2);
        } else if (azm2 instanceof SFEnchantmentInfoBaneful) {
            css2.haf().ResourceTypes = null;
            if (aft2.getType() == 1600) {
                css2.haf().xuq = 0.0f;
            } else {
                css2.haf().xup = 0.0f;
            }
        } else if (azm2 instanceof SFEnchantmentInfoCreatureAlteration) {
            assert (aft2.aoi() != null);
            css2.gvz().abh(aft2.aoi());
            aft2.abj(null);
            if (aft2.getType() == 1440) {
                css2.aad(aft2);
            }
        } else if (!(azm2 instanceof SFEnchantmentInfoItemAlteration)) {
            nhv.aav(5, "SFEnchantmentManager", "removeEnchantment() Invalid enchantmentinfo found: " + String.valueOf(azm2));
            assert (false);
        }
    }
}

