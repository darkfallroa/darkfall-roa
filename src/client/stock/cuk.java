// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillXPChangeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cuk
extends cgf
implements cgj {
    private static final float rnz = 2.0f;
    private static final float cnxt = 1.75f;
    private static final double roa = 60.0;
    private static final double rob = 300.0;
    private static boolean abf = false;
    private final cux roc;
    private final cuz rod;
    private Map roe = ner.rzk();
    private double cbd = 0.0;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();
    private boolean cnxu = false;

    public cuk(cux cux2) {
        this.roc = cux2;
        this.rod = new cuz(this.roc);
    }

    public cuz hfc() {
        return this.rod;
    }

    public void hfd() {
        this.rod.initialize();
        if (this.roc.hgs() != null && !this.roc.hgs().bek()) {
            cuq.aai(this.roc);
            cuq.aak(this.roc);
            cuq.aan(this.roc);
            cuq.aat(this.roc);
            cuq.aau(this.roc);
            cuq.aav(this.roc);
            cuq.aah(this.roc);
            cuq.aaj(this.roc);
            cuq.aam(this.roc);
            cuq.aas(this.roc);
            cuq.aal(this.roc);
            cuq.aao(this.roc);
            cuq.aap(this.roc);
            cuq.aaq(this.roc);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.roe.isEmpty()) {
            return;
        }
        if (sFGameTime.TotalTime < this.cbd) {
            return;
        }
        this.cbd = sFGameTime.TotalTime + 60.0;
        Iterator iterator = this.roe.values().iterator();
        while (iterator.hasNext()) {
            cul cul2 = (cul)iterator.next();
            if (!(cul2.roi <= sFGameTime.TotalTime)) continue;
            iterator.remove();
        }
    }

    public void aac(bsc bsc2) {
        switch (bsc2.Type) {
            case 2: {
                if (bsc2.hjm == SFSkillConstants.wgt) {
                    return;
                }
                if (bsc2.hjm == SFSkillConstants.vzb) {
                    return;
                }
                if (bsc2.Magnitude == 0.0f) {
                    return;
                }
                if (bsc2.EffectType == bsb.mpf || bsc2.EffectType == bsb.mpg || bsc2.EffectType == bsb.mph || bsc2.EffectType == bsb.mpi || bsc2.EffectType == bsb.mpj || bsc2.EffectType == bsb.mpk) {
                    this.roc.hbg().aav(SFSkillConstants.wfu, false);
                }
                if (bsc2.EffectType != bsb.mpw && bsc2.EffectType != bsb.mqk && bsc2.EffectType != bsb.mqo && bsc2.EffectType != bsb.mpm) break;
                this.roc.hbg().aav(SFSkillConstants.wgi, false);
            }
        }
    }

    public void aah(bse bse2) {
    }

    public void aad(afu afu2, float f) {
        switch (afu2.getType()) {
            case 160: {
                break;
            }
            case 176: {
                cuq.aam(this.roc);
                break;
            }
            case 192: {
                cuq.aah(this.roc);
                cuq.aas(this.roc);
                break;
            }
            case 208: {
                cuq.aaj(this.roc);
                break;
            }
            case 224: {
                cuq.aah(this.roc);
                cuq.aaj(this.roc);
                cuq.aas(this.roc);
                break;
            }
            case 240: {
                cuq.aam(this.roc);
                break;
            }
            case 400: {
                break;
            }
            case 416: {
                cuq.aao(this.roc);
                break;
            }
            case 448: {
                cuq.aap(this.roc);
                break;
            }
            case 464: {
                cuq.aaq(this.roc);
                break;
            }
        }
        this.roc.hbg().cae(afu2.getType());
    }

    private float aab(SFSkillConstants$XPGainParamTypes sFSkillConstants$XPGainParamTypes) {
        float f = 1.0f;
        aiq aiq2 = this.roc.bes();
        if (aiq2 != null && aiq2.uwa() != null) {
            f = aiq2.uwa().lhz();
        }
        return rke.aaa(1.75f, f, sFSkillConstants$XPGainParamTypes);
    }

    public void aaa(gqp gqp2) {
        dhf dhf2;
        assert (gqp2.SkillType > 0);
        assert (gqp2.hjo > 0);
        cul cul2 = (cul)this.roe.remove(gqp2.hjo);
        if (cul2 == null) {
            return;
        }
        if (gqp2.aej().equals(this.roc.getGUID()) && !cul2.roj) {
            if (SFDarkfallConfig.sah()) {
                // empty if block
            }
            this.roe.put(cul2.roh, cul2);
            return;
        }
        if (SFResourceConstants.brg(gqp2.TargetResourceType) && cul2.rog != SFSkillConstants.wif) {
            nhv.aav(0, "SFPlayerAdvancementManager", "handleSkillEffectPerformedMessage() skill should not level on mounts.");
            return;
        }
        if (kps.adz(cul2.rog, SFSkillConstants.wdl)) {
            SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = SFSkillConstants$MagicSkillModeTypes.MODE_NONE;
            sFSkillConstants$MagicSkillModeTypes = SFSkillConstants$MagicSkillModeTypes.getMagicSkillModeTypeFromSkillType(cul2.rog);
            djy djy2 = (djy)this.roc.had().bzj(cul2.rog);
            if (djy2.ivi()) {
                if (cul2.roj) {
                    if (!cul2.rok || SFGamelogicInfo.sbz().adz(cul2.rog, SFSkillConstants.wbn)) {
                        this.roc.hbg().aav(cul2.rog, cul2.rok);
                    }
                } else if (!gqp2.ajqs || !(gqp2.ajqv > gqp2.ajqu * 2.0f)) {
                    if (gqp2.ajqs && (sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF || sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE)) {
                        float f = SFSkillConstants.wnv;
                        f = sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE ? (f *= SFSkillConstants.wns) : (f *= SFSkillConstants.wnt);
                        dhf dhf3 = this.roc.hbg().bzj(cul2.rog);
                        if (dhf3 != null && dhf3.cce() < 99.0f) {
                            f *= SFSkillConstants.wnn;
                        }
                        f *= this.aab(SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_MONSTER_ATTACK);
                        if (!cul2.rok || SFGamelogicInfo.sbz().adz(cul2.rog, SFSkillConstants.wbn)) {
                            this.roc.hbg().aaa(cul2.rog, f, true, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_MONSTER_ATTACK, cul2.rok);
                        }
                    } else if (sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF || sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE) {
                        dhf dhf4;
                        if (SFResourceConstants.buq(gqp2.TargetResourceType) && (dhf4 = this.roc.hbg().bzj(cul2.rog)) != null && (double)dhf4.cce() >= 99.9) {
                            float f = 1.0f;
                            if (!cul2.rok || SFGamelogicInfo.sbz().adz(cul2.rog, SFSkillConstants.wbn)) {
                                this.roc.hbg().aaa(dhf4, SFSkillConstants.wnq * f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, cul2.rok, false);
                            }
                        }
                    } else if (SFSkillConstants.bxp(gqp2.TargetResourceType)) {
                        float f = 1.0f;
                        dhf dhf5 = this.roc.hbg().bzj(cul2.rog);
                        if (dhf5 != null && dhf5.cce() < 99.0f) {
                            f = SFSkillConstants.wnn;
                        }
                        if (!cul2.rok || SFGamelogicInfo.sbz().adz(cul2.rog, SFSkillConstants.wbn)) {
                            this.roc.hbg().aaa(cul2.rog, SFSkillConstants.wnv * f, true, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_ATTACK, cul2.rok);
                        }
                    }
                }
            }
        } else if (gqp2.ajqs) {
            if (!(gqp2.ajqv > gqp2.ajqu * 2.0f)) {
                float f = 1.0f;
                dhf dhf6 = this.roc.hbg().bzj(cul2.rog);
                if (dhf6 != null && dhf6.cce() < 99.0f) {
                    f = SFSkillConstants.wnn;
                }
                this.roc.hbg().aaa(cul2.rog, SFSkillConstants.wns * f * this.aab(SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_ATTACK), true, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_ATTACK, cul2.rok);
            }
        } else if ((!SFResourceConstants.buq(gqp2.TargetResourceType) || cul2.roj) && SFSkillConstants.bxp(gqp2.TargetResourceType)) {
            float f = 1.0f;
            dhf dhf7 = this.roc.hbg().bzj(cul2.rog);
            if (dhf7 != null && dhf7.cce() < 99.0f) {
                f = SFSkillConstants.wnn;
            }
            this.roc.hbg().aaa(cul2.rog, SFSkillConstants.wnq * f, cul2.rok);
        } else if (SFResourceConstants.buq(gqp2.TargetResourceType) && SFSkillConstants.bxh(cul2.rog) && (dhf2 = this.roc.hbg().bzj(cul2.rog)) != null && (double)dhf2.cce() >= 99.9) {
            float f = 1.0f;
            this.roc.hbg().aaa(dhf2, SFSkillConstants.wnq * f, false, SFSkillConstants$XPGainParamTypes.NO_XP_GAIN, cul2.rok, false);
        }
        if (gqp2.ajqt && SFSkillConstants.bxe(cul2.rog)) {
            this.rod.axa(gqp2.aej());
        }
    }

    public void aaa(djy djy2, int n, SFGUID sFGUID, int n2) {
        assert (djy2 != null);
        assert (n > 0);
        assert (sFGUID != null);
        assert (n2 > 0);
        if (SFSkillConstants.bwu(djy2.aod()) && SFResourceConstants.buk(n2)) {
            cul cul2 = (cul)this.roe.get(n);
            if (cul2 == null) {
                return;
            }
            doj doj2 = this.roc.bit(cul2.roh);
            if (doj2 == null) {
                nhv.aav(0, "SFPlayerAdvancementManager", "handleSkillFoundValidTarget() No weaponinfocache found for skill '" + djy2.ioq() + "' with sessionID " + cul2.roh);
                return;
            }
            if (doj2.jcb()) {
                return;
            }
            djy2.iui();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void afd(dhf dhf2) {
        if (this.cnxu) {
            return;
        }
        int[] nArray = rno.fed(dhf2.aod());
        if (nArray == null) {
            return;
        }
        float f = dhf2.cce();
        this.cnxu = true;
        try {
            for (int n : nArray) {
                dhf dhf3;
                if (n == dhf2.aod() || !((dhf3 = this.roc.had().bzj(n)) instanceof djq) || !(dhf3.cce() < f)) continue;
                ((djq)dhf3).ama(f);
            }
        }
        finally {
            this.cnxu = false;
        }
    }

    public void aac(dhf dhf2) {
        assert (dhf2 != null);
        float f = dhf2.ioo();
        this.afd(dhf2);
        if (dhf2.aod() == SFSkillConstants.wer) {
            cuq.aam(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wfw) {
            cuq.aas(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wfx) {
            cuq.aai(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wgb) {
            cuq.aam(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wfb) {
            cuq.aaj(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wge) {
            cuq.aas(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wff) {
            cuq.aaj(this.roc);
        } else if (dhf2.aod() == SFSkillConstants.wgk) {
            cuq.aal(this.roc);
        }
    }

    public void aaa(djq djq2) {
        if (SFSkillConstants.bxf(djq2.aod()) && this.roc.gvx().ada(1344)) {
            this.roc.gvz().acb(true);
        }
        if (kps.adz(djq2.aod(), SFSkillConstants.wdc)) {
            this.roc.gvz().ans().aey(bsb.mqi);
        }
        if (SFSkillConstants.bwr(djq2.aod())) {
            double d = this.MessageDelegator.fcs().TotalTime + 300.0;
            cul cul2 = new cul(this, djq2.aod(), djq2.ciu(), d, this.roc.haf().jbt());
            this.roe.put(cul2.roh, cul2);
        }
    }

    public void aab(djq djq2) {
        if (kps.adz(djq2.aod(), SFSkillConstants.vxx)) {
            this.roc.hbg().aav(SFSkillConstants.wga, false);
        } else if (kps.aak(djq2.aod(), SFSkillConstants.wdr, false)) {
            this.roc.hbg().aav(SFSkillConstants.wga, false);
        } else if (kps.adz(djq2.aod(), SFSkillConstants.wds)) {
            this.roc.hbg().aav(SFSkillConstants.wga, false);
        }
        if (kps.adz(djq2.aod(), SFSkillConstants.wdl)) {
            djy djy2 = (djy)djq2;
            if (djy2.ivi()) {
                return;
            }
            djq2.aaa(SFSkillConstants$SkillXPChangeTypes.GAIN_XP);
        }
    }

    public void aaa(djy djy2, SFGUID sFGUID) {
        assert (djy2 != null);
        assert (sFGUID != null);
        if (djy2.ivi()) {
            cul cul2 = (cul)this.roe.get(djy2.ciu());
            if (cul2 != null) {
                cul2.roj = true;
            }
            return;
        }
    }
}

