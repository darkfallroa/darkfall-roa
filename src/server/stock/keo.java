// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime$DayPeriods;

public class keo {
    public static final hhc hLo = new hhc(0, 2, 0);
    private final kkn sh = new kkn();
    private final eph knB = new eph();
    private final xb hLp = new xb();
    private final hst knC = new hst();
    private final jmk knD = new jmk();
    private final fca knE = new fca();
    private static dux ResourceTree = hsj.bvJ();
    private static dux Xl = hsj.bvK();
    private final hdl hqc;
    private final bhk avl;
    private final boolean blh;
    private final boolean knF = false;
    private final Map knG = kvs.cgz();

    public keo(hdl hdl2, boolean bl2) {
        this.hqc = hdl2;
        this.blh = bl2;
        this.avl = new bhk(this.blh);
    }

    public bhk boV() {
        return this.avl;
    }

    public static void qg(String string) {
        String string2 = "xml-files/server/resource/" + string + ".xml";
        try {
            Document document = jqv.pK(string2);
            jqv.c(document, hLo);
            Node node = jqv.i("SFResource", document);
            Node node2 = jqv.f("MonsterInfo", node);
            if (node2 != null) {
                List list = jqv.h("SFSkill", node);
                if (list.isEmpty()) {
                    // empty if block
                }
                keo.a(hsj.bvJ().getType(string), node2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }

    public static void qh(String string) {
        String string2 = "xml-files/server/resource/" + string + ".xml";
        try {
            Document document = jqv.pK(string2);
            jqv.c(document, hLo);
            Node node = jqv.i("SFResource", document);
            Node node2 = jqv.i("WildlifeInfo", node);
            keo.b(hsj.bvJ().getType(string), node2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }

    public gcu h(String string, String string2, boolean bl2) {
        String string3 = string + "/" + string2;
        if (!kqo.qG(string3)) {
            throw new iyg("File '" + string3 + "' was not found.");
        }
        try {
            Document document = jqv.pK(string3);
            jqv.c(document, hLo);
            Node node = jqv.i("SFResource", document);
            Node node2 = jqv.i("SFObjectName", node);
            int n2 = this.er(node2);
            if (!this.blh) {
                switch (n2) {
                    case 84: {
                        grm grm2 = new grm();
                        this.a(node, grm2);
                        return grm2;
                    }
                    case 86: {
                        gvv gvv2 = new gvv();
                        this.a(node, gvv2);
                        return gvv2;
                    }
                    case 93: {
                        fth fth2 = new fth();
                        this.a(node, fth2);
                        return fth2;
                    }
                    case 125: {
                        era era2 = new era();
                        this.a(node, era2);
                        return era2;
                    }
                    case 111: {
                        gn gn2 = new gn();
                        this.a(node, gn2);
                        return gn2;
                    }
                    case 112: {
                        aun aun2 = new aun();
                        this.a(node, aun2);
                        return aun2;
                    }
                    case 114: {
                        dll dll2 = new dll();
                        this.a(node, dll2);
                        return dll2;
                    }
                    case 134: {
                        acd acd2 = new acd();
                        this.a(node, acd2);
                        return acd2;
                    }
                }
                throw new arb("Invalid ObjectType found: " + n2);
            }
            switch (n2) {
                case 30: {
                    gcu gcu2 = new gcu(this.blh);
                    this.a(node, gcu2, string, bl2);
                    return gcu2;
                }
                case 92: {
                    mp mp2 = new mp(this.blh);
                    this.a(node, mp2, string, bl2);
                    return mp2;
                }
                case 86: {
                    khe khe2 = new khe();
                    this.a(node, khe2, string, bl2);
                    return khe2;
                }
                case 84: {
                    feg feg2 = new feg();
                    this.a(node, feg2, string, bl2);
                    return feg2;
                }
                case 85: {
                    aje aje2 = new aje();
                    this.a(node, aje2, string, bl2);
                    return aje2;
                }
                case 93: {
                    ihj ihj2 = new ihj();
                    this.a(node, ihj2, string, bl2);
                    return ihj2;
                }
                case 96: {
                    jlu jlu2 = new jlu();
                    this.a(node, jlu2, string, bl2);
                    return jlu2;
                }
                case 99: {
                    fwj fwj2 = new fwj();
                    this.a(node, fwj2, string, bl2);
                    return fwj2;
                }
                case 100: {
                    iax iax2 = new iax();
                    this.a(node, iax2, string, bl2);
                    return iax2;
                }
                case 139: {
                    fot fot2 = new fot();
                    this.a(node, fot2, string, bl2);
                    return fot2;
                }
                case 101: {
                    kiy kiy2 = new kiy();
                    this.a(node, kiy2, string, bl2);
                    return kiy2;
                }
                case 102: {
                    kje kje2 = new kje();
                    this.a(node, kje2, string, bl2);
                    return kje2;
                }
                case 124: {
                    dqt dqt2 = new dqt();
                    this.a(node, dqt2, string, bl2);
                    return dqt2;
                }
                case 103: {
                    lwh lwh2 = new lwh();
                    this.a(node, lwh2, string, bl2);
                    return lwh2;
                }
                case 108: {
                    idp idp2 = new idp();
                    this.a(node, idp2, string, bl2);
                    return idp2;
                }
                case 117: {
                    duc duc2 = new duc();
                    this.a(node, duc2, string, bl2);
                    return duc2;
                }
                case 111: {
                    exk exk2 = new exk();
                    this.a(node, exk2, string, bl2);
                    return exk2;
                }
                case 125: {
                    akr akr2 = new akr();
                    this.a(node, akr2, string, bl2);
                    return akr2;
                }
                case 112: {
                    imz imz2 = new imz();
                    this.a(node, imz2, string, bl2);
                    return imz2;
                }
                case 114: {
                    beo beo2 = new beo();
                    this.a(node, beo2, string, bl2);
                    return beo2;
                }
                case 115: {
                    hty hty2 = new hty();
                    hty2.setObjectType(n2);
                    this.a(node, hty2, string, bl2);
                    return hty2;
                }
                case 116: {
                    bfv bfv2 = new bfv();
                    this.a(node, bfv2, string, bl2);
                    return bfv2;
                }
                case 129: {
                    fxj fxj2 = new fxj();
                    this.a(node, fxj2, string, bl2);
                    return fxj2;
                }
                case 130: {
                    mar mar2 = new mar();
                    this.a(node, mar2, string, bl2);
                    return mar2;
                }
                case 131: {
                    htk htk2 = new htk();
                    this.a(node, htk2, string, bl2);
                    return htk2;
                }
                case 132: {
                    gmk gmk2 = new gmk();
                    this.a(node, gmk2, string, bl2);
                    return gmk2;
                }
                case 133: {
                    frf frf2 = new frf();
                    this.a(node, frf2, string, bl2);
                    return frf2;
                }
                case 146: {
                    jft jft2 = new jft();
                    this.a(node, jft2, string, bl2);
                    return jft2;
                }
                case 134: {
                    bdp bdp2 = new bdp();
                    this.a(node, bdp2, string, bl2);
                    return bdp2;
                }
                case 136: {
                    jvb jvb2 = new jvb();
                    this.a(node, jvb2, string, bl2);
                    return jvb2;
                }
                case 137: {
                    gfp gfp2 = new gfp();
                    this.a(node, gfp2, string, bl2);
                    return gfp2;
                }
                case 143: {
                    ieb ieb2 = new ieb();
                    this.a(node, ieb2, string, bl2);
                    return ieb2;
                }
                case 145: {
                    th th2 = new th();
                    this.a(node, th2, string, bl2);
                    return th2;
                }
            }
            throw new arb("Invalid ObjectType found: " + n2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string3 + "' failed.", iyg2);
        }
    }

    private static void a(Integer n2, Node node) {
        String[] stringArray;
        Object object;
        auo auo2 = new auo();
        Node node2 = jqv.f("LevelUpName", node);
        if (node2 != null) {
            object = jqv.dJ(node2);
            auo2.cK((String)object);
        }
        if ((node2 = jqv.f("Alignment", node)) != null) {
            int n3 = jqv.dO(node2);
            auo2.setAlignment(n3);
        }
        if ((node2 = jqv.f("KillOnSightList", node)) != null) {
            object = kvs.cgA();
            stringArray = jqv.h("SFResourceName", node2);
            for (int i2 = 0; i2 < stringArray.size(); ++i2) {
                Node node3 = (Node)stringArray.get(i2);
                String string = jqv.dJ(node3);
                int n4 = hsj.bvJ().getType(string);
                List list = hsj.bvJ().a(hsj.bvJ().pi(n4), true);
                if (list == null || list.isEmpty()) {
                    object.add(n4);
                    continue;
                }
                for (fcv fcv2 : list) {
                    object.add(fcv2.getType());
                }
            }
            auo2.h((Set)object);
        }
        if ((node2 = jqv.f("Type", node)) != null) {
            object = jqv.dJ(node2);
            stringArray = SFAIMonsterInfo$SpecialTypes.getValue((String)object);
            auo2.a((SFAIMonsterInfo$SpecialTypes)stringArray);
        }
        if ((node2 = jqv.f("HearingRange", node)) != null) {
            float f2 = jqv.dL(node2);
            auo2.bE(f2);
        }
        if ((node2 = jqv.f("SenseOfSmell", node)) != null) {
            boolean bl2 = jqv.dQ(node2);
            auo2.bM(bl2);
        }
        if ((node2 = jqv.f("FieldOfView", node)) != null) {
            int n5 = jqv.dO(node2);
            stringArray = SFAIConstants$SFAIMonsterFOV.getValue(n5);
            auo2.a((SFAIConstants$SFAIMonsterFOV)stringArray);
        }
        if ((node2 = jqv.f("MeleePrimaryAnimation", node)) != null) {
            boolean bl3 = jqv.dQ(node2);
            auo2.bJ(bl3);
        }
        if ((node2 = jqv.f("RangePrimaryAnimation", node)) != null) {
            boolean bl4 = jqv.dQ(node2);
            auo2.bL(bl4);
        }
        if ((node2 = jqv.f("SpecialPrimaryAnimation", node)) != null) {
            boolean bl5 = jqv.dQ(node2);
            auo2.bK(bl5);
        }
        if ((node2 = jqv.f("AffectedByFear", node)) != null) {
            boolean bl6 = jqv.dQ(node2);
            auo2.bI(bl6);
        }
        if ((node2 = jqv.f("VisionType", node)) != null) {
            String string = jqv.dJ(node2);
            stringArray = SFAIConstants$SFAIVisionType.getValue(string);
            auo2.a((SFAIConstants$SFAIVisionType)stringArray);
        }
        if ((node2 = jqv.f("ActiveDayPeriods", node)) != null) {
            String string = jqv.dJ(node2);
            stringArray = string.split(" ");
            SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray = new SFGameTime$DayPeriods[stringArray.length];
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                sFGameTime$DayPeriodsArray[i3] = SFGameTime$DayPeriods.getValue(stringArray[i3]);
            }
            auo2.a(sFGameTime$DayPeriodsArray);
        }
        hsj.bwl().put(n2, auo2);
    }

    private static void b(Integer n2, Node node) {
        List list;
        int n3;
        String string;
        Node node2;
        int n4;
        List list2;
        Set set;
        als als2 = new als();
        Node node3 = jqv.i("ProximityFrequency", node);
        als2.aHe = jqv.dL(node3);
        node3 = jqv.i("ProximityRadius", node);
        als2.aHf = jqv.dL(node3);
        node3 = jqv.i("RunSpeed", node);
        als2.aHh = jqv.dL(node3);
        node3 = jqv.i("WalkSpeed", node);
        als2.aHi = jqv.dL(node3);
        node3 = jqv.i("PackSize", node);
        als2.aHg = jqv.dO(node3);
        node3 = jqv.i("UseSlopeRotation", node);
        als2.aHj = jqv.dQ(node3);
        node3 = jqv.i("AllowRun", node);
        als2.aHk = jqv.dQ(node3);
        node3 = jqv.f("AfraidOf", node);
        if (node3 != null) {
            set = kvs.cgA();
            list2 = jqv.h("SFResourceName", node3);
            for (n4 = 0; n4 < list2.size(); ++n4) {
                node2 = (Node)list2.get(n4);
                string = jqv.dJ(node2);
                n3 = hsj.bvJ().getType(string);
                list = hsj.bvJ().a(hsj.bvJ().pi(n3), true);
                if (list == null || list.isEmpty()) {
                    set.add(n3);
                    continue;
                }
                for (fcv fcv2 : list) {
                    set.add(fcv2.getType());
                }
            }
            als2.g(set);
        }
        if ((node3 = jqv.f("AttractedTo", node)) != null) {
            set = kvs.cgA();
            list2 = jqv.h("SFResourceName", node3);
            for (n4 = 0; n4 < list2.size(); ++n4) {
                node2 = (Node)list2.get(n4);
                string = jqv.dJ(node2);
                n3 = hsj.bvJ().getType(string);
                list = hsj.bvJ().a(hsj.bvJ().pi(n3), true);
                if (list == null || list.isEmpty()) {
                    set.add(n3);
                    continue;
                }
                for (fcv fcv2 : list) {
                    set.add(fcv2.getType());
                }
            }
            als2.f(set);
        }
        hsj.bwm().put(n2, als2);
    }

    private void a(Node node, gcu gcu2, String string, boolean bl2) {
        List list;
        Object object;
        assert (node != null);
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("ResourceType is invalid.");
        }
        gcu2.S(n2);
        node2 = jqv.i("SFQuantity", node);
        int n3 = jqv.dO(node2);
        if (n3 < 0) {
            throw new fwd("Quantity is invalid.");
        }
        gcu2.aa(n3);
        cex cex2 = (cex)ResourceTree.pi(n2);
        String string2 = cex2.bv();
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("MeshFileName is not defined for resource '" + ResourceTree.getName(n2) + "'");
        }
        node2 = jqv.i("SFMeshObjectInfo", node);
        ljh ljh2 = this.e(node2, string2, bl2);
        gcu2.a(ljh2);
        if (!bl2) {
            node2 = jqv.i("SFObjectGUID", node);
            object = jqv.dZ(node2);
            if (object == null) {
                throw new fwd("Node 'SFObjectGUID' has invalid value.");
            }
            gcu2.setGUID((SFGUID)object);
        }
        if ((object = this.sh.ex(node)) != null && object.size() > 0) {
            int n4 = object.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                gcu2.aup().d((dsy)object.get(i2));
            }
        }
        if (!(list = jqv.h("SFExtraAbility", node)).isEmpty()) {
            ilc ilc2 = null;
            int n5 = list.size();
            for (int i3 = 0; i3 < n5; ++i3) {
                try {
                    ilc2 = this.f((Node)list.get(i3), bl2);
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of 'SFExtraAbility' node " + i3 + " failed.", iyg2);
                }
                gcu2.b(ilc2);
            }
        }
        if (gcu2.eo() > 1) {
            gcu2.bbh();
        }
    }

    private void a(Node node, drx drx2, String string, boolean bl2) {
        this.a(node, (gcu)drx2, string, bl2);
        Node node2 = jqv.i("SFInventoryManager", node);
        this.a(node2, drx2, drx2.eR(), string, bl2);
        List list = jqv.h("SFSkill", node);
        if (!list.isEmpty()) {
            kor kor2 = null;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                kor2 = this.e((Node)list.get(i2), bl2);
                drx2.bi(kor2);
            }
        }
    }

    private void a(Node node, dll dll2) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("ResourceType is invalid.");
        }
        dll2.S(n2);
        node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string = "xml-files/client/resource/" + string;
        this.knD.a(string, dll2.cdd());
        List list = jqv.h("SFBobber", node);
        if (list.isEmpty()) {
            return;
        }
        gkn gkn2 = new gkn();
        gow gow2 = null;
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                gow2 = this.et((Node)list.get(i2));
                gkn2.a(gow2);
                continue;
            }
            catch (iyg iyg2) {
                throw new fwd("BobberNode " + i2 + " has invalid value.");
            }
        }
        yg yg2 = new yg();
        yg2.cD(n2);
        aay[] aayArray = new aay[]{gkn2, new fiz(), yg2, new jfd(), new db()};
        ((kui)dll2.cdd()).a(aayArray);
    }

    private void a(Node node, beo beo2, String string, boolean bl2) {
        this.a(node, (drx)beo2, string, bl2);
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string2 = "xml-files/server/resource/" + string2;
        this.knD.a(string2, beo2.cdd());
    }

    private void a(Node node, cgv cgv2) {
        assert (!cgv2.isServerObject());
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("ResourceType is invalid.");
        }
        cgv2.S(n2);
        node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string = "xml-files/client/resource/" + string;
        this.knD.a(string, cgv2.iH());
        if (!ResourceTree.isDescendant(cgv2.br(), lft.kYd)) {
            throw new iyg("Resource '" + cgv2.getResourceName() + "' is not a monster.");
        }
    }

    private void a(Node node, cgv cgv2, String string, boolean bl2) {
        assert (cgv2.isServerObject());
        this.a(node, (drx)cgv2, string, bl2);
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string2 = "xml-files/server/resource/" + string2;
        this.knD.a(string2, cgv2.iH());
        if (!ResourceTree.isDescendant(cgv2.br(), lft.kYd)) {
            throw new iyg("Resource '" + cgv2.getResourceName() + "' is not a monster.");
        }
        try {
            this.knC.AP(cgv2.br());
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of lootlist for resource '" + cgv2.getResourceName() + "' failed.", iyg2);
        }
    }

    private void a(Node node, jsx jsx2, String string, boolean bl2) {
        this.a(node, (gcu)jsx2, string, bl2);
        Node node2 = jqv.i("SFInventoryManager", node);
        this.a(node2, jsx2, jsx2.eR(), string, bl2);
    }

    private void a(Node node, duc duc2, String string, boolean bl2) {
        this.a(node, (jsx)duc2, string, bl2);
        duc2.S(lft.kYf);
        duc2.oP(lft.kYQ);
        duc2.gn(true);
        duc2.ad(7200.0);
    }

    private void a(Node node, grm grm2) {
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string = "xml-files/client/resource/" + string;
        this.knD.a(string, grm2.Tb());
    }

    private void a(Node node, feg feg2, String string, boolean bl2) {
        this.a(node, (gcu)feg2, string, bl2);
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string2 = "xml-files/server/resource/" + string2;
        this.knD.a(string2, feg2.Tb());
    }

    private void a(Node node, gvv gvv2) {
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string = "xml-files/client/resource/" + string;
        this.knD.a(string, gvv2.KN());
    }

    private void a(Node node, khe khe2, String string, boolean bl2) {
        this.a(node, (gcu)khe2, string, bl2);
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string2 = "xml-files/server/resource/" + string2;
        this.knD.a(string2, khe2.KN());
    }

    private void a(Node node, fth fth2) {
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string = "xml-files/client/resource/" + string;
        this.knD.a(string, fth2.bSy());
    }

    private void a(Node node, ihj ihj2, String string, boolean bl2) {
        this.a(node, (gcu)ihj2, string, bl2);
        Node node2 = jqv.i("SFObjectStateManagerFileName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        string2 = "xml-files/server/resource/" + string2;
        this.knD.a(string2, ihj2.bSy());
    }

    private void a(Node node, acd acd2) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("ResourceType is invalid.");
        }
        acd2.S(n2);
    }

    private void a(Node node, bdp bdp2, String string, boolean bl2) {
        this.a(node, (gcu)bdp2, string, bl2);
        if (!lft.Ky(bdp2.br())) {
            throw new iyg("Resource '" + bdp2.getResourceName() + "' is not a wildlife.");
        }
        try {
            this.knC.AP(bdp2.br());
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of lootlist for resource '" + bdp2.getResourceName() + "' failed.", iyg2);
        }
    }

    private int er(Node node) {
        assert (node != null);
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        for (int i2 = 0; i2 < kiv.kxa.length; ++i2) {
            if (!kiv.kxa[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static int es(Node node) {
        if (node == null) {
            throw new cml("ResourceNameNode is null.");
        }
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        if (string.equalsIgnoreCase("NULL")) {
            return 0;
        }
        return ResourceTree.getType(string);
    }

    private ljh e(Node node, String string, boolean bl2) {
        Object object;
        Object object2;
        Node node2;
        assert (node != null);
        assert (string != null);
        ljh ljh2 = new ljh();
        ljh2.setFileName(string);
        if (!bl2) {
            node2 = jqv.i("SFObjectGUID", node);
            object2 = jqv.dZ(node2);
            if (object2 == null) {
                throw new fwd("Node 'SFObjectGUID' has invalid value.");
            }
            ljh2.setGUID((SFGUID)object2);
        }
        if ((object2 = jqv.dJ(node2 = jqv.i("SFMeshName", node))) == null || ((String)object2).trim().equals("")) {
            throw new fwd("Node 'SFMeshName' has invalid value.");
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.getMeshType((String)object2);
        if (sFMeshObjectConstants$MeshTypes == null) {
            throw new fwd("MeshName '" + (String)object2 + "' is invalid.");
        }
        ljh2.d(sFMeshObjectConstants$MeshTypes);
        node2 = jqv.f("SFShaderName", node);
        if (node2 != null) {
            object = jqv.dJ(node2);
            if (object == null || ((String)object).trim().equals("")) {
                throw new fwd("Node 'SFShaderName' has invalid value.");
            }
            ljh2.setShaderName((String)object);
        }
        if ((node2 = jqv.f("SFTintColor", node)) != null) {
            object = jqv.dW(node2);
            if (object == null) {
                throw new fwd("Node 'SFTintColor' has invalid value.");
            }
            ljh2.p((SFColorRGBA)object);
        }
        return ljh2;
    }

    private kor e(Node node, boolean bl2) {
        assert (node != null);
        Node node2 = jqv.i("SFSkillName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillName' has invalid value.");
        }
        node2 = jqv.i("SFSkillLevel", node);
        float f2 = jqv.dL(node2);
        if (f2 > 100.0f) {
            throw new fwd("Node 'SFSkillLevel' has too large value for skill '" + string + "'");
        }
        if (f2 < 1.0f) {
            throw new fwd("Node 'SFSkillLevel' has too small value for skill '" + string + "'");
        }
        kor kor2 = this.avl.dJ(string);
        if (kor2 == null) {
            throw new fwd("Skill '" + string + "' could not be loaded.");
        }
        kor2.cq(f2);
        if (!bl2) {
            try {
                node2 = jqv.i("SFSkillGUID", node);
                SFGUID sFGUID = jqv.dZ(node2);
                if (sFGUID == null) {
                    throw new iyg("Node 'SFSkillGUID' was not found.");
                }
                kor2.setGUID(sFGUID);
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of skillNode for skill '" + string + "' failed.");
            }
        }
        return kor2;
    }

    public ilc f(Node node, boolean bl2) {
        assert (node != null);
        Node node2 = jqv.i("SFExtraAbilityName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFExtraAbilityName' has invalid value.");
        }
        int n2 = huz.mJ(string);
        switch (n2) {
            case 5: {
                return this.g(node, bl2);
            }
        }
        throw new fwd("ExtraAbilityName '" + string + "' is invalid.");
    }

    private fgp g(Node node, boolean bl2) {
        assert (node != null);
        fgp fgp2 = new fgp();
        this.a(node, fgp2, bl2);
        Node node2 = jqv.i("SFFunctionName", node);
        int n2 = gwn.bK(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFFunctionName' has invalid value.");
        }
        fgp2.pA(n2);
        return fgp2;
    }

    private void a(Node node, ilc ilc2, boolean bl2) {
        assert (node != null);
        assert (ilc2 != null);
        Node node2 = jqv.i("SFObjectGUID", node);
        SFGUID sFGUID = jqv.dZ(node2);
        if (sFGUID == null) {
            throw new fwd("Node 'SFObjectGUID' has invalid value.");
        }
        ilc2.setGUID(sFGUID);
    }

    private gow et(Node node) {
        Node node2 = jqv.i("SFMovementModeName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFMovementModeName' has invalid value.");
        }
        int n2 = bwm.eD(string);
        if (n2 <= 0) {
            throw new fwd("MovementModeName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFPostureModeName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFPostureModeName' has invalid value.");
        }
        int n3 = bwm.eE(string2);
        if (n3 <= 0) {
            throw new fwd("PostureModeName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFKeyFrameInfoFileName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFKeyFrameInfoFileName' has invalid value.");
        }
        jso jso2 = this.knE.iL("xml-files/gamelogicinfo/" + string3);
        Map map2 = hsj.bvY();
        map2.put(jso2.getName(), jso2);
        node2 = jqv.i("SFScale", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFScale' has invalid value.");
        }
        node2 = jqv.i("SFSpeed", node);
        float f3 = jqv.dL(node2);
        if (f3 < 0.0f) {
            throw new fwd("Node 'SFSpeed' has invalid value.");
        }
        gow gow2 = new gow();
        gow2.b(new fyd(n2, n3));
        gow2.a(jso2.bUf());
        gow2.a(jso2.bUe());
        gow2.setScale(f2);
        gow2.setSpeed(f3);
        return gow2;
    }

    private void a(Node node, gcu gcu2, exn exn2, String string, boolean bl2) {
        Object object;
        Node node2;
        assert (gcu2 instanceof czu);
        assert (exn2 != null);
        assert (exn2.getGUID() == null);
        assert (exn2.rK() == null);
        if (!bl2) {
            node2 = jqv.i("SFObjectGUID", node);
            object = jqv.dZ(node2);
            if (object == null) {
                throw new fwd("Node 'SFObjectGUID' has invalid value.");
            }
            exn2.setGUID((SFGUID)object);
        }
        if ((object = jqv.dJ(node2 = jqv.i("SFInventoryFileName", node))) == null || ((String)object).trim().equals("")) {
            throw new fwd("Node 'SFInventoryFileName' has invalid value.");
        }
        gxu gxu2 = this.GX(gcu2.br());
        if (gxu2 == null) {
            gxu2 = this.knB.il((String)object);
            this.a(gxu2, gcu2.br());
        }
        if (!bl2) {
            node2 = jqv.i("SFInventoryGUID", node);
            SFGUID sFGUID = jqv.dZ(node2);
            if (sFGUID == null) {
                throw new fwd("Node 'SFInventoryGUID' has invalid value.");
            }
            gxu2.setGUID(sFGUID);
        }
        exn2.a(gxu2);
    }

    private void a(gxu gxu2, int n2) {
        if (ResourceTree.isDescendant(n2, lft.kYg)) {
            this.knG.put(lft.kYg, (gxu)gxu2.ccZ());
        } else if (ResourceTree.isDescendant(n2, lft.kYd)) {
            this.knG.put(lft.kYd, (gxu)gxu2.ccZ());
        } else if (ResourceTree.isDescendant(n2, lft.lcT)) {
            this.knG.put(lft.lcT, (gxu)gxu2.ccZ());
        } else if (ResourceTree.isDescendant(n2, lft.leu)) {
            this.knG.put(lft.leu, (gxu)gxu2.ccZ());
        } else if (ResourceTree.isDescendant(n2, lft.ldf)) {
            this.knG.put(lft.ldf, (gxu)gxu2.ccZ());
        } else if (ResourceTree.isDescendant(n2, lft.kXZ)) {
            this.knG.put(lft.kXZ, (gxu)gxu2.ccZ());
        } else {
            dkh.c(5, "SFResourceParser", "addInventoryToCache() Invalid resourcetype provided: '" + ResourceTree.getName(n2) + "'");
        }
    }

    private gxu GX(int n2) {
        if (!this.knG.isEmpty()) {
            for (Map.Entry entry : this.knG.entrySet()) {
                int n3 = (Integer)entry.getKey();
                if (!ResourceTree.isDescendant(n2, n3)) continue;
                gxu gxu2 = (gxu)entry.getValue();
                return (gxu)gxu2.ccZ();
            }
        }
        return null;
    }
}

