// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;

class iry
implements Comparator {
    iry(irm irm2) {
    }

    public int aaa(SFTerritoryGlyphDef sFTerritoryGlyphDef, SFTerritoryGlyphDef sFTerritoryGlyphDef2) {
        return String.valueOf(sFTerritoryGlyphDef.TileCode).compareTo(String.valueOf(sFTerritoryGlyphDef2.TileCode));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFTerritoryGlyphDef)object, (SFTerritoryGlyphDef)object2);
    }
}

