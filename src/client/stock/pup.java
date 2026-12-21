// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementAttribute;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementInfo;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class pup {
    private static final String cboe = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendors/";
    private static final Map cbof = ner.rzk();
    private static final Map cbog = ner.rzk();
    private static final pur cboh = new pur();
    private static final pki cboi = new pki();
    private static final luy cboj = new luy();
    private static final lut cbok = new lut();

    public static void uep() {
        block11: {
            if (SFDarkfallConfig.sag() || SFDarkfallConfig.saf() || SFDarkfallConfig.sae() || SFDarkfallConfig.saj()) {
                return;
            }
            if (SFDarkfallConfig.sai()) {
                try {
                    cbok.qou();
                }
                catch (acn acn2) {
                    assert (false);
                    acn2.printStackTrace();
                }
            }
            try {
                cboh.uey();
            }
            catch (acf acf2) {
                acf2.printStackTrace();
                if (cbol) break block11;
                throw new AssertionError();
            }
        }
        if (SFDarkfallConfig.bplf) {
            if (SFDarkfallConfig.sam() || SFDarkfallConfig.sai()) {
                pup.uet();
                pup.ueu();
            }
            if (SFDarkfallConfig.sai()) {
                pup.ues();
            }
        }
        if (SFDarkfallConfig.bple && (SFDarkfallConfig.sam() || SFDarkfallConfig.sai())) {
            SFGamelogicInfo.keg();
        }
    }

    public static void ueq() {
        block6: {
            if (SFDarkfallConfig.sai() || SFDarkfallConfig.bpmh == 12 || SFDarkfallConfig.sah()) {
                XStream xStream = new XStream(new DomDriver());
                xStream.setClassLoader(NativeClassLoader.Instance);
                Class[] classArray = new Class[]{SFAchievementInfo.class, SFAchievementAttribute.class};
                xStream.allowTypes(classArray);
                xStream.processAnnotations(classArray);
                String string = "xml-files/server/questvariables/achievements.xml";
                try {
                    Document document = lrq.bfw("xml-files/server/questvariables/achievements.xml");
                    assert (document != null);
                    String string2 = lrr.aac(document);
                    assert (string2 != null);
                    Object object = xStream.fromXML(string2);
                    assert (object instanceof SFAchievementInfo);
                    SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)object;
                    sFAchievementInfo.copyTo(SFGamelogicInfo.sem());
                }
                catch (acn acn2) {
                    acn2.printStackTrace();
                    if (cbol) break block6;
                    throw new AssertionError();
                }
            }
        }
    }

    public static void uer() {
        if (SFDarkfallConfig.sai() || SFDarkfallConfig.bpmh == 12 || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            lsq lsq2 = new lsq();
            List list = lsq2.qnr();
            Map map2 = SFGamelogicInfo.sep();
            for (int i = 0; i < list.size(); ++i) {
                String string;
                SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)list.get(i);
                SFGamelogicInfo.sec().aaa(sFQuestDefinition);
                if (!(sFQuestDefinition instanceof SFComplexQuestDefinitionNew)) continue;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)sFQuestDefinition;
                String string2 = string = sFComplexQuestDefinitionNew.FactionAvatar != null && !sFComplexQuestDefinitionNew.FactionAvatar.equals("") ? sFComplexQuestDefinitionNew.FactionAvatar.replace("r_", "") : null;
                if (string == null) continue;
                Integer n = (Integer)map2.get(string);
                if (n != null) {
                    n = n + 1;
                    map2.put(string, n);
                    continue;
                }
                map2.put(string, 1);
            }
        }
    }

    private static void ues() {
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : SFGamelogicInfo.sec().keh().values()) {
            sFSimpleQuestDefinitionNew.loadMarkers();
        }
    }

    private static void uet() {
        for (Integer n : ahe.dgw.keySet()) {
            cfv cfv2 = null;
            lqo lqo2 = null;
            String string = null;
            List list = (List)ahe.dgw.get(n);
            for (int i = 0; i < list.size(); ++i) {
                cfv2 = (cfv)list.get(i);
                string = cfv2.fum();
                lqo2 = new lqo(cboe + string);
                cboi.abv(lqo2);
                cbof.put(cboi.fge(), cfv2.getPosition());
            }
        }
        nhv.aav(5, "SFQuestPreloadedResources", "createVendorPositionNameMap() End Parsing. Vendor Objects Parsed :" + cbof.size());
    }

    private static void ueu() {
        for (Integer n : ahe.dgv.keySet()) {
            List list = (List)ahe.dgv.get(n);
            for (int i = 0; i < list.size(); ++i) {
                cfz cfz2 = (cfz)list.get(i);
                String string = cfz2.fum();
                SFVector3 sFVector3 = cfz2.getPosition();
                SFAISpawnpoint sFAISpawnpoint = cboj.bis(string);
                assert (sFAISpawnpoint != null);
                if (sFAISpawnpoint == null) continue;
                Collection collection = sFAISpawnpoint.dia().values();
                cbog.put(string, new nlc(sFVector3, Float.valueOf(sFAISpawnpoint.dij()), collection));
            }
        }
    }

    public static nhz bxw(String string) {
        nlc nlc2 = (nlc)cbog.get(string);
        if (nlc2 == null) {
            return null;
        }
        return new nhz((SFVector3)nlc2.bszv, (Float)nlc2.bszw);
    }

    public static SFVector3 bxx(String string) {
        return (SFVector3)cbof.get(string);
    }

    public static SFVector3 bxy(String string) {
        SFQuestTarget sFQuestTarget = SFGamelogicInfo.set();
        TreeMap treeMap = sFQuestTarget.getChildren();
        for (Map.Entry entry : treeMap.entrySet()) {
            SFQuestTarget sFQuestTarget2 = (SFQuestTarget)entry.getValue();
            if (!sFQuestTarget2.FileName.equalsIgnoreCase(string)) continue;
            return sFQuestTarget2.Position;
        }
        return null;
    }

    public static SFVector3 bxz(String string) {
        SFQuestTarget sFQuestTarget = SFGamelogicInfo.set();
        TreeMap treeMap = sFQuestTarget.getChildren();
        SFQuestTarget sFQuestTarget2 = (SFQuestTarget)treeMap.get(string);
        return sFQuestTarget2 != null ? sFQuestTarget2.Position : null;
    }

    public static boolean bya(String string) {
        SFQuestTarget sFQuestTarget = SFGamelogicInfo.set();
        TreeMap treeMap = sFQuestTarget.getChildren();
        for (Map.Entry entry : treeMap.entrySet()) {
            SFQuestTarget sFQuestTarget2 = (SFQuestTarget)entry.getValue();
            if (!sFQuestTarget2.FileName.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static final String byb(String string) {
        SFQuestTarget sFQuestTarget = SFGamelogicInfo.set();
        TreeMap treeMap = sFQuestTarget.getChildren();
        for (SFQuestTarget sFQuestTarget2 : treeMap.values()) {
            if (!sFQuestTarget2.FileName.equalsIgnoreCase(string)) continue;
            return sFQuestTarget2.DisplayName;
        }
        return null;
    }

    public static final SFVector3 byc(String string) {
        for (Integer n : ahe.dha.keySet()) {
            List list = (List)ahe.dha.get(n);
            for (SFLevelObject sFLevelObject : list) {
                cfx cfx2 = (cfx)sFLevelObject;
                String string2 = cfx2.DisplayName;
                if (!string2.equalsIgnoreCase(string)) continue;
                SFVector3 sFVector3 = cfx2.Position;
                if (!(sFVector3.y > 0.0f)) continue;
                return sFVector3;
            }
        }
        return null;
    }
}

