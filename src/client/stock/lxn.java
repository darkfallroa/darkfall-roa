// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFFirstPersonViewManager;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime$DayPeriods;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxn {
    public static final nmk bikp = new nmk(0, 2, 0);
    private final lwx bikq = new lwx();
    private final lxd bikr = new lxd();
    private final lxf biks = new lxf();
    private final lxg bikt = new lxg();
    private final lxj biku = new lxj();
    private final lzm bikv = new lzm();
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();
    private final dep bikw;
    private final dhj bikx;
    private final boolean biky;
    private final boolean bikz = false;
    private final Map bila = ner.rzk();

    public lxn(dep dep2, boolean bl) {
        this.bikw = dep2;
        this.biky = bl;
        this.bikx = new dhj(this.biky);
    }

    public dhj igt() {
        return this.bikx;
    }

    public static void bjw(String string) {
        String string2 = "xml-files/server/resource/" + string + ".xml";
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, bikp);
            Node node = lrq.aad("SFResource", document);
            Node node2 = lrq.aaa("MonsterInfo", node);
            if (node2 != null) {
                List list = lrq.aac("SFSkill", node);
                if (list.isEmpty()) {
                    // empty if block
                }
                lxn.aaa(SFGamelogicInfo.sby().arm(string), node2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    public static void bjx(String string) {
        String string2 = "xml-files/server/resource/" + string + ".xml";
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, bikp);
            Node node = lrq.aad("SFResource", document);
            Node node2 = lrq.aad("WildlifeInfo", node);
            lxn.aab(SFGamelogicInfo.sby().arm(string), node2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    public SFPhysicalObject aag(String string, String string2, boolean bl) {
        String string3 = string + "/" + string2;
        if (!lqq.bey(string3)) {
            throw new acf("File '" + string3 + "' was not found.");
        }
        try {
            Document document = lrq.bfw(string3);
            lrq.aaa(document, bikp);
            Node node = lrq.aad("SFResource", document);
            Node node2 = lrq.aad("SFObjectName", node);
            int n = this.aiw(node2);
            if (!this.biky) {
                switch (n) {
                    case 84: {
                        cyb cyb2 = new cyb();
                        this.aaa(node, cyb2);
                        return cyb2;
                    }
                    case 86: {
                        cyq cyq2 = new cyq();
                        this.aaa(node, cyq2);
                        return cyq2;
                    }
                    case 93: {
                        cym cym2 = new cym();
                        this.aaa(node, cym2);
                        return cym2;
                    }
                    case 125: {
                        csz csz2 = new csz();
                        this.aaa(node, csz2);
                        return csz2;
                    }
                    case 111: {
                        cti cti2 = new cti();
                        this.aaa(node, cti2);
                        return cti2;
                    }
                    case 112: {
                        ctl ctl2 = new ctl();
                        this.aaa(node, ctl2);
                        return ctl2;
                    }
                    case 114: {
                        cuv cuv2 = new cuv();
                        this.aaa(node, cuv2);
                        return cuv2;
                    }
                    case 134: {
                        cze cze2 = new cze();
                        this.aaa(node, cze2);
                        return cze2;
                    }
                }
                throw new aco("Invalid ObjectType found: " + n);
            }
            switch (n) {
                case 30: {
                    SFPhysicalObject sFPhysicalObject = new SFPhysicalObject(this.biky);
                    this.aaa(node, sFPhysicalObject, string, bl);
                    return sFPhysicalObject;
                }
                case 92: {
                    cys cys2 = new cys(this.biky);
                    this.aaa(node, cys2, string, bl);
                    return cys2;
                }
                case 86: {
                    cyr cyr2 = new cyr();
                    this.aaa(node, cyr2, string, bl);
                    return cyr2;
                }
                case 84: {
                    cyg cyg2 = new cyg();
                    this.aaa(node, cyg2, string, bl);
                    return cyg2;
                }
                case 85: {
                    cyl cyl2 = new cyl();
                    this.aaa(node, cyl2, string, bl);
                    return cyl2;
                }
                case 93: {
                    cyn cyn2 = new cyn();
                    this.aaa(node, cyn2, string, bl);
                    return cyn2;
                }
                case 96: {
                    czb czb2 = new czb();
                    this.aaa(node, czb2, string, bl);
                    return czb2;
                }
                case 99: {
                    cru cru2 = new cru();
                    this.aaa(node, cru2, string, bl);
                    return cru2;
                }
                case 100: {
                    crh crh2 = new crh();
                    this.aaa(node, crh2, string, bl);
                    return crh2;
                }
                case 159: {
                    crj crj2 = new crj();
                    this.aaa(node, crj2, string, bl);
                    return crj2;
                }
                case 139: {
                    crp crp2 = new crp();
                    this.aaa(node, crp2, string, bl);
                    return crp2;
                }
                case 101: {
                    crf crf2 = new crf();
                    this.aaa(node, crf2, string, bl);
                    return crf2;
                }
                case 148: {
                    crd crd2 = new crd();
                    this.aaa(node, crd2, string, bl);
                    return crd2;
                }
                case 102: {
                    crl crl2 = new crl();
                    this.aaa(node, crl2, string, bl);
                    return crl2;
                }
                case 147: {
                    crn crn2 = new crn();
                    this.aaa(node, crn2, string, bl);
                    return crn2;
                }
                case 152: {
                    cwk cwk2 = new cwk();
                    this.aaa(node, cwk2, string, bl);
                    return cwk2;
                }
                case 124: {
                    cwn cwn2 = new cwn();
                    this.aaa(node, cwn2, string, bl);
                    return cwn2;
                }
                case 103: {
                    cvn cvn2 = new cvn();
                    this.aaa(node, cvn2, string, bl);
                    return cvn2;
                }
                case 108: {
                    cxk cxk2 = new cxk();
                    this.aaa(node, cxk2, string, bl);
                    return cxk2;
                }
                case 117: {
                    cxf cxf2 = new cxf();
                    this.aaa(node, cxf2, string, bl);
                    return cxf2;
                }
                case 111: {
                    ctj ctj2 = new ctj();
                    this.aaa(node, ctj2, string, bl);
                    return ctj2;
                }
                case 125: {
                    cta cta2 = new cta();
                    this.aaa(node, cta2, string, bl);
                    return cta2;
                }
                case 112: {
                    ctm ctm2 = new ctm();
                    this.aaa(node, ctm2, string, bl);
                    return ctm2;
                }
                case 114: {
                    cux cux2 = new cux();
                    this.aaa(node, cux2, string, bl);
                    return cux2;
                }
                case 115: {
                    cxg cxg2 = new cxg();
                    cxg2.setObjectType(n);
                    this.aaa(node, cxg2, string, bl);
                    return cxg2;
                }
                case 116: {
                    cxd cxd2 = new cxd();
                    this.aaa(node, cxd2, string, bl);
                    return cxd2;
                }
                case 129: {
                    cvu cvu2 = new cvu();
                    this.aaa(node, cvu2, string, bl);
                    return cvu2;
                }
                case 153: {
                    csd csd2 = new csd();
                    this.aaa(node, csd2, string, bl);
                    return csd2;
                }
                case 154: {
                    cse cse2 = new cse();
                    this.aaa(node, cse2, string, bl);
                    return cse2;
                }
                case 155: {
                    csf csf2 = new csf();
                    this.aaa(node, csf2, string, bl);
                    return csf2;
                }
                case 130: {
                    csj csj2 = new csj();
                    this.aaa(node, csj2, string, bl);
                    return csj2;
                }
                case 131: {
                    cxr cxr2 = new cxr();
                    this.aaa(node, cxr2, string, bl);
                    return cxr2;
                }
                case 161: {
                    cxn cxn2 = new cxn();
                    this.aaa(node, cxn2, string, bl);
                    return cxn2;
                }
                case 132: {
                    cxa cxa2 = new cxa();
                    this.aaa(node, cxa2, string, bl);
                    return cxa2;
                }
                case 133: {
                    cvk cvk2 = new cvk();
                    this.aaa(node, cvk2, string, bl);
                    return cvk2;
                }
                case 146: {
                    cxz cxz2 = new cxz();
                    this.aaa(node, cxz2, string, bl);
                    return cxz2;
                }
                case 134: {
                    czf czf2 = new czf();
                    this.aaa(node, czf2, string, bl);
                    return czf2;
                }
                case 136: {
                    cwd cwd2 = new cwd();
                    this.aaa(node, cwd2, string, bl);
                    return cwd2;
                }
                case 137: {
                    cwx cwx2 = new cwx();
                    this.aaa(node, cwx2, string, bl);
                    return cwx2;
                }
                case 143: {
                    cwg cwg2 = new cwg();
                    this.aaa(node, cwg2, string, bl);
                    return cwg2;
                }
                case 145: {
                    cwh cwh2 = new cwh();
                    this.aaa(node, cwh2, string, bl);
                    return cwh2;
                }
            }
            throw new aco("Invalid ObjectType found: " + n);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string3 + "' failed.", acf2);
        }
    }

    private static void aaa(Integer n, Node node) {
        String[] stringArray;
        Object object;
        SFAIMonsterInfo sFAIMonsterInfo = new SFAIMonsterInfo();
        Node node2 = lrq.aaa("LevelUpName", node);
        if (node2 != null) {
            object = lrq.aay(node2);
            sFAIMonsterInfo.aho((String)object);
        }
        if ((node2 = lrq.aaa("Alignment", node)) != null) {
            int n2 = lrq.abd(node2);
            sFAIMonsterInfo.afb(n2);
        }
        if ((node2 = lrq.aaa("KillOnSightList", node)) != null) {
            object = ner.rzl();
            stringArray = lrq.aac("SFResourceName", node2);
            for (int i = 0; i < stringArray.size(); ++i) {
                Node node3 = (Node)stringArray.get(i);
                String string = lrq.aay(node3);
                int n3 = SFGamelogicInfo.sby().arm(string);
                List list = SFGamelogicInfo.sby().aaa(SFGamelogicInfo.sby().dxj(n3), true);
                if (list == null || list.isEmpty()) {
                    object.add(n3);
                    continue;
                }
                for (ngx ngx2 : list) {
                    object.add(ngx2.getType());
                }
            }
            sFAIMonsterInfo.aaj((Set)object);
        }
        if ((node2 = lrq.aaa("Type", node)) != null) {
            object = lrq.aay(node2);
            stringArray = SFAIMonsterInfo$SpecialTypes.getValue((String)object);
            sFAIMonsterInfo.aaa((SFAIMonsterInfo$SpecialTypes)stringArray);
        }
        if ((node2 = lrq.aaa("HearingRange", node)) != null) {
            float f = lrq.aba(node2);
            sFAIMonsterInfo.afc(f);
        }
        if ((node2 = lrq.aaa("SenseOfSmell", node)) != null) {
            boolean bl = lrq.abf(node2);
            sFAIMonsterInfo.ahi(bl);
        }
        if ((node2 = lrq.aaa("FieldOfView", node)) != null) {
            int n4 = lrq.abd(node2);
            stringArray = SFAIConstants$SFAIMonsterFOV.getValue(n4);
            sFAIMonsterInfo.aaa((SFAIConstants$SFAIMonsterFOV)stringArray);
        }
        if ((node2 = lrq.aaa("MeleePrimaryAnimation", node)) != null) {
            boolean bl = lrq.abf(node2);
            sFAIMonsterInfo.ahf(bl);
        }
        if ((node2 = lrq.aaa("RangePrimaryAnimation", node)) != null) {
            boolean bl = lrq.abf(node2);
            sFAIMonsterInfo.ahh(bl);
        }
        if ((node2 = lrq.aaa("SpecialPrimaryAnimation", node)) != null) {
            boolean bl = lrq.abf(node2);
            sFAIMonsterInfo.ahg(bl);
        }
        if ((node2 = lrq.aaa("AffectedByFear", node)) != null) {
            boolean bl = lrq.abf(node2);
            sFAIMonsterInfo.ahe(bl);
        }
        if ((node2 = lrq.aaa("VisionType", node)) != null) {
            String string = lrq.aay(node2);
            stringArray = SFAIConstants$SFAIVisionType.getValue(string);
            sFAIMonsterInfo.aaa((SFAIConstants$SFAIVisionType)stringArray);
        }
        if ((node2 = lrq.aaa("ActiveDayPeriods", node)) != null) {
            String string = lrq.aay(node2);
            stringArray = string.split(" ");
            SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray = new SFGameTime$DayPeriods[stringArray.length];
            for (int i = 0; i < stringArray.length; ++i) {
                sFGameTime$DayPeriodsArray[i] = SFGameTime$DayPeriods.getValue(stringArray[i]);
            }
            sFAIMonsterInfo.aaa(sFGameTime$DayPeriodsArray);
        }
        SFGamelogicInfo.scz().put(n, sFAIMonsterInfo);
    }

    private static void aab(Integer n, Node node) {
        List list;
        int n2;
        String string;
        Node node2;
        int n3;
        List list2;
        Set set2;
        bgh bgh2 = new bgh();
        Node node3 = lrq.aad("ProximityFrequency", node);
        bgh2.jfu = lrq.aba(node3);
        node3 = lrq.aad("ProximityRadius", node);
        bgh2.jfv = lrq.aba(node3);
        node3 = lrq.aad("RunSpeed", node);
        bgh2.jfx = lrq.aba(node3);
        node3 = lrq.aad("WalkSpeed", node);
        bgh2.jfy = lrq.aba(node3);
        node3 = lrq.aad("PackSize", node);
        bgh2.jfw = lrq.abd(node3);
        node3 = lrq.aad("UseSlopeRotation", node);
        bgh2.ipg = lrq.abf(node3);
        node3 = lrq.aad("AllowRun", node);
        bgh2.jfz = lrq.abf(node3);
        node3 = lrq.aaa("AfraidOf", node);
        if (node3 != null) {
            set2 = ner.rzl();
            list2 = lrq.aac("SFResourceName", node3);
            for (n3 = 0; n3 < list2.size(); ++n3) {
                node2 = (Node)list2.get(n3);
                string = lrq.aay(node2);
                n2 = SFGamelogicInfo.sby().arm(string);
                list = SFGamelogicInfo.sby().aaa(SFGamelogicInfo.sby().dxj(n2), true);
                if (list == null || list.isEmpty()) {
                    set2.add(n2);
                    continue;
                }
                for (ngx ngx2 : list) {
                    set2.add(ngx2.getType());
                }
            }
            bgh2.aal(set2);
        }
        if ((node3 = lrq.aaa("AttractedTo", node)) != null) {
            set2 = ner.rzl();
            list2 = lrq.aac("SFResourceName", node3);
            for (n3 = 0; n3 < list2.size(); ++n3) {
                node2 = (Node)list2.get(n3);
                string = lrq.aay(node2);
                n2 = SFGamelogicInfo.sby().arm(string);
                list = SFGamelogicInfo.sby().aaa(SFGamelogicInfo.sby().dxj(n2), true);
                if (list == null || list.isEmpty()) {
                    set2.add(n2);
                    continue;
                }
                for (ngx ngx2 : list) {
                    set2.add(ngx2.getType());
                }
            }
            bgh2.aak(set2);
        }
        SFGamelogicInfo.sda().put(n, bgh2);
    }

    private void aaa(Node node, SFPhysicalObject sFPhysicalObject, String string, boolean bl) {
        Object object;
        Object object2;
        Object object3;
        assert (node != null);
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("ResourceType is invalid.");
        }
        sFPhysicalObject.bhn(n);
        node2 = lrq.aad("SFQuantity", node);
        int n2 = lrq.abd(node2);
        if (n2 < 0) {
            throw new aci("Quantity is invalid.");
        }
        sFPhysicalObject.bho(n2);
        njb njb2 = (njb)ResourceTree.dxj(n);
        String string2 = njb2.kfe();
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("MeshFileName is not defined for resource '" + ResourceTree.dww(n) + "'");
        }
        node2 = lrq.aad("SFMeshObjectInfo", node);
        cqv cqv2 = this.aac(node2, string2, bl);
        sFPhysicalObject.aaa(cqv2);
        if (!bl) {
            node2 = lrq.aad("SFObjectGUID", node);
            object3 = lrq.abo(node2);
            if (object3 == null) {
                throw new aci("Node 'SFObjectGUID' has invalid value.");
            }
            sFPhysicalObject.setGUID((SFGUID)object3);
        }
        if ((object3 = this.bikq.ahk(node)) != null && object3.size() > 0) {
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (afm)object2.next();
                sFPhysicalObject.gvx().aab((afm)object);
            }
            if (ResourceTree.adz(sFPhysicalObject.getResourceType(), SFResourceConstants.ujb)) {
                object2 = sFPhysicalObject.gvx().adb(4496);
                object = sFPhysicalObject.gvx().adb(SFAttributeTypes.aan(4496, 2));
                afu afu2 = sFPhysicalObject.gvx().adb(SFAttributeTypes.aan(4496, 4));
                if (object2 != null && object != null && afu2 != null) {
                    aga aga2 = new aga();
                    aga2.setType(6416);
                    ((afu)aga2).aak(((afu)object2).aom());
                    sFPhysicalObject.gvx().aab(aga2);
                    aga aga3 = new aga();
                    aga3.setType(SFAttributeTypes.aan(6416, 2));
                    ((afu)aga3).aak(((afu)object).aom());
                    sFPhysicalObject.gvx().aab(aga3);
                    aga aga4 = new aga();
                    aga4.setType(SFAttributeTypes.aan(6416, 4));
                    ((afu)aga4).aak(afu2.aom());
                    sFPhysicalObject.gvx().aab(aga4);
                }
            }
        }
        if (!(object2 = lrq.aac("SFExtraAbility", node)).isEmpty()) {
            object = null;
            int n3 = object2.size();
            for (int i = 0; i < n3; ++i) {
                try {
                    object = this.aah((Node)object2.get(i), bl);
                }
                catch (acf acf2) {
                    throw new acf("Parsing of 'SFExtraAbility' node " + i + " failed.", acf2);
                }
                sFPhysicalObject.aab((azr)object);
            }
        }
        if (sFPhysicalObject.gvv() > 1) {
            sFPhysicalObject.gwj();
        }
    }

    private void aaa(Node node, css css2, String string, boolean bl) {
        this.aaa(node, (SFPhysicalObject)css2, string, bl);
        Node node2 = lrq.aad("SFInventoryManager", node);
        this.aaa(node2, css2, css2.hag(), string, bl);
        List list = lrq.aac("SFSkill", node);
        if (!list.isEmpty()) {
            dhf dhf2 = null;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                dhf2 = this.aag((Node)list.get(i), bl);
                css2.aab(dhf2);
            }
        }
    }

    private void aaa(Node node, cuv cuv2) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("ResourceType is invalid.");
        }
        cuv2.bhn(n);
        node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/client/resource/" + (String)object;
        this.biku.aaa((String)object, cuv2.hfk());
        List list = lrq.aac("SFBobber", node);
        if (list.isEmpty()) {
            return;
        }
        cto cto2 = new cto();
        dpm dpm2 = null;
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            try {
                dpm2 = this.aiy((Node)list.get(i));
                cto2.aaa(dpm2);
                continue;
            }
            catch (acf acf2) {
                throw new aci("BobberNode " + i + " has invalid value.");
            }
        }
        SFFirstPersonViewManager sFFirstPersonViewManager = new SFFirstPersonViewManager();
        sFFirstPersonViewManager.bjm(n);
        ctq[] ctqArray = new ctq[]{cto2, new ctp(), sFFirstPersonViewManager, new cvf(), new cum()};
        ((coi)cuv2.hfk()).aaa(ctqArray);
    }

    private void aaa(Node node, cux cux2, String string, boolean bl) {
        this.aaa(node, (css)cux2, string, bl);
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/server/resource/" + (String)object;
        this.biku.aaa((String)object, cux2.hfk());
    }

    private void aaa(Node node, ctn ctn2) {
        assert (!ctn2.gvu());
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("ResourceType is invalid.");
        }
        ctn2.bhn(n);
        node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/client/resource/" + (String)object;
        this.biku.aaa((String)object, ctn2.hah());
        if (!ResourceTree.adz(ctn2.getResourceType(), SFResourceConstants.ucn)) {
            throw new acf("Resource '" + ctn2.gwa() + "' is not a monster.");
        }
    }

    private void aaa(Node node, ctn ctn2, String string, boolean bl) {
        assert (ctn2.gvu());
        this.aaa(node, (css)ctn2, string, bl);
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/server/resource/" + (String)object;
        this.biku.aaa((String)object, ctn2.hah());
        if (!ResourceTree.adz(ctn2.getResourceType(), SFResourceConstants.ucn)) {
            throw new acf("Resource '" + ctn2.gwa() + "' is not a monster.");
        }
        try {
            this.bikt.dlz(ctn2.getResourceType());
        }
        catch (acf acf2) {
            throw new acf("Parsing of lootlist for resource '" + ctn2.gwa() + "' failed.", acf2);
        }
    }

    private void aaa(Node node, cxc cxc2, String string, boolean bl) {
        this.aaa(node, (SFPhysicalObject)cxc2, string, bl);
        Node node2 = lrq.aad("SFInventoryManager", node);
        this.aaa(node2, cxc2, cxc2.hag(), string, bl);
    }

    private void aaa(Node node, cxf cxf2, String string, boolean bl) {
        this.aaa(node, (cxc)cxf2, string, bl);
        cxf2.bhn(SFResourceConstants.ucp);
        cxf2.bli(SFResourceConstants.uew);
        cxf2.apj(true);
        cxf2.ady(7200.0);
    }

    private void aaa(Node node, cyb cyb2) {
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/client/resource/" + (String)object;
        this.biku.aaa((String)object, cyb2.hpm());
    }

    private void aaa(Node node, cyg cyg2, String string, boolean bl) {
        this.aaa(node, (SFPhysicalObject)cyg2, string, bl);
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/server/resource/" + (String)object;
        this.biku.aaa((String)object, cyg2.hpm());
    }

    private void aaa(Node node, cyq cyq2) {
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/client/resource/" + (String)object;
        this.biku.aaa((String)object, cyq2.hsr());
    }

    private void aaa(Node node, cyr cyr2, String string, boolean bl) {
        this.aaa(node, (SFPhysicalObject)cyr2, string, bl);
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/server/resource/" + (String)object;
        this.biku.aaa((String)object, cyr2.hsr());
    }

    private void aaa(Node node, cym cym2) {
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/client/resource/" + (String)object;
        this.biku.aaa((String)object, cym2.hsb());
    }

    private void aaa(Node node, cyn cyn2, String string, boolean bl) {
        this.aaa(node, (SFPhysicalObject)cyn2, string, bl);
        Node node2 = lrq.aad("SFObjectStateManagerFileName", node);
        Object object = lrq.aay(node2);
        if (object == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFObjectStateManagerFileName' has invalid value.");
        }
        object = "xml-files/server/resource/" + (String)object;
        this.biku.aaa((String)object, cyn2.hsb());
    }

    private void aaa(Node node, cze cze2) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("ResourceType is invalid.");
        }
        cze2.bhn(n);
    }

    private void aaa(Node node, czf czf2, String string, boolean bl) {
        this.aaa(node, (SFPhysicalObject)czf2, string, bl);
        if (!SFResourceConstants.bvf(czf2.getResourceType())) {
            throw new acf("Resource '" + czf2.gwa() + "' is not a wildlife.");
        }
        try {
            this.bikt.dlz(czf2.getResourceType());
        }
        catch (acf acf2) {
            throw new acf("Parsing of lootlist for resource '" + czf2.gwa() + "' failed.", acf2);
        }
    }

    private int aiw(Node node) {
        assert (node != null);
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        for (int i = 0; i < bbi.hxo.length; ++i) {
            if (!bbi.hxo[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static int aix(Node node) {
        if (node == null) {
            throw new ach("ResourceNameNode is null.");
        }
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        if (string.equalsIgnoreCase("NULL")) {
            return 0;
        }
        return ResourceTree.arm(string);
    }

    private cqv aac(Node node, String string, boolean bl) {
        Object object;
        Object object2;
        Node node2;
        assert (node != null);
        assert (string != null);
        cqv cqv2 = new cqv();
        cqv2.setFileName(string);
        if (!bl) {
            node2 = lrq.aad("SFObjectGUID", node);
            object2 = lrq.abo(node2);
            if (object2 == null) {
                throw new aci("Node 'SFObjectGUID' has invalid value.");
            }
            cqv2.setGUID((SFGUID)object2);
        }
        if ((object2 = lrq.aay(node2 = lrq.aad("SFMeshName", node))) == null || ((String)object2).trim().equals("")) {
            throw new aci("Node 'SFMeshName' has invalid value.");
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFMeshObjectConstants$MeshTypes.getMeshType((String)object2);
        if (sFMeshObjectConstants$MeshTypes == null) {
            throw new aci("MeshName '" + (String)object2 + "' is invalid.");
        }
        cqv2.aae(sFMeshObjectConstants$MeshTypes);
        node2 = lrq.aaa("SFShaderName", node);
        if (node2 != null) {
            object = lrq.aay(node2);
            if (object == null || ((String)object).trim().equals("")) {
                throw new aci("Node 'SFShaderName' has invalid value.");
            }
            cqv2.setShaderName((String)object);
        }
        if ((node2 = lrq.aaa("SFTintColor", node)) != null) {
            object = lrq.abl(node2);
            if (object == null) {
                throw new aci("Node 'SFTintColor' has invalid value.");
            }
            cqv2.aak((SFColorRGBA)object);
        }
        return cqv2;
    }

    private dhf aag(Node node, boolean bl) {
        assert (node != null);
        Node node2 = lrq.aad("SFSkillName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillName' has invalid value.");
        }
        node2 = lrq.aad("SFSkillLevel", node);
        float f = lrq.aba(node2);
        if (f > 100.0f) {
            throw new aci("Node 'SFSkillLevel' has too large value for skill '" + string + "'");
        }
        if (f < 1.0f) {
            throw new aci("Node 'SFSkillLevel' has too small value for skill '" + string + "'");
        }
        dhf dhf2 = this.bikx.aqx(string);
        if (dhf2 == null) {
            throw new aci("Skill '" + string + "' could not be loaded.");
        }
        dhf2.aku(f);
        if (!bl) {
            try {
                node2 = lrq.aad("SFSkillGUID", node);
                SFGUID sFGUID = lrq.abo(node2);
                if (sFGUID == null) {
                    throw new acf("Node 'SFSkillGUID' was not found.");
                }
                dhf2.setGUID(sFGUID);
            }
            catch (acf acf2) {
                throw new acf("Parsing of skillNode for skill '" + string + "' failed.");
            }
        }
        return dhf2;
    }

    public azr aah(Node node, boolean bl) {
        assert (node != null);
        Node node2 = lrq.aad("SFExtraAbilityName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFExtraAbilityName' has invalid value.");
        }
        int n = azs.aff(string);
        switch (n) {
            case 5: {
                return this.aai(node, bl);
            }
        }
        throw new aci("ExtraAbilityName '" + string + "' is invalid.");
    }

    private azt aai(Node node, boolean bl) {
        assert (node != null);
        azt azt2 = new azt();
        this.aaa(node, azt2, bl);
        Node node2 = lrq.aad("SFFunctionName", node);
        int n = lyt.aln(node2);
        if (n <= 0) {
            throw new aci("Node 'SFFunctionName' has invalid value.");
        }
        azt2.aor(n);
        return azt2;
    }

    private void aaa(Node node, azr azr2, boolean bl) {
        assert (node != null);
        assert (azr2 != null);
        Node node2 = lrq.aad("SFObjectGUID", node);
        SFGUID sFGUID = lrq.abo(node2);
        if (sFGUID == null) {
            throw new aci("Node 'SFObjectGUID' has invalid value.");
        }
        azr2.setGUID(sFGUID);
    }

    private dpm aiy(Node node) {
        Node node2 = lrq.aad("SFMovementModeName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFMovementModeName' has invalid value.");
        }
        int n = SFObjectStateConstants.anr(string);
        if (n <= 0) {
            throw new aci("MovementModeName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFPostureModeName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFPostureModeName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.ans(string2);
        if (n2 <= 0) {
            throw new aci("PostureModeName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFKeyFrameInfoFileName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFKeyFrameInfoFileName' has invalid value.");
        }
        dpe dpe2 = this.bikv.bld("xml-files/gamelogicinfo/" + string3);
        Map map2 = SFGamelogicInfo.scm();
        map2.put(dpe2.getName(), dpe2);
        node2 = lrq.aad("SFScale", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci("Node 'SFScale' has invalid value.");
        }
        node2 = lrq.aad("SFSpeed", node);
        float f2 = lrq.aba(node2);
        if (f2 < 0.0f) {
            throw new aci("Node 'SFSpeed' has invalid value.");
        }
        dpm dpm2 = new dpm();
        dpm2.aab(new dpn(n, n2));
        dpm2.aab(dpe2.jeb());
        dpm2.aab(dpe2.jea());
        dpm2.setScale(f);
        dpm2.setSpeed(f2);
        return dpm2;
    }

    private void aaa(Node node, SFPhysicalObject sFPhysicalObject, cdl cdl2, String string, boolean bl) {
        Object object;
        Node node2;
        assert (sFPhysicalObject instanceof cds);
        assert (cdl2 != null);
        assert (cdl2.getGUID() == null);
        assert (cdl2.fgb() == null);
        if (!bl) {
            node2 = lrq.aad("SFObjectGUID", node);
            object = lrq.abo(node2);
            if (object == null) {
                throw new aci("Node 'SFObjectGUID' has invalid value.");
            }
            cdl2.setGUID((SFGUID)object);
        }
        if ((object = lrq.aay(node2 = lrq.aad("SFInventoryFileName", node))) == null || ((String)object).trim().equals("")) {
            throw new aci("Node 'SFInventoryFileName' has invalid value.");
        }
        cec cec2 = this.dma(sFPhysicalObject.getResourceType());
        if (cec2 == null) {
            cec2 = this.bikr.bjq((String)object);
            this.aaa(cec2, sFPhysicalObject.getResourceType());
        }
        if (!bl) {
            node2 = lrq.aad("SFInventoryGUID", node);
            SFGUID sFGUID = lrq.abo(node2);
            if (sFGUID == null) {
                throw new aci("Node 'SFInventoryGUID' has invalid value.");
            }
            cec2.setGUID(sFGUID);
        }
        cdl2.aab(cec2);
    }

    private void aaa(cec cec2, int n) {
        if (ResourceTree.adz(n, SFResourceConstants.ucs)) {
            this.bila.put(SFResourceConstants.ucs, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.ucn)) {
            this.bila.put(SFResourceConstants.ucn, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.utj)) {
            this.bila.put(SFResourceConstants.utj, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.utk)) {
            this.bila.put(SFResourceConstants.utk, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.uxk)) {
            this.bila.put(SFResourceConstants.uxk, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.uxl)) {
            this.bila.put(SFResourceConstants.uxl, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.uxm)) {
            this.bila.put(SFResourceConstants.uxm, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.uxn)) {
            this.bila.put(SFResourceConstants.uxn, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.uxo)) {
            this.bila.put(SFResourceConstants.uxo, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.uty)) {
            this.bila.put(SFResourceConstants.uty, (cec)cec2.fml());
        } else if (ResourceTree.adz(n, SFResourceConstants.ucj)) {
            this.bila.put(SFResourceConstants.ucj, (cec)cec2.fml());
        } else {
            nhv.aav(5, "SFResourceParser", "addInventoryToCache() Invalid resourcetype provided: '" + ResourceTree.dww(n) + "'");
        }
    }

    private cec dma(int n) {
        if (!this.bila.isEmpty()) {
            for (Map.Entry entry : this.bila.entrySet()) {
                int n2 = (Integer)entry.getKey();
                if (!ResourceTree.adz(n, n2)) continue;
                cec cec2 = (cec)entry.getValue();
                return (cec)cec2.fml();
            }
        }
        return null;
    }
}

