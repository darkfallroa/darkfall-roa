// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillXPChangeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class fjr
extends esw
implements lct {
    private static final double gfu = 60.0;
    private static final double gfv = 300.0;
    private static boolean bX = false;
    private final beo aCY;
    private final ajj gfw;
    private Map gfx = kvs.cgz();
    private double Xe = 0.0;
    private static dux ResourceTree = hsj.bvJ();
    private static dux Xl = hsj.bvK();

    public fjr(beo beo2) {
        this.aCY = beo2;
        this.gfw = new ajj(this.aCY);
    }

    public ajj aQt() {
        return this.gfw;
    }

    public void aQu() {
        this.gfw.initialize();
        if (this.aCY.Kx() != null && !this.aCY.Kx().KB()) {
            lgv.f(this.aCY);
            lgv.h(this.aCY);
            lgv.k(this.aCY);
            lgv.p(this.aCY);
            lgv.q(this.aCY);
            lgv.r(this.aCY);
            lgv.e(this.aCY);
            lgv.g(this.aCY);
            lgv.j(this.aCY);
            lgv.o(this.aCY);
            lgv.i(this.aCY);
            lgv.l(this.aCY);
            lgv.m(this.aCY);
            lgv.n(this.aCY);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.gfx.isEmpty()) {
            return;
        }
        if (sFGameTime.TotalTime < this.Xe) {
            return;
        }
        this.Xe = sFGameTime.TotalTime + 60.0;
        Iterator iterator = this.gfx.values().iterator();
        while (iterator.hasNext()) {
            gis gis2 = (gis)iterator.next();
            if (!(gis2.dze <= sFGameTime.TotalTime)) continue;
            iterator.remove();
        }
    }

    public void d(fsm fsm2) {
        switch (fsm2.Type) {
            case 2: {
                if (fsm2.IY == arc.aTX) {
                    return;
                }
                if (fsm2.IY == arc.aRd) {
                    return;
                }
                if (fsm2.Magnitude == 0.0f) {
                    return;
                }
                if (lft.Kj(fsm2.NG)) {
                    this.aCY.atU().s(arc.aTk, 2.64f);
                    this.aCY.atU().s(arc.aTu, 2.64f);
                    this.aCY.atU().s(arc.aTA, 2.64f);
                } else if (lft.Kn(fsm2.NG)) {
                    this.aCY.atU().yS(arc.aTk);
                    this.aCY.atU().yS(arc.aTu);
                    this.aCY.atU().yS(arc.aTA);
                }
                if (fsm2.EffectType == mk.ub) {
                    this.aCY.atU().yS(arc.aTF);
                }
                if (fsm2.EffectType != mk.uq) break;
                this.aCY.atU().yS(arc.aTb);
            }
        }
    }

    public void c(kcj kcj2) {
    }

    public void a(efr efr2, float f2) {
        switch (efr2.getType()) {
            case 160: {
                break;
            }
            case 176: {
                lgv.j(this.aCY);
                break;
            }
            case 192: {
                lgv.e(this.aCY);
                lgv.o(this.aCY);
                break;
            }
            case 208: {
                lgv.g(this.aCY);
                break;
            }
            case 224: {
                lgv.e(this.aCY);
                lgv.g(this.aCY);
                lgv.o(this.aCY);
                break;
            }
            case 240: {
                lgv.j(this.aCY);
                break;
            }
            case 400: {
                if (!(efr2.OX() < f2)) break;
                this.aCY.atU().yS(arc.aTs);
                break;
            }
            case 416: {
                lgv.l(this.aCY);
                break;
            }
            case 448: {
                lgv.m(this.aCY);
                break;
            }
            case 464: {
                lgv.n(this.aCY);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void a(fsp fsp2) {
        assert (fsp2.SkillType > 0);
        assert (fsp2.hQ > 0);
        gis gis2 = (gis)this.gfx.remove(fsp2.hQ);
        if (gis2 == null) {
            return;
        }
        if (fsp2.cC().equals(this.aCY.getGUID()) && !gis2.hps) {
            if (hip.bqA()) {
                // empty if block
            }
            this.gfx.put(gis2.hQ, gis2);
            return;
        }
        if (Xl.isDescendant(gis2.SkillType, arc.aSL)) {
            SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = SFSkillConstants$MagicSkillModeTypes.MODE_NONE;
            sFSkillConstants$MagicSkillModeTypes = SFSkillConstants$MagicSkillModeTypes.getMagicSkillModeTypeFromSkillType(gis2.SkillType);
            bib bib2 = (bib)this.aCY.aty().jm(gis2.SkillType);
            if (bib2.Na()) {
                if (gis2.hps) {
                    this.aCY.atU().yS(gis2.SkillType);
                } else if (fsp2.gQZ && (sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF || sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE)) {
                    float f2 = 2.09f;
                    f2 = sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE ? (f2 *= 2.64f) : (f2 *= 1.54f);
                    this.aCY.atU().a(gis2.SkillType, f2, true, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_MONSTER_ATTACK);
                } else if (arc.fu(fsp2.TargetResourceType)) {
                    this.aCY.atU().a(gis2.SkillType, 2.09f, true, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_ATTACK);
                }
            }
        } else if (fsp2.gQZ) {
            this.aCY.atU().a(gis2.SkillType, 2.64f, true, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_ATTACK);
        } else if (arc.fu(fsp2.TargetResourceType)) {
            this.aCY.atU().s(gis2.SkillType, 1.1f);
        }
        if (fsp2.gRa && arc.fj(gis2.SkillType)) {
            this.gfw.bp(fsp2.cC());
        }
    }

    public void a(bib bib2, int n2, SFGUID sFGUID, int n3) {
        assert (bib2 != null);
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (n3 > 0);
        if (arc.fd(bib2.gQ())) {
            gis gis2 = (gis)this.gfx.get(n2);
            if (gis2 == null) {
                return;
            }
            kpw kpw2 = this.aCY.oI(gis2.hQ);
            if (kpw2 == null) {
                dkh.c(0, "SFPlayerAdvancementManager", "handleSkillFoundValidTarget() No weaponinfocache found for skill '" + bib2.getName() + "' with sessionID " + gis2.hQ);
                return;
            }
            if (kpw2.bGj()) {
                return;
            }
            bib2.aOK();
        }
    }

    public void bk(kor kor2) {
        assert (kor2 != null);
        float f2 = kor2.cdw();
        if (kor2.gQ() == arc.aTc) {
            lgv.j(this.aCY);
        } else if (kor2.gQ() == arc.aTd) {
            lgv.h(this.aCY);
        } else if (kor2.gQ() == arc.aTe) {
            lgv.e(this.aCY);
        } else if (kor2.gQ() == arc.aTH) {
            lgv.g(this.aCY);
        } else if (kor2.gQ() == arc.aTI) {
            lgv.f(this.aCY);
        } else if (kor2.gQ() == arc.aTf) {
            lgv.n(this.aCY);
        } else if (kor2.gQ() == arc.aTg) {
            lgv.j(this.aCY);
        } else if (kor2.gQ() == arc.aTh) {
            lgv.l(this.aCY);
        } else if (kor2.gQ() == arc.aTi) {
            lgv.k(this.aCY);
        } else if (kor2.gQ() == arc.aTj) {
            lgv.m(this.aCY);
        } else if (kor2.gQ() == arc.aTL) {
            lgv.j(this.aCY);
        } else if (kor2.gQ() == arc.aTl) {
            lgv.r(this.aCY);
        } else if (kor2.gQ() == arc.aTm) {
            lgv.g(this.aCY);
        } else if (kor2.gQ() == arc.aTO) {
            lgv.j(this.aCY);
        } else if (kor2.gQ() == arc.aTo) {
            lgv.p(this.aCY);
        } else if (kor2.gQ() == arc.aTp) {
            lgv.f(this.aCY);
        } else if (kor2.gQ() == arc.aTq) {
            lgv.g(this.aCY);
        } else if (kor2.gQ() == arc.aTr) {
            lgv.i(this.aCY);
        } else if (kor2.gQ() == arc.aTs) {
            lgv.o(this.aCY);
        } else if (kor2.gQ() == arc.aTx) {
            lgv.q(this.aCY);
        } else if (kor2.gQ() == arc.aTA) {
            lgv.g(this.aCY);
        }
    }

    public void a(fgx fgx2) {
        if (arc.fk(fgx2.gQ()) && this.aCY.aup().pr(1344)) {
            this.aCY.baZ().hH(true);
        }
        if (Xl.isDescendant(fgx2.gQ(), arc.aSD)) {
            this.aCY.baZ().aIQ().xg(mk.uv);
        }
        if (arc.fb(fgx2.gQ())) {
            if (this.aCY.atA().bGj()) {
                if (fgx2.cdD() && arc.fm(fgx2.gQ())) {
                    fgx2.a(SFSkillConstants$SkillXPChangeTypes.DOWNGRADE_XP);
                }
                return;
            }
            double d2 = this.MessageDelegator.yx().TotalTime + 300.0;
            gis gis2 = new gis(this, fgx2.gQ(), fgx2.BO(), d2);
            this.gfx.put(gis2.hQ, gis2);
        }
    }

    public void b(fgx fgx2) {
        if (Xl.isDescendant(fgx2.gQ(), arc.aQD)) {
            this.aCY.atU().yS(arc.aTK);
            this.aCY.atU().yS(arc.aTy);
        } else if (Xl.isDescendant(fgx2.gQ(), arc.aSN)) {
            this.aCY.atU().yS(arc.aTK);
            this.aCY.atU().yS(arc.aTy);
        } else if (Xl.isDescendant(fgx2.gQ(), arc.aSO)) {
            this.aCY.atU().yS(arc.aTK);
            this.aCY.atU().yS(arc.aTy);
        }
        if (Xl.isDescendant(fgx2.gQ(), arc.aSL)) {
            boolean bl2;
            boolean bl3 = bl2 = fgx2.cdD() && arc.fm(fgx2.gQ());
            if (bl2) {
                if (this.aCY.atA().bGj()) {
                    return;
                }
                fgx2.a(SFSkillConstants$SkillXPChangeTypes.DOWNGRADE_XP);
                this.gfx.remove(fgx2.BO());
                return;
            }
            bib bib2 = (bib)fgx2;
            if (bib2.Na()) {
                return;
            }
            if (this.aCY.atA().bGj()) {
                return;
            }
            fgx2.a(SFSkillConstants$SkillXPChangeTypes.GAIN_XP);
        }
    }

    public void a(bib bib2, SFGUID sFGUID) {
        assert (bib2 != null);
        assert (sFGUID != null);
        if (bib2.Na()) {
            gis gis2 = (gis)this.gfx.get(bib2.BO());
            if (gis2 != null) {
                gis2.hps = true;
            }
            return;
        }
    }
}

