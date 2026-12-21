// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.structure.SFBuildingStructure;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFDarkfallAlignmentRules {
    public static final boolean ajn = false;
    public static final boolean ajo = true;
    public static final boolean ajp = true;
    public static final boolean ajq = false;
    public static final double ajr = 60.0;

    public static PlayerPartyAlignmentCheckResult aaa(boolean bl, boolean bl2) {
        if (!bl && bl2) {
            return PlayerPartyAlignmentCheckResult.LAWFUL_PLAYER_IN_LAWLESS_PARTY;
        }
        if (bl && !bl2) {
            return PlayerPartyAlignmentCheckResult.LAWLESS_PLAYER_IN_LAWFUL_PARTY;
        }
        return PlayerPartyAlignmentCheckResult.OK;
    }

    public static boolean aaa(adi adi2) {
        if (adi2.adq()) {
            return false;
        }
        switch (adc.ajs[adi2.adp().ordinal()]) {
            case 1: {
                return SFDarkfallAlignmentRules.aad(adi2);
            }
            case 2: {
                return SFDarkfallAlignmentRules.aam(adi2);
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                return SFDarkfallAlignmentRules.aab(adi2);
            }
        }
        nhv.acz((String)"SFDarkfallAlignmentRules", (String)("isActionLegal: UNHANDLED TYPE " + String.valueOf(adi2.adp())));
        return false;
    }

    public static boolean aab(boolean bl, boolean bl2) {
        if (!bl) {
            return false;
        }
        return !bl2;
    }

    public static boolean aaz(boolean bl, boolean bl2) {
        if (!bl) {
            return false;
        }
        return !bl2;
    }

    public static boolean aaa(SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2) {
        if (!bl) {
            return false;
        }
        if (bl2) {
            return false;
        }
        return !sFRaceAlliance.isAlliedToRaceAlliance(sFRaceAlliance2);
    }

    public static boolean aab(SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2) {
        if (!bl) {
            return false;
        }
        if (bl2) {
            return false;
        }
        return sFRaceAlliance.isAlliedToRaceAlliance(sFRaceAlliance2);
    }

    public static boolean aaa(SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2, int n) {
        if (!SFDarkfallAlignmentRules.aaa(sFRaceAlliance, sFRaceAlliance2, bl, bl2)) {
            return false;
        }
        if (n < 0) {
            return true;
        }
        if (sFRaceAlliance2 == null || sFRaceAlliance2 == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        return sFRaceAlliance2.ordinal() == n;
    }

    public static boolean aab(SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2, int n) {
        if (n >= 0) {
            return false;
        }
        return SFDarkfallAlignmentRules.aab(sFRaceAlliance, sFRaceAlliance2, bl, bl2);
    }

    public static boolean aaa(boolean bl, boolean bl2, int n, SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl3, boolean bl4) {
        if (bl) {
            return bl2 ? SFDarkfallAlignmentRules.aaa(sFRaceAlliance, sFRaceAlliance2, bl3, bl4, n) : SFDarkfallAlignmentRules.aaa(sFRaceAlliance, sFRaceAlliance2, bl3, bl4);
        }
        return bl2 ? SFDarkfallAlignmentRules.aab(sFRaceAlliance, sFRaceAlliance2, bl3, bl4, n) : SFDarkfallAlignmentRules.aab(sFRaceAlliance, sFRaceAlliance2, bl3, bl4);
    }

    public static boolean aac(int n, int n2) {
        int n3 = SFDarkfallConstants.aar((int)n);
        int n4 = SFDarkfallConstants.aar((int)n2);
        return SFDarkfallAlignmentRules.aad(n3, n4);
    }

    public static boolean aad(int n, int n2) {
        return true;
    }

    public static boolean aaa(boolean bl, boolean bl2, boolean bl3, int n, int n2, SFGamelogicInfo.TileRating tileRating, SFGUID sFGUID, SFGUID sFGUID2) {
        return SFDarkfallAlignmentRules.aab(bl, bl2, bl3, n, n2, tileRating, sFGUID, sFGUID2);
    }

    public static boolean aab(boolean bl, boolean bl2, boolean bl3, int n, int n2, SFGamelogicInfo.TileRating tileRating, SFGUID sFGUID, SFGUID sFGUID2) {
        if (!bl2) {
            return true;
        }
        if (bl3) {
            return true;
        }
        if (tileRating.isBlueZone()) {
            return false;
        }
        if (!bl) {
            return true;
        }
        if (!SFDarkfallAlignmentRules.aac(n, n2)) {
            return true;
        }
        return sFGUID != null && sFGUID.equals((Object)sFGUID2);
    }

    public static boolean aaa(boolean bl, int n, SFDarkfallConstants.PvpFlag pvpFlag) {
        if (n < 0) {
            return false;
        }
        return !pvpFlag.isLawless();
    }

    public static boolean aad(SFDarkfallConstants.PvpFlag pvpFlag) {
        return !pvpFlag.isLawless();
    }

    public static boolean eka(int n) {
        return SFDarkfallAlignmentRules.aad(SFDarkfallConstants.PvpFlag.getFlag((int)n));
    }

    public static boolean aba(boolean bl, boolean bl2) {
        return !bl || bl2;
    }

    public static boolean aab(adi adi2) {
        if (SFDarkfallAlignmentRules.aba(adi2.adc(), adi2.adx())) {
            return true;
        }
        if (!SFDarkfallAlignmentRules.aac(adi2.adb(), adi2.add())) {
            return true;
        }
        if (adi2.aec() && adi2.aed() && !SFDarkfallAlignmentRules.aad(adi2.aea())) {
            return true;
        }
        if (adi2.ado()) {
            return true;
        }
        return adi2.adm();
    }

    private static boolean aad(azk azk2) {
        return azk2 != null && azk2.wnb();
    }

    public static boolean aaa(int n, SFGamelogicInfo.TileRating tileRating) {
        if (n < 0) {
            return false;
        }
        if (tileRating == null || !tileRating.isLawless()) {
            return false;
        }
        return SFGamelogicInfo.TileRating.valueByOrdinal((int)n).isLawless();
    }

    public static boolean aab(int n, SFGamelogicInfo.TileRating tileRating) {
        return SFDarkfallAlignmentRules.aaa(n, tileRating);
    }

    public static boolean aac(adi adi2) {
        if (!adi2.adc() || adi2.adx()) {
            return true;
        }
        if (!SFDarkfallAlignmentRules.aac(adi2.adb(), adi2.add())) {
            return true;
        }
        return !adi2.adf().isBlueZone() && adi2.aec() && adi2.aed();
    }

    public static boolean aam(adi adi2) {
        if (SFDarkfallAlignmentRules.aan(adi2)) {
            return false;
        }
        return SFDarkfallAlignmentRules.aac(adi2);
    }

    public static boolean aan(adi adi2) {
        if (adi2.adp() != SFAlignmentInteractionType.GANK_SKILL_USE) {
            return false;
        }
        if (!adi2.adc() || adi2.adx()) {
            return false;
        }
        if (!SFDarkfallAlignmentRules.aac(adi2.adb(), adi2.add())) {
            return false;
        }
        return adi2.aec() && SFDarkfallAlignmentRules.aad(adi2.aea());
    }

    public static boolean aad(adi adi2) {
        if (adi2.adf().isLawless() && adi2.ady().isLawless()) {
            return true;
        }
        if (!adi2.adc() || adi2.adx()) {
            return false;
        }
        if (!SFDarkfallAlignmentRules.aac(adi2.adb(), adi2.add())) {
            return false;
        }
        return adi2.adf().isBlueZone() || !adi2.aec() || !adi2.aee();
    }

    public static boolean aac(boolean bl, boolean bl2) {
        if (!bl) {
            return true;
        }
        return !bl2;
    }

    public static boolean aae(adi adi2) {
        switch (adc.ajs[adi2.adp().ordinal()]) {
            case 8: 
            case 10: 
            case 11: 
            case 12: {
                return false;
            }
        }
        if (SFDarkfallAlignmentRules.aan(adi2)) {
            return true;
        }
        return adi2.ada();
    }

    public static boolean enq(int n) {
        return SFDarkfallAlignmentRules.eka(n);
    }

    public static boolean aaa(int n, int n2, boolean bl) {
        return SFDarkfallAlignmentRules.enq(n);
    }

    public static boolean aaa(SFClanPoliticsTypes sFClanPoliticsTypes) {
        switch (adc.ajt[sFClanPoliticsTypes.ordinal()]) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    public static boolean aaa(SFClanPoliticsTypes sFClanPoliticsTypes, SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2) {
        switch (adc.ajt[sFClanPoliticsTypes.ordinal()]) {
            case 1: 
            case 2: {
                if (bl != bl2) {
                    return false;
                }
                if (!bl) {
                    return true;
                }
                return sFRaceAlliance.isAlliedToRaceAlliance(sFRaceAlliance2);
            }
        }
        return true;
    }

    public static boolean aaa(SFRaceAlliance sFRaceAlliance, int n, boolean bl, boolean bl2, int n2) {
        Object object;
        if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        if (!bl) {
            return false;
        }
        if (bl2 && !(object = SFGamelogicInfo.sby()).adz(n2, SFResourceConstants.urw)) {
            return false;
        }
        object = SFRaceAlliance.getRaceAllianceFromRaceType(n);
        return ((SFRaceAlliance)((Object)object)).isAlliedToRaceAlliance(sFRaceAlliance);
    }

    public static int aaj(int n) {
        return SFDarkfallAlignmentRules.aaa(n, null);
    }

    public static int aaa(int n, SFBuildingStructure.OperationSubType operationSubType) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.adz(n, SFResourceConstants.uzo)) {
            return SFGamelogicInfo.sdx().getUseBankAlignmentRequirement();
        }
        if (n == SFResourceConstants.uzp) {
            return SFGamelogicInfo.sdx().getUseMarketAlignmentRequirement();
        }
        if (SFResourceConstants.bvl((int)n)) {
            if (operationSubType == SFBuildingStructure.OperationSubType.OPEN_GATE) {
                return SFGamelogicInfo.sdx().getOpenGateAlignmentRequirement();
            }
            return SFGamelogicInfo.sdx().getCloseGateAlignmentRequirement();
        }
        if (sFListItemTree.adz(n, SFResourceConstants.vaf) && operationSubType == SFBuildingStructure.OperationSubType.ADD_ADDON) {
            return SFGamelogicInfo.sdx().getPlaceObeliskAlignmentRequirement();
        }
        nhv.acz((String)"SFDarkfallAlignmentRules", (String)("getAlignmentRequirementToUseCityStructure: No rule defined for resource " + sFListItemTree.dww(n)));
        return -1;
    }

    public static int acp() {
        return SFGamelogicInfo.sdx().getBindToBindStoneAlignmentRequirement();
    }

    public static boolean aaa(dtx dtx2) {
        dty dty2 = dtx2.jnz();
        if (dty2 == null) {
            return false;
        }
        if (!dty2.isLawful()) {
            return false;
        }
        if (dty2.ayv()) {
            return false;
        }
        return dty2.bbc() != SFRaceAlliance.UNKNOWN;
    }
}

