// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

class amq {
    static final /* synthetic */ int[] fcb;
    static final /* synthetic */ int[] fcc;

    static {
        fcc = new int[SFPersistenceStorableCategory.values().length];
        try {
            amq.fcc[SFPersistenceStorableCategory.CLAN_COMPONENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.ALLIANCE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.CLAN_CONQUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.CITY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.PLAYER_VILLAGE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.FORTRESS.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.SPAWNABLE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.LOCAL_STORAGE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcc[SFPersistenceStorableCategory.OBELISK.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fcb = new int[SFPersistenceWorkerType.values().length];
        try {
            amq.fcb[SFPersistenceWorkerType.GAMELOGIC_SERVER_STARTUP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.LOAD_ONE_CHARACTER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.CREATE_NEW_CHARACTER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.SAVE_ONE_CHARACTER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.LOAD_ONE_GLYPH.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.LOAD_ONE_LEASE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.SAVE_ONE_LEASE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.SAVE_INSTANCE_HOST.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.DELETE_INSTANCE_HOST.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.LOAD_INSTANCE_HOSTS.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.LOAD_ONE_PSO.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.DELETE_ONE_LEASE.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.SAVE_ONE_GLYPH.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.EXPIRE_ONE_CHARACTER.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.RESTORE_ONE_CHARACTER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.EXPORT_ONE_CHARACTER.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.GAMELOGIC_SERVER_SAVE_ALL.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            amq.fcb[SFPersistenceWorkerType.READ_CHARACTER_OFFLINE_DATA.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

