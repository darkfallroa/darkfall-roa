// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementAttribute;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementInfo;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class mc {
    private static final String tv = hip.igT + "/" + "xml-files/server/vendor/" + "vendors/";
    private static final Map tw = kvs.cgz();
    private static final Map tx = kvs.cgz();
    private static final hx ty = new hx();
    private static final jq tz = new jq();
    private static final auy tA = new auy();
    private static final ck tB = new ck();

    public static void ii() {
        block11: {
            if (hip.bqz() || hip.bqy() || hip.bqx() || hip.bqC()) {
                return;
            }
            if (hip.bqB()) {
                try {
                    tB.aX();
                }
                catch (kfc kfc2) {
                    assert (false);
                    kfc2.printStackTrace();
                }
            }
            try {
                ty.fD();
            }
            catch (iyg iyg2) {
                iyg2.printStackTrace();
                if (s) break block11;
                throw new AssertionError();
            }
        }
        if (hip.iem) {
            if (hip.bqE() || hip.bqB()) {
                mc.im();
                mc.in();
            }
            if (hip.bqB()) {
                mc.il();
            }
        }
        if (hip.iel && (hip.bqE() || hip.bqB())) {
            hsj.aCj();
        }
    }

    public static void ij() {
        block6: {
            if (hip.bqB() || hip.ieO == 12 || hip.bqA()) {
                XStream xStream = new XStream(new DomDriver());
                xStream.setClassLoader(igi.iQm);
                Annotations.configureAliases(xStream, SFAchievementInfo.class);
                Annotations.configureAliases(xStream, SFAchievementAttribute.class);
                String string = "xml-files/server/questvariables/achievements.xml";
                try {
                    Document document = jqv.pK("xml-files/server/questvariables/achievements.xml");
                    assert (document != null);
                    String string2 = gbw.p(document);
                    assert (string2 != null);
                    Object object = xStream.fromXML(string2);
                    assert (object instanceof SFAchievementInfo);
                    SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)object;
                    sFAchievementInfo.copyTo(hsj.bwL());
                }
                catch (kfc kfc2) {
                    kfc2.printStackTrace();
                    if (s) break block6;
                    throw new AssertionError();
                }
            }
        }
    }

    public static void ik() {
        if (hip.bqB() || hip.ieO == 12 || hip.bqA() || hip.bqE()) {
            bhy bhy2 = new bhy();
            List list = bhy2.MT();
            Map map2 = hsj.bwN();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                String string;
                SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)list.get(i2);
                hsj.bwE().c(sFQuestDefinition);
                if (!(sFQuestDefinition instanceof SFComplexQuestDefinitionNew)) continue;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)sFQuestDefinition;
                String string2 = string = sFComplexQuestDefinitionNew.FactionAvatar != null && !sFComplexQuestDefinitionNew.FactionAvatar.equals("") ? sFComplexQuestDefinitionNew.FactionAvatar.replace("r_", "") : null;
                if (string == null) continue;
                Integer n2 = (Integer)map2.get(string);
                if (n2 != null) {
                    n2 = n2 + 1;
                    map2.put(string, n2);
                    continue;
                }
                map2.put(string, 1);
            }
        }
    }

    private static void il() {
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : hsj.bwE().aCk().values()) {
            sFSimpleQuestDefinitionNew.loadMarkers();
        }
    }

    private static void im() {
        for (Integer n2 : krb.kHT.keySet()) {
            git git2 = null;
            jtz jtz2 = null;
            String string = null;
            List list = (List)krb.kHT.get(n2);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                git2 = (git)list.get(i2);
                string = git2.bi();
                jtz2 = new jtz(tv + string);
                tz.j(jtz2);
                tw.put(tz.getVendorName(), git2.getPosition());
            }
        }
    }

    private static void in() {
        for (Integer n2 : krb.kHS.keySet()) {
            List list = (List)krb.kHS.get(n2);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                dhi dhi2 = (dhi)list.get(i2);
                String string = dhi2.bi();
                SFVector3 sFVector3 = dhi2.getPosition();
                eal eal2 = tA.cN(string);
                assert (eal2 != null);
                if (eal2 == null) continue;
                Collection collection = eal2.ayG().values();
                tx.put(string, new hir(sFVector3, Float.valueOf(eal2.getRadius()), collection));
            }
        }
    }

    public static gms U(String string) {
        hir hir2 = (hir)tx.get(string);
        if (hir2 == null) {
            return null;
        }
        return new gms(hir2.fGI, hir2.fGJ);
    }

    public static SFVector3 V(String string) {
        return (SFVector3)tw.get(string);
    }

    public static SFVector3 W(String string) {
        SFQuestTarget sFQuestTarget = hsj.bwR();
        TreeMap treeMap = sFQuestTarget.getChildren();
        for (Map.Entry entry : treeMap.entrySet()) {
            SFQuestTarget sFQuestTarget2 = (SFQuestTarget)entry.getValue();
            if (!sFQuestTarget2.FileName.equalsIgnoreCase(string)) continue;
            return sFQuestTarget2.Position;
        }
        return null;
    }

    public static SFVector3 X(String string) {
        SFQuestTarget sFQuestTarget = hsj.bwR();
        TreeMap treeMap = sFQuestTarget.getChildren();
        SFQuestTarget sFQuestTarget2 = (SFQuestTarget)treeMap.get(string);
        return sFQuestTarget2 != null ? sFQuestTarget2.Position : null;
    }

    public static boolean Y(String string) {
        SFQuestTarget sFQuestTarget = hsj.bwR();
        TreeMap treeMap = sFQuestTarget.getChildren();
        for (Map.Entry entry : treeMap.entrySet()) {
            SFQuestTarget sFQuestTarget2 = (SFQuestTarget)entry.getValue();
            if (!sFQuestTarget2.FileName.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static final String Z(String string) {
        SFQuestTarget sFQuestTarget = hsj.bwR();
        TreeMap treeMap = sFQuestTarget.getChildren();
        for (SFQuestTarget sFQuestTarget2 : treeMap.values()) {
            if (!sFQuestTarget2.FileName.equalsIgnoreCase(string)) continue;
            return sFQuestTarget2.DisplayName;
        }
        return null;
    }

    public static final SFVector3 aa(String string) {
        for (Integer n2 : krb.kHW.keySet()) {
            List list = (List)krb.kHW.get(n2);
            for (ckm ckm2 : list) {
                kjx kjx2 = (kjx)ckm2;
                String string2 = kjx2.DisplayName;
                if (!string2.equalsIgnoreCase(string)) continue;
                SFVector3 sFVector3 = kjx2.Position;
                if (!(sFVector3.y > 0.0f)) continue;
                return sFVector3;
            }
        }
        return null;
    }
}

