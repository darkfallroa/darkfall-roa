// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.territory;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig$RawLink;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig$RawRow;
import spenefett.util.SFDarkfallConfig;

@XStreamAlias(value="TerritoryMap")
public class SFTerritoryMapConfig {
    public static final int EXPECTED_TILE_COUNT = 1024;
    private static final String LOG_NAME = "SFTerritoryMapConfig";
    @XStreamAsAttribute
    @XStreamAlias(value="Version")
    private int bjaq;
    @XStreamAlias(value="Glyphs")
    private qcd Glyphs;
    @XStreamAlias(value="Tiles")
    private qcf Tiles;
    @XStreamAlias(value="Adjacency")
    private qcc Adjacency;
    @XStreamAlias(value="Holdings")
    private qce Holdings;
    private transient Map glyphsByTileCode;
    private transient Map tileOwnerByTileCode;
    private transient Map adjacencyByGlyphTileCode;
    private transient Map holdingsByName;
    private transient Map holdingsByTile;
    private transient Map glyphsByName;
    private transient List runeSiteErrors;
    private transient List runePlatformWarnings;

    public void build() {
        Object object;
        Object object2;
        int n;
        this.glyphsByTileCode = new HashMap();
        this.tileOwnerByTileCode = new HashMap();
        this.adjacencyByGlyphTileCode = new HashMap();
        this.holdingsByName = new HashMap();
        this.holdingsByTile = new HashMap();
        this.glyphsByName = new HashMap();
        this.runeSiteErrors = new ArrayList();
        this.runePlatformWarnings = new ArrayList();
        if (this.Glyphs != null && this.Glyphs.cdor != null) {
            for (n = 0; n < this.Glyphs.cdor.size(); ++n) {
                object2 = (SFTerritoryGlyphDef)this.Glyphs.cdor.get(n);
                if (object2 == null || ((SFTerritoryGlyphDef)object2).TileCode == null) continue;
                this.glyphsByTileCode.put(SFTerritoryMapConfig.normalizeTileCode(((SFTerritoryGlyphDef)object2).TileCode), object2);
                this.resolveRuneSite((SFTerritoryGlyphDef)object2);
                if (((SFTerritoryGlyphDef)object2).Name == null || ((SFTerritoryGlyphDef)object2).Name.trim().length() <= 0) continue;
                this.glyphsByName.put(((SFTerritoryGlyphDef)object2).Name.trim().toLowerCase(Locale.ROOT), object2);
            }
        }
        if (this.Tiles != null && this.Tiles.cdot != null) {
            for (n = 0; n < this.Tiles.cdot.size(); ++n) {
                object2 = (SFTerritoryMapConfig$RawRow)this.Tiles.cdot.get(n);
                if (object2 == null || ((SFTerritoryMapConfig$RawRow)object2).Owners == null) continue;
                object = ((SFTerritoryMapConfig$RawRow)object2).Owners.split(",");
                for (int i = 0; i < ((String[])object).length; ++i) {
                    String string;
                    String string2 = object[i].trim();
                    if (string2.length() == 0 || "-".equals(string2) || (string = SFTerritoryMapConfig.buildTileCode(i, ((SFTerritoryMapConfig$RawRow)object2).Y - 1)) == null) continue;
                    this.tileOwnerByTileCode.put(string, SFTerritoryMapConfig.normalizeTileCode(string2));
                }
            }
        }
        if (this.Adjacency != null && this.Adjacency.cdoq != null) {
            for (n = 0; n < this.Adjacency.cdoq.size(); ++n) {
                object2 = (SFTerritoryMapConfig$RawLink)this.Adjacency.cdoq.get(n);
                if (object2 == null || ((SFTerritoryMapConfig$RawLink)object2).A == null || ((SFTerritoryMapConfig$RawLink)object2).B == null) continue;
                object = SFTerritoryMapConfig.normalizeTileCode(((SFTerritoryMapConfig$RawLink)object2).A);
                String string = SFTerritoryMapConfig.normalizeTileCode(((SFTerritoryMapConfig$RawLink)object2).B);
                this.addAdjacency((String)object, string);
                this.addAdjacency(string, (String)object);
            }
        }
        if (this.Holdings != null && this.Holdings.cdos != null) {
            for (n = 0; n < this.Holdings.cdos.size(); ++n) {
                object2 = (SFTerritoryHoldingDef)this.Holdings.cdos.get(n);
                if (object2 == null) continue;
                if (((SFTerritoryHoldingDef)object2).Name != null) {
                    this.holdingsByName.put(((SFTerritoryHoldingDef)object2).Name.toLowerCase(Locale.ROOT), object2);
                }
                if (((SFTerritoryHoldingDef)object2).Tile == null) continue;
                this.holdingsByTile.put(SFTerritoryMapConfig.normalizeTileCode(((SFTerritoryHoldingDef)object2).Tile), object2);
            }
        }
    }

    private void resolveRuneSite(SFTerritoryGlyphDef sFTerritoryGlyphDef) {
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 = new StringBuilder();
        sFTerritoryGlyphDef.RuneSite = rpn.aaa(sFTerritoryGlyphDef.ConquestMode, sFTerritoryGlyphDef.Altars, sFTerritoryGlyphDef.ReceiverYText, sFTerritoryGlyphDef.AltarPlatforms, stringBuilder, stringBuilder2);
        float f = sFTerritoryGlyphDef.ReceiverY = sFTerritoryGlyphDef.RuneSite != null ? sFTerritoryGlyphDef.RuneSite.xjy() : 0.0f;
        if (sFTerritoryGlyphDef.RuneSite != null) {
            nhv.aav(2, LOG_NAME, "glyph " + sFTerritoryGlyphDef.TileCode + " (" + sFTerritoryGlyphDef.Name + ") runs Rune Glyph Conquest: " + String.valueOf(sFTerritoryGlyphDef.RuneSite));
            if (stringBuilder2.length() > 0) {
                String string = "glyph " + sFTerritoryGlyphDef.TileCode + " (" + sFTerritoryGlyphDef.Name + ") " + String.valueOf(stringBuilder2) + "; no altar platforms (it stays a rune glyph)";
                this.runePlatformWarnings.add(string);
                nhv.aav(4, LOG_NAME, string);
            }
        } else if (stringBuilder.length() > 0) {
            String string = "glyph " + sFTerritoryGlyphDef.TileCode + " (" + sFTerritoryGlyphDef.Name + ") has ConquestMode=\"" + sFTerritoryGlyphDef.ConquestMode + "\" but " + String.valueOf(stringBuilder) + "; it stays a classic glyph";
            this.runeSiteErrors.add(string);
            nhv.aav(5, LOG_NAME, "(error) " + string);
        }
    }

    private void addAdjacency(String string, String string2) {
        ArrayList<String> arrayList = (ArrayList<String>)this.adjacencyByGlyphTileCode.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList<String>();
            this.adjacencyByGlyphTileCode.put(string, arrayList);
        }
        if (!arrayList.contains(string2)) {
            arrayList.add(string2);
        }
    }

    public List validate() {
        int n;
        int n2;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        int n3 = n2 = this.glyphsByTileCode == null ? 0 : this.glyphsByTileCode.size();
        if (n2 == 0) {
            arrayList.add("no glyphs in the territory map");
        }
        int n4 = n = this.tileOwnerByTileCode == null ? 0 : this.tileOwnerByTileCode.size();
        if (n != 1024) {
            arrayList.add("expected 1024 owned tiles, found " + n);
        }
        if (this.tileOwnerByTileCode != null && this.glyphsByTileCode != null) {
            for (Map.Entry entry : this.tileOwnerByTileCode.entrySet()) {
                if (this.glyphsByTileCode.containsKey(entry.getValue())) continue;
                arrayList.add("tile " + (String)entry.getKey() + " owned by unknown glyph " + (String)entry.getValue());
            }
            HashSet hashSet = new HashSet(this.tileOwnerByTileCode.values());
            for (Object object : this.glyphsByTileCode.keySet()) {
                if (hashSet.contains(object)) continue;
                arrayList.add("glyph " + (String)object + " owns no tile in the grid");
            }
        }
        if (this.adjacencyByGlyphTileCode != null && this.glyphsByTileCode != null) {
            for (Map.Entry entry : this.adjacencyByGlyphTileCode.entrySet()) {
                Object object;
                object = (SFTerritoryGlyphDef)this.glyphsByTileCode.get(entry.getKey());
                if (object == null || ((SFTerritoryGlyphDef)object).uac == null) continue;
                List list = (List)entry.getValue();
                for (int i = 0; i < list.size(); ++i) {
                    SFTerritoryGlyphDef sFTerritoryGlyphDef = (SFTerritoryGlyphDef)this.glyphsByTileCode.get(list.get(i));
                    if (sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.uac == null || ((SFTerritoryGlyphDef)object).uac.equals(sFTerritoryGlyphDef.uac)) continue;
                    arrayList.add("cross-region adjacency: " + (String)entry.getKey() + " (" + ((SFTerritoryGlyphDef)object).uac + ") <-> " + (String)list.get(i) + " (" + sFTerritoryGlyphDef.uac + ")");
                }
            }
        }
        return arrayList;
    }

    public SFTerritoryGlyphDef getGlyphByTileCode(String string) {
        if (string == null || this.glyphsByTileCode == null) {
            return null;
        }
        return (SFTerritoryGlyphDef)this.glyphsByTileCode.get(SFTerritoryMapConfig.normalizeTileCode(string));
    }

    public SFTerritoryGlyphDef getGlyphByName(String string) {
        if (string == null || this.glyphsByName == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if (string2.length() == 0) {
            return null;
        }
        return (SFTerritoryGlyphDef)this.glyphsByName.get(string2);
    }

    public String getOwningGlyphTileCode(int n, int n2) {
        if (this.tileOwnerByTileCode == null) {
            return null;
        }
        String string = SFTerritoryMapConfig.buildTileCode(n, n2);
        if (string == null) {
            return null;
        }
        return (String)this.tileOwnerByTileCode.get(string);
    }

    public String getOwningGlyphForTileID(String string) {
        if (string == null || this.tileOwnerByTileCode == null) {
            return null;
        }
        String string2 = SFTerritoryMapConfig.normalizeTileCode(string);
        if (string2 == null) {
            return null;
        }
        return (String)this.tileOwnerByTileCode.get(string2);
    }

    public List getAdjacentGlyphs(String string) {
        if (string == null || this.adjacencyByGlyphTileCode == null) {
            return Collections.emptyList();
        }
        List list = (List)this.adjacencyByGlyphTileCode.get(SFTerritoryMapConfig.normalizeTileCode(string));
        if (list == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(list);
    }

    public SFTerritoryHoldingDef getHoldingByName(String string) {
        if (string == null || this.holdingsByName == null) {
            return null;
        }
        return (SFTerritoryHoldingDef)this.holdingsByName.get(string.toLowerCase(Locale.ROOT));
    }

    public int getGatewayTerritoryTileIndex(SFTerritoryHoldingDef sFTerritoryHoldingDef) {
        if (sFTerritoryHoldingDef == null) {
            return -1;
        }
        return SFTerritoryMapConfig.resolveGatewayTerritoryTileIndex(sFTerritoryHoldingDef.Tile, sFTerritoryHoldingDef.Gateway, this::getOwningGlyphForTileID);
    }

    public static int resolveGatewayTerritoryTileIndex(String string, String string2, Function function) {
        int n = qbx.cmv(string);
        int n2 = qbx.cmv(string2);
        if (n2 < 0) {
            return n;
        }
        if (n >= 0 && qbx.cmv((String)function.apply(string)) == n2) {
            return n;
        }
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                String string3 = qcg.akq(j, i);
                if (qbx.cmv((String)function.apply(string3)) != n2) continue;
                return qci.akr(j, i);
            }
        }
        return -1;
    }

    public SFTerritoryHoldingDef getHoldingByTile(String string) {
        if (string == null || this.holdingsByTile == null) {
            return null;
        }
        return (SFTerritoryHoldingDef)this.holdingsByTile.get(SFTerritoryMapConfig.normalizeTileCode(string));
    }

    public Collection getAllGlyphs() {
        if (this.glyphsByTileCode == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableCollection(this.glyphsByTileCode.values());
    }

    public List getRuneSiteErrors() {
        if (this.runeSiteErrors == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.runeSiteErrors);
    }

    public List getRunePlatformWarnings() {
        if (this.runePlatformWarnings == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.runePlatformWarnings);
    }

    public Collection getAllHoldings() {
        if (this.holdingsByTile == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableCollection(this.holdingsByTile.values());
    }

    public int getGlyphCount() {
        return this.glyphsByTileCode == null ? 0 : this.glyphsByTileCode.size();
    }

    public int getOwnedTileCount() {
        return this.tileOwnerByTileCode == null ? 0 : this.tileOwnerByTileCode.size();
    }

    public int getHoldingCount() {
        return this.holdingsByTile == null ? 0 : this.holdingsByTile.size();
    }

    private static String buildTileCode(int n, int n2) {
        if (n < 0 || n >= SFDarkfallConfig.bqaz.length) {
            return null;
        }
        if (n2 < 0 || n2 >= SFDarkfallConfig.bqba.length) {
            return null;
        }
        return SFDarkfallConfig.bqaz[n] + (n2 + 1);
    }

    public static int[] gridFromTileCode(String string) {
        int n;
        int n2;
        String string2 = SFTerritoryMapConfig.normalizeTileCode(string);
        if (string2 == null) {
            return null;
        }
        for (n2 = 0; n2 < string2.length() && Character.isLetter(string2.charAt(n2)); ++n2) {
        }
        if (n2 == 0 || n2 >= string2.length()) {
            return null;
        }
        String string3 = string2.substring(0, n2);
        try {
            n = Integer.parseInt(string2.substring(n2));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (n < 1 || n > SFDarkfallConfig.bqba.length) {
            return null;
        }
        for (int i = 0; i < SFDarkfallConfig.bqaz.length; ++i) {
            if (!SFDarkfallConfig.bqaz[i].equals(string3)) continue;
            return new int[]{i, n - 1};
        }
        return null;
    }

    private static String normalizeTileCode(String string) {
        int n;
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return null;
        }
        for (n = 0; n < string2.length() && Character.isLetter(string2.charAt(n)); ++n) {
        }
        if (n == 0 || n >= string2.length()) {
            return string2.toUpperCase(Locale.ROOT);
        }
        String string3 = string2.substring(0, n).toUpperCase(Locale.ROOT);
        String string4 = string2.substring(n);
        try {
            int n2 = Integer.parseInt(string4);
            return string3 + n2;
        }
        catch (NumberFormatException numberFormatException) {
            return string2.toUpperCase(Locale.ROOT);
        }
    }
}

