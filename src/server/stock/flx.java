// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

class flx {
    static final /* synthetic */ int[] gfH;
    static final /* synthetic */ int[] eCB;

    static {
        eCB = new int[SFPersistenceStorableCategory.values().length];
        try {
            flx.eCB[SFPersistenceStorableCategory.CLAN_COMPONENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.CLAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.CLAN_CONQUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.CITY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.PLAYER_VILLAGE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.FORTRESS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.SPAWNABLE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.eCB[SFPersistenceStorableCategory.LOCAL_STORAGE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gfH = new int[SFPersistenceWorkerType.values().length];
        try {
            flx.gfH[SFPersistenceWorkerType.GAMELOGIC_SERVER_STARTUP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.LOAD_ONE_CHARACTER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.CREATE_NEW_CHARACTER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.SAVE_ONE_CHARACTER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.EXPIRE_ONE_CHARACTER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.RESTORE_ONE_CHARACTER.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.EXPORT_ONE_CHARACTER.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.GAMELOGIC_SERVER_SAVE_ALL.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flx.gfH[SFPersistenceWorkerType.READ_CHARACTER_OFFLINE_DATA.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

