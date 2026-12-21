// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public class ltw {
    private static final boolean bhxi = true;
    private nmk hlo = new nmk(0, 1);
    private Set bhxj = ner.rzl();
    private boolean bhxk = false;
    private final String bhxl = "Could not parse Node = ";

    public ltw() {
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah()) {
            this.bhxk = true;
        }
    }

    public void qou() {
        Map map2;
        String string;
        String string2 = "";
        long l = 0L;
        if (this.bhxk) {
            string2 = "filtered_";
        }
        if (SFDarkfallConfig.sai()) {
            return;
        }
        this.bhxj.clear();
        String string3 = "xml-files/zones/";
        if (!SFDarkfallConfig.bpik && (SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam())) {
            string = string3 + "dynamic_objects_effects.xml";
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("Effects");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dgu.clear();
            ahe.dgu.putAll(map2);
        }
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + string2 + "dynamic_objects_vendors.xml";
            if (!lqq.bey(string)) {
                string = string3 + "dynamic_objects_vendors.xml";
            }
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("Vendors");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dgw.clear();
            ahe.dgw.putAll(map2);
        }
        if (SFDarkfallConfig.saf() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + string2 + "dynamic_objects_spawnpoints.xml";
            if (!lqq.bey(string)) {
                string = string3 + "dynamic_objects_spawnpoints.xml";
            }
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("Spawnpoints");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dgv.clear();
            ahe.dgv.putAll(map2);
        }
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + string2 + "dynamic_objects_bindstones.xml";
            if (!lqq.bey(string)) {
                string = string3 + "dynamic_objects_bindstones.xml";
            }
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("Bindstones");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dgx.clear();
            ahe.dgx.putAll(map2);
        }
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + string2 + "dynamic_objects_npc_cities.xml";
            if (!lqq.bey(string)) {
                string = string3 + "dynamic_objects_npc_cities.xml";
            }
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("NpcCities");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dhc.clear();
            ahe.dhc.putAll(map2);
        }
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + "dynamic_objects_guardtowers.xml";
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("GuardTowers");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dgz.clear();
            ahe.dgz.putAll(map2);
        }
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + "dynamic_objects_portals.xml";
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("Portals");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dha.clear();
            ahe.dha.putAll(map2);
        }
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            string = string3 + "dynamic_objects_gambling.xml";
            if (SFDarkfallConfig.sam()) {
                l = SFJNIUtils.bvkt.buf("Gambling");
                SFJNIUtils.bvkt.aad(l, -1);
            }
            map2 = this.bht(string);
            if (SFDarkfallConfig.sam()) {
                SFJNIUtils.bvkt.ack(l);
                SFJNIUtils.bvkt.acj(l);
            }
            ahe.dgy.clear();
            ahe.dgy.putAll(map2);
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sam() || SFDarkfallConfig.sah()) {
            string = string3 + "dynamic_objects_sound_emitters.xml";
            map2 = this.bht(string);
            ahe.dhb.clear();
            ahe.dhb.putAll(map2);
        }
    }

    public Map bht(String string) {
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return ner.rzk();
        }
        try {
            return this.aai(document, lqq.bfc(string));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
    }

    private Map aai(Document document, String string) {
        Map map2 = ner.rzk();
        Node node = lrq.aaa("SFLevelInfoFile", (Node)document);
        if (node == null) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
        }
        String string2 = "Level";
        List list = this.adv(node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        Node node2 = null;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string2 = "Guid";
            node2 = (Node)iterator.next();
            Node node3 = lrq.aaa(string2, node2);
            if (node3 == null) {
                // empty if block
            }
            Integer n = lrq.abd(node3);
            string2 = "LevelObjectList";
            if ((node2 = lrq.aaa(string2, node2)) == null) {
                // empty if block
            }
            List list2 = this.adw(node2);
            List list3 = (List)map2.get(n);
            if (list3 == null) {
                map2.put(n, list2);
                continue;
            }
            list3.addAll(list2);
        }
        return map2;
    }

    private List adv(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "Group";
        List list = lrq.aac(string, node);
        if (!list.isEmpty()) {
            for (Node node2 : list) {
                string = "Level";
                arrayList.addAll(lrq.aac(string, node2));
            }
        } else {
            string = "Level";
            arrayList.addAll(lrq.aac(string, node));
        }
        return arrayList;
    }

    private List adw(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "SFLevelObjectSpecialEffect";
        List list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.adx(node2));
        }
        string = "SFLevelObjectSpawnPoint";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aee(node2));
        }
        string = "SFLevelObjectInteraction";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.ady(node2));
        }
        string = "SFLevelObjectNpcCity";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.adz(node2));
        }
        string = "SFLevelObjectBindstone";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aea(node2));
        }
        string = "SFLevelObjectGambling";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aeb(node2));
        }
        string = "SFLevelObjectGuardTower";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aec(node2));
        }
        string = "SFLevelObjectPortal";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aed(node2));
        }
        string = "SFLevelObjectSoundEmitter";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aef(node2));
        }
        return arrayList;
    }

    private cga adx(Node node) {
        String string;
        int n;
        cga cga2 = new cga();
        String string2 = "SFEffectType";
        Node node2 = lrq.aaa(string2, node);
        if (node2 == null) {
            // empty if block
        }
        if ((n = SFSpecialEffectConstants.ago(string = lrq.aay(node2))) < 0) {
            assert (false);
            throw new aco("Could not parse Node = " + string2 + ": Invalid Effect Name = " + string);
        }
        cga2.bdh(n);
        string2 = "TargetPosition";
        node2 = lrq.aaa(string2, node);
        if (node2 == null) {
            assert (false);
            throw new aco("Could not parse Node = " + string2);
        }
        cga2.adm(lrq.abh(node2));
        string2 = "SourcePosition";
        node2 = lrq.aaa(string2, node);
        if (node2 != null) {
            cga2.adl(lrq.abh(node2));
        }
        return cga2;
    }

    private cfv ady(Node node) {
        cfv cfv2 = new cfv();
        String string = "DescriptionFilename";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfv2.amd(lrq.aay(node2));
        string = "SFGUID";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        SFGUID sFGUID = lrq.abo(node2);
        cfv2.setGUID(net.acu(sFGUID, ngb.sbn().sbr()));
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfv2.setPosition(lrq.abh(node2));
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfv2.setRotation(lrq.abh(node2));
        return cfv2;
    }

    private cfw adz(Node node) {
        cfw cfw2 = new cfw();
        String string = "CityName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfw2.aev(lrq.aay(node2));
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfw2.setPosition(lrq.abh(node2));
        string = "SFRadius";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfw2.setRadius(lrq.aba(node2));
        return cfw2;
    }

    private cfs aea(Node node) {
        cfs cfs2 = new cfs();
        String string = "SFResourceName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfs2.setResourceName(lrq.aay(node2));
        string = "SFName";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfs2.setName(lrq.aay(node2));
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfs2.setPosition(lrq.abh(node2));
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfs2.setRotation(lrq.abh(node2));
        return cfs2;
    }

    private cft aeb(Node node) {
        cft cft2 = new cft();
        String string = "SFResourceName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cft2.ResourceName = lrq.aay(node2);
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cft2.Position = lrq.abh(node2);
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cft2.Rotation = lrq.abh(node2);
        return cft2;
    }

    private cfu aec(Node node) {
        cfu cfu2 = new cfu();
        String string = "SFResourceName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfu2.setResourceName(lrq.aay(node2));
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfu2.setPosition(lrq.abh(node2));
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfu2.setRotation(lrq.abh(node2));
        return cfu2;
    }

    private cfx aed(Node node) {
        cfx cfx2 = new cfx();
        String string = "SFResourceName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.ResourceName = lrq.aay(node2);
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.Position = lrq.abh(node2);
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.Rotation = lrq.abh(node2);
        string = "DisplayName";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.DisplayName = lrq.aay(node2);
        string = "KeyResource";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.oup = lrq.aay(node2);
        string = "NeedsKey";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.ouo = lrq.abf(node2);
        ArrayList arrayList = ner.rzj();
        string = "Targets";
        node2 = lrq.aaa(string, node);
        NodeList nodeList = node2.getChildNodes();
        Node node3 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node3 = nodeList.item(i);
            if (!node3.getNodeName().equals("Target")) continue;
            arrayList.add(lrq.abh(node3));
        }
        cfx2.oun = arrayList.toArray(new SFVector3[arrayList.size()]);
        assert (!arrayList.isEmpty()) : "Portal [" + cfx2.DisplayName + "] has no targets!";
        return cfx2;
    }

    private cfz aee(Node node) {
        cfz cfz2 = new cfz();
        String string = "DescriptionFilename";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfz2.amd(lrq.aay(node2));
        string = "SFGUID";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        SFGUID sFGUID = lrq.abo(node2);
        if (SFDarkfallConfig.sah()) {
            cfz2.setGUID(net.acu(sFGUID, 7000));
        } else if (SFDarkfallConfig.saf()) {
            cfz2.setGUID(null);
        } else {
            cfz2.setGUID(net.acu(sFGUID, ngb.sbn().sbr()));
        }
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfz2.setPosition(lrq.abh(node2));
        return cfz2;
    }

    private cfy aef(Node node) {
        cfy cfy2 = new cfy();
        cfy2.aaj(node);
        return cfy2;
    }
}

