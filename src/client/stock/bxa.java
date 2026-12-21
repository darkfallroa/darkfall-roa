// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierSourceObject;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bxa
extends bvy {
    private static final boolean nni = false;
    public static final String nnj = "SFPerformAdvancedEffectFO";
    private fnp nnk = null;
    private boolean nnl = false;
    private SFGamelogicInfo$TileRating nnm = SFGamelogicInfo$TileRating.LAWLESS;
    private static SFListItemTree caw = SFGamelogicInfo.sbv();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();
    static final float cnkd = -0.4f;
    private final adi nnn = new adi();
    private static int nno = 0;
    private static int nnp = 0;
    private static int nnq = 0;
    private static int nnr = 0;
    private static boolean nns = false;

    public bxa() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_ADVANCED_EFFECT;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13887: {
                this.aaa((fcm)sFMessageBase);
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2.kor() != 9227) {
            nhv.acz(nnj, "doFunction() Invalid message type received " + String.valueOf(foo2));
            this.fdb();
            return;
        }
        if (foo2.hjk == null) {
            nhv.acz(nnj, "doFunction() : CauseObject is null!!! Cannot proceed!!! Message = " + foo2.toString());
            this.fdb();
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.apq(foo2.TargetObjectGUID);
        if (sFPhysicalObject == null) {
            nhv.acz(nnj, "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        njq njq2 = (njq)kps.dxj(foo2.hjm);
        if (njq2 == null) {
            nhv.acz(nnj, "doFunction() No listitem mapped to skilltype " + foo2.hjm + " in skilltree.");
            this.fdb();
            return;
        }
        this.nnk = (fnp)foo2;
        boolean bl = SFGamelogicInfo.sby().adz(this.nnk.hjl, SFResourceConstants.ucn);
        if (!bl && !sFPhysicalObject.dpd()) {
            Object object;
            nfl nfl2 = (nfl)caw.dxj(this.nnk.EffectType);
            this.nnl = caw.adz(nfl2.getType(), bsb.mpo);
            boolean bl2 = this.nnk.hjk.equalsObjectSpace(sFPhysicalObject.getGUID());
            boolean bl3 = sFPhysicalObject.dpe();
            cjc cjc2 = sFPhysicalObject.gdz();
            if (cjc2 != null) {
                if (cjc2.gba() == SFResourceConstants.vgf && this.nnk.hjl != SFResourceConstants.uwg) {
                    this.fel();
                    this.fdb();
                    return;
                }
                object = cjc2.gav();
                this.nnm = SFGamelogicInfo.ajq((SFVector3)object);
            }
            this.nnn.aag(net.bmt(this.nnk.hjk));
            this.nnn.aah(this.nnk.CauseObjectLawful);
            this.nnn.aal(this.nnk.CauseObjectAlignmentSuspicious);
            this.nnn.abd(this.nnk.hjl);
            this.nnn.aae(this.nnk.pey);
            this.nnn.aai(this.nnk.xsz);
            this.nnn.aab(this.nnm);
            this.nnn.aac(this.nnk.SourcePosition == null ? SFGamelogicInfo$TileRating.LAWLESS : SFGamelogicInfo.ajq(this.nnk.SourcePosition));
            this.nnn.aaa(this.nnk.CauseObjectDuelData);
            if (!bl2) {
                if (sFPhysicalObject.dph()) {
                    if (!(sFPhysicalObject instanceof cux)) {
                        this.ald("Not a POS");
                        return;
                    }
                    if (((cux)sFPhysicalObject).hgt()) {
                        this.aaa(sFPhysicalObject, njq2);
                        this.fdb();
                        return;
                    }
                    object = ((cux)sFPhysicalObject).bes();
                    if (object == null) {
                        this.ald("Null PSO");
                        return;
                    }
                    afo afo2 = sFPhysicalObject.gvx();
                    if (afo2 == null) {
                        this.ald("Null AM");
                        return;
                    }
                    emd emd2 = ((aiq)object).ayw().abv(null);
                    this.nnn.aah(((SFObject)object).getGUID());
                    this.nnn.aab(emd2);
                    this.nnn.aab(SFGamelogicInfo$TileRating.valueByOrdinal(emd2.afol));
                    this.fej();
                    return;
                }
                if (bl3) {
                    object = (cyp)sFPhysicalObject;
                    afw afw2 = ((SFPhysicalObject)object).gvx().adk(2512);
                    if (afw2 != null) {
                        SFGUID sFGUID = net.bmt(this.nnk.hjk);
                        SFGUID sFGUID2 = afw2.aoo();
                        if (sFGUID2 != null && !sFGUID2.equals(sFGUID)) {
                            this.nnn.aah(sFGUID2);
                            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID2);
                            this.MessageDelegator.abd(ery2);
                            return;
                        }
                    }
                } else {
                    if (this.aaa(sFPhysicalObject, foo2)) {
                        nhv.acv(nnj, "doFunction: Cannot perform effect on player city structure because source object is a gun belonging to the same city!");
                        this.fdb();
                        return;
                    }
                    if (SFResourceConstants.bqp(sFPhysicalObject.getResourceType()) && !this.aaa(sFPhysicalObject, foo2.CauseObjectLawful, foo2.CauseObjectRaceAlliance, this.nnl, foo2.CauseObjectAlignmentSuspicious)) {
                        nhv.acv(nnj, "doFunction: Cannot perform effect on faction structure");
                        this.fdb();
                        return;
                    }
                }
            }
        }
        this.aaa(sFPhysicalObject, njq2);
        this.fdb();
    }

    private boolean aaa(SFPhysicalObject sFPhysicalObject, foo foo2) {
        if (!foo2.SourceObjectGUID.equalsObjectSpace(sFPhysicalObject.getGUID())) {
            return false;
        }
        if (!SFResourceConstants.bqo(sFPhysicalObject.getResourceType())) {
            return false;
        }
        SFObject sFObject = this.MessageDelegator.aad(foo2.SourceObjectGUID);
        if (!(sFObject instanceof cyl)) {
            return false;
        }
        cyl cyl2 = (cyl)sFObject;
        cys cys2 = cyl2.hrx();
        if (cys2 == null) {
            return false;
        }
        if (cys2.gvz() == null || sFPhysicalObject.gvz() == null) {
            return false;
        }
        afw afw2 = cys2.gvz().adk(12848);
        if (afw2 == null) {
            return false;
        }
        afw afw3 = sFPhysicalObject.gvz().adk(12848);
        if (afw3 == null) {
            return false;
        }
        SFGUID sFGUID = afw3.aoo();
        if (sFGUID == null) {
            return false;
        }
        return sFGUID.equals(afw2.aoo());
    }

    private boolean aaa(SFPhysicalObject sFPhysicalObject, boolean bl, int n, boolean bl2, boolean bl3) {
        if (sFPhysicalObject.gvz() == null) {
            nhv.acz("canPerformEffectOnFactionStructure", "doFunction() Faction structure of type " + sFPhysicalObject.getResourceType() + " has no attribute manager.");
            this.fdb();
            return false;
        }
        int n2 = sFPhysicalObject.gvz().adj(11136);
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n2);
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        bnh bnh2 = bxa.abc(sFPhysicalObject);
        int n3 = bnh2 != null ? bnh2.wrg() : -1;
        return SFDarkfallAlignmentRules.aaa(bl2, bnh2 != null, n3, sFRaceAlliance, sFRaceAlliance2, bl, bl3);
    }

    private static bnh abc(SFPhysicalObject sFPhysicalObject) {
        if (!(sFPhysicalObject instanceof cra)) {
            return null;
        }
        cqp cqp2 = ((cra)sFPhysicalObject).gxa();
        if (!(cqp2 instanceof dqa)) {
            return null;
        }
        SFCityServer sFCityServer = ((dqa)cqp2).dxv();
        return sFCityServer instanceof bnh ? (bnh)sFCityServer : null;
    }

    private void ald(String string) {
        nhv.acz(nnj, string);
        nhv.acz(nnj, "If you see this, it means we shouldn't have removed the CharacterNamedProperties request when attribute manager is null!");
        this.fel();
        this.fdb();
    }

    private float aaa(float f, fnp fnp2, SFPhysicalObject sFPhysicalObject) {
        if (f <= 0.0f || fnp2 == null || sFPhysicalObject == null) {
            return f;
        }
        if (!(sFPhysicalObject instanceof cux)) {
            return f;
        }
        if (!rnv.fer(fnp2.hjm)) {
            return f;
        }
        if (fnp2.hjl <= 0 || !SFResourceConstants.emt(fnp2.hjl)) {
            return f;
        }
        aiq aiq2 = ((cux)sFPhysicalObject).bes();
        if (aiq2 == null || aiq2.vin() == null) {
            return f;
        }
        float f2 = aiq2.vin().xdy();
        if (f2 <= 0.0f) {
            return f;
        }
        return f * (1.0f - f2);
    }

    private float aab(fnp fnp2, SFPhysicalObject sFPhysicalObject) {
        if (fnp2 == null || !(sFPhysicalObject instanceof cux)) {
            return 0.0f;
        }
        if (fnp2.hjl <= 0 || !SFResourceConstants.emt(fnp2.hjl)) {
            return 0.0f;
        }
        aiq aiq2 = ((cux)sFPhysicalObject).bes();
        if (aiq2 == null || aiq2.uvx() == null) {
            return 0.0f;
        }
        float f = 0.0f;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        nfl nfl2 = (nfl)caw.dxj(fnp2.EffectType);
        while (nfl2 != null) {
            ngx ngx2;
            int n = rnv.cmc(nfl2.sax());
            if (n >= 0 && hashSet.add(n)) {
                f += Math.max(0.0f, aiq2.uvx().fgl(n));
            }
            if ((ngx2 = caw.aai(nfl2)) == null || caw.sgl().equals(ngx2) || !(ngx2 instanceof nfl)) break;
            nfl2 = (nfl)ngx2;
        }
        return f;
    }

    public static boolean aaa(int n, int n2, int n3, boolean bl) {
        if (!bl || SFSkillConstants.copt <= 0 || n <= 0 || n2 <= 0) {
            return false;
        }
        if (n3 <= 0 || n3 != bsb.mql) {
            return false;
        }
        return SFGamelogicInfo.sbz().adz(n, SFSkillConstants.copt) && SFResourceConstants.buq(n2);
    }

    private boolean aac(fnp fnp2) {
        doi doi2;
        SFObject sFObject = this.apq(fnp2.hjk);
        if (sFObject instanceof css && (doi2 = ((css)sFObject).haf()) != null) {
            return SFResourceConstants.eiu(doi2.gdu);
        }
        return false;
    }

    static boolean aaa(fnp fnp2, njq njq2, int n) {
        return n == 400 && fnp2.EffectType == bsb.mpf && SFResourceConstants.buq(fnp2.hjl) && kps.adz(njq2.getType(), SFSkillConstants.wdl);
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, fnp fnp2, njq njq2, float f) {
        int n;
        int n2;
        SFListItemTree sFListItemTree;
        boolean bl;
        float f2;
        assert (sFPhysicalObject != null);
        assert (fnp2 != null);
        assert (njq2 != null);
        float f3 = fnp2.Magnitude;
        int n3 = (fnp2.ahvp & 0x380) >> 7;
        if (n3 > 0 && f3 > 0.0f && sFPhysicalObject.dpd() && sFPhysicalObject.gvx() != null && (f2 = sFPhysicalObject.gvx().adf(354)) > 0.0f) {
            f3 *= 1.0f + qsz.aag(sFPhysicalObject.gvx().adf(352) / f2, n3 - 1);
        }
        if (!(bl = this.aac(fnp2)) && kps.adz(njq2.getType(), SFSkillConstants.wha) && f3 > 55.0f) {
            f3 = 55.0f;
        }
        boolean bl2 = sFPhysicalObject instanceof cux && !((cux)sFPhysicalObject).hgt();
        float f4 = bxa.aaa(fnp2.hjm, fnp2.hjl, fnp2.EffectType, bl2) ? sFPhysicalObject.gvx().aht(fnp2.EffectType, bsb.mpl) : sFPhysicalObject.gvx().adn(fnp2.EffectType);
        float f5 = this.aab(fnp2, sFPhysicalObject);
        f4 += f5;
        if (fnp2.hjm > 0 && SFGamelogicInfo.sby().adz(fnp2.TargetResourceType, SFResourceConstants.ucn) && kps.adz(fnp2.hjm, SFSkillConstants.wad) && this.aaa(fnp2)) {
            float f6 = 0.5f;
            if (f6 < 0.0f) {
                f6 = 0.0f;
            } else if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            float f7 = f4;
            f4 *= 1.0f - f6;
        }
        f3 = f3 - f4 + f;
        f3 = this.aaa(f3, fnp2, sFPhysicalObject);
        if (!bl && (bsb.aya(fnp2.EffectType) && f3 <= 0.0f || sFPhysicalObject.dpd())) {
            f3 = bxa.agw(f3);
        }
        if (!(sFListItemTree = SFGamelogicInfo.sby()).adz(fnp2.hjl, SFResourceConstants.vgb)) {
            if (kps.adz(njq2.getType(), SFSkillConstants.wdl)) {
                if ((!sFListItemTree.adz(fnp2.hjl, SFResourceConstants.ucn) || sFListItemTree.adz(fnp2.TargetResourceType, SFResourceConstants.ucn)) && !bl && f3 > 65.0f) {
                    f3 = 65.0f;
                }
            } else {
                boolean bl3 = sFListItemTree.adz(fnp2.TargetResourceType, SFResourceConstants.ucn);
                if (!(sFListItemTree.adz(fnp2.hjl, SFResourceConstants.ucn) && !bl3 || bl)) {
                    if (f3 > 55.0f) {
                        f3 = 55.0f;
                    }
                    if (bl3 && SFResourceConstants.buq(fnp2.hjl) && bsb.aya(fnp2.EffectType) && f3 > 0.0f) {
                        nhv.acv(nnj, "applyEffect(): Not standardizing magnitude because it would cause the player to deal more damage than intended to monster");
                    } else {
                        f3 = bxa.agw(f3);
                    }
                }
            }
        }
        if ((fnp2.ahvp & 0x3C00) != 0) {
            f3 = rey.aad(f3, bsb.aya(fnp2.EffectType), fnp2.ahvp);
        }
        if (f3 == 0.0f) {
            if (fnp2.lbw()) {
                this.aaa((foo)fnp2, false, fnp2.TargetObjectGUID);
            }
            return;
        }
        nfl nfl2 = (nfl)caw.dxj(fnp2.EffectType);
        if (nfl2 == null) {
            nhv.aav(5, nnj, "applyEffect() ListItem is null for effecttype=" + fnp2.EffectType);
            return;
        }
        if (!nfl2.saw()) {
            nhv.aav(5, nnj, "applyEffect() Effect '" + nfl2.getName() + "' contains no AttributeAlterations.");
            return;
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = null;
        if (fnp2.ahun != null && (sFSkillExtension$ExtensionTypeArray = SFSkillExtension$ExtensionType.getExtensionTypes(fnp2.ahun)) == null) {
            nhv.aav(5, nnj, "applyEffect() ExtensionTypeOrdinals are invalid for skill '" + kps.dww(fnp2.hjm) + "'");
        }
        neh[] nehArray = nfl2.sau();
        boolean bl4 = false;
        boolean bl5 = false;
        float f8 = 0.0f;
        if (!njq2.sjz()) {
            int n4 = nehArray.length;
            for (n2 = 0; n2 < n4; ++n2) {
                if (nehArray[n2].AttributeType != 352) continue;
                bl5 = true;
                if (!(sFPhysicalObject instanceof css)) continue;
                css css2 = (css)sFPhysicalObject;
                if (!SFSkillConstants.bwm(fnp2.hjm)) continue;
                bl4 = ddt.tww ? true : css2.had().bzl(SFSkillConstants.wdz) || this.aaa(css2, fnp2);
            }
        }
        n2 = caw.adz(nfl2.getType(), bsb.mpo);
        if (bl4) {
            css css3 = (css)sFPhysicalObject;
            f8 = this.aaa(fnp2.lbs(), css3, n2 != 0 && bl5);
            float f9 = cuq.aab(css3, f8);
            if (f9 > 0.0f) {
                this.aae(css3.getGUID(), -f9);
            }
            if (css3.dph()) {
                css3.hbg().aav(SFSkillConstants.wdz, false);
            }
        } else {
            f8 = this.aaa(fnp2.lbs(), sFPhysicalObject, n2 != 0 && bl5, fnp2.hjk);
        }
        if (sFPhysicalObject.dpd() && kps.adz(fnp2.hjm, SFSkillConstants.wha)) {
            f8 *= 0.5f;
        }
        if (ResourceTree.adz(fnp2.hjl, SFResourceConstants.uck)) {
            if (sFPhysicalObject.dpe()) {
                f8 = fnp2.lbs() == SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK ? (f8 += f8 * 0.2f / 2.0f) : (f8 += f8 * 0.2f);
            }
            if (sFPhysicalObject.gwe()) {
                f8 *= 6.0f;
            }
            if (sFPhysicalObject.gwf()) {
                f8 *= 2.0f;
            }
        }
        float f10 = 0.0f;
        boolean bl6 = false;
        SFGUID[] sFGUIDArray = new SFGUID[nehArray.length];
        int n5 = nehArray.length;
        for (n = 0; n < n5; ++n) {
            int n6;
            Object object;
            float f11 = f3 * nehArray[n].bopc;
            if (bxa.aaa(fnp2, njq2, nehArray[n].AttributeType)) {
                f11 = f3 * -0.4f;
            }
            if (f8 != 0.0f) {
                f11 *= f8;
            }
            if (sFSkillExtension$ExtensionTypeArray != null && sFPhysicalObject instanceof css) {
                object = (css)sFPhysicalObject;
                int n7 = sFSkillExtension$ExtensionTypeArray.length;
                block6: for (n6 = 0; n6 < n7; ++n6) {
                    SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = sFSkillExtension$ExtensionTypeArray[n6];
                    switch (sFSkillExtension$ExtensionType) {
                        case DESTROYER: {
                            if (nehArray[n].AttributeType != 352 || !kps.adz(fnp2.hjm, SFSkillConstants.wap) || !((css)object).haf().jca() || !((css)object).haf().jbu()) continue block6;
                            f11 += f11 * 0.4f;
                            continue block6;
                        }
                        case MAGE_KILLER: {
                            if (nehArray[n].AttributeType != 352 || !kps.adz(fnp2.hjm, SFSkillConstants.wad) || !((css)object).haf().jca() || !((css)object).haf().jbu()) continue block6;
                            f11 += f11 * 0.2f;
                            continue block6;
                        }
                    }
                }
            }
            f11 = bxa.aaa(f11, this.ayt(sFPhysicalObject.getResourceType()));
            if (sFPhysicalObject instanceof css && bl5 && nehArray[n].AttributeType == 400 && ((css)(object = (css)sFPhysicalObject)).haf().jbw()) {
                f11 += f11 * -0.5f;
            }
            f11 = bxa.aaa(f11, this.aak(sFPhysicalObject));
            object = new azz();
            ((baa)object).aiu(this.MessageDelegator.kbu());
            ((baa)object).abc(fnp2.EffectDuration);
            ((baa)object).aou(fnp2.xku);
            ((baa)object).aov(fnp2.hji);
            ((azx)object).aot(nehArray[n].AttributeType);
            if (((baa)object).cil() > 0.0 && ((baa)object).cjf()) {
                n6 = (int)((baa)object).cil() * 1;
                float f12 = f11 / (float)n6;
                ((baa)object).aow(n6);
                ((azz)object).acl(f12);
                ((azz)object).ack(0.0f);
                ((azz)object).acm(f11);
            } else if (((baa)object).cjg() && ((baa)object).cjf()) {
                ((baa)object).aow(1);
                ((azz)object).acl(f11);
                ((azz)object).ack(0.0f);
                ((azz)object).acm(0.0f);
            } else {
                ((baa)object).aow(0);
                ((azz)object).acl(0.0f);
                ((azz)object).ack(f11);
                ((azz)object).acm(f11);
            }
            ((baa)object).aiv(fnp2.hjk);
            ((baa)object).aox(fnp2.hjl);
            ((baa)object).adv(fnp2.egp);
            ((baa)object).afm(fnp2.hjn);
            ((baa)object).adc(fnp2.drr);
            ((baa)object).aoy(fnp2.hjm);
            ((baa)object).aoz(fnp2.EffectType);
            ((baa)object).apa(fnp2.hjo);
            ((baa)object).aiw(this.GUID);
            sFGUIDArray[n] = ((baa)object).cik();
            int n8 = n6 = sFPhysicalObject instanceof csj && ((azx)object).cif() == 352 && f11 < 0.0f ? 1 : 0;
            if (n6 != 0 && !this.aaa((csj)sFPhysicalObject, fnp2)) continue;
            boolean bl7 = sFPhysicalObject.aaa((azz)object, fnp2.SourcePosition, fnp2.CauseObjectDuelData);
            if (n6 != 0) {
                // empty if block
            }
            if (bl7) {
                bl6 = true;
            }
            if (!(Math.abs(f11) > f10)) continue;
            f10 = Math.abs(f11);
        }
        if (bl6 && fnp2.lbu()) {
            assert (sFPhysicalObject.gdz() != null);
            n = 0;
            if (fnp2.EffectType == 3168 || fnp2.EffectType == 3648 || fnp2.EffectType == 5184) {
                n = 1;
            }
            foa foa2 = (foa)this.MessageDelegator.aap(9220, this.GUID, fnp2.aej());
            foa2.nhn = fnp2.nhn;
            foa2.ahvq = sFPhysicalObject.getGUID();
            foa2.njt = sFPhysicalObject.gwd();
            foa2.nlw = sFGUIDArray;
            foa2.ahvr = n != 0 ? f10 : f3;
            this.MessageDelegator.abd(foa2);
        }
        if (fnp2.lbw()) {
            this.aaa((foo)fnp2, bl6, fnp2.TargetObjectGUID);
        }
    }

    private Map aak(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject instanceof cux) {
            return this.aae((cux)sFPhysicalObject);
        }
        return ner.rzk();
    }

    private Map aae(cux cux2) {
        Map map2 = ner.rzk();
        if (cux2.hgn() == null) {
            return map2;
        }
        nhz nhz2 = cux2.hgn().bjj(this.nnk.hjm);
        if (nhz2.bszv == null || ((int[])nhz2.bszv).length == 0) {
            return map2;
        }
        for (int i = 0; i < ((int[])nhz2.bszv).length; ++i) {
            SFEffectModifierInfo sFEffectModifierInfo = SFGamelogicInfo.sdl().app(((int[])nhz2.bszv)[i]);
            if (sFEffectModifierInfo.cjx() != SFEffectModifierInfo$ModifierSourceObject.TARGET_OBJECT || !sFEffectModifierInfo.apn(this.nnk.hjl) || !sFEffectModifierInfo.apm(cux2.getResourceType())) continue;
            baf baf2 = new baf(sFEffectModifierInfo, ((float[])nhz2.bszw)[i]);
            if (!map2.containsKey((Object)sFEffectModifierInfo.cjw())) {
                map2.put(sFEffectModifierInfo.cjw(), new ArrayList());
            }
            ((List)map2.get((Object)sFEffectModifierInfo.cjw())).add(baf2);
        }
        return map2;
    }

    private Map ayt(int n) {
        return bxa.aaa(this.nnk.ahul, this.nnk.ahum, this.nnk.hjm, this.nnk.hjl, n);
    }

    public static Map aaa(int[] nArray, float[] fArray, int n, int n2, int n3) {
        Map map2 = ner.rzk();
        if (nArray == null) {
            return map2;
        }
        for (int i = 0; i < nArray.length; ++i) {
            SFEffectModifierInfo sFEffectModifierInfo = SFGamelogicInfo.sdl().app(nArray[i]);
            if (sFEffectModifierInfo.cjx() != SFEffectModifierInfo$ModifierSourceObject.CAUSE_OBJECT || !sFEffectModifierInfo.apl(n) || !sFEffectModifierInfo.apn(n2) || !sFEffectModifierInfo.apm(n3)) continue;
            baf baf2 = new baf(sFEffectModifierInfo, fArray[i]);
            if (!map2.containsKey((Object)sFEffectModifierInfo.cjw())) {
                map2.put(sFEffectModifierInfo.cjw(), new ArrayList());
            }
            ((List)map2.get((Object)sFEffectModifierInfo.cjw())).add(baf2);
        }
        return map2;
    }

    public static float aaa(float f, Map map2) {
        Object object;
        Object object2;
        List list = (List)map2.get((Object)SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_FLAT);
        if (list != null) {
            object2 = list.iterator();
            while (object2.hasNext()) {
                object = (baf)object2.next();
                f -= ((baf)object).cjt();
            }
        }
        if ((object2 = (List)map2.get((Object)SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_MULTIPLIER)) != null) {
            object = object2.iterator();
            while (object.hasNext()) {
                baf baf2 = (baf)object.next();
                f *= baf2.cjt();
            }
        }
        return f;
    }

    private boolean aaa(SFPhysicalObject sFPhysicalObject, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            nhv.aav(0, nnj, "checkIfSpellIsReflected() CauseobjectGUID is null.");
            assert (false);
            return false;
        }
        if (n <= 0) {
            nhv.aav(0, nnj, "checkIfSpellIsReflected() SessionID is invalid.");
            assert (false);
            return false;
        }
        afz afz2 = (afz)sFPhysicalObject.gvx().acz(1376);
        if (afz2 == null) {
            return false;
        }
        if (afz2.apd() == null) {
            if (afz2.aoa()) {
                afz2.abl(sFGUID);
                afz2.aeu(n);
                sFPhysicalObject.gvz().anu();
                return true;
            }
            return false;
        }
        if (!afz2.apd().equals(sFGUID)) {
            return false;
        }
        return afz2.ape() == n;
    }

    private float aaa(float f, float f2, float f3, float f4) {
        float f5 = niu.six().ajx(0, 25);
        float f6 = f - f2 - f5;
        float f7 = niu.six().ajx(0, 25);
        float f8 = f - f2 - f7;
        float f9 = f6;
        if (Math.abs(f8) < Math.abs(f6)) {
            f9 = f8;
        }
        float f10 = 0.0f;
        f10 = f9 < 0.0f ? f9 * (1.0f - f4) / 100.0f + 1.0f : f9 * (f3 - 1.0f) / 100.0f + 1.0f;
        return f10;
    }

    private float aaa(SFPhysicalObject sFPhysicalObject, int n, boolean bl) {
        assert (sFPhysicalObject != null);
        assert (n > 0);
        int n2 = this.ayu(n);
        if (n2 < 0) {
            nhv.aav(5, nnj, "computeResistance() BaseAttributeType is invald.");
            return 0.0f;
        }
        int n3 = this.ayv(n);
        if (n3 < 0) {
            nhv.aav(5, nnj, "computeResistance() ResistanceSkillType is invald.");
            return 0.0f;
        }
        float f = sFPhysicalObject.gvx().adf(n);
        float f2 = sFPhysicalObject.gvx().adf(n2);
        float f3 = 0.0f;
        if (sFPhysicalObject instanceof css) {
            css css2 = (css)sFPhysicalObject;
            f3 = css2.had().bzw(n3);
            if (bl) {
                if (SFResourceConstants.buk(this.nnk.hjl)) {
                    float f4 = 1.0f;
                    dhf dhf2 = css2.hbg().bzj(n3);
                    if (dhf2 != null && dhf2.cce() < 99.0f) {
                        f4 = SFSkillConstants.wnn;
                    }
                    css2.hbg().aaa(n3, SFSkillConstants.wnu * f4, false, SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_RESISTED, false);
                } else if (SFResourceConstants.buq(this.nnk.hjl) && !css2.gwg()) {
                    css2.hbg().aav(n3, false);
                }
            }
        }
        return f + 20.0f * f2 / 100.0f + 30.0f * f3 / 100.0f;
    }

    private int ayu(int n) {
        switch (n) {
            case 544: {
                return 224;
            }
            case 528: {
                return 192;
            }
            case 560: {
                return 240;
            }
            case 576: {
                return 160;
            }
            case 592: {
                return 176;
            }
        }
        nhv.aav(5, nnj, "getBaseAttribute() Invalid attributetype provided: " + n);
        assert (false);
        return -1;
    }

    private boolean aab(SFPhysicalObject sFPhysicalObject, SFGUID sFGUID) {
        return sFPhysicalObject instanceof ctn && ((ctn)sFPhysicalObject).bsr(sFGUID);
    }

    private boolean aaa(css css2, fnp fnp2) {
        return this.aaa(css2, fnp2, false);
    }

    private boolean aaa(css css2, fnp fnp2, boolean bl) {
        if (!(css2 instanceof ctm)) {
            return false;
        }
        ctm ctm2 = (ctm)css2;
        if (!(!bl ? ctm2.xab() : ctm2.xaa())) {
            return false;
        }
        if (fnp2.lbs() != SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT) {
            return false;
        }
        if (this.aab((SFPhysicalObject)css2, fnp2.hjk)) {
            return false;
        }
        if (css2.hag() == null || !(css2.hag().fgb() instanceof cdx)) {
            return false;
        }
        return ((cdx)css2.hag().fgb()).aaj(SFPaperdollConstants$LayerTypes.LAYER_SHIELD) != null;
    }

    private float aaa(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, SFPhysicalObject sFPhysicalObject, boolean bl, SFGUID sFGUID) {
        switch (sFSkillConstants$HitLocationTypes) {
            case NO_HIT: {
                return 1.0f;
            }
            case HIT_IN_THE_FRONT: {
                if (sFPhysicalObject != null && bl) {
                    this.aab(sFPhysicalObject, SFSpecialEffectConstants.yfr);
                }
                if (this.aab(sFPhysicalObject, sFGUID)) {
                    return 1.4f;
                }
                return 1.0f;
            }
            case HIT_IN_THE_BACK: {
                if (sFPhysicalObject != null && bl) {
                    this.aab(sFPhysicalObject, SFSpecialEffectConstants.yfr);
                }
                return 1.4f;
            }
        }
        nhv.aav(5, nnj, "getDamageModifierWithoutParry() Invalid hitlocationtype provided: " + String.valueOf((Object)sFSkillConstants$HitLocationTypes));
        assert (false);
        return 0.0f;
    }

    private float aaa(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, css css2, boolean bl) {
        boolean bl2;
        assert (css2 != null);
        switch (sFSkillConstants$HitLocationTypes) {
            case NO_HIT: {
                return 0.95f;
            }
            case HIT_IN_THE_FRONT: {
                if (!bl) break;
                this.aab((SFPhysicalObject)css2, SFSpecialEffectConstants.yfr);
                break;
            }
            case HIT_IN_THE_BACK: {
                if (bl) {
                    this.aab((SFPhysicalObject)css2, SFSpecialEffectConstants.yfr);
                }
                return 1.35f;
            }
            default: {
                nhv.aav(5, nnj, "getDamageModifierWithParry() Invalid hitlocationtype provided: " + String.valueOf((Object)sFSkillConstants$HitLocationTypes));
                assert (false);
                return 0.0f;
            }
        }
        float f = 0.0f;
        cdx cdx2 = (cdx)css2.hag().fgb();
        cdi cdi2 = cdx2.aaj(SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
        boolean bl3 = bl2 = cdi2 != null && !css2.hag().fpa();
        if (bl2) {
            this.aab((SFPhysicalObject)css2, SFSpecialEffectConstants.yfm);
            f = SFResourceConstants.adx(cdi2.getResourceType(), this.nnk.hjl);
            f *= qww.acq(cdi2);
        } else {
            int n = this.ayw(this.nnk.hjm);
            if (n > 0) {
                this.aab((SFPhysicalObject)css2, n);
            }
            f = SFResourceConstants.adx(css2.haf().gdu, this.nnk.hjl);
            f *= qww.acq(cdx2.fpf());
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        assert (f < 1.0f) : f;
        float f2 = 1.0f - f;
        return f2;
    }

    private int ayv(int n) {
        switch (n) {
            case 544: {
                return SFSkillConstants.wcb;
            }
            case 528: {
                return SFSkillConstants.wcc;
            }
            case 560: {
                return SFSkillConstants.wcd;
            }
            case 576: {
                return SFSkillConstants.wce;
            }
            case 592: {
                return SFSkillConstants.wcf;
            }
        }
        nhv.aav(5, nnj, "getResistanceSkill() Invalid attributetype provided: " + n);
        assert (false);
        return -1;
    }

    private int ayw(int n) {
        int n2 = dho.bzc(n);
        if (n2 <= 0) {
            nhv.aav(5, nnj, "getSpecialEffectType() WeaponResourceType is invalid for skill '" + kps.dww(n) + "'");
            return -1;
        }
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(n2);
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, nnj, "getSpecialEffectType() WeaponType is invalid for resource '" + ResourceTree.dww(n2) + "'");
            return -1;
        }
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case BOW: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                return SFSpecialEffectConstants.yfn;
            }
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case SIEGE_WEAPON: {
                return SFSpecialEffectConstants.yfo;
            }
            case KNIVES: {
                return SFSpecialEffectConstants.yfp;
            }
            case POLEARM: {
                return SFSpecialEffectConstants.yfq;
            }
        }
        nhv.aav(5, nnj, "getSpecialEffectType() Invalid weapontype provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void aaa(fnp fnp2, SFPhysicalObject sFPhysicalObject, njq njq2) {
        float f;
        float f2;
        float f3;
        int n;
        assert (fnp2 != null);
        assert (sFPhysicalObject != null);
        assert (njq2 != null);
        if (njq2.ska() == null) {
            this.aaa(sFPhysicalObject, fnp2, njq2, 0.0f);
            return;
        }
        float f4 = 0.0f;
        float f5 = 0.0f;
        dmy dmy2 = njq2.dyf(3);
        if (dmy2 != null) {
            n = dmy2.AttributeType;
            if (n <= 0) {
                nhv.aav(5, nnj, "performEffect(Magnitude) MagResistanceAttributeType is invalid for skill '" + kps.dww(fnp2.hjm) + "'");
                return;
            }
            f5 = f3 = this.aaa(sFPhysicalObject, n, true);
            f2 = dmy2.gnw;
            f = dmy2.hbl;
            f4 = this.aaa(fnp2.xsw, f3, f2, f);
        } else {
            dmy2 = njq2.dyf(2);
            if (dmy2 != null) {
                f5 = sFPhysicalObject.gvx().adf(dmy2.AttributeType);
                float f6 = dmy2.gnw;
                f3 = dmy2.hbl;
                f4 = this.aaa(0.0f, 0.0f, f6, f3);
            }
        }
        if ((dmy2 = njq2.dyf(1)) != null && fnp2.EffectDuration > 0.0) {
            n = dmy2.AttributeType;
            if (f5 == 0.0f) {
                f5 = sFPhysicalObject.gvx().adf(n);
            }
            if (n <= 0) {
                nhv.aav(5, nnj, "performEffect() DurResistanceAttributeType is invalid for skill '" + kps.dww(fnp2.hjm) + "'");
                return;
            }
            f5 = f3 = this.aaa(sFPhysicalObject, n, false);
            f2 = dmy2.gnw;
            f = dmy2.hbl;
            float f7 = this.aaa(fnp2.xsw, f3, f2, f);
            fnp2.EffectDuration *= (double)f7;
            if (fnp2.EffectDuration <= 0.0) {
                if (fnp2.lbw()) {
                    this.aaa((foo)fnp2, false, fnp2.TargetObjectGUID);
                }
                return;
            }
        }
        if (kps.adz(njq2.getType(), SFSkillConstants.wdl)) {
            float f8 = sFPhysicalObject.gvx().adf(848);
            f3 = njq2.sjy() * (1.0f + 3.0f * f8) * (f5 / 100.0f);
            if (this.agu(f3)) {
                if (fnp2.lbw()) {
                    this.aaa((foo)fnp2, false, fnp2.TargetObjectGUID);
                }
                return;
            }
        }
        this.aaa(sFPhysicalObject, fnp2, njq2, f4);
    }

    private void aae(SFGUID sFGUID, float f) {
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 1;
        eoc2.AttributeType = 400;
        eoc2.afrx = f;
        this.MessageDelegator.abd(eoc2);
    }

    private void aaf(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID2 = net.bmt(sFGUID);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID2);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(SFPhysicalObject sFPhysicalObject, int n) {
        assert (sFPhysicalObject != null);
        assert (n > 0);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        if (sFPhysicalObject.gdz() == null) {
            nhv.aav(5, nnj, "sendSpecialEffectStartMessage() MeshObject is null for targetobject " + String.valueOf(sFPhysicalObject.getGUID()));
            if (sFPhysicalObject.gvw() == null) {
                nhv.aav(5, nnj, "sendSpecialEffectStartMessage() MeshObjectInfo is null for targetobject " + String.valueOf(sFPhysicalObject.getGUID()));
                return;
            }
            if (sFPhysicalObject.gvw().getPosition() == null) {
                nhv.aav(5, nnj, "sendSpecialEffectStartMessage() MeshObjectInfo.Position is null for targetobject " + String.valueOf(sFPhysicalObject.getGUID()));
                return;
            }
            gsk2.TargetObjectGUID = sFPhysicalObject.gwd();
            gsk2.TargetPosition = sFPhysicalObject.gvw().getPosition();
        } else {
            gsk2.TargetObjectGUID = sFPhysicalObject.gdz().getGUID();
            gsk2.TargetPosition = sFPhysicalObject.gdz().gav();
            afo afo2 = sFPhysicalObject.gvx();
            if (sFPhysicalObject.dpd()) {
                gsk2.targetObjectPvpFlag = SFDarkfallConstants$PvpFlag.red.ordinal();
            } else if (afo2 != null) {
                gsk2.targetObjectPvpFlag = sFPhysicalObject.gvx().adj(11104);
            }
        }
        gsk2.CauseObjectLawful = this.nnk.CauseObjectLawful;
        gsk2.CauseObjectAlignmentSuspicious = this.nnk.CauseObjectAlignmentSuspicious;
        gsk2.CauseObjectRaceAlliance = this.nnk.CauseObjectRaceAlliance;
        gsk2.CauseObjectDuelData = this.nnk.CauseObjectDuelData;
        gsk2.SpecialEffectType = n;
        this.MessageDelegator.abd(gsk2);
    }

    public static float agw(float f) {
        double d = 0.092 * (double)f - 2.348;
        double d2 = 1.0 / (1.0 + Math.exp(-d));
        float f2 = (float)(56.0 * d2);
        return f2;
    }

    private void aaa(erz erz2) {
        this.nnn.aai(erz2.isLawful());
        this.nnn.aaf(erz2.auz());
        this.nnn.aaj(erz2.azj());
        this.nnn.abe(erz2.axs());
        this.nnn.aak(erz2.ayv());
        this.nnn.aab(erz2.bbf());
        this.fej();
    }

    private void aaa(fcm fcm2) {
        if (fcm2.agrp >= 0) {
            this.nnn.aab(SFClanPoliticsTypes.getValueByOrdinal(fcm2.agrp));
        }
        this.fej();
    }

    private void fej() {
        SFObject sFObject;
        boolean bl;
        boolean bl2 = bl = this.nnl ? SFDarkfallAlignmentRules.aac(this.nnn) : SFDarkfallAlignmentRules.aad(this.nnn);
        if (!bl && SFDarkfallAlignmentRules.aae(this.nnn)) {
            this.fel();
            this.fdb();
            return;
        }
        if (!bl) {
            this.fek();
        }
        if ((sFObject = this.apq(this.nnk.TargetObjectGUID)) == null) {
            nhv.acz(nnj, "checkLegality() Null target object, retiring");
            this.fel();
            this.fdb();
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
        njq njq2 = (njq)kps.dxj(this.nnk.hjm);
        if (njq2 == null) {
            nhv.acz(nnj, "checkLegality() ListItem was null, retiring.");
            this.fdb();
            return;
        }
        this.aaa(sFPhysicalObject, njq2);
        this.fdb();
    }

    private void fek() {
        eme eme2 = (eme)this.MessageDelegator.aap(23313, this.getGUID(), this.nnn.adi());
        eme2.afoo = this.nnn.adi();
        eme2.afon = this.nnn.adj();
        eme2.afop = this.nnk.hjo;
        this.MessageDelegator.abd(eme2);
    }

    private void fel() {
        nfl nfl2 = (nfl)caw.dxj(this.nnk.EffectType);
        if (this.nnk.lbw()) {
            this.aaa((foo)this.nnk, false, this.nnk.TargetObjectGUID);
        }
        this.aaf(this.nnk.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(this.nnl ? "Your pvp settings prevent harming this player." : "Your pvp settings prevent helping this player."));
        if (this.nnk.lbw()) {
            this.aaa((foo)this.nnk, false, this.nnk.TargetObjectGUID);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(SFPhysicalObject sFPhysicalObject, njq njq2) {
        Object object;
        Object object2;
        SFVector3 sFVector3;
        aiq aiq2;
        boolean bl;
        if (sFPhysicalObject == null) {
            nhv.acz(nnj, "finishFunctionEffect() TargetObject was null, retiring so we don't crash the server.");
            this.fdb();
            return;
        }
        if (sFPhysicalObject.gvx() == null) {
            nhv.acz(nnj, "finishFunctionEffect() TargetObject AttributeManager was null, retiring so we don't crash the server.");
            this.fdb();
            return;
        }
        nfl nfl2 = (nfl)caw.dxj(this.nnk.EffectType);
        if (bsb.clwx > 0 && (this.nnk.EffectType == bsb.clwx || this.nnk.ahuk == bsb.clwx)) {
            boolean bl2 = bl = this.nnk.EffectType == bsb.clwx;
            if (bl != this.abb(sFPhysicalObject)) {
                this.fdb();
                return;
            }
        }
        if (this.nnk.cmae > 0.0f && this.abb(sFPhysicalObject)) {
            this.nnk.Magnitude *= 1.0f + this.nnk.cmae;
        }
        if (this.nnk.ahuk > 0 && qsz.etp(this.nnk.hjm) && this.abb(sFPhysicalObject)) {
            this.aab(sFPhysicalObject, this.nnk.ahuk, this.nnk.cmaf);
        }
        if (!this.nnk.lbx() && sFPhysicalObject instanceof cux && SFResourceConstants.emt(this.nnk.hjl) && (kps.adz(this.nnk.hjm, SFSkillConstants.wdl) && (njq2.sjx() == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF || njq2.sjx() == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE) || SFSkillConstants.wav > 0 && kps.adz(this.nnk.hjm, SFSkillConstants.wav) || SFSkillConstants.was > 0 && kps.adz(this.nnk.hjm, SFSkillConstants.was)) && (aiq2 = ((cux)sFPhysicalObject).bes()) != null && aiq2.vin() != null && aiq2.vin().wjo() && !aiq2.vin().ana(this.nnk.SourcePosition)) {
            aiq2.vin().amo(this.nnk.SourcePosition);
            this.fdb();
            return;
        }
        if (!this.nnk.lbx() && !rmz.isEmpty() && sFPhysicalObject != null && sFPhysicalObject.gdz() != null && qsz.aam(this.nnk.hjl, this.nnk.hjm, false) && (sFVector3 = rmz.abc(this.nnk.SourcePosition, sFPhysicalObject.gdz().gav())) != null) {
            rmz.aac(this.MessageDelegator, this.nnk.hjk != null ? this.nnk.hjk : this.GUID, sFVector3);
            this.fdb();
            return;
        }
        if (kps.adz(this.nnk.hjm, SFSkillConstants.wdl)) {
            bl = false;
            boolean bl3 = false;
            object2 = null;
            if (this.nnk.lbx()) {
                bl = false;
            } else if (njq2.sjx() == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF) {
                bl = this.aaa(sFPhysicalObject, this.nnk.hjk, this.nnk.hjo);
            } else if (njq2.sjx() == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE) {
                bl = this.aaa(sFPhysicalObject, this.nnk.hjk, this.nnk.hjo);
            }
            if (!bl && !this.nnk.lbx() && sFPhysicalObject instanceof cux && (njq2.sjx() == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF || njq2.sjx() == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE) && (object = ((cux)sFPhysicalObject).bes()) != null && ((aiq)object).vin() != null && ((aiq)object).vin().aad(this.nnk.hjl, this.nnk.SourcePosition)) {
                bl = true;
                bl3 = true;
                object2 = object;
            }
            if (bl) {
                this.nnk.ahvp |= 0x10;
                if (SFResourceConstants.buq(sFPhysicalObject.getResourceType())) {
                    this.nnk.ahvp |= 0x40;
                }
                if (bl3 && object2 != null && ((aiq)object2).vin() != null && ((aiq)object2).vin().aad(this.nnk)) {
                    this.fdb();
                    return;
                }
                this.nnk.TargetObjectGUID = this.nnk.SourceObjectGUID;
                this.MessageDelegator.abd(this.nnk);
                this.fdb();
                return;
            }
        }
        boolean bl4 = bl = (this.nnk.ahvp & 0x40) != 0 && sFPhysicalObject instanceof ctn;
        if (bl) {
            ((ctn)sFPhysicalObject).bww(true);
        }
        try {
            this.aaa(this.nnk, sFPhysicalObject, njq2);
        }
        finally {
            if (bl) {
                ((ctn)sFPhysicalObject).bww(false);
            }
        }
        try {
            if (sFPhysicalObject instanceof ctn && ctn.evy(this.nnk.hjm) && ctn.ezz(sFPhysicalObject.getResourceType())) {
                ((ctn)sFPhysicalObject).xai();
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, nnj, "finishFunctionEffect() the Polymorph cast cancel failed - the hit goes on: " + String.valueOf(runtimeException));
        }
        try {
            if (sFPhysicalObject instanceof ctn && ctn.ezy(this.nnk.hjm) && SFResourceConstants.emt(sFPhysicalObject.getResourceType()) && ((ctn)sFPhysicalObject).xah() > 0) {
                this.aab(145, sFPhysicalObject);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, nnj, "finishFunctionEffect() the Kick interrupt failed - the hit goes on: " + String.valueOf(runtimeException));
        }
        try {
            if (sFPhysicalObject instanceof css && SFResourceConstants.conx > 0 && SFSkillConstants.fdx(this.nnk.hjm) && this.aaa((css)sFPhysicalObject, this.nnk, true)) {
                this.aab(146, sFPhysicalObject);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, nnj, "finishFunctionEffect() the guard break report failed - the hit goes on: " + String.valueOf(runtimeException));
        }
        float f = this.nnk.ahui;
        if (nhd.abw(f, 1.0E-6f)) {
            return;
        }
        if (!SFResourceConstants.bqz(this.nnk.TargetResourceType)) {
            return;
        }
        object2 = new SFVector3(this.nnk.TargetPosition);
        ((SFVector3)object2).subtract(this.nnk.SourcePosition);
        ((SFVector3)object2).normalize();
        if (((SFVector3)object2).isZero()) {
            object2 = new SFVector3(Math.random(), Math.random(), Math.random());
            ((SFVector3)object2).normalize();
        }
        if (f < 0.0f) {
            ((SFVector3)object2).negate();
            f = -f;
        }
        object = (gqs)this.MessageDelegator.aap(4622, this.GUID, net.bpck);
        ((gqs)object).dho = this.nnk.njt;
        ((gqs)object).Direction = object2;
        ((gqs)object).xtt = f;
        this.MessageDelegator.abd((SFMessageBase)object);
        this.fdb();
    }

    private void abd(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID != null && sFGUID != net.boys && sFGUID2 != null && sFGUID2 != net.boys) {
            fcl fcl2 = (fcl)this.MessageDelegator.aap(13886, this.GUID, sFGUID);
            fcl2.avf(true);
            fcl2.nhn = 1;
            fcl2.esz = sFGUID2;
            this.MessageDelegator.abd(fcl2);
        }
    }

    private boolean aaa(csj csj2, fnp fnp2) {
        czn czn2 = csj2.gzk();
        if (czn2 == null) {
            nhv.acz(nnj, "canDamageVillageStone() Null SFPlayerVillageControlPointManager, won't allow damage");
            return false;
        }
        SFPlayerVillageType sFPlayerVillageType = czn2.getVillageType();
        if (sFPlayerVillageType == null) {
            nhv.acz(nnj, "canDamageVillageStone() Null village type, won't allow damage");
            return false;
        }
        if (sFPlayerVillageType.usesControlPlatformCapture()) {
            nhv.acv(nnj, "canDamageVillageStone() Village uses control points, won't allow damage");
            return false;
        }
        if (sFPlayerVillageType == SFPlayerVillageType.LAWLESS_VILLAGE && fnp2.hjm > 0 && SFSkillConstants.vzy > 0 && kps.adz(fnp2.hjm, SFSkillConstants.vzy)) {
            nhv.acv(nnj, "canDamageVillageStone() Lawless village being hit by siege hammer, won't allow damage");
            return false;
        }
        if (sFPlayerVillageType == SFPlayerVillageType.SEA_VILLAGE) {
            if (SFGamelogicInfo.sby().adz(fnp2.hjl, SFResourceConstants.uto)) {
                return true;
            }
            if (SFGamelogicInfo.sby().adz(fnp2.hjl, SFResourceConstants.uwg)) {
                return true;
            }
            nhv.acz(nnj, "canDamageVillageStone() cause resource type was not allowed to damage stone: " + fnp2.hjl);
            return false;
        }
        return true;
    }

    private static void fem() {
        if (nns) {
            return;
        }
        nno = SFResourceConstants.aql("r_Arrow Fire");
        nnp = SFResourceConstants.aql("r_Arrow Ice");
        nnq = SFResourceConstants.aql("r_Arrow Lightning");
        nnr = SFResourceConstants.aql("r_Arrow Acid");
        nns = true;
    }

    private boolean aaa(fnp fnp2) {
        int n;
        if (fnp2.gsl <= 0) {
            return false;
        }
        bxa.fem();
        if (fnp2.EffectType == bsb.mpg) {
            n = nno;
        } else if (fnp2.EffectType == bsb.mpi) {
            n = nnp;
        } else if (fnp2.EffectType == bsb.mph) {
            n = nnq;
        } else if (fnp2.EffectType == bsb.mpf) {
            n = nnr;
        } else {
            return false;
        }
        if (n <= 0) {
            return false;
        }
        cku cku2 = (cku)SFGamelogicInfo.sci().get(fnp2.gsl);
        if (cku2 == null) {
            return false;
        }
        return cku2.getResourceType() == n;
    }

    private boolean abb(SFPhysicalObject sFPhysicalObject) {
        return this.aab(sFPhysicalObject, this.nnk);
    }

    private void aab(int n, SFPhysicalObject sFPhysicalObject) {
        if (this.nnk.hjk == null || !SFGamelogicInfo.sby().adz(this.nnk.hjl, SFResourceConstants.ucs)) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, net.bmt(this.nnk.hjk));
        feg2.rjq = n;
        feg2.agzz = sFPhysicalObject.getResourceType();
        this.MessageDelegator.abd(feg2);
    }

    private void aab(SFPhysicalObject sFPhysicalObject, int n, int n2) {
        Object object;
        int n3;
        int n4;
        String[] stringArray = qsz.clyf;
        int n5 = -1;
        for (int i = 0; i < stringArray.length; ++i) {
            if (caw.arm(stringArray[i]) != n) continue;
            n5 = i;
        }
        if (n5 < 0 || n2 <= 0 || sFPhysicalObject == null) {
            return;
        }
        int[] nArray = new int[n5 + 1];
        int n6 = 0;
        for (int i = 0; i <= n5; ++i) {
            n4 = caw.arm(stringArray[i]);
            if (n4 <= 0) continue;
            nArray[n6++] = n4;
        }
        if (n6 == 0) {
            return;
        }
        if (n6 < nArray.length) {
            int[] nArray2 = new int[n6];
            System.arraycopy(nArray, 0, nArray2, 0, n6);
            nArray = nArray2;
        }
        if (sFPhysicalObject.gvz() == null || sFPhysicalObject.gvz().ans() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        n4 = sFPhysicalObject.gvz().ans().aaa(nArray, n2, arrayList, true);
        if (n4 <= 0 || arrayList.isEmpty()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (n3 = 0; n3 < arrayList.size(); ++n3) {
            if (n3 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(caw.dww((Integer)arrayList.get(n3)));
        }
        n3 = this.nnk.hjk != null && this.nnk.hjk.equals(this.nnk.TargetObjectGUID) ? 1 : 0;
        String string = null;
        if (sFPhysicalObject instanceof cux && ((cux)sFPhysicalObject).bes() != null) {
            object = ((cux)sFPhysicalObject).bes();
            string = ((aiq)object).awb();
            ((aiq)object).aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmd(n3 != 0 ? "NOTIFICATION_PVE_MASTERY_PURIFIED_SELF" : "NOTIFICATION_PVE_MASTERY_PURIFIED_YOU", new nlg[]{new nly(stringBuilder.toString())}));
        }
        if (n3 == 0 && this.nnk.hjk != null) {
            object = (feg)this.MessageDelegator.aap(16645, this.GUID, net.bmt(this.nnk.hjk));
            ((feg)object).rjq = 109;
            ((feg)object).agzy = stringBuilder.toString();
            ((feg)object).dqb = string;
            ((feg)object).agzz = n4;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
    }
}

