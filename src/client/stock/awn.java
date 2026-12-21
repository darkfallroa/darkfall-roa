// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

class awn {
    static final /* synthetic */ int[] gzs;

    static {
        gzs = new int[SFStateObjectConstants$StateObjectTypes.values().length];
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.ANIMATED_MESH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.ANNOTATION_MANAGER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.BIND_STONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.PLAYER_VENDOR.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.CITY.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.CLAN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.CLAN_STONE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.FACTION_STONE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.EMPTY_STATEOBJECT.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.GROUNDED_MONSTER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.INTERACTION_LOGIC.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.INTERACTION_MANAGER.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.INVENTORY_MANAGER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.INVENTORY_VENDOR.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.MESH.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.MISSILE_OBJECT.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.MOUNT_OBJECT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.OWNED_PHYSICAL_OBJECT.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.PAPERDOLL_MANAGER.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.PARTY.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.PLAYER_OBJECT.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.PORTAL.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.RELATION.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.SKILL.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.SIEGE_STONE.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.SKILL_RELATION_MANAGER.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.SPECIAL_EFFECT.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.STORAGE_OBJECT.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.STREAMING_ANIMATED_MESH.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.STREAMING_MESH.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.VENDOR_OBJECT.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.WILDLIFE_OBJECT.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awn.gzs[SFStateObjectConstants$StateObjectTypes.DUEL.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

