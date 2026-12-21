// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

class flo {
    static final /* synthetic */ int[] cxw;

    static {
        cxw = new int[SFStateObjectConstants$StateObjectTypes.values().length];
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.ANIMATED_MESH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.ANNOTATION_MANAGER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.BIND_STONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.CITY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.CLAN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.CLAN_STONE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.EMPTY_STATEOBJECT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.GROUNDED_MONSTER.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.INTERACTION_LOGIC.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.INTERACTION_MANAGER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.INVENTORY_MANAGER.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.INVENTORY_VENDOR.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.MESH.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.MISSILE_OBJECT.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.MOUNT_OBJECT.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.OWNED_PHYSICAL_OBJECT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.PAPERDOLL_MANAGER.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.PARTY.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.PLAYER_OBJECT.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.PORTAL.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.RELATION.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.SKILL.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.SIEGE_STONE.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.SKILL_RELATION_MANAGER.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.SPECIAL_EFFECT.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.STORAGE_OBJECT.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.STREAMING_ANIMATED_MESH.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.STREAMING_MESH.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.VENDOR_OBJECT.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            flo.cxw[SFStateObjectConstants$StateObjectTypes.WILDLIFE_OBJECT.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

