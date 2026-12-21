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
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;

public class gyv {
    public static final String bv = "AreaSettings";
    public static final String hOd = "Area";
    public static final String hOe = "Sunrise";
    public static final String hOf = "Midday";
    public static final String hOg = "Sunset";
    public static final String hOh = "Midnight";
    public static final String hOi = "Music";
    public static final String hOj = "Name";
    public static final String hOk = "RandomEffect";
    public static final String hOl = "Tiles";
    public static final String cQx = "File";
    private static final boolean bX = true;
    private static final boolean hOm = true;
    private ktd na = new ktd();
    private final hhc ly = new hhc(0, 1, 0);

    public List bmf() {
        String string = "xml-files/zones/env_weather_settings.xml";
        return this.li(string);
    }

    public List bmg() {
        String string = "xml-files/zones/env_music_settings.xml";
        return this.li(string);
    }

    private List li(String string) {
        ArrayList arrayList = kvs.cgy();
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName(hOd);
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFEnvironmentAreaConfigParser", "loadTileInfoMap() No 'TileInfo' nodes found.");
                return null;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                jwc jwc2 = new jwc();
                try {
                    String string2 = null;
                    Node node = nodeList.item(i2);
                    string2 = hOj;
                    NamedNodeMap namedNodeMap = node.getAttributes();
                    Node node2 = namedNodeMap.getNamedItem(string2);
                    if (node2 == null) {
                        throw new fwd("Node '" + string2 + "' not found.");
                    }
                    jwc2.Name = node2.getNodeValue();
                    string2 = hOk;
                    node2 = namedNodeMap.getNamedItem(string2);
                    if (node2 != null) {
                        jwc2.jSX = Integer.parseInt(node2.getNodeValue());
                    }
                    if ((node2 = namedNodeMap.getNamedItem(string2 = hOl)) == null) {
                        throw new fwd("Node '" + string2 + "' not found.");
                    }
                    ArrayList arrayList2 = kvs.cgy();
                    StringTokenizer stringTokenizer = new StringTokenizer(node2.getNodeValue(), ",");
                    while (stringTokenizer.hasMoreTokens()) {
                        arrayList2.add(stringTokenizer.nextToken());
                    }
                    jwc2.jSY = arrayList2;
                    string2 = hOe;
                    node2 = jqv.i(string2, node);
                    if (node2 == null) {
                        throw new fwd("Node '" + string2 + "' not found.");
                    }
                    jwc2.UC = this.cd(node2);
                    string2 = hOf;
                    node2 = jqv.i(string2, node);
                    if (node2 == null) {
                        throw new fwd("Node '" + string2 + "' not found.");
                    }
                    jwc2.UD = this.cd(node2);
                    string2 = hOg;
                    node2 = jqv.i(string2, node);
                    if (node2 == null) {
                        throw new fwd("Node '" + string2 + "' not found.");
                    }
                    jwc2.UE = this.cd(node2);
                    string2 = hOh;
                    node2 = jqv.i(string2, node);
                    if (node2 == null) {
                        throw new fwd("Node '" + string2 + "' not found.");
                    }
                    jwc2.UF = this.cd(node2);
                    arrayList.add(jwc2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of tileinfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
        return arrayList;
    }

    private List cd(Node node) {
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h(hOi, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if (namedNodeMap == null) continue;
            Node node3 = namedNodeMap.getNamedItem(cQx);
            if (node3 == null) {
                throw new fwd("Attribute 'File' has invalid value.");
            }
            arrayList.add(node3.getNodeValue());
        }
        return arrayList;
    }

    public Map bmh() {
        Map map2 = kvs.cgz();
        ilt ilt2 = new ilt();
        Object object = "dungeon_lightsetting.xml";
        Object object2 = new jtz((String)object);
        Object object3 = this.lj((String)object);
        Object object4 = new fvx();
        for (Object object5 : object3.values()) {
            if (!(object5 instanceof dt)) continue;
            ilt2.a((fvx)object4, (dt)object5, 259, 60);
            ilt2.a((fvx)object4, (dt)object5, 28, 60);
            ilt2.a((fvx)object4, (dt)object5, 1296, 60);
            ilt2.a((fvx)object4, (dt)object5, 28, 60);
        }
        ArrayList arrayList = kvs.cgy();
        arrayList.add(object4);
        map2.put(1, arrayList);
        object = this.bmf();
        object2 = object.iterator();
        while (object2.hasNext()) {
            object3 = (jwc)object2.next();
            object4 = kvs.cgy();
            int n2 = 0;
            while (true) {
                Object object5;
                object5 = new fvx();
                int n3 = 0;
                if (((jwc)object3).UC.size() > n2) {
                    this.a(ilt2, (fvx)object5, (String)((jwc)object3).UC.get(n2), 259);
                    ++n3;
                }
                if (((jwc)object3).UD.size() > n2) {
                    this.a(ilt2, (fvx)object5, (String)((jwc)object3).UD.get(n2), 360);
                    ++n3;
                }
                if (((jwc)object3).UE.size() > n2) {
                    this.a(ilt2, (fvx)object5, (String)((jwc)object3).UE.get(n2), 1296);
                    ++n3;
                }
                if (((jwc)object3).UF.size() > n2) {
                    this.a(ilt2, (fvx)object5, (String)((jwc)object3).UF.get(n2), 28);
                    ++n3;
                }
                ((fvx)object5).uD(((jwc)object3).jSX);
                if (n3 == 0) {
                    if (object4.size() <= 1) break;
                    break;
                }
                object4.add(object5);
                ++n2;
            }
            for (String string : ((jwc)object3).jSY) {
                int n4 = hip.lJ(string.toLowerCase());
                if (string.equals("u19")) {
                    // empty if block
                }
                if (map2.get(n4) != null) assert (false) : "TileID already exists in map.";
                map2.put(n4, object4);
            }
        }
        assert (map2.size() == 1025) : "WeatherSettings.size() = " + map2.size();
        return map2;
    }

    private void a(ilt ilt2, fvx fvx2, String string, int n2) {
        assert (string != null);
        Map map2 = this.lj(string);
        for (kof kof2 : map2.values()) {
            if (!(kof2 instanceof dt)) continue;
            ilt2.a(fvx2, (dt)kof2, n2, 2);
        }
    }

    private Map lj(String string) {
        ejd.d(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        ejd.d(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        jtz jtz2 = new jtz(hip.igT + "xml-files/objectspace/" + "environment/weather/" + string);
        Map map2 = this.na.d(jtz2, "environment/weather/" + string, false);
        return map2;
    }

    public Map bmi() {
        Map map2 = kvs.cgz();
        List list = this.bmg();
        for (jwc jwc2 : list) {
            vx vx2 = new vx();
            vx2.UD = jwc2.UD;
            vx2.UF = jwc2.UF;
            vx2.UC = jwc2.UC;
            vx2.UE = jwc2.UE;
            List list2 = jwc2.jSY;
            for (String string : list2) {
                int n2 = hip.lJ(string.toLowerCase());
                if (string.equals("u19")) {
                    // empty if block
                }
                if (map2.get(n2) != null) assert (false) : "TileID already exists in map.";
                map2.put(n2, vx2);
            }
        }
        assert (map2.size() == 1024) : "WeatherSettings.size() = " + map2.size();
        return map2;
    }
}

