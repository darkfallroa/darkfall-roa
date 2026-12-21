// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.regions;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.regions.SFFactionRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;

@XStreamAlias(value="Config")
public class SFRegionTilesConfig {
    private Map regionalTileMap = new HashMap();
    private List Niflheim = new ArrayList();
    private List Yssam = new ArrayList();
    private List Rubaiyat = new ArrayList();
    private List Cairn = new ArrayList();
    private List Center = new ArrayList();
    private List Humanlands = new ArrayList();
    private List Alfarlands = new ArrayList();
    private List Elflands = new ArrayList();
    private List Mahirimlands = new ArrayList();
    private List Dwarflands = new ArrayList();
    private List Orclands = new ArrayList();
    private transient Map tileToClanRegion = null;
    private transient Map tileToFactionRegion = null;

    public SFRegionTilesConfig() {
        this.regionalTileMap.put("Niflheim", this.Niflheim);
        this.regionalTileMap.put("Yssam", this.Yssam);
        this.regionalTileMap.put("Rubaiyat", this.Rubaiyat);
        this.regionalTileMap.put("Cairn", this.Cairn);
        this.regionalTileMap.put("Center", this.Center);
        this.regionalTileMap.put("Humanlands", this.Humanlands);
        this.regionalTileMap.put("Alfarlands", this.Alfarlands);
        this.regionalTileMap.put("Elflands", this.Elflands);
        this.regionalTileMap.put("Mahirimlands", this.Mahirimlands);
        this.regionalTileMap.put("Dwarflands", this.Dwarflands);
        this.regionalTileMap.put("Orclands", this.Orclands);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.Humanlands);
        arrayList.addAll(this.Alfarlands);
        arrayList.addAll(this.Elflands);
        arrayList.addAll(this.Mahirimlands);
        arrayList.addAll(this.Dwarflands);
        arrayList.addAll(this.Orclands);
        this.regionalTileMap.put("Lawful", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        arrayList2.addAll(this.Center);
        this.regionalTileMap.put("Mainland", arrayList2);
    }

    public void copy(SFRegionTilesConfig sFRegionTilesConfig) {
        if (sFRegionTilesConfig.Niflheim != null) {
            this.Niflheim.addAll(sFRegionTilesConfig.Niflheim);
        }
        if (sFRegionTilesConfig.Yssam != null) {
            this.Yssam.addAll(sFRegionTilesConfig.Yssam);
        }
        if (sFRegionTilesConfig.Rubaiyat != null) {
            this.Rubaiyat.addAll(sFRegionTilesConfig.Rubaiyat);
        }
        if (sFRegionTilesConfig.Cairn != null) {
            this.Cairn.addAll(sFRegionTilesConfig.Cairn);
        }
        if (sFRegionTilesConfig.Center != null) {
            this.Center.addAll(sFRegionTilesConfig.Center);
        }
        if (sFRegionTilesConfig.Humanlands != null) {
            this.Humanlands.addAll(sFRegionTilesConfig.Humanlands);
        }
        if (sFRegionTilesConfig.Alfarlands != null) {
            this.Alfarlands.addAll(sFRegionTilesConfig.Alfarlands);
        }
        if (sFRegionTilesConfig.Elflands != null) {
            this.Elflands.addAll(sFRegionTilesConfig.Elflands);
        }
        if (sFRegionTilesConfig.Mahirimlands != null) {
            this.Mahirimlands.addAll(sFRegionTilesConfig.Mahirimlands);
        }
        if (sFRegionTilesConfig.Dwarflands != null) {
            this.Dwarflands.addAll(sFRegionTilesConfig.Dwarflands);
        }
        if (sFRegionTilesConfig.Orclands != null) {
            this.Orclands.addAll(sFRegionTilesConfig.Orclands);
        }
    }

    public Map getRegionalTileMap() {
        return this.regionalTileMap;
    }

    public List getNiflheim() {
        return this.Niflheim;
    }

    public List getYssam() {
        return this.Yssam;
    }

    public List getRubaiyat() {
        return this.Rubaiyat;
    }

    public List getCairn() {
        return this.Cairn;
    }

    public List getCenter() {
        return this.Center;
    }

    public List getHumanlands() {
        return this.Humanlands;
    }

    public List getAlfarlands() {
        return this.Alfarlands;
    }

    public List getElflands() {
        return this.Elflands;
    }

    public List getMahirimlands() {
        return this.Mahirimlands;
    }

    public List getDwarflands() {
        return this.Dwarflands;
    }

    public List getOrclands() {
        return this.Orclands;
    }

    private synchronized void buildRegionMapsIfNeeded() {
        if (this.tileToClanRegion != null) {
            return;
        }
        HashMap<String, SFRegion> hashMap = new HashMap<String, SFRegion>();
        HashMap hashMap2 = new HashMap();
        SFRegionTilesConfig.addClanTilesToMap(hashMap, SFRegion.NIFLHEIM, this.Niflheim);
        SFRegionTilesConfig.addClanTilesToMap(hashMap, SFRegion.YSSAM, this.Yssam);
        SFRegionTilesConfig.addClanTilesToMap(hashMap, SFRegion.RUBAIYAT, this.Rubaiyat);
        SFRegionTilesConfig.addClanTilesToMap(hashMap, SFRegion.CAIRN, this.Cairn);
        Set set2 = SFRegionTilesConfig.computeCenterTileIds();
        for (String string : set2) {
            hashMap.put(string, SFRegion.CENTER);
        }
        SFRegionTilesConfig.addFactionTilesToMap(hashMap2, SFFactionRegion.HUMANLANDS, this.Humanlands);
        SFRegionTilesConfig.addFactionTilesToMap(hashMap2, SFFactionRegion.ALFARLANDS, this.Alfarlands);
        SFRegionTilesConfig.addFactionTilesToMap(hashMap2, SFFactionRegion.ELFLANDS, this.Elflands);
        SFRegionTilesConfig.addFactionTilesToMap(hashMap2, SFFactionRegion.MAHIRIMLANDS, this.Mahirimlands);
        SFRegionTilesConfig.addFactionTilesToMap(hashMap2, SFFactionRegion.DWARFLANDS, this.Dwarflands);
        SFRegionTilesConfig.addFactionTilesToMap(hashMap2, SFFactionRegion.ORCLANDS, this.Orclands);
        for (String string : set2) {
            hashMap2.remove(string);
        }
        SFRegionTilesConfig.removeLawlessFactionTiles(hashMap2);
        this.addSeaTilesToMap(hashMap, hashMap2);
        this.tileToClanRegion = hashMap;
        this.tileToFactionRegion = hashMap2;
    }

    private static void addClanTilesToMap(Map map2, SFRegion sFRegion, List list) {
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            String string = (String)list.get(i);
            if (string == null) continue;
            map2.put(string.toLowerCase(Locale.ROOT), sFRegion);
        }
    }

    private static void addFactionTilesToMap(Map map2, SFFactionRegion sFFactionRegion, List list) {
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            String string = (String)list.get(i);
            if (string == null) continue;
            map2.put(string.toLowerCase(Locale.ROOT), sFFactionRegion);
        }
    }

    private void addSeaTilesToMap(Map map2, Map map3) {
        Map map4 = SFGamelogicInfo.sdw();
        if (map4 == null || map4.isEmpty()) {
            return;
        }
        for (String string : map4.keySet()) {
            String string2;
            if (string == null || map2.containsKey(string2 = string.toLowerCase(Locale.ROOT)) || map3.containsKey(string2)) continue;
            map2.put(string2, SFRegion.SEA);
        }
    }

    private static void removeLawlessFactionTiles(Map map2) {
        if (map2.isEmpty()) {
            return;
        }
        Map map3 = SFGamelogicInfo.sdw();
        if (map3 == null || map3.isEmpty()) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : map2.keySet()) {
            SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.brb(string);
            if (sFGamelogicInfo$TileRating == null || !sFGamelogicInfo$TileRating.isLawless()) continue;
            arrayList.add(string);
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            map2.remove(arrayList.get(i));
        }
    }

    private static Set computeCenterTileIds() {
        HashSet<String> hashSet = new HashSet<String>();
        Map map2 = SFGamelogicInfo.sdw();
        if (map2 == null || map2.isEmpty()) {
            return hashSet;
        }
        for (String string : map2.keySet()) {
            SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating;
            String string2;
            if (string == null || !SFRegionTilesConfig.isTileIdInCenterBounds(string2 = string.toLowerCase(Locale.ROOT)) || (sFGamelogicInfo$TileRating = SFGamelogicInfo.brb(string2)) == null || !sFGamelogicInfo$TileRating.isLawless()) continue;
            hashSet.add(string2);
        }
        return hashSet;
    }

    private static boolean isTileIdInCenterBounds(String string) {
        if (string == null || string.length() < 2) {
            return false;
        }
        char c = Character.toLowerCase(string.charAt(0));
        if (c < 'j' || c > 'u') {
            return false;
        }
        try {
            int n = Integer.parseInt(string.substring(1));
            return n >= 11 && n <= 22;
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
    }

    public SFRegion getClanRegionForTile(String string) {
        if (string == null) {
            return null;
        }
        this.buildRegionMapsIfNeeded();
        return (SFRegion)((Object)this.tileToClanRegion.get(string.toLowerCase(Locale.ROOT)));
    }

    public SFFactionRegion getFactionRegionForTile(String string) {
        if (string == null) {
            return null;
        }
        this.buildRegionMapsIfNeeded();
        return (SFFactionRegion)((Object)this.tileToFactionRegion.get(string.toLowerCase(Locale.ROOT)));
    }
}

