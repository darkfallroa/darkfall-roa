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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public class bva {
    private static final boolean bX = true;
    private hhc bi = new hhc(0, 1);
    private Set cRZ = kvs.cgA();
    private boolean cSa = false;
    private final String bj = "Could not parse Node = ";

    public bva() {
        if (hip.bqD() || hip.bqA()) {
            this.cSa = true;
        }
    }

    public void aX() {
        Map map2;
        String string;
        String string2 = "";
        int n2 = 0;
        if (this.cSa) {
            string2 = "filtered_";
        }
        if (hip.bqB()) {
            return;
        }
        this.cRZ.clear();
        String string3 = "xml-files/zones/";
        if (!hip.icU && (hip.bqz() || hip.bqA() || hip.bqE())) {
            string = string3 + "dynamic_objects_effects.xml";
            if (hip.bqE()) {
                n2 = SFJNIUtils.lsb.globalMutexOpen("Effects");
                SFJNIUtils.lsb.globalMutexLock(n2, -1);
            }
            map2 = this.l(string);
            if (hip.bqE()) {
                SFJNIUtils.lsb.globalMutexUnlock(n2);
                SFJNIUtils.lsb.globalMutexClose(n2);
            }
            krb.kHR.clear();
            krb.kHR.putAll(map2);
        }
        if (hip.bqD() || hip.bqA() || hip.bqE()) {
            string = string3 + string2 + "dynamic_objects_vendors.xml";
            if (!kqo.qG(string)) {
                string = string3 + "dynamic_objects_vendors.xml";
            }
            if (hip.bqE()) {
                n2 = SFJNIUtils.lsb.globalMutexOpen("Vendors");
                SFJNIUtils.lsb.globalMutexLock(n2, -1);
            }
            map2 = this.l(string);
            if (hip.bqE()) {
                SFJNIUtils.lsb.globalMutexUnlock(n2);
                SFJNIUtils.lsb.globalMutexClose(n2);
            }
            krb.kHT.clear();
            krb.kHT.putAll(map2);
        }
        if (hip.bqy() || hip.bqA() || hip.bqE()) {
            string = string3 + string2 + "dynamic_objects_spawnpoints.xml";
            if (!kqo.qG(string)) {
                string = string3 + "dynamic_objects_spawnpoints.xml";
            }
            if (hip.bqE()) {
                n2 = SFJNIUtils.lsb.globalMutexOpen("Spawnpoints");
                SFJNIUtils.lsb.globalMutexLock(n2, -1);
            }
            map2 = this.l(string);
            if (hip.bqE()) {
                SFJNIUtils.lsb.globalMutexUnlock(n2);
                SFJNIUtils.lsb.globalMutexClose(n2);
            }
            krb.kHS.clear();
            krb.kHS.putAll(map2);
        }
        if (hip.bqD() || hip.bqA() || hip.bqE()) {
            string = string3 + string2 + "dynamic_objects_bindstones.xml";
            if (!kqo.qG(string)) {
                string = string3 + "dynamic_objects_bindstones.xml";
            }
            if (hip.bqE()) {
                n2 = SFJNIUtils.lsb.globalMutexOpen("Bindstones");
                SFJNIUtils.lsb.globalMutexLock(n2, -1);
            }
            map2 = this.l(string);
            if (hip.bqE()) {
                SFJNIUtils.lsb.globalMutexUnlock(n2);
                SFJNIUtils.lsb.globalMutexClose(n2);
            }
            krb.kHU.clear();
            krb.kHU.putAll(map2);
        }
        if (hip.bqD() || hip.bqA() || hip.bqE()) {
            string = string3 + "dynamic_objects_guardtowers.xml";
            if (hip.bqE()) {
                n2 = SFJNIUtils.lsb.globalMutexOpen("GuardTowers");
                SFJNIUtils.lsb.globalMutexLock(n2, -1);
            }
            map2 = this.l(string);
            if (hip.bqE()) {
                SFJNIUtils.lsb.globalMutexUnlock(n2);
                SFJNIUtils.lsb.globalMutexClose(n2);
            }
            krb.kHV.clear();
            krb.kHV.putAll(map2);
        }
        if (hip.bqD() || hip.bqA() || hip.bqE()) {
            string = string3 + "dynamic_objects_portals.xml";
            if (hip.bqE()) {
                n2 = SFJNIUtils.lsb.globalMutexOpen("Portals");
                SFJNIUtils.lsb.globalMutexLock(n2, -1);
            }
            map2 = this.l(string);
            if (hip.bqE()) {
                SFJNIUtils.lsb.globalMutexUnlock(n2);
                SFJNIUtils.lsb.globalMutexClose(n2);
            }
            krb.kHW.clear();
            krb.kHW.putAll(map2);
        }
        if (hip.bqz() || hip.bqE() || hip.bqA()) {
            string = string3 + "dynamic_objects_sound_emitters.xml";
            map2 = this.l(string);
            krb.kHX.clear();
            krb.kHX.putAll(map2);
        }
    }

    public Map l(String string) {
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return kvs.cgz();
        }
        try {
            return this.a(document, kqo.qK(string));
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
    }

    private Map a(Document document, String string) {
        Map map2 = kvs.cgz();
        Node node = jqv.f("SFLevelInfoFile", document);
        if (node == null) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Vrong Version [" + hhc2 + "]. Supported Version = " + this.bi);
        }
        String string2 = "Level";
        List list = this.b(node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        Node node2 = null;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string2 = "Guid";
            node2 = (Node)iterator.next();
            Node node3 = jqv.f(string2, node2);
            if (node3 == null) {
                // empty if block
            }
            Integer n2 = jqv.dO(node3);
            string2 = "LevelObjectList";
            if ((node2 = jqv.f(string2, node2)) == null) {
                // empty if block
            }
            List list2 = this.c(node2);
            List list3 = (List)map2.get(n2);
            if (list3 == null) {
                map2.put(n2, list2);
                continue;
            }
            list3.addAll(list2);
        }
        return map2;
    }

    private List b(Node node) {
        ArrayList arrayList = kvs.cgy();
        String string = "Group";
        List list = jqv.h(string, node);
        if (!list.isEmpty()) {
            for (Node node2 : list) {
                string = "Level";
                arrayList.addAll(jqv.h(string, node2));
            }
        } else {
            string = "Level";
            arrayList.addAll(jqv.h(string, node));
        }
        return arrayList;
    }

    private List c(Node node) {
        ArrayList arrayList = kvs.cgy();
        String string = "SFLevelObjectSpecialEffect";
        List list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.J(node2));
        }
        string = "SFLevelObjectSpawnPoint";
        list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.f(node2));
        }
        string = "SFLevelObjectInteraction";
        list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.d(node2));
        }
        string = "SFLevelObjectBindstone";
        list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.K(node2));
        }
        string = "SFLevelObjectGuardTower";
        list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.L(node2));
        }
        string = "SFLevelObjectPortal";
        list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.e(node2));
        }
        string = "SFLevelObjectSoundEmitter";
        list = jqv.h(string, node);
        if (list == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.M(node2));
        }
        return arrayList;
    }

    private kjv J(Node node) {
        String string;
        int n2;
        kjv kjv2 = new kjv();
        String string2 = "SFEffectType";
        Node node2 = jqv.f(string2, node);
        if (node2 == null) {
            // empty if block
        }
        if ((n2 = lut.Q(string = jqv.dJ(node2))) < 0) {
            assert (false);
            throw new arb("Could not parse Node = " + string2 + ": Invalid Effect Name = " + string);
        }
        kjv2.ab(n2);
        string2 = "TargetPosition";
        node2 = jqv.f(string2, node);
        if (node2 == null) {
            assert (false);
            throw new arb("Could not parse Node = " + string2);
        }
        kjv2.setTargetPosition(jqv.dS(node2));
        string2 = "SourcePosition";
        node2 = jqv.f(string2, node);
        if (node2 != null) {
            kjv2.setSourcePosition(jqv.dS(node2));
        }
        return kjv2;
    }

    private git d(Node node) {
        git git2 = new git();
        String string = "DescriptionFilename";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        git2.m(jqv.dJ(node2));
        string = "SFGUID";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        SFGUID sFGUID = jqv.dZ(node2);
        git2.setGUID(bvd.i(sFGUID, lp.hR().getNodeID()));
        string = "Position";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        git2.setPosition(jqv.dS(node2));
        string = "Rotation";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        git2.setRotation(jqv.dS(node2));
        return git2;
    }

    private dzy K(Node node) {
        dzy dzy2 = new dzy();
        String string = "SFResourceName";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        dzy2.setResourceName(jqv.dJ(node2));
        string = "SFName";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        dzy2.setName(jqv.dJ(node2));
        string = "Position";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        dzy2.setPosition(jqv.dS(node2));
        string = "Rotation";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        dzy2.setRotation(jqv.dS(node2));
        return dzy2;
    }

    private bgt L(Node node) {
        bgt bgt2 = new bgt();
        String string = "SFResourceName";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        bgt2.setResourceName(jqv.dJ(node2));
        string = "Position";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        bgt2.setPosition(jqv.dS(node2));
        string = "Rotation";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        bgt2.setRotation(jqv.dS(node2));
        return bgt2;
    }

    private kjx e(Node node) {
        kjx kjx2 = new kjx();
        String string = "SFResourceName";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        kjx2.ResourceName = jqv.dJ(node2);
        string = "Position";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        kjx2.Position = jqv.dS(node2);
        string = "Rotation";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        kjx2.Rotation = jqv.dS(node2);
        string = "DisplayName";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        kjx2.DisplayName = jqv.dJ(node2);
        string = "KeyResource";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        kjx2.dc = jqv.dJ(node2);
        string = "NeedsKey";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        kjx2.db = jqv.dQ(node2);
        ArrayList arrayList = kvs.cgy();
        string = "Targets";
        node2 = jqv.f(string, node);
        NodeList nodeList = node2.getChildNodes();
        Node node3 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node3 = nodeList.item(i2);
            if (!node3.getNodeName().equals("Target")) continue;
            arrayList.add(jqv.dS(node3));
        }
        kjx2.da = arrayList.toArray(new SFVector3[arrayList.size()]);
        assert (!arrayList.isEmpty()) : "Portal [" + kjx2.DisplayName + "] has no targets!";
        return kjx2;
    }

    private dhi f(Node node) {
        dhi dhi2 = new dhi();
        String string = "DescriptionFilename";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        dhi2.m(jqv.dJ(node2));
        string = "SFGUID";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        SFGUID sFGUID = jqv.dZ(node2);
        if (hip.bqA()) {
            dhi2.setGUID(bvd.i(sFGUID, 7000));
        } else if (hip.bqy()) {
            dhi2.setGUID(null);
        } else {
            dhi2.setGUID(bvd.i(sFGUID, lp.hR().getNodeID()));
        }
        string = "Position";
        node2 = jqv.f(string, node);
        if (node2 == null) {
            // empty if block
        }
        dhi2.setPosition(jqv.dS(node2));
        return dhi2;
    }

    private bia M(Node node) {
        bia bia2 = new bia();
        bia2.E(node);
        return bia2;
    }
}

