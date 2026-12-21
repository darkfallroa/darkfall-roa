// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist;

import spenefett.util.SFGUID;

public final class SFPersistenceStorableCategory
extends Enum {
    public static final /* enum */ SFPersistenceStorableCategory PERSISTENT_SESSION_OBJECT = new SFPersistenceStorableCategory("PERSISTENT_SESSION_OBJECT", 0);
    public static final /* enum */ SFPersistenceStorableCategory CLAN_COMPONENT = new SFPersistenceStorableCategory("CLAN_COMPONENT", 1);
    public static final /* enum */ SFPersistenceStorableCategory ALLIANCE = new SFPersistenceStorableCategory("ALLIANCE", 2);
    public static final /* enum */ SFPersistenceStorableCategory CLAN = new SFPersistenceStorableCategory("CLAN", 3);
    public static final /* enum */ SFPersistenceStorableCategory CITY = new SFPersistenceStorableCategory("CITY", 4);
    public static final /* enum */ SFPersistenceStorableCategory CHARACTER = new SFPersistenceStorableCategory("CHARACTER", 5);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CHARACTER_BACKPACK = new SFPersistenceStorableCategory("REMOTE_CHARACTER_BACKPACK", 6);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CHARACTER_BANK = new SFPersistenceStorableCategory("REMOTE_CHARACTER_BANK", 7);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CHARACTER_BANK2 = new SFPersistenceStorableCategory("REMOTE_CHARACTER_BANK2", 8);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CLANVAULT = new SFPersistenceStorableCategory("REMOTE_CLANVAULT", 9);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CLANVAULT2 = new SFPersistenceStorableCategory("REMOTE_CLANVAULT2", 10);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CLANVAULT3 = new SFPersistenceStorableCategory("REMOTE_CLANVAULT3", 11);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CLANVAULT4 = new SFPersistenceStorableCategory("REMOTE_CLANVAULT4", 12);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CLANVAULT5 = new SFPersistenceStorableCategory("REMOTE_CLANVAULT5", 13);
    public static final /* enum */ SFPersistenceStorableCategory SPAWNABLE = new SFPersistenceStorableCategory("SPAWNABLE", 14);
    public static final /* enum */ SFPersistenceStorableCategory REIMBURSED = new SFPersistenceStorableCategory("REIMBURSED", 15);
    public static final /* enum */ SFPersistenceStorableCategory TITLES = new SFPersistenceStorableCategory("TITLES", 16);
    public static final /* enum */ SFPersistenceStorableCategory SKILL_EXTENSIONS = new SFPersistenceStorableCategory("SKILL_EXTENSIONS", 17);
    public static final /* enum */ SFPersistenceStorableCategory PLAYER_VILLAGE = new SFPersistenceStorableCategory("PLAYER_VILLAGE", 18);
    public static final /* enum */ SFPersistenceStorableCategory FORTRESS = new SFPersistenceStorableCategory("FORTRESS", 19);
    public static final /* enum */ SFPersistenceStorableCategory LOCAL_STORAGE = new SFPersistenceStorableCategory("LOCAL_STORAGE", 20);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_LOCAL_STORAGE = new SFPersistenceStorableCategory("REMOTE_LOCAL_STORAGE", 21);
    public static final /* enum */ SFPersistenceStorableCategory CLAN_CONQUEST = new SFPersistenceStorableCategory("CLAN_CONQUEST", 22);
    public static final /* enum */ SFPersistenceStorableCategory OBELISK = new SFPersistenceStorableCategory("OBELISK", 23);
    public static final int SpawnableIdentifierMount = 1;
    public static final int SpawnableIdentifierShip = 2;
    public static final int SpawnableIdentifierWarhulk = 3;
    public static final SFPersistenceStorableCategory[] VALUES;
    private static final /* synthetic */ SFPersistenceStorableCategory[] ffp;

    public static SFPersistenceStorableCategory[] values() {
        return (SFPersistenceStorableCategory[])ffp.clone();
    }

    public static SFPersistenceStorableCategory valueOf(String string) {
        return Enum.valueOf(SFPersistenceStorableCategory.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceStorableCategory() {
        void var2_-1;
        void var1_-1;
    }

    public final SFGUID getPersistenceGUID(int n) {
        return this.getPersistenceGUID(n, 0);
    }

    public final SFGUID getPersistenceGUID(int n, int n2) {
        assert (n >= 0);
        assert (n2 >= 0);
        return new SFGUID(this.persistenceID(), n, n2);
    }

    public final SFGUID getPersistenceGUIDRangeBegin() {
        return new SFGUID(this.persistenceID(), this.objectSpaceRangeBegin(), 0);
    }

    public final SFGUID getPersistenceGUIDRangeEnd() {
        return new SFGUID(this.persistenceID(), this.objectSpaceRangeEnd(), 0);
    }

    public final SFGUID getPersistenceGUIDRangeBegin(int n) {
        assert (n >= 0);
        return new SFGUID(this.persistenceID(), n, 0);
    }

    public final SFGUID getPersistenceGUIDRangeEnd(int n) {
        assert (n >= 0);
        return new SFGUID(this.persistenceID(), n + 1, 0);
    }

    public final int persistenceID() {
        return SFPersistenceStorableCategory.aab(this);
    }

    public final int objectSpaceRangeBegin() {
        return SFPersistenceStorableCategory.aac(this);
    }

    public final int objectSpaceRangeEnd() {
        return SFPersistenceStorableCategory.aad(this);
    }

    public static final boolean isValidPersistenceGUID(SFGUID sFGUID, SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        SFPersistenceStorableCategory sFPersistenceStorableCategory2 = SFPersistenceStorableCategory.aiu(sFGUID.getNodeID());
        if (sFPersistenceStorableCategory2 != sFPersistenceStorableCategory) {
            nhv.aav(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: NodeID " + sFGUID.getNodeID() + " doesn't belong to category " + String.valueOf((Object)sFPersistenceStorableCategory));
            return false;
        }
        if (sFGUID.getObjectSpaceGUID() < SFPersistenceStorableCategory.aac(sFPersistenceStorableCategory2) || sFGUID.getObjectSpaceGUID() >= SFPersistenceStorableCategory.aad(sFPersistenceStorableCategory2)) {
            nhv.aav(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: ObjectSpaceID " + sFGUID.getNodeID() + " isn't within range for " + String.valueOf((Object)sFPersistenceStorableCategory2));
            return false;
        }
        return true;
    }

    public static final boolean isValidPersistenceGUID(SFGUID sFGUID) {
        SFPersistenceStorableCategory sFPersistenceStorableCategory = SFPersistenceStorableCategory.aiu(sFGUID.getNodeID());
        if (sFPersistenceStorableCategory == null) {
            nhv.aav(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: NodeID " + sFGUID.getNodeID() + " doesn't belong to a category");
            return false;
        }
        if (sFGUID.getObjectSpaceGUID() < SFPersistenceStorableCategory.aac(sFPersistenceStorableCategory) || sFGUID.getObjectSpaceGUID() >= SFPersistenceStorableCategory.aad(sFPersistenceStorableCategory)) {
            nhv.aav(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: ObjectSpaceID " + sFGUID.getNodeID() + " isn't within range for " + String.valueOf((Object)sFPersistenceStorableCategory));
            return false;
        }
        return true;
    }

    private static final SFPersistenceStorableCategory aiu(int n) {
        for (SFPersistenceStorableCategory sFPersistenceStorableCategory : VALUES) {
            if (SFPersistenceStorableCategory.aab(sFPersistenceStorableCategory) != n) continue;
            return sFPersistenceStorableCategory;
        }
        return null;
    }

    private static final int aab(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        switch (sFPersistenceStorableCategory.ordinal()) {
            case 0: {
                return 50;
            }
            case 1: {
                return 51;
            }
            case 2: {
                return 72;
            }
            case 3: {
                return 52;
            }
            case 4: {
                return 53;
            }
            case 5: {
                return 54;
            }
            case 6: {
                return 55;
            }
            case 7: {
                return 56;
            }
            case 8: {
                return 71;
            }
            case 9: {
                return 57;
            }
            case 10: {
                return 58;
            }
            case 11: {
                return 59;
            }
            case 12: {
                return 60;
            }
            case 13: {
                return 61;
            }
            case 14: {
                return 62;
            }
            case 15: {
                return 63;
            }
            case 16: {
                return 64;
            }
            case 17: {
                return 65;
            }
            case 18: {
                return 66;
            }
            case 19: {
                return 67;
            }
            case 20: {
                return 68;
            }
            case 21: {
                return 69;
            }
            case 22: {
                return 70;
            }
            case 23: {
                return 73;
            }
        }
        assert (false);
        return -1;
    }

    private static final int aac(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        switch (sFPersistenceStorableCategory.ordinal()) {
            case 0: 
            case 5: 
            case 6: 
            case 7: 
            case 15: 
            case 16: 
            case 17: {
                return 50000;
            }
            case 2: 
            case 3: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 22: {
                return 50;
            }
            case 20: 
            case 21: {
                return 50;
            }
            case 1: {
                return 50;
            }
            case 4: {
                return 50;
            }
            case 14: {
                return 50;
            }
            case 18: {
                return 50;
            }
            case 19: {
                return 0;
            }
            case 23: {
                return 0;
            }
        }
        assert (false);
        return -1;
    }

    private static final int aad(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        switch (sFPersistenceStorableCategory.ordinal()) {
            case 0: 
            case 5: 
            case 6: 
            case 7: 
            case 15: 
            case 16: 
            case 17: {
                return 0x100000;
            }
            case 2: 
            case 3: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 22: {
                return 0x100000;
            }
            case 20: 
            case 21: {
                return 0x100000;
            }
            case 1: {
                return 0x100000;
            }
            case 4: {
                return 0x100000;
            }
            case 14: {
                return 0x100000;
            }
            case 18: {
                return 0x100000;
            }
            case 19: {
                return 0x100000;
            }
            case 23: {
                return 0x100000;
            }
        }
        assert (false);
        return -1;
    }

    private static /* synthetic */ SFPersistenceStorableCategory[] bma() {
        return new SFPersistenceStorableCategory[]{PERSISTENT_SESSION_OBJECT, CLAN_COMPONENT, ALLIANCE, CLAN, CITY, CHARACTER, REMOTE_CHARACTER_BACKPACK, REMOTE_CHARACTER_BANK, REMOTE_CHARACTER_BANK2, REMOTE_CLANVAULT, REMOTE_CLANVAULT2, REMOTE_CLANVAULT3, REMOTE_CLANVAULT4, REMOTE_CLANVAULT5, SPAWNABLE, REIMBURSED, TITLES, SKILL_EXTENSIONS, PLAYER_VILLAGE, FORTRESS, LOCAL_STORAGE, REMOTE_LOCAL_STORAGE, CLAN_CONQUEST, OBELISK};
    }

    static {
        ffp = SFPersistenceStorableCategory.bma();
        VALUES = SFPersistenceStorableCategory.values();
    }
}

