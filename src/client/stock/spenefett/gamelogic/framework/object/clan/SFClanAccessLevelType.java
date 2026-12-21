// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

import java.util.EnumSet;
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.gamelogic.framework.object.clan.SFClanBoardMetaAccessLevel;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;

public final class SFClanAccessLevelType
extends Enum {
    public static final /* enum */ SFClanAccessLevelType NoMember = new SFClanAccessLevelType("NoMember", 0);
    public static final /* enum */ SFClanAccessLevelType Recruit = new SFClanAccessLevelType("Recruit", 1);
    public static final /* enum */ SFClanAccessLevelType Private = new SFClanAccessLevelType("Private", 2);
    public static final /* enum */ SFClanAccessLevelType Corporal = new SFClanAccessLevelType("Corporal", 3);
    public static final /* enum */ SFClanAccessLevelType Sergeant = new SFClanAccessLevelType("Sergeant", 4);
    public static final /* enum */ SFClanAccessLevelType Lieutenant = new SFClanAccessLevelType("Lieutenant", 5);
    public static final /* enum */ SFClanAccessLevelType Captain = new SFClanAccessLevelType("Captain", 6);
    public static final /* enum */ SFClanAccessLevelType Major = new SFClanAccessLevelType("Major", 7);
    public static final /* enum */ SFClanAccessLevelType Colonel = new SFClanAccessLevelType("Colonel", 8);
    public static final /* enum */ SFClanAccessLevelType General = new SFClanAccessLevelType("General", 9);
    public static final /* enum */ SFClanAccessLevelType SupremeGeneral = new SFClanAccessLevelType("SupremeGeneral", 10);
    public static final SFClanAccessLevelType[] Values;
    private static final /* synthetic */ SFClanAccessLevelType[] lgf;

    public static SFClanAccessLevelType[] values() {
        return (SFClanAccessLevelType[])lgf.clone();
    }

    public static SFClanAccessLevelType valueOf(String string) {
        return Enum.valueOf(SFClanAccessLevelType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanAccessLevelType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFClanAccessLevelType getAccessFromName(String string) {
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.values()) {
            if (!sFClanAccessLevelType.getAccessLevelName().equals(string)) continue;
            return sFClanAccessLevelType;
        }
        return NoMember;
    }

    public String getAccessLevelName() {
        switch (this.ordinal()) {
            case 6: {
                return "Captain";
            }
            case 8: {
                return "Colonel";
            }
            case 3: {
                return "Corporal";
            }
            case 9: {
                return "General";
            }
            case 5: {
                return "Lieutenant";
            }
            case 7: {
                return "Major";
            }
            case 0: {
                return "No Member";
            }
            case 2: {
                return "Private";
            }
            case 1: {
                return "Recruit";
            }
            case 4: {
                return "Sergeant";
            }
            case 10: {
                return "Supreme General";
            }
        }
        return "No Member";
    }

    public static final nmc getClanAccessLevelTypeFromType(int n) {
        if (!SFClanAccessLevelType.isValidOrdinal(n)) {
            return new nmc("No Member");
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n);
        return new nmc(sFClanAccessLevelType.getAccessLevelName());
    }

    public static final SFClanAccessLevelType getClanAccessLevelTypeFromString(String string) {
        if (string == null) {
            return null;
        }
        try {
            return SFClanAccessLevelType.valueOf(string);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public nmc getAccessLevelNameUtterance() {
        return new nmc(this.getAccessLevelName());
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFClanAccessLevelType.getValueCount();
    }

    public static final SFClanAccessLevelType getValueByOrdinal(int n) {
        if (n < 0 || n >= SFClanAccessLevelType.getValueCount()) {
            return NoMember;
        }
        return Values[n];
    }

    public boolean canPlaceSiegeStone() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().ordinal();
    }

    public boolean canManageBindedPlayers() {
        return this.ordinal() == SFClanAccessLevelType.getRequiredRangToManageBindedPlayers().ordinal();
    }

    public boolean canSeeAdministratorsSection() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeAdministratorsSection().ordinal();
    }

    public boolean canSeeClanControls() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeClanControls().ordinal();
    }

    public boolean canSeeClanControlsBannedPlayers() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeBannedPlayers().ordinal();
    }

    public boolean canRemoveBannedPlayer() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToPerformBannedPlayersOperation().ordinal();
    }

    public boolean canSeeMotto() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeMotto().ordinal();
    }

    public boolean canEditMotto() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToEditMotto().ordinal();
    }

    public boolean canSeeMembers() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeMembers().ordinal();
    }

    public boolean canPerformMemberOperation() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToPerformMemberOperation().ordinal();
    }

    public boolean canSeeRanks() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeRanks().ordinal();
    }

    public boolean canChangeRank() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToChangeRanks().ordinal();
    }

    public boolean canSeePolitics() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeePolitics().ordinal();
    }

    public boolean canPerformPoliticsOperation() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToChangePolitics().ordinal();
    }

    public boolean canSeeRecruits() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeRecruits().ordinal();
    }

    public boolean canHandleRecruits() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToHandleRecruits().ordinal();
    }

    public boolean canSeeClanVault() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeClanVault().ordinal();
    }

    public boolean canSeeConfiguration() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeConfiguration().ordinal();
    }

    public boolean canChangeConfiguration() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToChangeConfiguration().ordinal();
    }

    public boolean canSeeInformationSection() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeInformationSection().ordinal();
    }

    public boolean canSeeCharter() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeCharter().ordinal();
    }

    public boolean canEditCharter() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToEditCharter().ordinal();
    }

    public boolean canSeeDiplomacy() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeDiplomacy().ordinal();
    }

    public boolean canSeeKillOnSight() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeKillOnSight().ordinal();
    }

    public boolean canPerformKillOnSightOperation() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToChangeKillOnSight().ordinal();
    }

    public boolean canSeeGuardPolicy() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeGuardPolicy().ordinal();
    }

    public boolean canChangeBankPolicy() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToChangeBankPolicy().ordinal();
    }

    public boolean canSeeOverview() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeOverview().ordinal();
    }

    public boolean canSeeHoldings() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeHoldings().ordinal();
    }

    public boolean canSeeControlPoints() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeControlPoints().ordinal();
    }

    public boolean canSeeMayors() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeMayors().ordinal();
    }

    public boolean canSeeCityBuildings() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeBuildings().ordinal();
    }

    public boolean canSeeCityPopulation() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeCityPopulation().ordinal();
    }

    public boolean canChangeMayors() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToChangeMayors().ordinal();
    }

    public boolean canSeeRostersSection() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeRostersSection().ordinal();
    }

    public boolean canSeeRoster() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeRoster().ordinal();
    }

    public boolean canSeeFighting() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeFighting().ordinal();
    }

    public boolean canSeeGanking() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeGanking().ordinal();
    }

    public boolean canSeeSupport() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeSupport().ordinal();
    }

    public boolean canSeeNewsReel() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeNewsReel().ordinal();
    }

    public boolean canSeeOptions() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeOptions().ordinal();
    }

    public boolean canLeaveFromClan() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToLeaveFromClan().ordinal();
    }

    public boolean canSeeClanEmpire() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeClanEmpire().ordinal();
    }

    public boolean canSeeCities() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeCities().ordinal();
    }

    public boolean canSeeStructures() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeStructures().ordinal();
    }

    public boolean canSeeStructuresDetails() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeStructuresDetails().ordinal();
    }

    public static final SFClanAccessLevelType getRequiredRangToManageBindedPlayers() {
        return SupremeGeneral;
    }

    public static final SFClanAccessLevelType getRequiredRankToPlaceSiegeStone() {
        return Colonel;
    }

    public static final SFClanAccessLevelType getPublicAccessLevel() {
        return NoMember;
    }

    public static final SFClanAccessLevelType getRequiredRankToPerformMemberOperation() {
        return Lieutenant;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeAdministratorsSection() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeClanControls() {
        return Major;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeBannedPlayers() {
        return Corporal;
    }

    public static final SFClanAccessLevelType getRequiredRankToPerformBannedPlayersOperation() {
        return Major;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeMotto() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToEditMotto() {
        return Major;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeMembers() {
        return NoMember;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeRanks() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToChangeRanks() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeePolitics() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToChangePolitics() {
        return General;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeRecruits() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToHandleRecruits() {
        return Major;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeClanVault() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToSeeConfiguration() {
        return Captain;
    }

    public static final SFClanAccessLevelType getRequiredRankToChangeConfiguration() {
        return SupremeGeneral;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeInformationSection() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeCharter() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToEditCharter() {
        return Corporal;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeDiplomacy() {
        return Private;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeKillOnSight() {
        return Sergeant;
    }

    public static SFClanAccessLevelType getRequiredRankToChangeKillOnSight() {
        return Sergeant;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeBankPolicy() {
        return Major;
    }

    public static SFClanAccessLevelType getRequiredRankToChangeBankPolicy() {
        return Major;
    }

    public boolean canSeeBankPolicy() {
        return this.ordinal() >= SFClanAccessLevelType.getRequiredRankToSeeBankPolicy().ordinal();
    }

    public static SFClanAccessLevelType getRequiredRankToSeeGuardPolicy() {
        return Major;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeOverview() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeHoldings() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeFortresses() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeFortresDetails() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeControlPoints() {
        return Recruit;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeMayors() {
        return Sergeant;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeBuildings() {
        return Sergeant;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeCityPopulation() {
        return Major;
    }

    public static SFClanAccessLevelType getRequiredRankToChangeMayors() {
        return Colonel;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeRostersSection() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeRoster() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeFighting() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeGanking() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeSupport() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeAdditionalMemberStats() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeNewsReel() {
        return Recruit;
    }

    public static SFClanAccessLevelType getRequiredRankToPersonalSection() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToBrowseClans() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeOptions() {
        return Recruit;
    }

    public static SFClanAccessLevelType getRequiredRankToLeaveFromClan() {
        return Recruit;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeRecruitment() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToApplyToClan() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeBoardsSection() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeePublicBoard() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeePrivateBoard() {
        return Recruit;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeOfficerBoard() {
        return SFClanAccessLevelType.getRequiredRankForOfficer();
    }

    public static SFClanAccessLevelType getRequiredRankToSeeStatisticsSection() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeClanEmpire() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeChallenges() {
        return NoMember;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeChallengesDetails() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeCities() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeCitiesDetails() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeStructures() {
        return Captain;
    }

    public static SFClanAccessLevelType getRequiredRankToSeeStructuresDetails() {
        return Captain;
    }

    public SFClanClearanceLevel getClearanceLevelForRank() {
        int n = this.ordinal();
        if (n <= Recruit.ordinal()) {
            return SFClanClearanceLevel.UNRESTRICTED;
        }
        if (n <= Private.ordinal()) {
            return SFClanClearanceLevel.Restricted;
        }
        if (n <= Lieutenant.ordinal()) {
            return SFClanClearanceLevel.Confidential;
        }
        if (n <= Colonel.ordinal()) {
            return SFClanClearanceLevel.Secret;
        }
        if (n <= SupremeGeneral.ordinal()) {
            return SFClanClearanceLevel.TopSecret;
        }
        return null;
    }

    public boolean canSeeBuildingCategory(SFCityElementCategory sFCityElementCategory) {
        int n = this.ordinal();
        switch (sFCityElementCategory) {
            case CATEGORY_CANNONS: 
            case CATEGORY_TOWERS: 
            case CATEGORY_WALLS: {
                return n >= Captain.ordinal();
            }
            case CATEGORY_NONE: {
                break;
            }
            default: {
                return n >= Recruit.ordinal();
            }
        }
        return false;
    }

    public static String getClanVaultAccess(SFClanAccessLevelType sFClanAccessLevelType) {
        if (sFClanAccessLevelType.hasFullAccessToClanVault() || sFClanAccessLevelType.canPerformInventoryOperations()) {
            return "Full Access";
        }
        if (sFClanAccessLevelType.canSeeInventoryContent()) {
            return "View & Deposit";
        }
        if (sFClanAccessLevelType.canDepositOnly()) {
            return "Deposit only";
        }
        return "None";
    }

    public boolean canPerformMemberOperation(EnumSet enumSet, SFClanMemberOperations sFClanMemberOperations, SFClanAccessLevelType sFClanAccessLevelType, boolean bl, SFClanAccessLevelType sFClanAccessLevelType2) {
        int n = this.ordinal();
        int n2 = sFClanAccessLevelType.ordinal();
        int n3 = sFClanAccessLevelType2.ordinal();
        boolean bl2 = n > n2 || this == SFClanAccessLevelType.getHigherAccessLevelRank();
        boolean bl3 = n3 < n;
        switch (sFClanMemberOperations) {
            case MemberBan: 
            case MemberUnban: 
            case MemberKick: {
                return bl2 && enumSet.contains((Object)SFClanRole.PERSONNEL_MANAGER) && !bl;
            }
            case MemberSetAccessLevel: {
                if (n >= SFClanAccessLevelType.getRequiredRankToChangeRanks().ordinal() && bl3 && bl2 || n >= SFClanAccessLevelType.getRequiredRankToChangeRanks().ordinal() && bl3 && bl) {
                    return true;
                }
                return n == SFClanAccessLevelType.getHigherRank();
            }
            case MemberLeave: {
                return bl;
            }
        }
        assert (false) : "Update operations " + String.valueOf((Object)sFClanMemberOperations);
        return false;
    }

    public boolean canPerformInventoryOperations() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getRequiredRankForInventoryOperations();
    }

    public boolean canSeeInventoryContent() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getRequiredRankToSeeInventoryContent();
    }

    public boolean canSeeCaptainInventoryContent() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getRequiredRankToSeeCaptainContent();
    }

    public boolean canDepositOnly() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getRequiredRankToDeposit();
    }

    public static SFClanAccessLevelType getRequiredRankForOfficer() {
        return Lieutenant;
    }

    public static final int getRequiredRankForAccessToClanVault() {
        return Private.ordinal();
    }

    public static final int getRequiredRankForAccessToCaptainVault() {
        return Captain.ordinal();
    }

    public static final int getRequiredRankForInventoryOperations() {
        return Captain.ordinal();
    }

    public static final int getRequiredRankForClanBankInventoryOperations() {
        return Private.ordinal();
    }

    public static final int getRequiredRankToSeeInventoryContent() {
        return Private.ordinal();
    }

    public static final int getRequiredRankToSeeCaptainContent() {
        return Captain.ordinal();
    }

    public static final SFClanAccessLevelType getRequiredClanAccessToSeeInventoryContent() {
        return SFClanAccessLevelType.getValueByOrdinal(SFClanAccessLevelType.getRequiredRankToSeeInventoryContent());
    }

    public static final int getRequiredRankToDeposit() {
        return Private.ordinal();
    }

    public boolean hasAccessToClanVault() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getRequiredRankForAccessToClanVault();
    }

    public boolean hasAccessToBasicClanVault() {
        int n = this.ordinal();
        return n >= Recruit.ordinal();
    }

    public boolean hasAccessToCaptainVault() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getRequiredRankForAccessToCaptainVault();
    }

    public boolean hasFullAccessToClanVault() {
        int n = this.ordinal();
        return n >= SFClanAccessLevelType.getHigherRank();
    }

    public SFClanBoardMetaAccessLevel toBoardMetaAccessLevel() {
        return SFClanAccessLevelType.toBoardMetaAccessLevel(this);
    }

    public static SFClanBoardMetaAccessLevel toBoardMetaAccessLevel(SFClanAccessLevelType sFClanAccessLevelType) {
        int n = sFClanAccessLevelType.ordinal();
        assert (n >= Recruit.ordinal());
        if (n < Lieutenant.ordinal()) {
            return SFClanBoardMetaAccessLevel.Junior;
        }
        if (n < General.ordinal()) {
            return SFClanBoardMetaAccessLevel.Senior;
        }
        return SFClanBoardMetaAccessLevel.Management;
    }

    public static SFClanAccessLevelType getHigherAccessLevelRank() {
        return SupremeGeneral;
    }

    public static int getHigherRank() {
        return SupremeGeneral.ordinal();
    }

    public static int getHighestRankForTrialAccount() {
        return Lieutenant.ordinal();
    }

    public String toString() {
        return super.toString();
    }

    public nmc getUtteranceTranslatedString() {
        return new nmc(this.toString());
    }

    private static /* synthetic */ SFClanAccessLevelType[] efx() {
        return new SFClanAccessLevelType[]{NoMember, Recruit, Private, Corporal, Sergeant, Lieutenant, Captain, Major, Colonel, General, SupremeGeneral};
    }

    static {
        lgf = SFClanAccessLevelType.efx();
        Values = (SFClanAccessLevelType[])SFClanAccessLevelType.class.getEnumConstants();
    }
}

