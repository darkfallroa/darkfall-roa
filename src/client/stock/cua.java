// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cua {
    private final cux rki;
    private final ekm rkj;
    private static final SFListItemTree rkk = SFGamelogicInfo.sby();
    private static final long rkl = 60000L;
    private long rkm = 0L;

    public cua(cux cux2) {
        this.rki = cux2;
        this.rkj = this.rki.getMessageDelegator();
    }

    public void aaa(fei fei2, amm amm2, aml[] amlArray) {
        switch (fei2.kor()) {
            case 16645: {
                this.aaa((feg)fei2, amm2, amlArray);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandMessage(): Don't know how to handle " + String.valueOf(fei2));
                assert (false);
                break;
            }
        }
    }

    public void aaa(fei fei2) {
        switch (fei2.kor()) {
            case 16641: {
                this.aaa((fdv)fei2);
                break;
            }
            case 16642: {
                this.aaa((fdw)fei2);
                break;
            }
            case 16644: {
                this.aaa((fef)fei2);
                break;
            }
            case 16645: {
                this.aai((feg)fei2);
                break;
            }
            case 16646: {
                this.aab((fek)fei2);
                break;
            }
            case 16647: {
                this.aaa((fel)fei2);
                break;
            }
            case 16648: {
                this.aaa((fem)fei2);
                break;
            }
            case 16649: {
                this.aaa((fen)fei2);
                break;
            }
            case 16650: {
                this.aaa((feo)fei2);
                break;
            }
            case 16651: {
                this.aaa((fep)fei2);
                break;
            }
            case 16655: 
            case 16656: 
            case 16657: {
                this.aab(fei2);
                break;
            }
            case 16658: {
                this.aaa((fdy)fei2);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandMessage() Invalid commandmessage provided: " + String.valueOf(fei2));
                return;
            }
        }
    }

    private void aaa(String string, int n, String string2) {
        mam mam2 = (mam)this.rkj.aaq(259, this.rki.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.rkj.aab(mam2);
    }

    private rny cle(String string) {
        if (this.rki == null || this.rki.bes() == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", string + " dropped: no persistent session object");
            return null;
        }
        rny rny2 = this.rki.bes().uvx();
        if (rny2 == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", string + " dropped: the session object has no slayer manager");
        }
        return rny2;
    }

    private void aab(fdv fdv2) {
        if (this.rki.bes() == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleGMCommandLog: getPersistentSessionObject() is null >:8");
            return;
        }
        lzt lzt2 = new lzt();
        lzt2.aol = this.rki.bes().aei();
        lzt2.dfe = net.bmw(this.rki.getGUID());
        lzt2.bjh(this.rki.hgt());
        lzt2.aab(fdv2.agur, fdv2.EffectType, fdv2.Duration, fdv2.Magnitude);
        lzt2.bitw = "action";
        lzt2.aamw = this.rki.bes().azx().ordinal();
        this.aaa(lzt2);
    }

    private void aas(feg feg2) {
        if (this.rki.bes() == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleGMCommandLog: getPersistentSessionObject() is null >:8");
            return;
        }
        lzt lzt2 = new lzt();
        lzt2.aol = this.rki.bes().aei();
        lzt2.dfe = net.bmw(this.rki.getGUID());
        lzt2.bjh(this.rki.hgt());
        lzt2.aaa(feg2.rjq, feg2.dqb, feg2.Position, feg2.agzy, feg2.agzz, feg2.ahaa, feg2.ahab);
        lzt2.bitw = "gamemaster";
        lzt2.aamw = this.rki.bes().azx().ordinal();
        this.aaa(lzt2);
    }

    private void aaa(fef fef2, int n) {
        if (this.rki.bes() == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleEquipCommandLog: getPersistentSessionObject() is null >:8");
            return;
        }
        lzt lzt2 = new lzt();
        lzt2.aol = this.rki.bes().aei();
        lzt2.dfe = net.bmw(this.rki.getGUID());
        lzt2.bjh(this.rki.hgt());
        lzt2.aam(fef2.nra[n].getResourceName(), fef2.nra[n].gjm, fef2.ConfigType);
        lzt2.bitw = "equip";
        lzt2.aamw = this.rki.bes().azx().ordinal();
        this.aaa(lzt2);
    }

    private void aaa(lzt lzt2) {
        String string = "INSERT INTO command_log(AccountID, CharacterID, isPlayingMonster, CommandType, Command, Level) values(" + lzt2.qqi() + ")";
        this.aaa(string, 861337, "Darkfall");
    }

    private int atr(int n) {
        ngx ngx2 = rkk.dxj(n);
        List list = rkk.aaa(ngx2, false, false);
        int n2 = (int)(niu.six().siy() * (float)list.size());
        return ((ngx)list.get(n2)).getType();
    }

    private dej aok(String string) {
        for (dej dej2 : SFGamelogicInfo.scd().values()) {
            if (!dej2.Name.equals(string)) continue;
            return dej2;
        }
        for (dej dej2 : SFGamelogicInfo.sce().values()) {
            if (!dej2.Name.equals(string)) continue;
            return dej2;
        }
        return null;
    }

    private void aaa(fdv fdv2) {
        if (fdv2.agur <= 0) {
            return;
        }
        if (!this.rki.hgt() && !this.rki.bes().azx().hasCommandActionAccess(fdv2)) {
            return;
        }
        this.aab(fdv2);
        switch (fdv2.agur) {
            case 1: {
                float f = this.rki.gvx().adf(352);
                float f2 = -5.0f;
                bsc bsc2 = new bsc();
                bsc2.Type = 2;
                bsc2.mrz = this.rkj.fcs().TotalTime;
                bsc2.hjk = this.rki.getGUID();
                bsc2.TargetObjectGUID = this.rki.getGUID();
                bsc2.hjl = this.rki.getResourceType();
                bsc2.TargetResourceType = this.rki.getResourceType();
                bsc2.AttributeType = 352;
                bsc2.hjm = SFSkillConstants.waa;
                bsc2.EffectType = bsb.mqo;
                bsc2.Magnitude = f2;
                this.rki.gwl().aaa(bsc2.Type, bsc2);
                this.rki.gvx().aac(352, f - (f + 5.0f));
                break;
            }
            case 2: {
                this.rki.hgr().apu();
                break;
            }
            case 3: {
                fnk fnk2 = (fnk)this.rkj.aap(9242, this.rki.getGUID(), this.rkj.getGUID());
                fnk2.hig = SFFunctionConstants.nis;
                fnk2.SourceObjectGUID = this.rki.getGUID();
                fnk2.TargetObjectGUID = this.rki.getGUID();
                fnk2.dho = this.rki.gdz().getGUID();
                fnk2.Position = this.rki.gdz().gav();
                fnk2.Radius = 2.0f;
                fnk2.ahty = 15.0;
                fnk2.nkm = new int[]{SFResourceConstants.ucl};
                fnk2.ahtz = 352;
                fnk2.ahub = 40.0f;
                this.rkj.abd(fnk2);
                break;
            }
            case 4: {
                cnw cnw2 = this.rki.hfk().goy();
                if (cnw2.gnk() != 2) {
                    return;
                }
                foo foo2 = (foo)this.rkj.aap(9217, this.rki.getGUID(), this.rkj.getGUID());
                foo2.hig = SFFunctionConstants.nhz;
                foo2.SourceObjectGUID = this.rki.getGUID();
                foo2.TargetObjectGUID = this.rki.getGUID();
                foo2.hjk = this.rki.getGUID();
                foo2.hjl = this.rki.getResourceType();
                foo2.hjm = SFSkillConstants.vzk;
                this.rkj.abf(foo2);
                break;
            }
            case 5: {
                cnw cnw3 = this.rki.hfk().goy();
                if (!cnw3.dpb() && !cnw3.goe()) {
                    return;
                }
                if (this.rki.hfm().hdp() == null) {
                    return;
                }
                SFGUID sFGUID = this.rki.hfm().hdp();
                eoc eoc2 = (eoc)this.rkj.aap(10755, this.rki.getGUID(), sFGUID);
                eoc2.afrw = 3;
                eoc2.AttributeType = 352;
                this.rkj.abd(eoc2);
                break;
            }
            case 6: {
                if (fdv2.EffectType <= 0) {
                    return;
                }
                if (fdv2.Duration <= 0.0f) {
                    return;
                }
                fnp fnp2 = (fnp)this.rkj.aap(9227, this.rki.getGUID(), this.rkj.getGUID());
                fnp2.hig = SFFunctionConstants.nia;
                fnp2.SourceObjectGUID = this.rki.getGUID();
                fnp2.TargetObjectGUID = this.rki.getGUID();
                fnp2.hjk = this.rki.getGUID();
                fnp2.hjl = this.rki.getResourceType();
                fnp2.hjm = SFSkillConstants.waa;
                fnp2.xsw = 0.0f;
                fnp2.Magnitude = fdv2.Magnitude > 0.0f ? fdv2.Magnitude : 15.0f;
                fnp2.Duration = fdv2.Duration;
                fnp2.ahui = 0.0f;
                fnp2.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                fnp2.hjo = this.rkj.fcs().TickCount;
                fnp2.EffectType = fdv2.EffectType;
                if (ddt.txn) {
                    fnp2.hji |= 1;
                }
                if (ddt.txo) {
                    fnp2.hji |= 4;
                }
                fnp2.xku = ddt.txp ? 1 : (SFGamelogicInfo.sbv().adz(fdv2.EffectType, bsb.mpo) ? 3 : 2);
                fnp2.EffectDuration = fdv2.Duration;
                fnp2.SourcePosition = this.rki.gdz().gav();
                this.rkj.abf(fnp2);
                break;
            }
            case 7: {
                this.rki.hgs().aal(120.0);
                break;
            }
            case 8: {
                float f = -15.0f;
                bsc bsc3 = new bsc();
                bsc3.Type = 2;
                bsc3.mrz = this.rkj.fcs().TotalTime;
                bsc3.hjk = this.rki.getGUID();
                bsc3.TargetObjectGUID = this.rki.getGUID();
                bsc3.hjl = this.rki.getResourceType();
                bsc3.TargetResourceType = this.rki.getResourceType();
                bsc3.AttributeType = 352;
                bsc3.hjm = SFSkillConstants.waa;
                bsc3.EffectType = bsb.mqo;
                bsc3.Magnitude = f;
                this.rki.gwl().aaa(bsc3.Type, bsc3);
                this.rki.gvx().aaa(bsc3.AttributeType, bsc3.Magnitude);
                break;
            }
            case 9: {
                fnp fnp3 = (fnp)this.rkj.aap(9227, this.rki.getGUID(), this.rkj.getGUID());
                fnp3.hig = SFFunctionConstants.nia;
                fnp3.SourceObjectGUID = this.rki.getGUID();
                fnp3.TargetObjectGUID = this.rki.getGUID();
                fnp3.hjk = this.rki.getGUID();
                fnp3.hjl = this.rki.getResourceType();
                fnp3.hjm = SFSkillConstants.waa;
                fnp3.xsw = 0.0f;
                fnp3.Magnitude = 15.0f;
                fnp3.Duration = -3.0;
                fnp3.ahui = 0.0f;
                fnp3.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                fnp3.hjo = this.rkj.fcs().TickCount;
                fnp3.EffectType = bsb.mqo;
                fnp3.hji = 0;
                fnp3.xku = 1;
                fnp3.EffectDuration = -3.0;
                fnp3.SourcePosition = this.rki.gdz().gav();
                this.rkj.abf(fnp3);
                break;
            }
            case 10: {
                cnw cnw4 = this.rki.hfk().goy();
                if (cnw4.gnk() != 2) {
                    return;
                }
                foi foi2 = (foi)this.rkj.aap(9247, this.rki.getGUID(), this.rkj.getGUID());
                foi2.hig = SFFunctionConstants.nib;
                foi2.SourceObjectGUID = this.rki.getGUID();
                foi2.TargetObjectGUID = this.rki.getGUID();
                foi2.hjk = this.rki.getGUID();
                foi2.hjl = this.rki.getResourceType();
                foi2.hjm = SFSkillConstants.web;
                foi2.SkillLevel = this.rki.had().bzw(SFSkillConstants.web);
                this.rkj.abf(foi2);
                break;
            }
            case 13: {
                this.rki.had().itl();
                break;
            }
            case 14: {
                this.rki.bes().axm().dwf();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fdw fdw2) {
        if (fdw2.rjq <= 0) {
            return;
        }
        if (fdw2.dqb == null) {
            return;
        }
        if (this.rki.hgt()) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandAdminMessage: Playing monster");
            return;
        }
        if (!this.rki.bes().azx().hasCommandAdminAccess(fdw2)) {
            return;
        }
        switch (fdw2.rjq) {
            case 1: {
                SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(fdw2.fne);
                if (sFPlayerAccessLevelType == null) {
                    return;
                }
                fni fni2 = (fni)this.rkj.aap(9244, this.rki.getGUID(), this.rkj.getGUID());
                fni2.hig = SFFunctionConstants.niz;
                fni2.SourceObjectGUID = this.rki.getGUID();
                fni2.TargetObjectGUID = this.rki.getGUID();
                fni2.rjq = 1;
                fni2.dqb = fdw2.dqb;
                fni2.fne = fdw2.fne;
                this.rkj.abd(fni2);
                break;
            }
            case 2: 
            case 3: {
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fdy fdy2) {
        if (fdy2.agvk <= 0) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() IngredientType is invalid..");
            return;
        }
        if (!this.rki.hgt() && !this.rki.bes().azx().hasCommandCreateIngredientsAccess(fdy2)) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Access is denied for " + String.valueOf(this.rki.bes().getGUID()));
            return;
        }
        switch (fdy2.agvk) {
            case 1: {
                if (fdy2.SkillType <= 0) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() SkillType is invalid.");
                    return;
                }
                if (fdy2.ResourceType <= 0) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() ResourceType is invalid.");
                    return;
                }
                deh deh2 = dhc.aeb(fdy2.SkillType, fdy2.ResourceType);
                if (deh2 == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Could not find crafting recipe for '" + rkk.dww(fdy2.ResourceType) + "'");
                    return;
                }
                ddz[] ddzArray = deh2.Ingredients;
                ddr[] ddrArray = new ddr[ddzArray.length];
                int n = ddzArray.length;
                for (int i = 0; i < n; ++i) {
                    ddrArray[i] = new ddr();
                    ddrArray[i].ResourceType = ddzArray[i].ResourceType;
                    ddrArray[i].gjm = ddzArray[i].gjm;
                }
                fef fef2 = (fef)this.rkj.aap(16644, this.rki.getGUID(), this.rki.getGUID());
                fef2.ConfigType = 1;
                fef2.nra = ddrArray;
                fef2.agxe = false;
                fef2.agxf = false;
                this.rkj.abd(fef2);
                break;
            }
            case 2: {
                if (fdy2.agvl == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() RecipeName is null.");
                    return;
                }
                dej dej2 = this.aok(fdy2.agvl);
                if (dej2 == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Could not find recipe with name '" + fdy2.agvl + "'");
                    return;
                }
                ddr[] ddrArray = new ddr[4];
                int n = dej2.Ingredients.length;
                for (int i = 0; i < n; ++i) {
                    int n2 = this.atr(dej2.Ingredients[i].ResourceType);
                    ddrArray[i] = new ddr();
                    ddrArray[i].ResourceType = n2;
                    ddrArray[i].gjm = dej2.Ingredients[i].gjm;
                }
                ddrArray[3] = new ddr();
                ddrArray[3].ResourceType = dej2.RareIngredient.ResourceType;
                ddrArray[3].gjm = dej2.RareIngredient.gjm;
                fef fef3 = (fef)this.rkj.aap(16644, this.rki.getGUID(), this.rki.getGUID());
                fef3.ConfigType = 1;
                fef3.nra = ddrArray;
                fef3.agxe = true;
                this.rkj.abd(fef3);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandCreateIngredientsMessage() Invalid ingredienttype provided: " + fdy2.agvk);
                return;
            }
        }
    }

    private void aab(fei fei2) {
        if (!this.rki.hgt() && !this.rki.bes().azx().isGM()) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandEngineMessage(): Player " + String.valueOf(this.rki.bes().getGUID()) + " isn't a GM - shouldn't get engine command Message ");
            return;
        }
        if (this.rki.hgp() == null) {
            cgt cgt2 = new cgt();
            cgt2.setGUID(this.rkj.kbu());
            cgt2.aaf(this.rki);
            this.rki.aaa(cgt2);
            this.rkj.aaa(cgt2);
        }
        this.rki.hgp().receiveMessage(fei2);
    }

    private void aaa(fef fef2) {
        if (fef2.nra == null) {
            return;
        }
        if (this.rki.hgt()) {
            if (fef2.ConfigType != 1) {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandEquipmentMessage() Monsters can only add items to their backpack!");
                return;
            }
        } else {
            if (!this.rki.bes().azx().isGM()) {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandEquipmentMessage() Player " + String.valueOf(this.rki.bes().getGUID()) + " isn't a GM - shouldn't get Equipment Message ");
                return;
            }
            if (!this.rki.bes().azx().hasCommandEquipmentAccess(fef2)) {
                return;
            }
        }
        for (int i = 0; i < fef2.nra.length; ++i) {
            this.aaa(fef2, i);
        }
        switch (fef2.ConfigType) {
            case 1: {
                this.aaa(this.rki.getGUID(), fef2.nra, fef2.agxe, fef2.agxf);
                break;
            }
            case 2: {
                if (this.rki.hgs().bet() == null) {
                    return;
                }
                this.aaa(this.rki.hgs().bet().getGUID(), fef2.nra, fef2.agxe, fef2.agxf);
                break;
            }
            case 3: {
                SFGUID sFGUID = null;
                if (this.rki != null) {
                    sFGUID = this.rki.bes().auz();
                }
                if (sFGUID == null) {
                    return;
                }
                this.aaa(sFGUID, fef2.nra, fef2.agxe, fef2.agxf);
                break;
            }
            default: {
                return;
            }
        }
    }

    private boolean abp(feg feg2) {
        if (feg2.rjq != 4 || feg2.agzz == 1 || feg2.dqb == null || feg2.dqb.trim().length() == 0 || this.rki.hgt() || this.rki.bes() == null) {
            return false;
        }
        aiq aiq2 = this.rki.bes();
        if (aiq2.azx().ordinal() < SFPlayerAccessLevelType.EXPERIENCED.ordinal()) {
            return false;
        }
        jib.aab(aiq2, feg2.dqb.trim());
        return true;
    }

    private void aaa(feg feg2, amm amm2, aml[] amlArray) {
        if (this.rki.hgt()) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage: Playing monster");
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, this.rki.bes().axt());
        if (amlArray == null || amlArray.length == 0) {
            if (this.abp(feg2)) {
                return;
            }
            this.aau(sFGUID, "Could not find '" + feg2.dqb + "'");
            return;
        }
        if (amlArray.length > 1) {
            this.aau(sFGUID, "More than one player called '" + feg2.dqb + "'");
            return;
        }
        if (!this.rki.bes().azx().isGM()) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(): Player " + String.valueOf(this.rki.bes().getGUID()) + " isn't a GM - shouldn't get GM Message " + feg2.rjq);
            return;
        }
        boolean bl = amlArray[0].bla();
        switch (feg2.rjq) {
            case 78: 
            case 79: 
            case 90: 
            case 121: 
            case 123: 
            case 124: 
            case 129: 
            case 131: 
            case 136: 
            case 143: 
            case 144: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                if (feg2.rjq == 78 && !cua.fab(feg2.agzz)) {
                    this.aau(sFGUID, "Mastery " + feg2.agzz + " is not in this build - nothing was set");
                    return;
                }
                String string = "Requested " + cua.abr(feg2) + " for player '" + amlArray[0].aai + "'";
                feg2.aal(this.rki.getGUID());
                feg2.bfa(amlArray[0].dbz);
                this.rkj.abc(feg2);
                this.aat(sFGUID, string);
                break;
            }
            case 22: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                this.rki.aah(amlArray[0]);
                break;
            }
            case 13: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                SFGUID sFGUID2 = this.rki.bes().getGUID();
                gbn gbn2 = SFDarkfallConfig.sah() ? (gbn)this.rkj.aap(26625, sFGUID2, sFGUID2) : (gbn)this.rkj.aap(26625, sFGUID2, amlArray[0].dbz);
                gbn2.pzh = feg2.aej();
                gbn2.fnr = 31;
                gbn2.dqb = amlArray[0].aai;
                this.rkj.abc(gbn2);
                break;
            }
            case 20: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                gbr gbr2 = SFDarkfallConfig.sah() ? (gbr)this.rkj.aap(26632, this.rki.bes().getGUID(), this.rki.bes().getGUID()) : (gbr)this.rkj.aap(26632, this.rki.bes().getGUID(), amlArray[0].dbz);
                gbr2.pzh = feg2.aej();
                gbr2.dqb = feg2.dqb.trim();
                this.rkj.abc(gbr2);
                break;
            }
            case 24: {
                fxr fxr2;
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                if (SFDarkfallConfig.sah()) {
                    fxr2 = (fxr)this.rkj.aap(8001, this.rki.getGUID(), this.rki.bes().getGUID());
                } else {
                    fxr2 = (fxr)this.rkj.aap(8001, this.rki.getGUID(), amlArray[0].dbz);
                    SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.rkj.aaq(278, this.rki.getGUID(), net.bovn);
                    sFMiddlewareLogMessage.dfe = this.rki.bes().getGUID().getObjectSpaceGUID();
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
                    sFMiddlewareLogMessage.aol = this.rki.bes().aei();
                    sFMiddlewareLogMessage.biur = amlArray[0].aoo + " (" + amlArray[0].aai + ")";
                    sFMiddlewareLogMessage.gnq = "Issued gm_clearitems";
                    this.rkj.aab(sFMiddlewareLogMessage);
                }
                fxr2.agms = this.rki.bes().getGUID();
                fxr2.aimg = 15;
                this.rkj.abc(fxr2);
                break;
            }
            case 8: {
                if (bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is online, camp flag can only be reset for offline players");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(amlArray[0].dbz);
                this.rkj.abc(feg2);
                this.aat(sFGUID, "Reset the camp flag for '" + amlArray[0].aai + "'");
                break;
            }
            case 1: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + amlArray[0].aai + "' is not online");
                    return;
                }
                this.aaa(2, feg2.dqb, feg2.ahab);
                if (feg2.ahab) {
                    this.aat(sFGUID, "Started recall of '" + amlArray[0].aai + "'");
                    break;
                }
                this.aat(sFGUID, "Asked for recall of '" + amlArray[0].aai + "'");
                break;
            }
            case 3: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                if (!this.rki.bes().azx().isLeadGM()) {
                    this.aau(sFGUID, "You do not have access to set godmode of others");
                    return;
                }
                this.aaa(3, feg2.dqb, feg2.ahab);
                break;
            }
            case 4: {
                if (!bl) {
                    if (this.abp(feg2)) {
                        return;
                    }
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                if (feg2.ahab) {
                    this.rki.awz(amlArray[0].fac);
                    break;
                }
                this.aaa(4, feg2.dqb, false);
                break;
            }
            case 17: 
            case 18: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                feg2.bfa(amlArray[0].dbz);
                this.rkj.abc(feg2);
                break;
            }
            case 15: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                String string = feg2.agzy != null ? feg2.agzy.trim().toString() : "";
                int n = SFGamelogicInfo.sbz().arm(string);
                if (n <= 0) {
                    this.aau(sFGUID, "Invalid skill name '" + string + "'");
                    return;
                }
                gqm gqm2 = (gqm)this.rkj.aap(4624, this.rki.getGUID(), amlArray[0].fac);
                gqm2.ConfigType = 8;
                gqm2.SkillType = n;
                gqm2.SkillLevel = feg2.ahaa;
                this.rkj.abc(gqm2);
                this.aat(sFGUID, "Requested change of skill '" + string + "' level to " + gqm2.SkillLevel + " for player '" + amlArray[0].aai);
                break;
            }
            case 16: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                String string = feg2.agzy;
                int n = SFAttributeTypes.ace(string);
                if (n <= 0) {
                    this.aau(sFGUID, "Invalid attribute name");
                    return;
                }
                SFGUID sFGUID3 = amlArray[0].fac;
                afm afm2 = null;
                int n2 = SFAttributeTypes.adw(n);
                switch (n2) {
                    case 0: {
                        int n3 = feg2.ahab;
                        afs afs2 = new afs();
                        afs2.setType(n);
                        afs2.acc(n3 != 0);
                        afm2 = afs2;
                        this.aat(sFGUID, "Requested change of attribute '" + string + "' to " + (n3 != 0 ? "true" : "false") + " for player '" + amlArray[0].aai);
                        break;
                    }
                    case 2: {
                        float f = feg2.ahaa;
                        eoc eoc2 = (eoc)this.rkj.aap(10755, this.rki.getGUID(), sFGUID3);
                        eoc2.afrw = 2;
                        eoc2.AttributeType = n;
                        eoc2.afrx = f;
                        this.rkj.abc(eoc2);
                        this.aat(sFGUID, "Requested change of attribute '" + string + "' to " + eoc2.afrx + " for player '" + amlArray[0].aai);
                        return;
                    }
                    case 3: {
                        int n3 = feg2.agzz;
                        afx afx2 = new afx();
                        afx2.setType(n);
                        afx2.aet(n3);
                        afm2 = afx2;
                        this.aat(sFGUID, "Requested change of attribute '" + string + "' to " + n3 + " for player '" + amlArray[0].aai);
                        break;
                    }
                    default: {
                        return;
                    }
                }
                eof eof2 = (eof)this.rkj.aap(10757, this.rki.getGUID(), sFGUID3);
                eof2.gqd = afm2;
                this.rkj.abc(eof2);
                break;
            }
            case 14: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                String string = feg2.agzy != null ? feg2.agzy.trim().toString() : "";
                int n = SFGamelogicInfo.sbz().arm(string);
                if (n <= 0) {
                    this.aau(sFGUID, "Invalid skill name '" + string + "'");
                    return;
                }
                float f = 1.0f;
                dni[] dniArray = new dni[]{new dni()};
                dniArray[0].SkillType = n;
                dniArray[0].SkillLevel = f;
                fok fok2 = (fok)this.rkj.aap(9235, this.rki.getGUID(), amlArray[0].fac.getOSGUID());
                fok2.hig = SFFunctionConstants.nip;
                fok2.SourceObjectGUID = amlArray[0].fac;
                fok2.TargetObjectGUID = amlArray[0].fac;
                fok2.nsh = dniArray;
                fok2.ahwh = true;
                this.rkj.abc(fok2);
                this.aat(sFGUID, "Requested addition of skill '" + string + "' to player '" + amlArray[0].aai);
                break;
            }
            case 106: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                gqm gqm3 = (gqm)this.rkj.aap(4624, this.rki.getGUID(), amlArray[0].fac);
                gqm3.ConfigType = 9;
                gqm3.SkillLevel = feg2.ahaa;
                this.rkj.abc(gqm3);
                this.aat(sFGUID, "Requested change of ALL skill levels to " + gqm3.SkillLevel + " for player '" + amlArray[0].aai);
                break;
            }
            case 105: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + feg2.dqb + "' is not online");
                    return;
                }
                SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
                ArrayList arrayList = ner.rzj();
                new dhp().aaa(sFListItemTree.arm(sFListItemTree.sgl().getName()), 1.0f, (List)arrayList);
                if (arrayList.isEmpty()) {
                    this.aau(sFGUID, "No skills available to add");
                    return;
                }
                dni[] dniArray = arrayList.toArray(new dni[arrayList.size()]);
                fok fok3 = (fok)this.rkj.aap(9235, this.rki.getGUID(), amlArray[0].fac.getOSGUID());
                fok3.hig = SFFunctionConstants.nip;
                fok3.SourceObjectGUID = amlArray[0].fac;
                fok3.TargetObjectGUID = amlArray[0].fac;
                fok3.nsh = dniArray;
                fok3.ahwh = true;
                this.rkj.abc(fok3);
                this.aat(sFGUID, "Requested addition of ALL skills to player '" + amlArray[0].aai);
                break;
            }
            case 21: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + amlArray[0].aai + "' is not online");
                    return;
                }
                euj euj2 = (euj)this.rkj.aap(2305, this.rki.getGUID(), amlArray[0].fac);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_PERSONAL_POPUP);
                euj2.jth = 0;
                euj2.agbe = new nlg[]{new nly(this.rki.bes().awb()), new nly(feg2.agzy)};
                this.rkj.abc(euj2);
                euj2 = (euj)this.rkj.aap(2305, this.rki.getGUID(), amlArray[0].fac);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_PERSONAL);
                euj2.jth = 0;
                euj2.agbe = new nlg[]{new nly(this.rki.bes().awb()), new nly(feg2.agzy)};
                this.rkj.abc(euj2);
                this.aat(sFGUID, "Sent popup tell to '" + amlArray[0].aai + "'");
                break;
            }
            case 103: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + amlArray[0].aai + "' is not online");
                    return;
                }
                int n = SFSpecialEffectConstants.ago(feg2.agzy);
                if (n <= 0) {
                    this.aau(sFGUID, "Unknown sound effect '" + feg2.agzy + "'");
                    return;
                }
                SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
                sFSpecialEffectConfig.SpecialEffectType = n;
                sFSpecialEffectConfig.TargetObjectGUID = amlArray[0].fac;
                sFSpecialEffectConfig.TargetPosition = new SFVector3();
                gsl gsl2 = (gsl)this.rkj.aap(13062, this.rki.getGUID(), amlArray[0].fac);
                gsl2.ajth = sFSpecialEffectConfig;
                gsl2.hjp = amlArray[0].fac;
                nhv.aav(0, "SFCommandManagerPlayerServer", "[GMSOUND] CMD send to targetPO=" + String.valueOf(amlArray[0].fac) + " type=" + n + " name=" + feg2.agzy);
                this.rkj.abc(gsl2);
                this.aat(sFGUID, "Playing sound '" + feg2.agzy + "' for player '" + amlArray[0].aai + "'");
                break;
            }
            case 104: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + amlArray[0].aai + "' is not online");
                    return;
                }
                SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
                sFSpecialEffectConfig.SpecialEffectType = -1;
                sFSpecialEffectConfig.TargetObjectGUID = amlArray[0].fac;
                sFSpecialEffectConfig.TargetPosition = new SFVector3();
                gsl gsl3 = (gsl)this.rkj.aap(13062, this.rki.getGUID(), amlArray[0].fac);
                gsl3.ajth = sFSpecialEffectConfig;
                gsl3.hjp = amlArray[0].fac;
                this.rkj.abc(gsl3);
                this.aat(sFGUID, "Stopped GM sound for player '" + amlArray[0].aai + "'");
                break;
            }
            case 63: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + amlArray[0].aai + "' is not online");
                    return;
                }
                euj euj3 = (euj)this.rkj.aap(2305, this.rki.getGUID(), amlArray[0].fac);
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_BROADCAST_CENTER);
                euj3.jth = 0;
                euj3.agbe = new nlg[]{new nly(feg2.agzy)};
                this.rkj.abc(euj3);
                this.aat(sFGUID, "Sent on-screen message to '" + amlArray[0].aai + "'");
                break;
            }
            case 54: {
                if (!bl) {
                    this.aau(sFGUID, "Player '" + amlArray[0].aai + "' is not online");
                    return;
                }
                euj euj4 = (euj)this.rkj.aap(2305, this.rki.getGUID(), amlArray[0].fac);
                euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_PERSONAL_POPUP);
                euj4.jth = 0;
                euj4.agbe = new nlg[]{new nly(this.rki.bes().awb()), new nly(feg2.agzy)};
                this.rkj.abc(euj4);
                euj4 = (euj)this.rkj.aap(2305, this.rki.getGUID(), amlArray[0].fac);
                euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_PERSONAL);
                euj4.jth = 0;
                euj4.agbe = new nlg[]{new nly(this.rki.bes().awb()), new nly(feg2.agzy)};
                this.rkj.abc(euj4);
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.bozb);
                this.rkj.abc(feg2);
                this.aat(sFGUID, "Sent warning popup tell to '" + amlArray[0].aai + "'");
                break;
            }
            case 27: {
                if (feg2.dqb == null || feg2.agzy == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleCommandGameMasterMessage(CHANGE_PLAYER_NAME) PlayerName is null.");
                    assert (false);
                    return;
                }
                feg feg3 = (feg)feg2.clone();
                feg3.aal(this.rki.bes().getGUID());
                feg3.bfa(net.aagg);
                this.rkj.abc(feg3);
                break;
            }
            case 47: 
            case 48: {
                this.rki.aaa(feg2, amlArray[0]);
            }
        }
    }

    private feg abx(SFGUID sFGUID, int n) {
        SFGUID sFGUID2 = net.acu(net.bpax, 102);
        feg feg2 = (feg)this.rkj.aap(16645, sFGUID, sFGUID2);
        feg2.rjq = n;
        return feg2;
    }

    private boolean abq(feg feg2) {
        if (feg2.dqb == null || feg2.dqb.trim().isEmpty()) {
            return false;
        }
        amm amm2 = new amm();
        amm2.ehv = 3;
        amm2.fah = feg2.dqb.trim();
        this.rki.aaa((SFMessageBase)feg2, amm2);
        return true;
    }

    private static boolean fab(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        return sFPveMasteryConfig == null || sFPveMasteryConfig.isMasteryAvailable(n);
    }

    private static String abr(feg feg2) {
        int n = feg2.agzz;
        Object object = qsz.elf(n) ? qsz.eli(n) : "mastery " + n;
        switch (feg2.rjq) {
            case 78: {
                return (String)object + " set to level " + (int)feg2.ahaa;
            }
            case 79: {
                return "essence pool set to " + feg2.agzz;
            }
            case 124: {
                return n == -1 ? "every mastery forgotten" : (String)object + " forgotten";
            }
            case 90: {
                return "mastery cooldowns reset";
            }
            case 121: {
                return (feg2.agzz >= 0 ? "+" : "") + feg2.agzz + " slayer points";
            }
            case 136: {
                return (feg2.agzz >= 0 ? "+" : "") + feg2.agzz + " Slayer XP";
            }
            case 123: {
                return "a tier " + feg2.agzz + " slayer talisman";
            }
            case 131: {
                return "their first held slayer contract completed";
            }
            case 129: {
                return "every slayer talisman they carry destroyed";
            }
            case 143: {
                return "Slayer level set to " + feg2.agzz;
            }
            case 144: {
                return (feg2.agzz >= 0 ? "+" : "") + feg2.agzz + " XP to their active mastery";
            }
        }
        return "GM operation " + feg2.rjq;
    }

    private void aai(feg feg2) {
        if (feg2.rjq <= 0) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage() OperationType is invalid..");
            return;
        }
        if (this.rki.bes() != null && !this.rki.bes().azx().hasCommandGameMasterAccess(feg2)) {
            return;
        }
        this.aas(feg2);
        SFGUID sFGUID = null;
        if (this.rki.bes() != null) {
            sFGUID = net.acu(net.bpdb, this.rki.bes().axt());
        }
        switch (feg2.rjq) {
            case 67: {
                if (this.rki.hgt() || this.rki.gdz() == null) {
                    return;
                }
                feg feg3 = this.abx(sFGUID, 67);
                feg3.Position = this.rki.gdz().gav();
                feg3.agzy = feg2.agzy;
                feg3.agzz = feg2.agzz;
                feg3.ahaa = feg2.ahaa;
                this.rkj.abd(feg3);
                break;
            }
            case 68: {
                feg feg4 = this.abx(sFGUID, 68);
                feg4.agzz = feg2.agzz;
                this.rkj.abd(feg4);
                break;
            }
            case 1: {
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(RECALL_OF_PLAYER) PlayerName is null.");
                    return;
                }
                amm amm2 = new amm();
                amm2.ehv = 3;
                amm2.fah = feg2.dqb;
                this.rki.aaa((SFMessageBase)feg2, amm2);
                break;
            }
            case 3: {
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(SET_GODMODE_OF_PLAYER) PlayerName is null.");
                    return;
                }
                amm amm3 = new amm();
                amm3.ehv = 3;
                amm3.fah = feg2.dqb;
                this.rki.aaa((SFMessageBase)feg2, amm3);
                break;
            }
            case 4: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(TELEPORT_TO_PLAYER) PlayerName is null.");
                    return;
                }
                amm amm4 = new amm();
                amm4.ehv = 3;
                amm4.fah = feg2.dqb;
                this.rki.aaa((SFMessageBase)feg2, amm4);
                break;
            }
            case 6: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.Position == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(): Position is null");
                    return;
                }
                if (feg2.ahab) {
                    this.rki.aep(feg2.Position);
                    break;
                }
                fnt fnt2 = (fnt)this.rkj.aap(9245, this.rki.getGUID(), this.rki.getGUID().getOSGUID());
                fnt2.hig = SFFunctionConstants.njc;
                fnt2.SourceObjectGUID = this.rki.getGUID();
                fnt2.TargetObjectGUID = this.rki.getGUID();
                fnt2.rjq = 5;
                fnt2.dqb = "";
                fnt2.Position = feg2.Position;
                this.rkj.abf(fnt2);
                break;
            }
            case 28: {
                if (feg2.Position == null) {
                    assert (false);
                    return;
                }
                nir nir2 = null;
                try {
                    nir2 = nir.brw(feg2.agzy);
                }
                catch (NumberFormatException numberFormatException) {
                    assert (false);
                    return;
                }
                if (feg2.ahaa <= 0.0f) {
                    assert (false);
                    return;
                }
                this.rki.aaa(feg2.Position, nir2, feg2.ahaa);
                break;
            }
            case 29: {
                if (feg2.dqb == null) {
                    assert (false);
                    return;
                }
                this.rki.aaa(feg2.ahab, feg2.dqb, feg2.aej());
                break;
            }
            case 76: {
                if (this.rki.hgt()) {
                    return;
                }
                if (!this.rki.bes().azx().isLeadGM()) {
                    this.aau(sFGUID, "You do not have access to toggle persistent item drops");
                    return;
                }
                if (this.rki.hgs() == null) break;
                this.rki.hgs().btv(feg2.ahab);
                if (feg2.ahab) {
                    this.aat(sFGUID, "Persistent item drops ENABLED - bags you drop will not decay");
                    break;
                }
                this.aat(sFGUID, "Persistent item drops DISABLED - dropped bags decay normally");
                break;
            }
            case 2: {
                if (this.rki.hgs() == null) break;
                boolean bl = this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal() && !this.rki.hgt();
                this.rki.hgs().adv(feg2.ahab && bl);
                if (feg2.ahab) {
                    this.rki.hgs().aal(-2.0);
                    break;
                }
                this.rki.hgs().bfb();
                break;
            }
            case 10: 
            case 11: 
            case 12: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    feg2.aal(this.rki.bes().getGUID());
                    feg2.bfa(net.bozh);
                    this.rkj.abc(feg2);
                    break;
                }
                this.aau(sFGUID, "You do not have access to monitor commands");
                break;
            }
            case 13: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    amm amm5 = new amm();
                    amm5.ehv = 3;
                    amm5.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm5);
                    break;
                }
                this.aau(sFGUID, "You do not have access to player monitor commands");
                break;
            }
            case 20: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    amm amm6 = new amm();
                    amm6.ehv = 3;
                    amm6.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm6);
                    break;
                }
                this.aau(sFGUID, "You do not have access to player item list commands");
                break;
            }
            case 24: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    amm amm7 = new amm();
                    amm7.ehv = 3;
                    amm7.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm7);
                    break;
                }
                this.aau(sFGUID, "You do not have access to player item clear commands");
                break;
            }
            case 21: 
            case 54: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    amm amm8 = new amm();
                    amm8.ehv = 3;
                    amm8.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm8);
                    break;
                }
                this.aau(sFGUID, "You do not have access to popup commands");
                break;
            }
            case 103: 
            case 104: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                    if (feg2.dqb == null || feg2.dqb.trim().length() == 0) {
                        this.aau(sFGUID, "No player name given");
                        return;
                    }
                    if (feg2.rjq == 103 && SFSpecialEffectConstants.ago(feg2.agzy) <= 0) {
                        this.aau(sFGUID, "Unknown sound effect '" + feg2.agzy + "'");
                        return;
                    }
                    amm amm9 = new amm();
                    amm9.ehv = 3;
                    amm9.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm9);
                    break;
                }
                this.aau(sFGUID, "You do not have access to sound commands");
                break;
            }
            case 30: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                    eud eud2 = (eud)this.rkj.aap(2347, this.rki.getGUID(), net.bozb);
                    eud2.agbk = feg2.Position;
                    eud2.SphereRadius = feg2.ahaa;
                    eud2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    eud2.agbe = new nlg[]{new nmc(feg2.agzy)};
                    this.rkj.abc(eud2);
                    break;
                }
                this.aau(sFGUID, "You do not have access to area messages");
                break;
            }
            case 22: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    amm amm10 = new amm();
                    amm10.ehv = 3;
                    amm10.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm10);
                    break;
                }
                this.aau(sFGUID, "You do not have access to attach commands");
                break;
            }
            case 23: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    this.rki.hhb();
                    break;
                }
                this.aau(sFGUID, "You do not have access to attach commands");
                break;
            }
            case 17: 
            case 18: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.LEAD.ordinal()) {
                    amm amm11 = new amm();
                    amm11.ehv = 3;
                    amm11.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm11);
                    break;
                }
                this.aau(sFGUID, "You do not have access to newbie protection commands");
                break;
            }
            case 19: {
                if (!this.rki.hgt() && this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    feg2.bfa(net.aagg);
                    this.rkj.abc(feg2);
                    break;
                }
                this.aau(sFGUID, "You do not have access to player list commands");
                break;
            }
            case 77: {
                if (this.rki.hgt() || this.rki.gdz() == null) {
                    return;
                }
                if (this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.NOOB.ordinal()) {
                    feg feg5 = (feg)this.rkj.aap(16645, this.rki.bes().getGUID(), net.bozb);
                    feg5.rjq = 77;
                    feg5.Position = this.rki.gdz().gav();
                    feg5.ahaa = feg2.ahaa;
                    feg5.agzz = this.rki.bes().axt();
                    this.rkj.abc(feg5);
                    break;
                }
                this.aau(sFGUID, "You do not have access to the nearby player list");
                break;
            }
            case 5: {
                if (this.rki.hgt()) {
                    return;
                }
                this.rki.aat(feg2);
                break;
            }
            case 9: {
                if (this.rki.hgt() || this.rki.bes().azx().ordinal() < SFPlayerAccessLevelType.GAME_MASTER_02.ordinal()) break;
                SFGUID sFGUID2 = net.acu(net.boyz, 65534);
                gux gux2 = (gux)this.rkj.aap(21769, this.rki.getGUID(), sFGUID2);
                gux2.ajxa = feg2.ahab;
                gux2.pdx = this.rki.getGUID().getOSGUID();
                this.rkj.abc(gux2);
                gux2 = (gux)this.rkj.aap(21769, this.rki.getGUID(), net.boyz);
                gux2.ajxa = feg2.ahab;
                gux2.pdx = this.rki.getGUID().getOSGUID();
                this.rkj.abc(gux2);
                break;
            }
            case 7: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(KICK_PLAYER) PlayerName is null.");
                    return;
                }
                if (feg2.agzy == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(KICK_PLAYER) KickMessage is null.");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.aagg);
                this.rkj.abc(feg2);
                break;
            }
            case 51: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(UNBAN_PLAYER) PlayerName is null.");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.aagg);
                this.rkj.abc(feg2);
                break;
            }
            case 50: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(MUTE_PLAYER) PlayerName is null.");
                    return;
                }
                if (feg2.agzy == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(MUTE_PLAYER) Message is null.");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.bozb);
                this.rkj.abc(feg2);
                break;
            }
            case 53: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(UNMUTE_PLAYER) PlayerName is null.");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.bozb);
                this.rkj.abc(feg2);
                break;
            }
            case 64: 
            case 65: {
                if (this.rki.hgt()) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(VOICE_MUTE/VOICE_UNMUTE) PlayerName is null.");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.bozb);
                this.rkj.abc(feg2);
                break;
            }
            case 66: {
                if (this.rki.hgt()) {
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.bozb);
                this.rkj.abc(feg2);
                break;
            }
            case 134: 
            case 135: {
                if (this.rki.hgt() || this.rki.bes() == null) {
                    return;
                }
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(NEWPLAYER_MUTE/UNMUTE) PlayerName is null.");
                    return;
                }
                feg2.aal(this.rki.bes().getGUID());
                feg2.bfa(net.bozb);
                this.rkj.abc(feg2);
                break;
            }
            case 70: 
            case 71: {
                int n;
                if (this.rki.hgt()) {
                    return;
                }
                boolean bl = feg2.rjq == 70;
                String string = feg2.agzy;
                int n2 = n = string == null ? 0 : rkk.arm(string.trim());
                if (n <= 0) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(UNLOCK/LOCK_RECIPE) Unknown recipe resource '" + string + "'");
                    this.rki.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_RECIPE_NOT_FOUND, new nly(string == null ? "" : string));
                    return;
                }
                if (bl) {
                    this.rki.bes().agu(n);
                } else {
                    this.rki.bes().agv(n);
                }
                this.rki.bes().aac(bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_GM_RECIPE_UNLOCKED : SFChatConstants$ChatNotificationType.NOTIFICATION_GM_RECIPE_LOCKED, new nly(string.trim()));
                break;
            }
            case 8: {
                if (feg2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(RESET_CAMP_FLAG) PlayerName is null.");
                    return;
                }
                amm amm12 = new amm();
                amm12.ehv = 3;
                amm12.fah = feg2.dqb;
                this.rki.aaa((SFMessageBase)feg2, amm12);
                break;
            }
            case 105: 
            case 106: {
                if (this.rki.hgt()) {
                    return;
                }
                if (this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                    if (feg2.dqb == null || feg2.dqb.trim().isEmpty()) {
                        this.aau(sFGUID, "Playername is not set");
                        return;
                    }
                    amm amm13 = new amm();
                    amm13.ehv = 3;
                    amm13.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm13);
                    feg2.bfa(net.aagg);
                    this.rkj.abc(feg2);
                    break;
                }
                this.aau(sFGUID, "You do not have access to skill/attribute commands");
                break;
            }
            case 14: 
            case 15: 
            case 16: {
                if (this.rki.hgt()) {
                    return;
                }
                if (this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.LEAD.ordinal()) {
                    if (feg2.dqb == null || feg2.dqb.trim().isEmpty()) {
                        this.aau(sFGUID, "Playername is not set");
                        return;
                    }
                    if (feg2.agzy == null || feg2.agzy.isEmpty()) {
                        if (feg2.rjq == 16) {
                            this.aau(sFGUID, "Attribute name is not set");
                        } else {
                            this.aau(sFGUID, "Skillname is not set");
                        }
                        return;
                    }
                    amm amm14 = new amm();
                    amm14.ehv = 3;
                    amm14.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm14);
                    feg2.bfa(net.aagg);
                    this.rkj.abc(feg2);
                    break;
                }
                this.aau(sFGUID, "You do not have access to skill/attribute commands");
                break;
            }
            case 78: {
                if (this.abq(feg2)) break;
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                if (!this.rki.bes().azx().isAdmin() && !cua.fab(feg2.agzz)) {
                    this.aau(sFGUID, "Mastery " + feg2.agzz + " is not in this build - nothing was set");
                    break;
                }
                this.rki.bes().vin().alo(feg2.agzz, (int)feg2.ahaa);
                break;
            }
            case 91: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().alp(feg2.agzz, (int)feg2.ahaa);
                break;
            }
            case 92: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().vjn();
                break;
            }
            case 128: {
                if (this.cle("SLAYER_BUY_RECALL") == null) {
                    return;
                }
                this.rki.bes().uvx().aam(1, 750, "the slow recall");
                break;
            }
            case 130: {
                if (this.cle("SLAYER_TURN_IN") == null) {
                    return;
                }
                this.rki.bes().uvx().xhp();
                break;
            }
            case 131: {
                if (this.abq(feg2)) break;
                if (this.cle("SLAYER_COMPLETE") == null) {
                    return;
                }
                this.rki.bes().uvx().xio();
                break;
            }
            case 129: {
                if (this.abq(feg2)) break;
                if (this.cle("SLAYER_TALISMAN_PURGE") == null) {
                    return;
                }
                this.rki.bes().uvx().xhw();
                break;
            }
            case 115: {
                nhv.aav(3, "SFCommandManagerPlayerServer", "SLAYER_TAKE reached the server for task " + feg2.agzz);
                if (this.rki.bes() == null || this.rki.bes().uvx() == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "SLAYER_TAKE dropped: session object or slayer manager is null");
                    return;
                }
                this.rki.bes().uvx().aoz(feg2.agzz, Math.round(feg2.ahaa) - 1);
                break;
            }
            case 118: {
                if (this.cle("SLAYER_BUY") == null) {
                    return;
                }
                this.rki.bes().uvx().apa(feg2.agzz, 1);
                break;
            }
            case 138: {
                if (this.rki.bes() == null || this.rki.bes().wfs() == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "MOUNT_SKIN_EXAMPLES dropped: no session object or cosmetic manager");
                    return;
                }
                this.rki.bes().wfs().evl(feg2.agzz);
                break;
            }
            case 156: {
                if (this.rki.bes() == null || this.rki.bes().vmt() == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "SURVEY_SET_ACTIVE dropped: no session object or survey manager");
                    return;
                }
                this.rki.bes().vmt().aaa(feg2.agzz, feg2.ahab, feg2.aej(), this.rki.getGUID());
                break;
            }
            case 119: {
                if (this.rki == null || this.rki.getGUID() == null) {
                    return;
                }
                if (this.rki.bes() == null) {
                    return;
                }
                boolean bl = rkj.bve(this.rki.getGUID());
                this.rki.bes().aaa(bl ? "[Dev] Telegraph tuning ON - your own area casts now draw the marker." : "[Dev] Telegraph tuning OFF - your casts are normal again.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 126: {
                if (this.rki == null || this.rki.getGUID() == null) {
                    return;
                }
                if (this.rki.bes() == null) {
                    return;
                }
                if (this.rki.gdz() == null || this.rki.gdz().gav() == null) {
                    return;
                }
                float f = feg2.ahaa;
                int n = feg2.agzz > 0 ? feg2.agzz : 30;
                SFVector3 sFVector3 = new SFVector3(this.rki.gdz().gav());
                boolean bl = rkj.aaa(this.rkj, this.rki.getGUID(), sFVector3, f, n);
                if (bl) {
                    rkj.aac(this.rki.getGUID(), sFVector3, f);
                }
                this.rki.bes().aaa((String)(bl ? "[Dev] Telegraph drawn at EXACTLY " + f + " m for " + n + " s. Walk to the edge you can see and use /telegraph_dist." : "[Dev] Telegraph refused: radius must be 2.0-30.0 m."), SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 127: {
                if (this.rki == null || this.rki.getGUID() == null) {
                    return;
                }
                if (this.rki.bes() == null) {
                    return;
                }
                if (this.rki.gdz() == null) {
                    return;
                }
                this.rki.bes().aaa(rkj.aap(this.rki.getGUID(), this.rki.gdz().gav()), SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 123: {
                if (this.abq(feg2)) break;
                if (this.cle("SLAYER_GIVE_TALISMAN") == null) {
                    return;
                }
                this.rki.bes().uvx().ffo(feg2.agzz);
                break;
            }
            case 121: {
                if (this.abq(feg2)) break;
                if (this.cle("SLAYER_DEV_POINTS") == null) {
                    return;
                }
                this.rki.bes().uvx().fgp(feg2.agzz);
                break;
            }
            case 136: {
                if (this.abq(feg2)) break;
                if (this.cle("SLAYER_DEV_XP") == null) {
                    return;
                }
                this.rki.bes().uvx().fgn(feg2.agzz);
                break;
            }
            case 143: {
                if (this.abq(feg2)) break;
                if (this.cle("SLAYER_DEV_SET_LEVEL") == null) {
                    return;
                }
                this.rki.bes().uvx().fgo(feg2.agzz);
                break;
            }
            case 144: {
                if (this.abq(feg2)) break;
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().fbo(feg2.agzz);
                break;
            }
            case 137: {
                if (this.cle("SLAYER_GUIDE_RESTART") == null) {
                    return;
                }
                this.rki.bes().uvx().xim();
                break;
            }
            case 120: {
                if (this.cle("SLAYER_BUY_SLOT") == null) {
                    return;
                }
                this.rki.bes().uvx().xhm();
                break;
            }
            case 124: {
                if (this.abq(feg2)) break;
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().fbq(feg2.agzz);
                break;
            }
            case 79: {
                if (this.abq(feg2)) break;
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().elx(feg2.agzz);
                break;
            }
            case 90: {
                if (this.abq(feg2)) break;
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().vjo();
                break;
            }
            case 93: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().vkk();
                break;
            }
            case 94: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().vks();
                break;
            }
            case 111: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().xdm();
                break;
            }
            case 139: 
            case 141: 
            case 142: {
                if (this.rki.hgt() || this.rki.bes() == null) {
                    return;
                }
                aiq aiq2 = this.rki.bes();
                if (feg2.rjq == 139) {
                    jib.aan(aiq2);
                    break;
                }
                if (feg2.rjq == 141) {
                    jib.aaa(aiq2, feg2.agzy, null);
                    break;
                }
                jib.aaa(aiq2, null);
                break;
            }
            case 112: {
                if (this.rki.gdz() == null || this.rki.bes() == null) {
                    return;
                }
                SFVector3 sFVector3 = this.rki.gdz().gav();
                if (sFVector3 == null) {
                    return;
                }
                nir nir3 = this.rki.gdz().gax();
                double d = 0.0;
                if (nir3 != null) {
                    d = Math.atan2(2.0 * (double)(nir3.btms * nir3.y + nir3.x * nir3.z), 1.0 - 2.0 * (double)(nir3.y * nir3.y + nir3.z * nir3.z));
                }
                String string = SFDarkfallConfig.ajj(sFVector3);
                String string2 = String.format(Locale.US, "[Dev] tile %s  X=%.3f Y=%.3f Z=%.3f  yawY=%.4f", string == null ? "?" : string, Float.valueOf(sFVector3.x), Float.valueOf(sFVector3.y), Float.valueOf(sFVector3.z), d);
                this.rki.bes().aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                nhv.aav(3, "SFCommandManagerPlayerServer", "whereAmI() " + this.rki.bes().awb() + " " + string2);
                break;
            }
            case 97: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().vku();
                break;
            }
            case 107: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().eua(feg2.agzz);
                this.aat(sFGUID, (String)(feg2.agzz > 0 ? "PvP combat: marked, " + feg2.agzz + "s left on the window." : "PvP combat: marked. Masteries are suppressed until it fades."));
                break;
            }
            case 110: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().etw(feg2.agzz);
                break;
            }
            case 108: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                int n = this.rki.bes().vin().wix();
                this.aat(sFGUID, n + " test debuffs applied - three from each family the cleanse can reach.");
                break;
            }
            case 100: {
                if (this.rki.bes() == null || this.rki.bes().vin() == null) {
                    return;
                }
                this.rki.bes().vin().vkw();
                break;
            }
            case 27: {
                if (this.rki.hgt()) {
                    return;
                }
                if (this.rki.bes().azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()) {
                    amm amm15 = new amm();
                    amm15.ehv = 3;
                    amm15.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm15);
                    break;
                }
                this.aau(sFGUID, "You do not have access to player name change commands");
                break;
            }
            case 25: {
                if (feg2.agzz <= 0) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage(PLAY_MONSTER) ResourceType is invalid.");
                    return;
                }
                fnt fnt3 = (fnt)this.rkj.aap(9245, this.rki.getGUID(), this.rki.getGUID().getOSGUID());
                fnt3.hig = SFFunctionConstants.niw;
                fnt3.SourceObjectGUID = this.rki.getGUID();
                fnt3.TargetObjectGUID = this.rki.getGUID();
                fnt3.rjq = 1;
                fnt3.ahvf = feg2.agzz;
                this.rkj.abf(fnt3);
                break;
            }
            case 26: {
                gxm gxm2 = (gxm)this.rkj.aap(11052, this.rki.getGUID(), this.rki.has().getGUID());
                gxm2.aaa(SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE);
                gxm2.Position = this.rki.gdz().gav();
                this.rkj.abd(gxm2);
                break;
            }
            case 31: 
            case 32: 
            case 33: 
            case 34: {
                this.rki.aau(feg2);
                break;
            }
            case 35: {
                this.rki.aav(feg2);
                break;
            }
            case 61: {
                this.rki.aaw(feg2);
                break;
            }
            case 36: {
                this.rki.aax(feg2);
                break;
            }
            case 37: {
                this.rki.aay(feg2);
                break;
            }
            case 38: 
            case 39: 
            case 40: {
                this.rki.aaz(feg2);
                break;
            }
            case 41: 
            case 42: {
                this.rki.aba(feg2);
                break;
            }
            case 43: 
            case 44: {
                this.rki.abb(feg2);
                break;
            }
            case 45: {
                this.rki.abc(feg2);
                break;
            }
            case 49: {
                this.rki.abd(feg2);
                break;
            }
            case 47: 
            case 48: {
                amm amm16 = new amm();
                amm16.ehv = 3;
                amm16.fah = feg2.dqb;
                this.rki.aaa((SFMessageBase)feg2, amm16);
                break;
            }
            case 52: {
                this.rki.abe(feg2);
                break;
            }
            case 62: {
                aiq aiq3 = this.rki.bes();
                if (aiq3 == null) {
                    return;
                }
                if (!this.rki.hgt() && aiq3.azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_10.ordinal()) {
                    etw etw2 = (etw)this.rkj.aap(2332, this.rki.getGUID(), net.bozb);
                    etw2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GM_BROADCAST_CENTER);
                    etw2.agbe = new nlg[]{new nly(feg2.agzy)};
                    this.rkj.abc(etw2);
                    break;
                }
                this.aau(sFGUID, "You do not have access to gm_say");
                break;
            }
            case 63: {
                aiq aiq4 = this.rki.bes();
                if (aiq4 == null) {
                    return;
                }
                if (!this.rki.hgt() && aiq4.azx().ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_10.ordinal()) {
                    if (feg2.dqb == null || feg2.dqb.trim().equals("")) {
                        this.aau(sFGUID, "gm_say_player requires a player name");
                        return;
                    }
                    amm amm17 = new amm();
                    amm17.ehv = 3;
                    amm17.fah = feg2.dqb;
                    this.rki.aaa((SFMessageBase)feg2, amm17);
                    break;
                }
                this.aau(sFGUID, "You do not have access to gm_say_player");
                break;
            }
            case 72: {
                aiq aiq5 = this.rki.bes();
                if (aiq5 == null || this.rki.hgt() || this.rki.gdz() == null) {
                    return;
                }
                if (feg2.agzy == null || feg2.agzy.trim().equals("")) {
                    this.aau(sFGUID, "summon_pet requires a pet resource name");
                    return;
                }
                String string = feg2.agzy.trim();
                int n = SFGamelogicInfo.sby().arm(string);
                if (n <= 0 || !SFResourceConstants.egh(n)) {
                    this.aau(sFGUID, "'" + string + "' is not a pet resource");
                    return;
                }
                SFVector3 sFVector3 = this.rki.gdz().gav();
                if (sFVector3 == null) {
                    return;
                }
                if (!qbu.aaa(aiq5.getGUID(), string, sFVector3, this.rkj)) {
                    this.aau(sFGUID, "No AI node is available - cannot summon a pet");
                    break;
                }
                if (aiq5.gxi() == null) break;
                aiq5.gxi().cem(string);
                break;
            }
            case 73: {
                aiq aiq6 = this.rki.bes();
                if (aiq6 == null) {
                    return;
                }
                if (!qbu.aaa(aiq6.getGUID(), this.rkj)) {
                    this.aau(sFGUID, "No AI node is available - cannot dismiss a pet");
                    break;
                }
                if (aiq6.gxi() == null) break;
                aiq6.gxi().vlw();
                break;
            }
            case 74: 
            case 75: {
                if (this.rki.gdz() == null) {
                    return;
                }
                int n = SFDarkfallConfig.ajp(this.rki.gdz().gaw());
                feg feg6 = (feg)this.rkj.aap(16645, this.rki.getGUID(), net.aagg);
                feg6.rjq = feg2.rjq;
                feg6.dqb = "seastorm";
                feg6.agzz = n;
                this.rkj.abd(feg6);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandGameMasterMessage() Invalid operationtype provided: " + feg2.rjq);
                return;
            }
        }
    }

    private void aab(fek fek2) {
        if (fek2.rjq <= 0) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage() OperationType is invalid..");
            return;
        }
        switch (fek2.rjq) {
            case 1: {
                if (fek2.dqb == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage(SUMMON_PLAYER) PlayerName is null.");
                    return;
                }
                foq foq2 = (foq)this.rkj.aap(9248, this.rki.getGUID(), this.rkj.getGUID());
                foq2.hig = SFFunctionConstants.nja;
                foq2.SourceObjectGUID = this.rki.getGUID();
                foq2.TargetObjectGUID = this.rki.getGUID();
                foq2.ahwr = fek2.dqb;
                this.rkj.abd(foq2);
                break;
            }
            case 10: 
            case 11: {
                rny rny2 = this.cle("slayer guide op " + fek2.rjq);
                if (rny2 == null) {
                    return;
                }
                if (fek2.rjq == 10) {
                    rny2.fgk(fek2.dfe);
                    break;
                }
                rny2.xic();
                break;
            }
            case 12: {
                aiq aiq2 = this.rki.bes();
                if (aiq2 == null || aiq2.vin() == null) {
                    nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage(MASTERY_RANK) no mastery manager for " + String.valueOf(this.rki.getGUID()));
                    return;
                }
                aiq2.vin().abz(qsz.fbc(fek2.dfe), qsz.fbd(fek2.dfe), qsz.fbe(fek2.dfe));
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                rny rny3 = this.cle("player slayer op " + fek2.rjq);
                if (rny3 == null) {
                    return;
                }
                if (fek2.rjq == 4) {
                    rny3.blh();
                    break;
                }
                if (fek2.rjq == 5) {
                    rny3.xih();
                    break;
                }
                if (fek2.rjq == 6) {
                    rny3.xhk();
                    break;
                }
                rny3.ffu(fek2.dfe);
                break;
            }
            case 3: {
                SFGUID sFGUID = net.acu(net.bpdb, this.rki.bes().axt());
                long l = this.rkj.kbz().getTimeInMillis();
                long l2 = l - this.rkm;
                if (this.rkm != 0L && l2 < 60000L) {
                    long l3 = (60000L - l2 + 999L) / 1000L;
                    this.aat(sFGUID, "Please wait " + l3 + "s before using /playtime again");
                    break;
                }
                this.rkm = l;
                long l4 = this.rki.bes().axd();
                long l5 = l4 / 86400L;
                long l6 = l4 % 86400L / 3600L;
                long l7 = l4 % 3600L / 60L;
                this.aat(sFGUID, "Total playtime: " + l5 + "d " + l6 + "h " + l7 + "m");
                break;
            }
            case 8: 
            case 9: {
                if (this.rki.hgt() || this.rki.bes() == null) {
                    return;
                }
                fek2.aal(this.rki.bes().getGUID());
                fek2.bfa(net.bozb);
                this.rkj.abc(fek2);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandPlayerMessage() Invalid operationtype provided: " + fek2.rjq);
                return;
            }
        }
    }

    private void aaa(fel fel2) {
        if (!this.rki.hgt() && !this.rki.bes().azx().hasCommandPrintConfigAccess(fel2)) {
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, fel2.aej().getNodeID());
        this.aat(sFGUID, "Gamelogic config options:");
        this.aat(sFGUID, "AUTO_PARRY = " + ddt.tww);
        this.aat(sFGUID, "AUTOSTACK_NEW_ITEMS = " + ddt.twx);
        this.aat(sFGUID, "DO_DECAPITATE = " + ddt.twy);
        this.aat(sFGUID, "DO_HEADBASH = " + ddt.twz);
        this.aat(sFGUID, "ENABLE_ADMIN_COMMANDS_IN_STANDALONE = " + ddt.txa);
        this.aat(sFGUID, "ENABLE_ANY_REGENERATION = " + this.rki.hao().gzo());
        this.aat(sFGUID, "ENABLE_GLOBAL_REGENERATION = " + ddt.txb);
        this.aat(sFGUID, "ENABLE_HEALTH_REGENERATION = " + this.rki.hao().big(352));
        this.aat(sFGUID, "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS = " + ddt.txd);
        this.aat(sFGUID, "ENTER_DEATH = " + ddt.txf);
        this.aat(sFGUID, "ENTER_GANKMODE = " + ddt.txg);
        this.aat(sFGUID, "OVERRIDE_CHARGING_TIMERS = " + ddt.txh);
        this.aat(sFGUID, "OVERRIDE_ENCHANTMENT_TIMER = " + ddt.txj);
        this.aat(sFGUID, "OVERRIDE_RECALL_TIMERS = " + ddt.txk);
        this.aat(sFGUID, "OVERRIDE_RESTART_BLOCKING_TIMERS = " + ddt.txl);
        this.aat(sFGUID, "OVERRIDE_TELEPORT_TIMERS = " + ddt.txm);
        this.aat(sFGUID, "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION = " + ddt.txn);
        this.aat(sFGUID, "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE = " + ddt.txo);
        this.aat(sFGUID, "PERFORM_EFFECT_USE_LAYER_STACKABLE = " + ddt.txp);
        this.aat(sFGUID, "SKIP_INVULNERABILITY_AFTER_SPAWNING = " + ddt.txw);
        this.aat(sFGUID, "TARGET_SELF = " + ddt.txx);
        this.aat(sFGUID, "USE_COMMON_WEAPON_PROPERTY_VALUES = " + ddt.txz);
        this.aat(sFGUID, "USE_SHORT_CORPSE_TIMER = " + ddt.tya);
        this.aat(sFGUID, "USE_SHORT_GANKMODE_TIMER = " + ddt.tyb);
        this.aat(sFGUID, "VISUALIZE_TARGET_HARVESTING = false");
        this.aat(sFGUID, "AI config options:");
        this.aat(sFGUID, "ENABLE_IDLE = " + SFAIConstants.jac);
        this.aat(sFGUID, "ENABLE_GLOBAL_DESPAWNING = " + SFAIConstants.jaa);
        this.aat(sFGUID, "ENABLE_GLOBAL_SPAWNING = " + SFAIConstants.jab);
        this.aat(sFGUID, "ENABLE_MONSTERS_ENTER_GANKMODE = " + SFAIConstants.jae);
        this.aat(sFGUID, "ENABLE_THREAT_TABLE = " + SFAIConstants.cdyo);
        this.aat(sFGUID, "ENABLE_GROUP_STRATEGY = " + SFAIConstants.cdyx);
        this.aat(sFGUID, "ENABLE_MOB_FEAR = " + SFAIConstants.cdyy);
        this.aat(sFGUID, "ENABLE_ANTI_CIRCLE_TURN = " + SFAIConstants.cdzd);
    }

    private void aaa(fem fem2) {
        if (fem2.ConfigType <= 0) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandSetConfigMessage() ConfigType is invalid.");
            return;
        }
        if (this.rki.bes() == null) {
            return;
        }
        if (!this.rki.bes().azx().hasCommandSetConfigAccess(fem2)) {
            return;
        }
        String string = null;
        switch (fem2.ConfigType) {
            case 1: {
                string = "AUTO_PARRY";
                ddt.tww = fem2.afmx;
                break;
            }
            case 2: {
                string = "AUTOSTACK_NEW_ITEMS";
                ddt.twx = fem2.afmx;
                break;
            }
            case 3: {
                string = "DO_DECAPITATE";
                ddt.twy = fem2.afmx;
                break;
            }
            case 4: {
                string = "DO_HEADBASH";
                ddt.twz = fem2.afmx;
                break;
            }
            case 5: {
                string = "ENABLE_ADMIN_COMMANDS_IN_STANDALONE";
                ddt.txa = fem2.afmx;
                break;
            }
            case 6: {
                string = "ENABLE_ANY_REGENERATION";
                this.rki.hao().aog(fem2.afmx);
                break;
            }
            case 7: {
                string = "ENABLE_GLOBAL_REGENERATION";
                ddt.txb = fem2.afmx;
                break;
            }
            case 8: {
                string = "ENABLE_HEALTH_REGENERATION";
                this.rki.hao().aab(352, fem2.afmx, "COMMAND");
                break;
            }
            case 9: {
                string = "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS";
                ddt.txd = fem2.afmx;
                break;
            }
            case 10: {
                string = "ENTER_DEATH";
                ddt.txf = fem2.afmx;
                break;
            }
            case 11: {
                string = "ENTER_GANKMODE";
                ddt.txg = fem2.afmx;
                break;
            }
            case 12: {
                string = "OVERRIDE_CHARGING_TIMERS";
                ddt.txh = fem2.afmx;
                break;
            }
            case 13: {
                string = "OVERRIDE_ENCHANTMENT_TIMER";
                ddt.txj = fem2.afmx;
                break;
            }
            case 14: {
                string = "OVERRIDE_RECALL_TIMERS";
                ddt.txk = fem2.afmx;
                break;
            }
            case 15: {
                string = "OVERRIDE_RESTART_BLOCKING_TIMERS";
                ddt.txl = fem2.afmx;
                break;
            }
            case 16: {
                string = "OVERRIDE_TELEPORT_TIMERS";
                ddt.txm = fem2.afmx;
                break;
            }
            case 17: {
                string = "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION";
                ddt.txn = fem2.afmx;
                break;
            }
            case 18: {
                string = "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE";
                ddt.txo = fem2.afmx;
                break;
            }
            case 19: {
                string = "PERFORM_EFFECT_USE_LAYER_STACKABLE";
                ddt.txp = fem2.afmx;
                break;
            }
            case 20: {
                string = "SKIP_INVULNERABILITY_AFTER_SPAWNING";
                ddt.txw = fem2.afmx;
                break;
            }
            case 21: {
                string = "TARGET_SELF";
                ddt.txx = fem2.afmx;
                break;
            }
            case 41: {
                string = "RESEARCH_CRAFTED";
                ddt.txy = fem2.afmx;
                break;
            }
            case 22: {
                string = "USE_COMMON_WEAPON_PROPERTY_VALUES";
                ddt.txz = fem2.afmx;
                break;
            }
            case 23: {
                string = "USE_SHORT_CORPSE_TIMER";
                ddt.tya = fem2.afmx;
                break;
            }
            case 24: {
                string = "USE_SHORT_GANKMODE_TIMER";
                ddt.tyb = fem2.afmx;
                break;
            }
            case 25: {
                string = "VISUALIZE_TARGET_HARVESTING";
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                SFAIConstants.jac = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(33, fem2.afmx);
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                SFAIConstants.izz = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(30, fem2.afmx);
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                SFAIConstants.jaa = fem2.afmx;
                if (SFAIConstants.jaa) {
                    SFAIConstants.jab = false;
                }
                if (SFDarkfallConfig.sah()) break;
                this.aao(31, fem2.afmx);
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                SFAIConstants.jab = fem2.afmx;
                if (SFAIConstants.jab) {
                    SFAIConstants.jaa = false;
                }
                if (SFDarkfallConfig.sah()) break;
                this.aao(32, fem2.afmx);
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                SFAIConstants.jad = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(34, fem2.afmx);
                break;
            }
            case 35: {
                string = "ENABLE_MONSTERS_ENTER_GANKMODE";
                SFAIConstants.jae = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(35, fem2.afmx);
                break;
            }
            case 42: {
                string = "ENABLE_THREAT_TABLE";
                SFAIConstants.cdyo = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(42, fem2.afmx);
                break;
            }
            case 43: {
                string = "ENABLE_GROUP_STRATEGY";
                SFAIConstants.cdyx = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(43, fem2.afmx);
                break;
            }
            case 44: {
                string = "ENABLE_MOB_FEAR";
                SFAIConstants.cdyy = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(44, fem2.afmx);
                break;
            }
            case 45: {
                string = "ENABLE_ANTI_CIRCLE_TURN";
                SFAIConstants.cdzd = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(45, fem2.afmx);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandSetConfigMessage() Invalid configtype provided: " + fem2.ConfigType);
                return;
            }
        }
        if (this.rki.bes() != null) {
            this.rki.bes().aaa("[Dev] " + string + " = " + fem2.afmx, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
        if (SFDarkfallConfig.sah()) {
            return;
        }
        fem2.aal(this.rki.getGUID());
        fem2.bfa(this.rki.hbg().ity());
        this.rkj.abd(fem2);
    }

    private void aaa(fen fen2) {
        if (fen2.ahbw <= 0) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandSetNameMessage() NameType is invalid.");
            return;
        }
        if (fen2.Name == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandSetNameMessage() Name is null.");
            return;
        }
        if (this.rki.hgt()) {
            return;
        }
        if (!this.rki.bes().azx().hasCommandSetNameAccess(fen2)) {
            return;
        }
        switch (fen2.ahbw) {
            case 1: {
                this.rki.bes().acw(fen2.Name);
                break;
            }
            case 2: {
                this.rki.bes().acx(fen2.Name);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandSetNameMessage() Invalid nametype provided: " + fen2.ahbw);
                return;
            }
        }
    }

    private void aaa(feo feo2) {
        if (feo2.pti <= 0) {
            return;
        }
        if (this.rki.hgt()) {
            return;
        }
        if (!this.rki.bes().azx().hasCommandSetPropertyAccess(feo2)) {
            return;
        }
        String string = null;
        switch (feo2.pti) {
            case 1: {
                string = "AI_GLOBAL_RESPAWN_DELAY";
                SFAIConstants.izv = feo2.afnf;
                if (SFDarkfallConfig.sah()) break;
                this.aas(1, feo2.afnf);
                break;
            }
            case 2: {
                string = "INVENTORY_MAX_WEIGHT";
                SFInventoryConstants.omf = feo2.afnf;
                if (!SFDarkfallConfig.sah()) break;
                this.rki.hag().fgb().ahi(SFInventoryConstants.omf);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerServer", "handleCommandSetPropertyMessage() Invalid propertytype provided: " + feo2.pti);
                return;
            }
        }
    }

    private void aaa(fep fep2) {
        if (fep2.agvg <= 0) {
            return;
        }
        if (!this.rki.hgt() && !this.rki.bes().azx().hasCommandSpecialEffectAccess(fep2)) {
            return;
        }
        gsk gsk2 = (gsk)this.rkj.aap(13057, this.rki.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = fep2.SpecialEffectType;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetPosition = this.rki.gdz().gav();
        gsk2.ajtk = 0;
        switch (fep2.agvg) {
            case 1: {
                gsk2.TargetObjectGUID = null;
                break;
            }
            case 2: {
                gsk2.TargetObjectGUID = this.rki.gdz().getGUID();
                break;
            }
            default: {
                return;
            }
        }
        this.rkj.abd(gsk2);
    }

    public void aaa(fxs fxs2) {
        SFGUID sFGUID = net.acu(net.bpdb, this.rki.bes().axt());
        if (fxs2.fft) {
            this.aat(sFGUID, "Inventory wiped");
        } else {
            this.aat(sFGUID, "Inventory wipe scheduled for next logon");
        }
    }

    private void aao(int n, boolean bl) {
        assert (this.rki.isInitialized());
        assert (n > 0);
        ele ele2 = (ele)this.rkj.aap(13322, this.rki.getGUID(), net.bozn);
        ele2.ConfigType = n;
        ele2.afmx = bl;
        this.rkj.abd(ele2);
        SFGUID sFGUID = net.acu(net.bozn, 65534);
        ele2 = (ele)this.rkj.aap(13322, this.rki.getGUID(), sFGUID);
        ele2.ConfigType = n;
        ele2.afmx = bl;
        this.rkj.abd(ele2);
    }

    private void aas(int n, float f) {
        assert (this.rki.isInitialized());
        assert (n > 0);
        ell ell2 = (ell)this.rkj.aap(13326, this.rki.getGUID(), net.bozn);
        ell2.pti = n;
        ell2.afnf = f;
        this.rkj.abd(ell2);
        SFGUID sFGUID = net.acu(net.bozn, 65534);
        ell2 = (ell)this.rkj.aap(13326, this.rki.getGUID(), sFGUID);
        ell2.pti = n;
        ell2.afnf = f;
        this.rkj.abd(ell2);
    }

    private void aat(SFGUID sFGUID, String string) {
        assert (this.rki.isInitialized());
        assert (sFGUID != null);
        assert (string != null);
        euj euj2 = (euj)this.rkj.aap(2305, this.rki.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.rkj.abd(euj2);
    }

    private static String ced(String string) {
        if (string == null || string.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(string.charAt(0)) + string.substring(1);
    }

    private static boolean aaj(String string, String string2, String string3) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n <= 0) {
            return false;
        }
        int n2 = SFResourceConstants.emu(n);
        if (n2 <= 0) {
            return false;
        }
        return ("r_" + string2 + " " + string3).equalsIgnoreCase(SFGamelogicInfo.sby().dww(n2));
    }

    private void aau(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            nhv.aav(5, "SFCommandManagerPlayerServer", "sendChatNotificationError: ChatLogClientGUID == null");
            return;
        }
        assert (this.rki.isInitialized());
        assert (sFGUID != null);
        assert (string != null);
        euj euj2 = (euj)this.rkj.aap(2305, this.rki.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{new nly(string)};
        this.rkj.abd(euj2);
    }

    private void aaa(SFGUID sFGUID, ddr[] ddrArray, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        assert (ddrArray != null);
        fnr fnr2 = (fnr)this.rkj.aap(9229, this.rki.getGUID(), sFGUID.getOSGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.rki.getGUID();
        fnr2.TargetObjectGUID = sFGUID;
        fnr2.nra = ddrArray;
        fnr2.agxe = bl;
        fnr2.agxf = bl2;
        if (ddt.twx) {
            fnr2.ahuw = true;
        }
        this.rkj.abd(fnr2);
    }

    private void aaa(int n, String string, boolean bl) {
        assert (n > 0);
        assert (string != null);
        fnt fnt2 = (fnt)this.rkj.aap(9245, this.rki.getGUID(), this.rkj.getGUID());
        fnt2.SourceObjectGUID = this.rki.getGUID();
        fnt2.TargetObjectGUID = this.rki.getGUID();
        fnt2.rjq = n;
        fnt2.dqb = string;
        if (n == 2) {
            fnt2.hig = SFFunctionConstants.nix;
            fnt2.ahve = bl;
        } else if (n == 3) {
            fnt2.hig = SFFunctionConstants.niy;
            fnt2.egp = bl;
        } else {
            fnt2.hig = SFFunctionConstants.njb;
        }
        this.rkj.abd(fnt2);
    }
}

