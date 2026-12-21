// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFDarkfallConfig;

public class ltx {
    public static final String bhxn = "AreaSettings";
    public static final String bhxo = "Area";
    public static final String bhxp = "Sunrise";
    public static final String bhxq = "Midday";
    public static final String bhxr = "Sunset";
    public static final String bhxs = "Midnight";
    public static final String bhxt = "Music";
    public static final String bhxu = "Name";
    public static final String bhxv = "RandomEffect";
    public static final String ccfq = "WeatherEffects";
    public static final String bhxw = "Tiles";
    public static final String bhxx = "File";
    public static final String ccfr = "MoodLUT";
    private static final boolean bhxy = true;
    private static final boolean bhxz = true;
    private luo bhya = new luo();
    private final nmk bhyb = new nmk(0, 1, 0);

    public List qov() {
        String string = "xml-files/zones/env_weather_settings.xml";
        return this.bhu(string);
    }

    public List qow() {
        String string = "xml-files/zones/env_music_settings.xml";
        return this.bhu(string);
    }

    private List bhu(String string) {
        ArrayList arrayList = ner.rzj();
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhyb);
            NodeList nodeList = document.getElementsByTagName(bhxo);
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFEnvironmentAreaConfigParser", "loadTileInfoMap() No 'TileInfo' nodes found.");
                return null;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                dvf dvf2 = new dvf();
                try {
                    String string2 = null;
                    Node node = nodeList.item(i);
                    string2 = bhxu;
                    NamedNodeMap namedNodeMap = node.getAttributes();
                    Node node2 = namedNodeMap.getNamedItem(string2);
                    if (node2 == null) {
                        throw new aci("Node '" + string2 + "' not found.");
                    }
                    dvf2.Name = node2.getNodeValue();
                    string2 = bhxv;
                    node2 = namedNodeMap.getNamedItem(string2);
                    if (node2 != null) {
                        dvf2.zoi = Integer.parseInt(node2.getNodeValue());
                    }
                    if ((node2 = namedNodeMap.getNamedItem(string2 = ccfq)) != null) {
                        this.aaa(node2.getNodeValue(), dvf2);
                    }
                    if ((node2 = namedNodeMap.getNamedItem(string2 = bhxw)) == null) {
                        throw new aci("Node '" + string2 + "' not found.");
                    }
                    ArrayList arrayList2 = ner.rzj();
                    StringTokenizer stringTokenizer = new StringTokenizer(node2.getNodeValue(), ",");
                    while (stringTokenizer.hasMoreTokens()) {
                        arrayList2.add(stringTokenizer.nextToken());
                    }
                    dvf2.zoj = arrayList2;
                    string2 = ccfr;
                    node2 = namedNodeMap.getNamedItem(string2);
                    if (node2 != null) {
                        dvf2.ccek = node2.getNodeValue();
                    }
                    if ((node2 = lrq.aad(string2 = bhxp, node)) == null) {
                        throw new aci("Node '" + string2 + "' not found.");
                    }
                    dvf2.mop = this.aeg(node2);
                    string2 = bhxq;
                    node2 = lrq.aad(string2, node);
                    if (node2 == null) {
                        throw new aci("Node '" + string2 + "' not found.");
                    }
                    dvf2.moq = this.aeg(node2);
                    string2 = bhxr;
                    node2 = lrq.aad(string2, node);
                    if (node2 == null) {
                        throw new aci("Node '" + string2 + "' not found.");
                    }
                    dvf2.mor = this.aeg(node2);
                    string2 = bhxs;
                    node2 = lrq.aad(string2, node);
                    if (node2 == null) {
                        throw new aci("Node '" + string2 + "' not found.");
                    }
                    dvf2.mos = this.aeg(node2);
                    arrayList.add(dvf2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of tileinfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
        return arrayList;
    }

    private void aaa(String string, dvf dvf2) {
        if (string == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        while (stringTokenizer.hasMoreTokens()) {
            float f;
            String string2 = stringTokenizer.nextToken().trim();
            if (string2.length() == 0) continue;
            int n = string2.indexOf(58);
            String string3 = n >= 0 ? string2.substring(0, n).trim() : string2;
            String string4 = n >= 0 ? string2.substring(n + 1).trim() : "1";
            int n2 = this.byw(string3);
            if (n2 < 0) continue;
            try {
                f = Float.parseFloat(string4);
            }
            catch (NumberFormatException numberFormatException) {
                f = 1.0f;
            }
            arrayList.add(n2);
            arrayList2.add(Float.valueOf(f));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        dvf2.ccel = new int[arrayList.size()];
        dvf2.ccem = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            dvf2.ccel[i] = (Integer)arrayList.get(i);
            dvf2.ccem[i] = ((Float)arrayList2.get(i)).floatValue();
        }
    }

    private int byw(String string) {
        if (string == null) {
            return -1;
        }
        if ((string = string.trim()).length() == 0) {
            return -1;
        }
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            SFEnvironment$AllowedEffects[] sFEnvironment$AllowedEffectsArray = SFEnvironment$AllowedEffects.values();
            for (int i = 0; i < sFEnvironment$AllowedEffectsArray.length; ++i) {
                if (!sFEnvironment$AllowedEffectsArray[i].name().equalsIgnoreCase(string)) continue;
                return i;
            }
            return -1;
        }
    }

    private List aeg(Node node) {
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac(bhxt, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if (namedNodeMap == null) continue;
            Node node3 = namedNodeMap.getNamedItem(bhxx);
            if (node3 == null) {
                throw new aci("Attribute 'File' has invalid value.");
            }
            arrayList.add(node3.getNodeValue());
        }
        return arrayList;
    }

    public List eem(int n) {
        ArrayList arrayList = ner.rzj();
        List list = this.qov();
        if (list == null) {
            return arrayList;
        }
        for (dvf dvf2 : list) {
            if (dvf2.ccel == null || dvf2.zoj == null) continue;
            boolean bl = false;
            for (int n2 : dvf2.ccel) {
                if (n2 != n) continue;
                bl = true;
                break;
            }
            if (!bl) continue;
            int[] nArray = new int[dvf2.zoj.size()];
            for (int i = 0; i < dvf2.zoj.size(); ++i) {
                nArray[i] = SFDarkfallConfig.bqs(((String)dvf2.zoj.get(i)).toLowerCase());
            }
            arrayList.add(nArray);
        }
        return arrayList;
    }

    public Map qox() {
        Map map2 = ner.rzk();
        brz brz2 = new brz();
        Object object = "dungeon_lightsetting.xml";
        Object object2 = new lqo((String)object);
        Object object3 = this.bhv((String)object);
        Object object4 = new SFEnvironment();
        for (Object object5 : object3.values()) {
            if (!(object5 instanceof dvk)) continue;
            brz2.aaa((SFEnvironment)object4, (dvk)object5, 259, 60);
            brz2.aaa((SFEnvironment)object4, (dvk)object5, 28, 60);
            brz2.aaa((SFEnvironment)object4, (dvk)object5, 1296, 60);
            brz2.aaa((SFEnvironment)object4, (dvk)object5, 28, 60);
        }
        ArrayList arrayList = ner.rzj();
        arrayList.add(object4);
        map2.put(1, arrayList);
        object = this.qov();
        object2 = object.iterator();
        while (object2.hasNext()) {
            object3 = (dvf)object2.next();
            object4 = ner.rzj();
            int n = 0;
            while (true) {
                Object object5;
                object5 = new SFEnvironment();
                int n2 = 0;
                if (((dvf)object3).mop.size() > n) {
                    this.aaa(brz2, (SFEnvironment)object5, (String)((dvf)object3).mop.get(n), 259);
                    ++n2;
                }
                if (((dvf)object3).moq.size() > n) {
                    this.aaa(brz2, (SFEnvironment)object5, (String)((dvf)object3).moq.get(n), 360);
                    ++n2;
                }
                if (((dvf)object3).mor.size() > n) {
                    this.aaa(brz2, (SFEnvironment)object5, (String)((dvf)object3).mor.get(n), 1296);
                    ++n2;
                }
                if (((dvf)object3).mos.size() > n) {
                    this.aaa(brz2, (SFEnvironment)object5, (String)((dvf)object3).mos.get(n), 28);
                    ++n2;
                }
                ((SFEnvironment)object5).axs(((dvf)object3).zoi);
                ((SFEnvironment)object5).aac(((dvf)object3).ccel, ((dvf)object3).ccem);
                if (n2 == 0) {
                    if (object4.size() <= 1) break;
                    break;
                }
                object4.add(object5);
                ++n;
            }
            for (String string : ((dvf)object3).zoj) {
                int n3 = SFDarkfallConfig.bqs(string.toLowerCase());
                if (string.equals("u19")) {
                    // empty if block
                }
                if (map2.get(n3) != null) assert (false) : "TileID already exists in map.";
                map2.put(n3, object4);
            }
        }
        assert (map2.size() == 1025) : "WeatherSettings.size() = " + map2.size();
        return map2;
    }

    private void aaa(brz brz2, SFEnvironment sFEnvironment, String string, int n) {
        assert (string != null);
        Map map2 = this.bhv(string);
        for (SFObject sFObject : map2.values()) {
            if (!(sFObject instanceof dvk)) continue;
            brz2.aaa(sFEnvironment, (dvk)sFObject, n, 60);
        }
    }

    private Map bhv(String string) {
        brk.aae(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        brk.aae(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/environment/weather/" + string);
        Map map2 = this.bhya.aac(lqo2, "environment/weather/" + string, false);
        return map2;
    }

    public Map qoy() {
        Map map2 = ner.rzk();
        List list = this.qow();
        for (dvf dvf2 : list) {
            brr brr2 = new brr();
            brr2.moq = dvf2.moq;
            brr2.mos = dvf2.mos;
            brr2.mop = dvf2.mop;
            brr2.mor = dvf2.mor;
            List list2 = dvf2.zoj;
            for (String string : list2) {
                int n = SFDarkfallConfig.bqs(string.toLowerCase());
                if (string.equals("u19")) {
                    // empty if block
                }
                if (map2.get(n) != null) assert (false) : "TileID already exists in map.";
                map2.put(n, brr2);
            }
        }
        assert (map2.size() == 1024) : "WeatherSettings.size() = " + map2.size();
        return map2;
    }
}

