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
    public static final /* enum */ SFPersistenceStorableCategory CLAN = new SFPersistenceStorableCategory("CLAN", 2);
    public static final /* enum */ SFPersistenceStorableCategory CITY = new SFPersistenceStorableCategory("CITY", 3);
    public static final /* enum */ SFPersistenceStorableCategory CHARACTER = new SFPersistenceStorableCategory("CHARACTER", 4);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CHARACTER_BACKPACK = new SFPersistenceStorableCategory("REMOTE_CHARACTER_BACKPACK", 5);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CHARACTER_BANK = new SFPersistenceStorableCategory("REMOTE_CHARACTER_BANK", 6);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_CLANVAULT = new SFPersistenceStorableCategory("REMOTE_CLANVAULT", 7);
    public static final /* enum */ SFPersistenceStorableCategory SPAWNABLE = new SFPersistenceStorableCategory("SPAWNABLE", 8);
    public static final /* enum */ SFPersistenceStorableCategory REIMBURSED = new SFPersistenceStorableCategory("REIMBURSED", 9);
    public static final /* enum */ SFPersistenceStorableCategory TITLES = new SFPersistenceStorableCategory("TITLES", 10);
    public static final /* enum */ SFPersistenceStorableCategory SKILL_EXTENSIONS = new SFPersistenceStorableCategory("SKILL_EXTENSIONS", 11);
    public static final /* enum */ SFPersistenceStorableCategory PLAYER_VILLAGE = new SFPersistenceStorableCategory("PLAYER_VILLAGE", 12);
    public static final /* enum */ SFPersistenceStorableCategory FORTRESS = new SFPersistenceStorableCategory("FORTRESS", 13);
    public static final /* enum */ SFPersistenceStorableCategory LOCAL_STORAGE = new SFPersistenceStorableCategory("LOCAL_STORAGE", 14);
    public static final /* enum */ SFPersistenceStorableCategory REMOTE_LOCAL_STORAGE = new SFPersistenceStorableCategory("REMOTE_LOCAL_STORAGE", 15);
    public static final /* enum */ SFPersistenceStorableCategory CLAN_CONQUEST = new SFPersistenceStorableCategory("CLAN_CONQUEST", 16);
    public static final int SpawnableIdentifierMount = 1;
    public static final int SpawnableIdentifierShip = 2;
    public static final int SpawnableIdentifierWarhulk = 3;
    public static final SFPersistenceStorableCategory[] VALUES;
    private static final /* synthetic */ SFPersistenceStorableCategory[] QP;

    public static SFPersistenceStorableCategory[] values() {
        return (SFPersistenceStorableCategory[])QP.clone();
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

    public final SFGUID getPersistenceGUID(int n2) {
        return this.getPersistenceGUID(n2, 0);
    }

    public final SFGUID getPersistenceGUID(int n2, int n3) {
        assert (n2 >= 0);
        assert (n3 >= 0);
        return new SFGUID(this.persistenceID(), n2, n3);
    }

    public final SFGUID getPersistenceGUIDRangeBegin() {
        return new SFGUID(this.persistenceID(), this.objectSpaceRangeBegin(), 0);
    }

    public final SFGUID getPersistenceGUIDRangeEnd() {
        return new SFGUID(this.persistenceID(), this.objectSpaceRangeEnd(), 0);
    }

    public final SFGUID getPersistenceGUIDRangeBegin(int n2) {
        assert (n2 >= 0);
        return new SFGUID(this.persistenceID(), n2, 0);
    }

    public final SFGUID getPersistenceGUIDRangeEnd(int n2) {
        assert (n2 >= 0);
        return new SFGUID(this.persistenceID(), n2 + 1, 0);
    }

    public final int persistenceID() {
        return SFPersistenceStorableCategory.b(this);
    }

    public final int objectSpaceRangeBegin() {
        return SFPersistenceStorableCategory.c(this);
    }

    public final int objectSpaceRangeEnd() {
        return SFPersistenceStorableCategory.d(this);
    }

    public static final boolean isValidPersistenceGUID(SFGUID sFGUID, SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        SFPersistenceStorableCategory sFPersistenceStorableCategory2 = SFPersistenceStorableCategory.bX(sFGUID.getNodeID());
        if (sFPersistenceStorableCategory2 != sFPersistenceStorableCategory) {
            dkh.c(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: NodeID " + sFGUID.getNodeID() + " doesn't belong to category " + (Object)((Object)sFPersistenceStorableCategory));
            return false;
        }
        if (sFGUID.getObjectSpaceGUID() < SFPersistenceStorableCategory.c(sFPersistenceStorableCategory2) || sFGUID.getObjectSpaceGUID() >= SFPersistenceStorableCategory.d(sFPersistenceStorableCategory2)) {
            dkh.c(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: ObjectSpaceID " + sFGUID.getNodeID() + " isn't within range for " + (Object)((Object)sFPersistenceStorableCategory2));
            return false;
        }
        return true;
    }

    public static final boolean isValidPersistenceGUID(SFGUID sFGUID) {
        SFPersistenceStorableCategory sFPersistenceStorableCategory = SFPersistenceStorableCategory.bX(sFGUID.getNodeID());
        if (sFPersistenceStorableCategory == null) {
            dkh.c(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: NodeID " + sFGUID.getNodeID() + " doesn't belong to a category");
            return false;
        }
        if (sFGUID.getObjectSpaceGUID() < SFPersistenceStorableCategory.c(sFPersistenceStorableCategory) || sFGUID.getObjectSpaceGUID() >= SFPersistenceStorableCategory.d(sFPersistenceStorableCategory)) {
            dkh.c(5, "SFPersistenceStorableCategory", "isValidPersistenceGUID: ObjectSpaceID " + sFGUID.getNodeID() + " isn't within range for " + (Object)((Object)sFPersistenceStorableCategory));
            return false;
        }
        return true;
    }

    private static final SFPersistenceStorableCategory bX(int n2) {
        for (SFPersistenceStorableCategory sFPersistenceStorableCategory : VALUES) {
            if (SFPersistenceStorableCategory.b(sFPersistenceStorableCategory) != n2) continue;
            return sFPersistenceStorableCategory;
        }
        return null;
    }

    private static final int b(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        switch (sFPersistenceStorableCategory) {
            case PERSISTENT_SESSION_OBJECT: {
                return 50;
            }
            case CLAN_COMPONENT: {
                return 51;
            }
            case CLAN: {
                return 52;
            }
            case CITY: {
                return 53;
            }
            case CHARACTER: {
                return 54;
            }
            case REMOTE_CHARACTER_BACKPACK: {
                return 55;
            }
            case REMOTE_CHARACTER_BANK: {
                return 56;
            }
            case REMOTE_CLANVAULT: {
                return 57;
            }
            case SPAWNABLE: {
                return 58;
            }
            case REIMBURSED: {
                return 59;
            }
            case TITLES: {
                return 60;
            }
            case SKILL_EXTENSIONS: {
                return 61;
            }
            case PLAYER_VILLAGE: {
                return 62;
            }
            case FORTRESS: {
                return 63;
            }
            case LOCAL_STORAGE: {
                return 64;
            }
            case REMOTE_LOCAL_STORAGE: {
                return 65;
            }
            case CLAN_CONQUEST: {
                return 66;
            }
        }
        assert (false);
        return -1;
    }

    private static final int c(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        switch (sFPersistenceStorableCategory) {
            case PERSISTENT_SESSION_OBJECT: 
            case CHARACTER: 
            case REMOTE_CHARACTER_BACKPACK: 
            case REMOTE_CHARACTER_BANK: 
            case REIMBURSED: 
            case TITLES: 
            case SKILL_EXTENSIONS: {
                return 50000;
            }
            case CLAN: 
            case REMOTE_CLANVAULT: 
            case CLAN_CONQUEST: {
                return 50;
            }
            case LOCAL_STORAGE: 
            case REMOTE_LOCAL_STORAGE: {
                return 50;
            }
            case CLAN_COMPONENT: {
                return 50;
            }
            case CITY: {
                return 50;
            }
            case SPAWNABLE: {
                return 50;
            }
            case PLAYER_VILLAGE: {
                return 50;
            }
            case FORTRESS: {
                return 0;
            }
        }
        assert (false);
        return -1;
    }

    private static final int d(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        switch (sFPersistenceStorableCategory) {
            case PERSISTENT_SESSION_OBJECT: 
            case CHARACTER: 
            case REMOTE_CHARACTER_BACKPACK: 
            case REMOTE_CHARACTER_BANK: 
            case REIMBURSED: 
            case TITLES: 
            case SKILL_EXTENSIONS: {
                return 0x100000;
            }
            case CLAN: 
            case REMOTE_CLANVAULT: 
            case CLAN_CONQUEST: {
                return 0x100000;
            }
            case LOCAL_STORAGE: 
            case REMOTE_LOCAL_STORAGE: {
                return 0x100000;
            }
            case CLAN_COMPONENT: {
                return 0x100000;
            }
            case CITY: {
                return 0x100000;
            }
            case SPAWNABLE: {
                return 0x100000;
            }
            case PLAYER_VILLAGE: {
                return 0x100000;
            }
            case FORTRESS: {
                return 0x100000;
            }
        }
        assert (false);
        return -1;
    }

    static {
        QP = new SFPersistenceStorableCategory[]{PERSISTENT_SESSION_OBJECT, CLAN_COMPONENT, CLAN, CITY, CHARACTER, REMOTE_CHARACTER_BACKPACK, REMOTE_CHARACTER_BANK, REMOTE_CLANVAULT, SPAWNABLE, REIMBURSED, TITLES, SKILL_EXTENSIONS, PLAYER_VILLAGE, FORTRESS, LOCAL_STORAGE, REMOTE_LOCAL_STORAGE, CLAN_CONQUEST};
        VALUES = SFPersistenceStorableCategory.values();
    }
}

