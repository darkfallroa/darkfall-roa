// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.regions.SFFactionRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gui.darkfall.IObserverForMarkers$Type;

class saz {
    static final /* synthetic */ int[] ctwb;
    static final /* synthetic */ int[] ctwc;
    static final /* synthetic */ int[] ctwd;
    static final /* synthetic */ int[] ctwe;

    static {
        ctwe = new int[IObserverForMarkers$Type.values().length];
        try {
            saz.ctwe[IObserverForMarkers$Type.Created.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwe[IObserverForMarkers$Type.Deleted.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwe[IObserverForMarkers$Type.Updated.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ctwd = new int[SFFactionRegion.values().length];
        try {
            saz.ctwd[SFFactionRegion.HUMANLANDS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwd[SFFactionRegion.ALFARLANDS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwd[SFFactionRegion.ELFLANDS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwd[SFFactionRegion.MAHIRIMLANDS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwd[SFFactionRegion.DWARFLANDS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwd[SFFactionRegion.ORCLANDS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ctwc = new int[SFRegion.values().length];
        try {
            saz.ctwc[SFRegion.NIFLHEIM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwc[SFRegion.YSSAM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwc[SFRegion.RUBAIYAT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwc[SFRegion.CAIRN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwc[SFRegion.CENTER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwc[SFRegion.SEA.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ctwb = new int[SFStructureStatus.values().length];
        try {
            saz.ctwb[SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwb[SFStructureStatus.FACTION_BIND_STONE_SHIELDED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwb[SFStructureStatus.FACTION_BIND_STONE_COUNTING_DOWN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwb[SFStructureStatus.FACTION_BIND_STONE_VULNERABLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwb[SFStructureStatus.FACTION_SIEGE_DECLARED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwb[SFStructureStatus.FACTION_SIEGE_PREPARATION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            saz.ctwb[SFStructureStatus.FACTION_SIEGE_ACTIVE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

