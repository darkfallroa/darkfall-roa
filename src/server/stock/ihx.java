// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFGUID;

public class ihx {
    private final beo aCY;
    private final exv MessageDelegator;
    private static final dux ResourceTree = hsj.bvJ();

    public ihx(beo beo2) {
        this.aCY = beo2;
        this.MessageDelegator = this.aCY.getMessageDelegator();
    }

    public void a(dfi dfi2, fxo fxo2, gtk[] gtkArray) {
        switch (dfi2.caC()) {
            case 16645: {
                this.a((gnw)dfi2, fxo2, gtkArray);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandMessage(): Don't know how to handle " + dfi2);
                assert (false);
                break;
            }
        }
    }

    public void a(dfi dfi2) {
        switch (dfi2.caC()) {
            case 16641: {
                this.a((lgn)dfi2);
                break;
            }
            case 16642: {
                this.a((djm)dfi2);
                break;
            }
            case 16644: {
                this.a((bid)dfi2);
                break;
            }
            case 16645: {
                this.a((gnw)dfi2);
                break;
            }
            case 16646: {
                this.a((jwx)dfi2);
                break;
            }
            case 16647: {
                this.a((fq)dfi2);
                break;
            }
            case 16648: {
                this.a((fff)dfi2);
                break;
            }
            case 16649: {
                this.a((jro)dfi2);
                break;
            }
            case 16650: {
                this.a((fmn)dfi2);
                break;
            }
            case 16651: {
                this.a((lyf)dfi2);
                break;
            }
            case 16655: 
            case 16656: 
            case 16657: {
                this.b(dfi2);
                break;
            }
            case 16658: {
                this.a((lpq)dfi2);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandMessage() Invalid commandmessage provided: " + dfi2);
                return;
            }
        }
    }

    private int oA(int n2) {
        fcv fcv2 = ResourceTree.pi(n2);
        List list = ResourceTree.a(fcv2, false, false);
        int n3 = (int)(lbh.ckg().nextFloat() * (float)list.size());
        return ((fcv)list.get(n3)).getType();
    }

    private kop nD(String string) {
        for (kop kop2 : hsj.bvP().values()) {
            if (!kop2.Name.equals(string)) continue;
            return kop2;
        }
        for (kop kop2 : hsj.bvQ().values()) {
            if (!kop2.Name.equals(string)) continue;
            return kop2;
        }
        return null;
    }

    private void a(lgn lgn2) {
        if (lgn2.mL <= 0) {
            return;
        }
        if (!this.aCY.KB() && !this.aCY.Kw().bRw().hasCommandActionAccess(lgn2)) {
            return;
        }
        switch (lgn2.mL) {
            case 1: {
                float f2 = this.aCY.aup().q(352);
                float f3 = -5.0f;
                fsm fsm2 = new fsm();
                fsm2.Type = 2;
                fsm2.kjk = this.MessageDelegator.yx().TotalTime;
                fsm2.IW = this.aCY.getGUID();
                fsm2.TargetObjectGUID = this.aCY.getGUID();
                fsm2.NG = this.aCY.br();
                fsm2.TargetResourceType = this.aCY.br();
                fsm2.AttributeType = 352;
                fsm2.IY = arc.aRB;
                fsm2.EffectType = mk.uA;
                fsm2.Magnitude = f3;
                this.aCY.iC().a(fsm2.Type, fsm2);
                this.aCY.aup().l(352, f2 - (f2 + 5.0f));
                break;
            }
            case 2: {
                this.aCY.Kv().BL();
                break;
            }
            case 3: {
                kum kum2 = (kum)this.MessageDelegator.a(9242, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                kum2.bt = lmr.lnX;
                kum2.SourceObjectGUID = this.aCY.getGUID();
                kum2.TargetObjectGUID = this.aCY.getGUID();
                kum2.bp = this.aCY.bu().getGUID();
                kum2.Position = this.aCY.bu().getPosition();
                kum2.Radius = 2.0f;
                kum2.kKY = 15.0;
                kum2.cOv = new int[]{lft.kYb};
                kum2.kKZ = 352;
                kum2.kLb = 40.0f;
                this.MessageDelegator.w(kum2);
                break;
            }
            case 4: {
                keb keb2 = this.aCY.cdd().LI();
                if (keb2.bBF() != 2) {
                    return;
                }
                ayz ayz2 = (ayz)this.MessageDelegator.a(9217, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                ayz2.bt = lmr.lnE;
                ayz2.SourceObjectGUID = this.aCY.getGUID();
                ayz2.TargetObjectGUID = this.aCY.getGUID();
                ayz2.IW = this.aCY.getGUID();
                ayz2.NG = this.aCY.br();
                ayz2.IY = arc.aRm;
                this.MessageDelegator.x(ayz2);
                break;
            }
            case 5: {
                keb keb3 = this.aCY.cdd().LI();
                if (!keb3.Xa() && !keb3.bXY()) {
                    return;
                }
                if (this.aCY.cde().QC() == null) {
                    return;
                }
                SFGUID sFGUID = this.aCY.cde().QC();
                cds cds2 = (cds)this.MessageDelegator.a(10755, this.aCY.getGUID(), sFGUID);
                cds2.cpc = 3;
                cds2.AttributeType = 352;
                this.MessageDelegator.w(cds2);
                break;
            }
            case 6: {
                if (lgn2.EffectType <= 0) {
                    return;
                }
                if (lgn2.Duration <= 0.0f) {
                    return;
                }
                gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                gsx2.bt = lmr.lnF;
                gsx2.SourceObjectGUID = this.aCY.getGUID();
                gsx2.TargetObjectGUID = this.aCY.getGUID();
                gsx2.IW = this.aCY.getGUID();
                gsx2.NG = this.aCY.br();
                gsx2.IY = arc.aRB;
                gsx2.IZ = 0.0f;
                gsx2.Magnitude = lgn2.Magnitude > 0.0f ? lgn2.Magnitude : 15.0f;
                gsx2.Duration = lgn2.Duration;
                gsx2.hFe = 0.0f;
                gsx2.a(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                gsx2.hQ = this.MessageDelegator.yx().TickCount;
                gsx2.EffectType = lgn2.EffectType;
                if (knm.kBX) {
                    gsx2.dva |= 1;
                }
                if (knm.kBY) {
                    gsx2.dva |= 4;
                }
                gsx2.dvb = knm.kBZ ? 1 : (hsj.bvG().isDescendant(lgn2.EffectType, mk.ud) ? 3 : 2);
                gsx2.EffectDuration = lgn2.Duration;
                gsx2.SourcePosition = this.aCY.bu().getPosition();
                this.MessageDelegator.x(gsx2);
                break;
            }
            case 7: {
                this.aCY.Kx().aV(120.0);
                break;
            }
            case 8: {
                float f4 = -15.0f;
                fsm fsm3 = new fsm();
                fsm3.Type = 2;
                fsm3.kjk = this.MessageDelegator.yx().TotalTime;
                fsm3.IW = this.aCY.getGUID();
                fsm3.TargetObjectGUID = this.aCY.getGUID();
                fsm3.NG = this.aCY.br();
                fsm3.TargetResourceType = this.aCY.br();
                fsm3.AttributeType = 352;
                fsm3.IY = arc.aRB;
                fsm3.EffectType = mk.uA;
                fsm3.Magnitude = f4;
                this.aCY.iC().a(fsm3.Type, fsm3);
                this.aCY.aup().j(fsm3.AttributeType, fsm3.Magnitude);
                break;
            }
            case 9: {
                gsx gsx3 = (gsx)this.MessageDelegator.a(9227, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                gsx3.bt = lmr.lnF;
                gsx3.SourceObjectGUID = this.aCY.getGUID();
                gsx3.TargetObjectGUID = this.aCY.getGUID();
                gsx3.IW = this.aCY.getGUID();
                gsx3.NG = this.aCY.br();
                gsx3.IY = arc.aRB;
                gsx3.IZ = 0.0f;
                gsx3.Magnitude = 15.0f;
                gsx3.Duration = -3.0;
                gsx3.hFe = 0.0f;
                gsx3.a(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                gsx3.hQ = this.MessageDelegator.yx().TickCount;
                gsx3.EffectType = mk.uA;
                gsx3.dva = 0;
                gsx3.dvb = 1;
                gsx3.EffectDuration = -3.0;
                gsx3.SourcePosition = this.aCY.bu().getPosition();
                this.MessageDelegator.x(gsx3);
                break;
            }
            case 10: {
                keb keb4 = this.aCY.cdd().LI();
                if (keb4.bBF() != 2) {
                    return;
                }
                jfa jfa2 = (jfa)this.MessageDelegator.a(9247, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                jfa2.bt = lmr.lnG;
                jfa2.SourceObjectGUID = this.aCY.getGUID();
                jfa2.TargetObjectGUID = this.aCY.getGUID();
                jfa2.IW = this.aCY.getGUID();
                jfa2.NG = this.aCY.br();
                jfa2.IY = arc.aSV;
                jfa2.SkillLevel = this.aCY.aty().Gx(arc.aSV);
                this.MessageDelegator.x(jfa2);
                break;
            }
            case 13: {
                this.aCY.aty().bsj();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(djm djm2) {
        if (djm2.FO <= 0) {
            return;
        }
        if (djm2.cV == null) {
            return;
        }
        if (this.aCY.KB()) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandAdminMessage: Playing monster");
            return;
        }
        if (!this.aCY.Kw().bRw().hasCommandAdminAccess(djm2)) {
            return;
        }
        switch (djm2.FO) {
            case 1: {
                SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(djm2.O);
                if (sFPlayerAccessLevelType == null) {
                    return;
                }
                nd nd2 = (nd)this.MessageDelegator.a(9244, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                nd2.bt = lmr.loe;
                nd2.SourceObjectGUID = this.aCY.getGUID();
                nd2.TargetObjectGUID = this.aCY.getGUID();
                nd2.FO = 1;
                nd2.cV = djm2.cV;
                nd2.O = djm2.O;
                this.MessageDelegator.w(nd2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(lpq lpq2) {
        if (lpq2.lqz <= 0) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() IngredientType is invalid..");
            return;
        }
        if (!this.aCY.KB() && !this.aCY.Kw().bRw().hasCommandCreateIngredientsAccess(lpq2)) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Access is denied for " + this.aCY.Kw().getGUID());
            return;
        }
        switch (lpq2.lqz) {
            case 1: {
                if (lpq2.SkillType <= 0) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() SkillType is invalid.");
                    return;
                }
                if (lpq2.ResourceType <= 0) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() ResourceType is invalid.");
                    return;
                }
                aax aax2 = euj.aN(lpq2.SkillType, lpq2.ResourceType);
                if (aax2 == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Could not find crafting recipe for '" + ResourceTree.getName(lpq2.ResourceType) + "'");
                    return;
                }
                hou[] houArray = aax2.Ingredients;
                ft[] ftArray = new ft[houArray.length];
                int n2 = houArray.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    ftArray[i2] = new ft();
                    ftArray[i2].ResourceType = houArray[i2].ResourceType;
                    ftArray[i2].jW = houArray[i2].jW;
                }
                bid bid2 = (bid)this.MessageDelegator.a(16644, this.aCY.getGUID(), this.aCY.getGUID());
                bid2.ConfigType = 1;
                bid2.ctM = ftArray;
                bid2.ctN = false;
                bid2.ctO = false;
                this.MessageDelegator.w(bid2);
                break;
            }
            case 2: {
                if (lpq2.lqA == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() RecipeName is null.");
                    return;
                }
                kop kop2 = this.nD(lpq2.lqA);
                if (kop2 == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Could not find recipe with name '" + lpq2.lqA + "'");
                    return;
                }
                ft[] ftArray = new ft[4];
                int n3 = kop2.Ingredients.length;
                for (int i3 = 0; i3 < n3; ++i3) {
                    int n4 = this.oA(kop2.Ingredients[i3].ResourceType);
                    ftArray[i3] = new ft();
                    ftArray[i3].ResourceType = n4;
                    ftArray[i3].jW = kop2.Ingredients[i3].jW;
                }
                ftArray[3] = new ft();
                ftArray[3].ResourceType = kop2.RareIngredient.ResourceType;
                ftArray[3].jW = kop2.RareIngredient.jW;
                bid bid3 = (bid)this.MessageDelegator.a(16644, this.aCY.getGUID(), this.aCY.getGUID());
                bid3.ConfigType = 1;
                bid3.ctM = ftArray;
                bid3.ctN = true;
                this.MessageDelegator.w(bid3);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Invalid ingredienttype provided: " + lpq2.lqz);
                return;
            }
        }
    }

    private void b(dfi dfi2) {
        if (!this.aCY.KB() && !this.aCY.Kw().bRw().isGM()) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandEngineMessage(): Player " + this.aCY.Kw().getGUID() + " isn't a GM - shouldn't get engine command Message ");
            return;
        }
        if (this.aCY.Kt() == null) {
            ajt ajt2 = new ajt();
            ajt2.setGUID(this.MessageDelegator.DT());
            ajt2.a(this.aCY);
            this.aCY.a(ajt2);
            this.MessageDelegator.a(ajt2);
        }
        this.aCY.Kt().receiveMessage(dfi2);
    }

    private void a(bid bid2) {
        if (bid2.ctM == null) {
            return;
        }
        if (this.aCY.KB()) {
            if (bid2.ConfigType != 1) {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandEquipmentMessage() Monsters can only add items to their backpack!");
                return;
            }
        } else {
            if (!this.aCY.Kw().bRw().isGM()) {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandEquipmentMessage() Player " + this.aCY.Kw().getGUID() + " isn't a GM - shouldn't get Equipment Message ");
                return;
            }
            if (!this.aCY.Kw().bRw().hasCommandEquipmentAccess(bid2)) {
                return;
            }
        }
        if (this.aCY.Kw() == null || this.aCY.Kw().bRw().ordinal() < SFPlayerAccessLevelType.MASTER.ordinal()) {
            for (int i2 = 0; i2 < bid2.ctM.length; ++i2) {
                jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.aCY.getGUID(), bvd.cUw);
                jlr2.gP = this.aCY.KB() ? 0 : this.aCY.Kw().cB();
                jlr2.M = bvd.dR(this.aCY.getGUID());
                jlr2.bD = bid2.ctM[i2].getResourceName();
                jlr2.jKd = Integer.toString(bid2.ctM[i2].jW);
                jlr2.a(SFMiddlewareLogMessage$LogEventType.Account);
                jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Account_EquipItems);
                this.MessageDelegator.b(jlr2);
            }
        }
        switch (bid2.ConfigType) {
            case 1: {
                this.a(this.aCY.getGUID(), bid2.ctM, bid2.ctN, bid2.ctO);
                break;
            }
            case 2: {
                if (this.aCY.Kx().bsI() == null) {
                    return;
                }
                this.a(this.aCY.Kx().bsI().getGUID(), bid2.ctM, bid2.ctN, bid2.ctO);
                break;
            }
            case 3: {
                SFGUID sFGUID = null;
                if (this.aCY != null) {
                    sFGUID = this.aCY.Kw().nu();
                }
                if (sFGUID == null) {
                    return;
                }
                this.a(sFGUID, bid2.ctM, bid2.ctN, bid2.ctO);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(gnw gnw2, fxo fxo2, gtk[] gtkArray) {
        if (this.aCY.KB()) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage: Playing monster");
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cXO, this.aCY.Kw().uD());
        if (gtkArray == null || gtkArray.length == 0) {
            this.c(sFGUID, "Could not find '" + gnw2.cV + "'");
            return;
        }
        if (gtkArray.length > 1) {
            this.c(sFGUID, "More than one player called '" + gnw2.cV + "'");
            return;
        }
        if (!this.aCY.Kw().bRw().isGM()) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(): Player " + this.aCY.Kw().getGUID() + " isn't a GM - shouldn't get GM Message " + gnw2.FO);
            return;
        }
        boolean bl2 = gtkArray[0].uC();
        switch (gnw2.FO) {
            case 22: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                this.aCY.a(gtkArray[0]);
                break;
            }
            case 13: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                SFGUID sFGUID2 = this.aCY.Kw().getGUID();
                ql ql2 = hip.bqA() ? (ql)this.MessageDelegator.a(26625, sFGUID2, sFGUID2) : (ql)this.MessageDelegator.a(26625, sFGUID2, gtkArray[0].kT);
                ql2.sk = gnw2.cC();
                ql2.Lx = 31;
                ql2.cV = gtkArray[0].rH;
                this.MessageDelegator.d(ql2);
                break;
            }
            case 20: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                guq guq2 = hip.bqA() ? (guq)this.MessageDelegator.a(26632, this.aCY.Kw().getGUID(), this.aCY.Kw().getGUID()) : (guq)this.MessageDelegator.a(26632, this.aCY.Kw().getGUID(), gtkArray[0].kT);
                guq2.sk = gnw2.cC();
                guq2.cV = gnw2.cV.trim();
                this.MessageDelegator.d(guq2);
                break;
            }
            case 24: {
                hpl hpl2;
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                if (hip.bqA()) {
                    hpl2 = (hpl)this.MessageDelegator.a(8001, this.aCY.getGUID(), this.aCY.Kw().getGUID());
                } else {
                    hpl2 = (hpl)this.MessageDelegator.a(8001, this.aCY.getGUID(), gtkArray[0].kT);
                    jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.aCY.getGUID(), bvd.cUw);
                    jlr2.M = this.aCY.Kw().getGUID().getObjectSpaceGUID();
                    jlr2.a(SFMiddlewareLogMessage$LogEventType.Account);
                    jlr2.a(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
                    jlr2.gP = this.aCY.Kw().cB();
                    jlr2.jKd = gtkArray[0].gS + " (" + gtkArray[0].rH + ")";
                    jlr2.bD = "Issued gm_clearitems";
                    this.MessageDelegator.b(jlr2);
                }
                hpl2.mo = this.aCY.Kw().getGUID();
                hpl2.iuB = 15;
                this.MessageDelegator.d(hpl2);
                break;
            }
            case 8: {
                if (bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is online, camp flag can only be reset for offline players");
                    return;
                }
                gnw2.l(this.aCY.Kw().getGUID());
                gnw2.hD(gtkArray[0].kT);
                this.MessageDelegator.d(gnw2);
                this.b(sFGUID, "Reset the camp flag for '" + gtkArray[0].rH + "'");
                break;
            }
            case 1: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gtkArray[0].rH + "' is not online");
                    return;
                }
                this.b(2, gnw2.cV, gnw2.hwl);
                if (gnw2.hwl) {
                    this.b(sFGUID, "Started recall of '" + gtkArray[0].rH + "'");
                    break;
                }
                this.b(sFGUID, "Asked for recall of '" + gtkArray[0].rH + "'");
                break;
            }
            case 3: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                if (!this.aCY.Kw().bRw().isLeadGM()) {
                    this.c(sFGUID, "You do not have access to set godmode of others");
                    return;
                }
                this.b(3, gnw2.cV, gnw2.hwl);
                break;
            }
            case 4: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                if (gnw2.hwl) {
                    this.aCY.cL(gtkArray[0].hFC);
                    break;
                }
                this.b(4, gnw2.cV, false);
                break;
            }
            case 17: 
            case 18: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                gnw2.hD(gtkArray[0].kT);
                this.MessageDelegator.d(gnw2);
                break;
            }
            case 15: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                String string = gnw2.hwi != null ? gnw2.hwi.trim().toString() : "";
                int n2 = hsj.bvK().getType(string);
                if (n2 <= 0) {
                    this.c(sFGUID, "Invalid skill name '" + string + "'");
                    return;
                }
                hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.aCY.getGUID(), gtkArray[0].hFC);
                hhh2.ConfigType = 8;
                hhh2.SkillType = n2;
                hhh2.SkillLevel = gnw2.hwk;
                this.MessageDelegator.d(hhh2);
                this.b(sFGUID, "Requested change of skill '" + string + "' level to " + hhh2.SkillLevel + " for player '" + gtkArray[0].rH);
                break;
            }
            case 16: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                String string = gnw2.hwi;
                int n3 = nc.ai(string);
                if (n3 <= 0) {
                    this.c(sFGUID, "Invalid attribute name");
                    return;
                }
                SFGUID sFGUID3 = gtkArray[0].hFC;
                dsy dsy2 = null;
                int n4 = nc.bf(n3);
                switch (n4) {
                    case 0: {
                        int n5 = gnw2.hwl;
                        exf exf2 = new exf();
                        exf2.setType(n3);
                        exf2.hL(n5 != 0);
                        dsy2 = exf2;
                        this.b(sFGUID, "Requested change of attribute '" + string + "' to " + (n5 != 0 ? "true" : "false") + " for player '" + gtkArray[0].rH);
                        break;
                    }
                    case 2: {
                        float f2 = gnw2.hwk;
                        cds cds2 = (cds)this.MessageDelegator.a(10755, this.aCY.getGUID(), sFGUID3);
                        cds2.cpc = 2;
                        cds2.AttributeType = n3;
                        cds2.dzS = f2;
                        this.MessageDelegator.d(cds2);
                        this.b(sFGUID, "Requested change of attribute '" + string + "' to " + cds2.dzS + " for player '" + gtkArray[0].rH);
                        return;
                    }
                    case 3: {
                        int n5 = gnw2.hwj;
                        biu biu2 = new biu();
                        biu2.setType(n3);
                        biu2.hT(n5);
                        dsy2 = biu2;
                        this.b(sFGUID, "Requested change of attribute '" + string + "' to " + n5 + " for player '" + gtkArray[0].rH);
                        break;
                    }
                    default: {
                        return;
                    }
                }
                cn cn2 = (cn)this.MessageDelegator.a(10757, this.aCY.getGUID(), sFGUID3);
                cn2.dF = dsy2;
                this.MessageDelegator.d(cn2);
                break;
            }
            case 14: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gnw2.cV + "' is not online");
                    return;
                }
                String string = gnw2.hwi != null ? gnw2.hwi.trim().toString() : "";
                int n6 = hsj.bvK().getType(string);
                if (n6 <= 0) {
                    this.c(sFGUID, "Invalid skill name '" + string + "'");
                    return;
                }
                float f3 = 1.0f;
                amg[] amgArray = new amg[]{new amg()};
                amgArray[0].SkillType = n6;
                amgArray[0].SkillLevel = f3;
                afn afn2 = (afn)this.MessageDelegator.a(9235, this.aCY.getGUID(), gtkArray[0].hFC.getOSGUID());
                afn2.bt = lmr.lnU;
                afn2.SourceObjectGUID = gtkArray[0].hFC;
                afn2.TargetObjectGUID = gtkArray[0].hFC;
                afn2.apl = amgArray;
                afn2.apm = true;
                this.MessageDelegator.d(afn2);
                this.b(sFGUID, "Requested addition of skill '" + string + "' to player '" + gtkArray[0].rH);
                break;
            }
            case 21: {
                if (!bl2) {
                    this.c(sFGUID, "Player '" + gtkArray[0].rH + "' is not online");
                    return;
                }
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.aCY.getGUID(), gtkArray[0].hFC);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_PERSONAL_POPUP);
                heu2.aKN = 0;
                heu2.aKO = new hbe[]{new lns(this.aCY.Kw().kQ()), new lns(gnw2.hwi)};
                this.MessageDelegator.d(heu2);
                heu2 = (heu)this.MessageDelegator.a(2305, this.aCY.getGUID(), gtkArray[0].hFC);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_PERSONAL);
                heu2.aKN = 0;
                heu2.aKO = new hbe[]{new lns(this.aCY.Kw().kQ()), new lns(gnw2.hwi)};
                this.MessageDelegator.d(heu2);
                this.b(sFGUID, "Sent popup tell to '" + gtkArray[0].rH + "'");
                break;
            }
            case 27: {
                if (gnw2.cV == null || gnw2.hwi == null) {
                    dkh.c(5, "SFPlayerObjectServer", "handleCommandGameMasterMessage(CHANGE_PLAYER_NAME) PlayerName is null.");
                    assert (false);
                    return;
                }
                gnw gnw3 = (gnw)gnw2.clone();
                gnw3.l(this.aCY.Kw().getGUID());
                gnw3.hD(bvd.cWf);
                this.MessageDelegator.d(gnw3);
                break;
            }
            case 47: 
            case 48: {
                this.aCY.a(gnw2, gtkArray[0]);
            }
        }
    }

    private void a(gnw gnw2) {
        if (gnw2.FO <= 0) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage() OperationType is invalid..");
            return;
        }
        if (this.aCY.Kw() != null && !this.aCY.Kw().bRw().hasCommandGameMasterAccess(gnw2)) {
            return;
        }
        SFGUID sFGUID = null;
        if (this.aCY.Kw() != null) {
            sFGUID = bvd.i(bvd.cXO, this.aCY.Kw().uD());
        }
        switch (gnw2.FO) {
            case 1: {
                if (gnw2.cV == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(RECALL_OF_PLAYER) PlayerName is null.");
                    return;
                }
                fxo fxo2 = new fxo();
                fxo2.gYN = 3;
                fxo2.gYO = gnw2.cV;
                this.aCY.a((SFMessageBase)gnw2, fxo2);
                break;
            }
            case 3: {
                if (gnw2.cV == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(SET_GODMODE_OF_PLAYER) PlayerName is null.");
                    return;
                }
                fxo fxo3 = new fxo();
                fxo3.gYN = 3;
                fxo3.gYO = gnw2.cV;
                this.aCY.a((SFMessageBase)gnw2, fxo3);
                break;
            }
            case 4: {
                if (this.aCY.KB()) {
                    return;
                }
                if (gnw2.cV == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(TELEPORT_TO_PLAYER) PlayerName is null.");
                    return;
                }
                fxo fxo4 = new fxo();
                fxo4.gYN = 3;
                fxo4.gYO = gnw2.cV;
                this.aCY.a((SFMessageBase)gnw2, fxo4);
                break;
            }
            case 6: {
                if (this.aCY.KB()) {
                    return;
                }
                if (gnw2.Position == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(): Position is null");
                    return;
                }
                if (gnw2.hwl) {
                    this.aCY.S(gnw2.Position);
                    break;
                }
                avg avg2 = (avg)this.MessageDelegator.a(9245, this.aCY.getGUID(), this.aCY.getGUID().getOSGUID());
                avg2.bt = lmr.loh;
                avg2.SourceObjectGUID = this.aCY.getGUID();
                avg2.TargetObjectGUID = this.aCY.getGUID();
                avg2.FO = 5;
                avg2.cV = "";
                avg2.Position = gnw2.Position;
                this.MessageDelegator.x(avg2);
                break;
            }
            case 28: {
                if (gnw2.Position == null) {
                    assert (false);
                    return;
                }
                jei jei2 = null;
                try {
                    jei2 = jei.po(gnw2.hwi);
                }
                catch (NumberFormatException numberFormatException) {
                    assert (false);
                    return;
                }
                if (gnw2.hwk <= 0.0f) {
                    assert (false);
                    return;
                }
                this.aCY.a(gnw2.Position, jei2, gnw2.hwk);
                break;
            }
            case 29: {
                if (gnw2.cV == null) {
                    assert (false);
                    return;
                }
                this.aCY.a(gnw2.hwl, gnw2.cV, gnw2.cC());
                break;
            }
            case 2: {
                if (this.aCY.Kx() == null) break;
                if (gnw2.hwl) {
                    this.aCY.Kx().aV(-2.0);
                    break;
                }
                this.aCY.Kx().bsL();
                break;
            }
            case 10: 
            case 11: 
            case 12: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    gnw2.l(this.aCY.Kw().getGUID());
                    gnw2.hD(bvd.cWh);
                    this.MessageDelegator.d(gnw2);
                    break;
                }
                this.c(sFGUID, "You do not have access to monitor commands");
                break;
            }
            case 13: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    fxo fxo5 = new fxo();
                    fxo5.gYN = 3;
                    fxo5.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo5);
                    break;
                }
                this.c(sFGUID, "You do not have access to player monitor commands");
                break;
            }
            case 20: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    fxo fxo6 = new fxo();
                    fxo6.gYN = 3;
                    fxo6.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo6);
                    break;
                }
                this.c(sFGUID, "You do not have access to player item list commands");
                break;
            }
            case 24: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    fxo fxo7 = new fxo();
                    fxo7.gYN = 3;
                    fxo7.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo7);
                    break;
                }
                this.c(sFGUID, "You do not have access to player item clear commands");
                break;
            }
            case 21: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    fxo fxo8 = new fxo();
                    fxo8.gYN = 3;
                    fxo8.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo8);
                    break;
                }
                this.c(sFGUID, "You do not have access to popup commands");
                break;
            }
            case 30: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                    fcb fcb2 = (fcb)this.MessageDelegator.a(2347, this.aCY.getGUID(), bvd.cWb);
                    fcb2.eiH = gnw2.Position;
                    fcb2.SphereRadius = gnw2.hwk;
                    fcb2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    fcb2.aKO = new hbe[]{new fsj(gnw2.hwi)};
                    this.MessageDelegator.d(fcb2);
                    break;
                }
                this.c(sFGUID, "You do not have access to area messages");
                break;
            }
            case 22: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    fxo fxo9 = new fxo();
                    fxo9.gYN = 3;
                    fxo9.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo9);
                    break;
                }
                this.c(sFGUID, "You do not have access to attach commands");
                break;
            }
            case 23: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    this.aCY.KK();
                    break;
                }
                this.c(sFGUID, "You do not have access to attach commands");
                break;
            }
            case 17: 
            case 18: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    fxo fxo10 = new fxo();
                    fxo10.gYN = 3;
                    fxo10.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo10);
                    break;
                }
                this.c(sFGUID, "You do not have access to newbie protection commands");
                break;
            }
            case 19: {
                if (!this.aCY.KB() && this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    gnw2.hD(bvd.cWf);
                    this.MessageDelegator.d(gnw2);
                    break;
                }
                this.c(sFGUID, "You do not have access to player list commands");
                break;
            }
            case 5: {
                if (this.aCY.KB()) {
                    return;
                }
                this.aCY.b(gnw2);
                break;
            }
            case 9: {
                if (this.aCY.KB() || this.aCY.Kw().bRw().ordinal() < SFPlayerAccessLevelType.GAME_MASTER_02.ordinal()) break;
                SFGUID sFGUID2 = bvd.i(bvd.cVZ, 65534);
                glz glz2 = (glz)this.MessageDelegator.a(21769, this.aCY.getGUID(), sFGUID2);
                glz2.hsv = gnw2.hwl;
                glz2.cKV = this.aCY.getGUID().getOSGUID();
                this.MessageDelegator.d(glz2);
                glz2 = (glz)this.MessageDelegator.a(21769, this.aCY.getGUID(), bvd.cVZ);
                glz2.hsv = gnw2.hwl;
                glz2.cKV = this.aCY.getGUID().getOSGUID();
                this.MessageDelegator.d(glz2);
                break;
            }
            case 7: {
                if (this.aCY.KB()) {
                    return;
                }
                if (gnw2.cV == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(KICK_PLAYER) PlayerName is null.");
                    return;
                }
                if (gnw2.hwi == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(KICK_PLAYER) KickMessage is null.");
                    return;
                }
                gnw2.l(this.aCY.Kw().getGUID());
                gnw2.hD(bvd.cWf);
                this.MessageDelegator.d(gnw2);
                break;
            }
            case 8: {
                if (gnw2.cV == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(RESET_CAMP_FLAG) PlayerName is null.");
                    return;
                }
                fxo fxo11 = new fxo();
                fxo11.gYN = 3;
                fxo11.gYO = gnw2.cV;
                this.aCY.a((SFMessageBase)gnw2, fxo11);
                break;
            }
            case 14: 
            case 15: 
            case 16: {
                if (this.aCY.KB()) {
                    return;
                }
                if (this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    if (gnw2.cV == null || gnw2.cV.trim().isEmpty()) {
                        this.c(sFGUID, "Playername is not set");
                        return;
                    }
                    if (gnw2.hwi == null || gnw2.hwi.isEmpty()) {
                        if (gnw2.FO == 16) {
                            this.c(sFGUID, "Attribute name is not set");
                        } else {
                            this.c(sFGUID, "Skillname is not set");
                        }
                        return;
                    }
                    fxo fxo12 = new fxo();
                    fxo12.gYN = 3;
                    fxo12.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo12);
                    gnw2.hD(bvd.cWf);
                    this.MessageDelegator.d(gnw2);
                    break;
                }
                this.c(sFGUID, "You do not have access to skill/attribute commands");
                break;
            }
            case 27: {
                if (this.aCY.KB()) {
                    return;
                }
                if (this.aCY.Kw().bRw().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    fxo fxo13 = new fxo();
                    fxo13.gYN = 3;
                    fxo13.gYO = gnw2.cV;
                    this.aCY.a((SFMessageBase)gnw2, fxo13);
                    break;
                }
                this.c(sFGUID, "You do not have access to player name change commands");
                break;
            }
            case 25: {
                if (gnw2.hwj <= 0) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(PLAY_MONSTER) ResourceType is invalid.");
                    return;
                }
                avg avg3 = (avg)this.MessageDelegator.a(9245, this.aCY.getGUID(), this.aCY.getGUID().getOSGUID());
                avg3.bt = lmr.lob;
                avg3.SourceObjectGUID = this.aCY.getGUID();
                avg3.TargetObjectGUID = this.aCY.getGUID();
                avg3.FO = 1;
                avg3.bkv = gnw2.hwj;
                this.MessageDelegator.x(avg3);
                break;
            }
            case 26: {
                bts bts2 = (bts)this.MessageDelegator.a(11052, this.aCY.getGUID(), this.aCY.yg().getGUID());
                bts2.a(SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE);
                bts2.Position = this.aCY.bu().getPosition();
                this.MessageDelegator.w(bts2);
                break;
            }
            case 31: 
            case 32: 
            case 33: 
            case 34: {
                this.aCY.c(gnw2);
                break;
            }
            case 35: {
                this.aCY.d(gnw2);
                break;
            }
            case 36: {
                this.aCY.e(gnw2);
                break;
            }
            case 37: {
                this.aCY.f(gnw2);
                break;
            }
            case 38: 
            case 39: 
            case 40: {
                this.aCY.g(gnw2);
                break;
            }
            case 41: 
            case 42: {
                this.aCY.h(gnw2);
                break;
            }
            case 43: 
            case 44: {
                this.aCY.i(gnw2);
                break;
            }
            case 45: {
                this.aCY.j(gnw2);
                break;
            }
            case 47: 
            case 48: {
                fxo fxo14 = new fxo();
                fxo14.gYN = 3;
                fxo14.gYO = gnw2.cV;
                this.aCY.a((SFMessageBase)gnw2, fxo14);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage() Invalid operationtype provided: " + gnw2.FO);
                return;
            }
        }
    }

    private void a(jwx jwx2) {
        if (jwx2.FO <= 0) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage() OperationType is invalid..");
            return;
        }
        switch (jwx2.FO) {
            case 1: {
                if (jwx2.cV == null) {
                    dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage(SUMMON_PLAYER) PlayerName is null.");
                    return;
                }
                hpb hpb2 = (hpb)this.MessageDelegator.a(9248, this.aCY.getGUID(), this.MessageDelegator.getGUID());
                hpb2.bt = lmr.lof;
                hpb2.SourceObjectGUID = this.aCY.getGUID();
                hpb2.TargetObjectGUID = this.aCY.getGUID();
                hpb2.itS = jwx2.cV;
                this.MessageDelegator.w(hpb2);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage() Invalid operationtype provided: " + jwx2.FO);
                return;
            }
        }
    }

    private void a(fq fq2) {
        if (!this.aCY.KB() && !this.aCY.Kw().bRw().hasCommandPrintConfigAccess(fq2)) {
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cXO, fq2.cC().getNodeID());
        this.b(sFGUID, "Gamelogic config options:");
        this.b(sFGUID, "AUTO_PARRY = " + knm.kBG);
        this.b(sFGUID, "AUTOSTACK_NEW_ITEMS = " + knm.kBH);
        this.b(sFGUID, "DO_DECAPITATE = " + knm.kBI);
        this.b(sFGUID, "DO_HEADBASH = " + knm.kBJ);
        this.b(sFGUID, "ENABLE_ADMIN_COMMANDS_IN_STANDALONE = " + knm.kBK);
        this.b(sFGUID, "ENABLE_ANY_REGENERATION = " + this.aCY.yf().aaT());
        this.b(sFGUID, "ENABLE_GLOBAL_REGENERATION = " + knm.kBL);
        this.b(sFGUID, "ENABLE_HEALTH_REGENERATION = " + this.aCY.yf().kL(352));
        this.b(sFGUID, "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS = " + knm.kBN);
        this.b(sFGUID, "ENTER_DEATH = " + knm.kBP);
        this.b(sFGUID, "ENTER_GANKMODE = " + knm.kBQ);
        this.b(sFGUID, "OVERRIDE_CHARGING_TIMERS = " + knm.kBR);
        this.b(sFGUID, "OVERRIDE_ENCHANTMENT_TIMER = " + knm.kBT);
        this.b(sFGUID, "OVERRIDE_RECALL_TIMERS = " + knm.kBU);
        this.b(sFGUID, "OVERRIDE_RESTART_BLOCKING_TIMERS = " + knm.kBV);
        this.b(sFGUID, "OVERRIDE_TELEPORT_TIMERS = " + knm.kBW);
        this.b(sFGUID, "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION = " + knm.kBX);
        this.b(sFGUID, "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE = " + knm.kBY);
        this.b(sFGUID, "PERFORM_EFFECT_USE_LAYER_STACKABLE = " + knm.kBZ);
        this.b(sFGUID, "SKIP_INVULNERABILITY_AFTER_SPAWNING = " + knm.kCg);
        this.b(sFGUID, "TARGET_SELF = " + knm.kCh);
        this.b(sFGUID, "USE_COMMON_WEAPON_PROPERTY_VALUES = " + knm.kCi);
        this.b(sFGUID, "USE_SHORT_CORPSE_TIMER = " + knm.kCj);
        this.b(sFGUID, "USE_SHORT_GANKMODE_TIMER = " + knm.kCk);
        this.b(sFGUID, "VISUALIZE_TARGET_HARVESTING = false");
        this.b(sFGUID, "AI config options:");
        this.b(sFGUID, "ENABLE_IDLE = " + hpf.iuf);
        this.b(sFGUID, "ENABLE_GLOBAL_DESPAWNING = " + hpf.iud);
        this.b(sFGUID, "ENABLE_GLOBAL_SPAWNING = " + hpf.iue);
        this.b(sFGUID, "ENABLE_MONSTERS_ENTER_GANKMODE = " + hpf.iuh);
    }

    private void a(fff fff2) {
        if (fff2.ConfigType <= 0) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandSetConfigMessage() ConfigType is invalid.");
            return;
        }
        if (this.aCY.Kw() == null) {
            return;
        }
        if (!this.aCY.Kw().bRw().hasCommandSetConfigAccess(fff2)) {
            return;
        }
        String string = null;
        switch (fff2.ConfigType) {
            case 1: {
                string = "AUTO_PARRY";
                knm.kBG = fff2.aS;
                break;
            }
            case 2: {
                string = "AUTOSTACK_NEW_ITEMS";
                knm.kBH = fff2.aS;
                break;
            }
            case 3: {
                string = "DO_DECAPITATE";
                knm.kBI = fff2.aS;
                break;
            }
            case 4: {
                string = "DO_HEADBASH";
                knm.kBJ = fff2.aS;
                break;
            }
            case 5: {
                string = "ENABLE_ADMIN_COMMANDS_IN_STANDALONE";
                knm.kBK = fff2.aS;
                break;
            }
            case 6: {
                string = "ENABLE_ANY_REGENERATION";
                this.aCY.yf().ee(fff2.aS);
                break;
            }
            case 7: {
                string = "ENABLE_GLOBAL_REGENERATION";
                knm.kBL = fff2.aS;
                break;
            }
            case 8: {
                string = "ENABLE_HEALTH_REGENERATION";
                this.aCY.yf().l(352, fff2.aS);
                break;
            }
            case 9: {
                string = "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS";
                knm.kBN = fff2.aS;
                break;
            }
            case 10: {
                string = "ENTER_DEATH";
                knm.kBP = fff2.aS;
                break;
            }
            case 11: {
                string = "ENTER_GANKMODE";
                knm.kBQ = fff2.aS;
                break;
            }
            case 12: {
                string = "OVERRIDE_CHARGING_TIMERS";
                knm.kBR = fff2.aS;
                break;
            }
            case 13: {
                string = "OVERRIDE_ENCHANTMENT_TIMER";
                knm.kBT = fff2.aS;
                break;
            }
            case 14: {
                string = "OVERRIDE_RECALL_TIMERS";
                knm.kBU = fff2.aS;
                break;
            }
            case 15: {
                string = "OVERRIDE_RESTART_BLOCKING_TIMERS";
                knm.kBV = fff2.aS;
                break;
            }
            case 16: {
                string = "OVERRIDE_TELEPORT_TIMERS";
                knm.kBW = fff2.aS;
                break;
            }
            case 17: {
                string = "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION";
                knm.kBX = fff2.aS;
                break;
            }
            case 18: {
                string = "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE";
                knm.kBY = fff2.aS;
                break;
            }
            case 19: {
                string = "PERFORM_EFFECT_USE_LAYER_STACKABLE";
                knm.kBZ = fff2.aS;
                break;
            }
            case 20: {
                string = "SKIP_INVULNERABILITY_AFTER_SPAWNING";
                knm.kCg = fff2.aS;
                break;
            }
            case 21: {
                string = "TARGET_SELF";
                knm.kCh = fff2.aS;
                break;
            }
            case 22: {
                string = "USE_COMMON_WEAPON_PROPERTY_VALUES";
                knm.kCi = fff2.aS;
                break;
            }
            case 23: {
                string = "USE_SHORT_CORPSE_TIMER";
                knm.kCj = fff2.aS;
                break;
            }
            case 24: {
                string = "USE_SHORT_GANKMODE_TIMER";
                knm.kCk = fff2.aS;
                break;
            }
            case 25: {
                string = "VISUALIZE_TARGET_HARVESTING";
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                hpf.iuf = fff2.aS;
                if (hip.bqA()) break;
                this.i(33, fff2.aS);
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                hpf.iuc = fff2.aS;
                if (hip.bqA()) break;
                this.i(30, fff2.aS);
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                hpf.iud = fff2.aS;
                if (hpf.iud) {
                    hpf.iue = false;
                }
                if (hip.bqA()) break;
                this.i(31, fff2.aS);
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                hpf.iue = fff2.aS;
                if (hpf.iue) {
                    hpf.iud = false;
                }
                if (hip.bqA()) break;
                this.i(32, fff2.aS);
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                hpf.iug = fff2.aS;
                if (hip.bqA()) break;
                this.i(34, fff2.aS);
                break;
            }
            case 35: {
                string = "ENABLE_MONSTERS_ENTER_GANKMODE";
                hpf.iuh = fff2.aS;
                if (hip.bqA()) break;
                this.i(35, fff2.aS);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandSetConfigMessage() Invalid configtype provided: " + fff2.ConfigType);
                return;
            }
        }
        if (hip.bqA()) {
            return;
        }
        fff2.l(this.aCY.getGUID());
        fff2.hD(this.aCY.atU().boz());
        this.MessageDelegator.w(fff2);
    }

    private void a(jro jro2) {
        if (jro2.jOC <= 0) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandSetNameMessage() NameType is invalid.");
            return;
        }
        if (jro2.Name == null) {
            dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandSetNameMessage() Name is null.");
            return;
        }
        if (this.aCY.KB()) {
            return;
        }
        if (!this.aCY.Kw().bRw().hasCommandSetNameAccess(jro2)) {
            return;
        }
        switch (jro2.jOC) {
            case 1: {
                this.aCY.Kw().bK(jro2.Name);
                break;
            }
            case 2: {
                this.aCY.Kw().bL(jro2.Name);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandSetNameMessage() Invalid nametype provided: " + jro2.jOC);
                return;
            }
        }
    }

    private void a(fmn fmn2) {
        if (fmn2.efk <= 0) {
            return;
        }
        if (this.aCY.KB()) {
            return;
        }
        if (!this.aCY.Kw().bRw().hasCommandSetPropertyAccess(fmn2)) {
            return;
        }
        String string = null;
        switch (fmn2.efk) {
            case 1: {
                string = "AI_GLOBAL_RESPAWN_DELAY";
                hpf.itY = fmn2.efl;
                if (hip.bqA()) break;
                this.d(1, fmn2.efl);
                break;
            }
            case 2: {
                string = "INVENTORY_MAX_WEIGHT";
                gsr.hEo = fmn2.efl;
                if (!hip.bqA()) break;
                this.aCY.eR().rK().in(gsr.hEo);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerServer", "handleCommandSetPropertyMessage() Invalid propertytype provided: " + fmn2.efk);
                return;
            }
        }
    }

    private void a(lyf lyf2) {
        if (lyf2.fiK <= 0) {
            return;
        }
        if (!this.aCY.KB() && !this.aCY.Kw().bRw().hasCommandSpecialEffectAccess(lyf2)) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.aCY.getGUID(), bvd.cZc);
        gmp2.SpecialEffectType = lyf2.SpecialEffectType;
        gmp2.StartTime = 0.0;
        gmp2.hsU = true;
        gmp2.TargetPosition = this.aCY.bu().getPosition();
        gmp2.hsW = 0;
        switch (lyf2.fiK) {
            case 1: {
                gmp2.TargetObjectGUID = null;
                break;
            }
            case 2: {
                gmp2.TargetObjectGUID = this.aCY.bu().getGUID();
                break;
            }
            default: {
                return;
            }
        }
        this.MessageDelegator.w(gmp2);
    }

    public void a(ikb ikb2) {
        SFGUID sFGUID = bvd.i(bvd.cXO, this.aCY.Kw().uD());
        if (ikb2.fTY) {
            this.b(sFGUID, "Inventory wiped");
        } else {
            this.b(sFGUID, "Inventory wipe scheduled for next logon");
        }
    }

    private void i(int n2, boolean bl2) {
        assert (this.aCY.isInitialized());
        assert (n2 > 0);
        ah ah2 = (ah)this.MessageDelegator.a(13322, this.aCY.getGUID(), bvd.cWm);
        ah2.ConfigType = n2;
        ah2.aS = bl2;
        this.MessageDelegator.w(ah2);
        SFGUID sFGUID = bvd.i(bvd.cWm, 65534);
        ah2 = (ah)this.MessageDelegator.a(13322, this.aCY.getGUID(), sFGUID);
        ah2.ConfigType = n2;
        ah2.aS = bl2;
        this.MessageDelegator.w(ah2);
    }

    private void d(int n2, float f2) {
        assert (this.aCY.isInitialized());
        assert (n2 > 0);
        cwq cwq2 = (cwq)this.MessageDelegator.a(13326, this.aCY.getGUID(), bvd.cWm);
        cwq2.efk = n2;
        cwq2.efl = f2;
        this.MessageDelegator.w(cwq2);
        SFGUID sFGUID = bvd.i(bvd.cWm, 65534);
        cwq2 = (cwq)this.MessageDelegator.a(13326, this.aCY.getGUID(), sFGUID);
        cwq2.efk = n2;
        cwq2.efl = f2;
        this.MessageDelegator.w(cwq2);
    }

    private void b(SFGUID sFGUID, String string) {
        assert (this.aCY.isInitialized());
        assert (sFGUID != null);
        assert (string != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.aCY.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w(heu2);
    }

    private void c(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            dkh.c(5, "SFCommandManagerPlayerServer", "sendChatNotificationError: ChatLogClientGUID == null");
            return;
        }
        assert (this.aCY.isInitialized());
        assert (sFGUID != null);
        assert (string != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.aCY.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w(heu2);
    }

    private void a(SFGUID sFGUID, ft[] ftArray, boolean bl2, boolean bl3) {
        assert (sFGUID != null);
        assert (ftArray != null);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.aCY.getGUID(), sFGUID.getOSGUID());
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.aCY.getGUID();
        itz2.TargetObjectGUID = sFGUID;
        itz2.ctM = ftArray;
        itz2.ctN = bl2;
        itz2.ctO = bl3;
        if (knm.kBH) {
            itz2.jhq = true;
        }
        this.MessageDelegator.w(itz2);
    }

    private void b(int n2, String string, boolean bl2) {
        assert (n2 > 0);
        assert (string != null);
        avg avg2 = (avg)this.MessageDelegator.a(9245, this.aCY.getGUID(), this.MessageDelegator.getGUID());
        avg2.SourceObjectGUID = this.aCY.getGUID();
        avg2.TargetObjectGUID = this.aCY.getGUID();
        avg2.FO = n2;
        avg2.cV = string;
        if (n2 == 2) {
            avg2.bt = lmr.loc;
            avg2.bkt = bl2;
        } else if (n2 == 3) {
            avg2.bt = lmr.lod;
            avg2.bku = bl2;
        } else {
            avg2.bt = lmr.log;
        }
        this.MessageDelegator.w(avg2);
    }
}

