// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.ai_tools;

import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.swing.SwingWorker;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFSpawnpointDistributionWorker$SFAIDistributionServers;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector3;

public class SFSpawnpointDistributionWorker
extends SwingWorker {
    public static final String ibr = "./DarkFall/Run/Tools/SFHeightMapper/";
    private static final String ibs = "configuration_server_ai";
    private static final String ibt = "./DarkFall/Run/Tools/SFHeightMapper/spawnpoints_nodes.xml";
    private static final String ibu = "monsterspawns_ai";
    private static String ibv = SFSpawnpointDistributionWorker$SFAIDistributionServers.EU1.toString();
    private static final pxh ibw = new pxh();
    private static final String ibx = "worlddata_ai";
    private static final Comparator iby = new bby();
    private final TreeSet ibz = ner.rzu();
    private final Map ica = ner.aaa(iby);

    private static void aal(String string, String string2) {
        File[] fileArray;
        File file = new File(string);
        for (File file2 : fileArray = file.listFiles(new bbz(string2))) {
            file2.delete();
        }
    }

    private static SFVector3 abt(String string) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        if (string.contains("_dungeon")) {
            stringBuilder.append("xml-files/objectspace/dungeons/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append("_dungeon".substring(1));
            object = string.substring(string.indexOf("_dungeon") + "_dungeon".length());
            stringBuilder.append(((String)object).substring(0, ((String)object).indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append(string);
        } else {
            stringBuilder.append("xml-files/objectspace/built_tiles/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append(string);
        }
        object = lrq.bfw(stringBuilder.toString());
        Node node = lrq.aaa("SFObjectSpace", (Node)object);
        Node node2 = lrq.aaa("SpawnPointTemplateReference", node);
        Node node3 = lrq.aaa("Position", node2);
        return lrq.abh(node3);
    }

    public SFSpawnpointDistributionWorker(File file, SFSpawnpointDistributionWorker$SFAIDistributionServers sFSpawnpointDistributionWorker$SFAIDistributionServers) {
        ibv = sFSpawnpointDistributionWorker$SFAIDistributionServers != null && !"".equalsIgnoreCase(sFSpawnpointDistributionWorker$SFAIDistributionServers.toString()) ? sFSpawnpointDistributionWorker$SFAIDistributionServers.toString() : ibv;
        this.aac(file);
        this.cqe();
        lvi lvi2 = new lvi();
        try {
            lvi2.qoa();
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        this.ica.putAll(ahe.dhd);
        if (this.ica.size() != ahe.dhd.size()) {
            SFAIConstants.jaj.bro("initialize() The comparator has fucked up!: " + this.ica.size() + " " + ahe.dhd.size());
            System.exit(1);
        }
        Iterator iterator = this.ica.keySet().iterator();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (!string.contains(ibv + "_ai")) continue;
            iterator.remove();
        }
    }

    private void aaa(String string, SFRectangle sFRectangle, Set set2) {
        SFRectangle sFRectangle2;
        SFVector3 sFVector3;
        String string2;
        ngk ngk2 = SFDarkfallConfig.bqp(string);
        int n = 31;
        if (ngk2.qdd() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc(), ngk2.qdd() - 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdd() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc(), ngk2.qdd() + 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.Y < sFRectangle2.Y) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdc() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() - 1, ngk2.qdd())).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdc() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() + 1, ngk2.qdd())).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.X < sFRectangle2.X) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdc() > 0 && ngk2.qdd() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() - 1, ngk2.qdd() - 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdc() < 31 && ngk2.qdd() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() + 1, ngk2.qdd() - 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X < sFRectangle2.X) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdc() > 0 && ngk2.qdd() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() - 1, ngk2.qdd() + 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
        if (ngk2.qdc() < 31 && ngk2.qdd() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() + 1, ngk2.qdd() + 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)SFDarkfallConfig.bpkg.x, (int)SFDarkfallConfig.bpkg.z);
            if (sFRectangle2.intersects(sFRectangle) && set2.add(new cfp(string2 + ".lvl", this.ahd(string2))) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X < sFRectangle2.X) {
                this.aaa(string2, sFRectangle, set2);
            }
        }
    }

    private void cqe() {
        for (SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup : lsz.qnt()) {
            Set set2 = (Set)sFAILinkedSpawnpointsGroup.dhn();
            int n = set2.size();
            for (bca bca2 : this.ibz) {
                Object object2;
                for (Object object2 : bca2.ice) {
                    if (!set2.contains((String)object2 + ".xml")) continue;
                    --n;
                }
                if (n == set2.size() || n <= 0) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Node");
                stringBuilder.append(' ');
                stringBuilder.append(bca2.icd);
                stringBuilder.append(' ');
                stringBuilder.append("has a broken linked group:");
                object2 = set2.iterator();
                while (object2.hasNext()) {
                    String string = (String)object2.next();
                    stringBuilder.append(' ');
                    stringBuilder.append(string);
                }
                SFAIConstants.jaj.bro(stringBuilder.toString());
                System.exit(1);
            }
        }
    }

    private int ahd(String string) {
        return ibw.byq(string);
    }

    private void aac(File file) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{bca.class});
        xStream.processAnnotations(bca.class);
        String string = null;
        try {
            string = lqq.bez(file == null || "".equalsIgnoreCase(file.getName()) ? ibt : file.getAbsolutePath());
            Object object = xStream.fromXML(string);
            this.ibz.addAll((Collection)object);
        }
        catch (Exception exception) {
            System.err.println("Parsing of file './DarkFall/Run/Tools/SFHeightMapper/spawnpoints_nodes.xml' failed.");
        }
    }

    protected Void cqf() {
        String string = SFDarkfallConfig.bprh + "xml-files/config/" + ibv + "/";
        String string2 = SFDarkfallConfig.bprh + "xml-files/worlddata/" + ibv + "/";
        String string3 = SFDarkfallConfig.bprh + "xml-files/objectspace/" + ibv + "/";
        SFSpawnpointDistributionWorker.aal(string, ibs);
        SFSpawnpointDistributionWorker.aal(string2, ibx);
        SFSpawnpointDistributionWorker.aal(string3, ibu);
        String string4 = SFDarkfallConfig.bprh + "xml-files/objectspace/monsterspawns_ai_template.xml";
        String string5 = SFDarkfallConfig.bprh + "xml-files/worlddata/worlddata_ai_template.xml";
        String string6 = SFDarkfallConfig.bprh + "xml-files/config/configuration_server_ai_template.xml";
        lrs lrs2 = new lrs();
        int n = 10000;
        int n2 = this.ibz.size();
        this.setProgress(0);
        while (!this.ibz.isEmpty()) {
            bca bca2 = (bca)this.ibz.pollFirst();
            String string7 = "" + bca2.icd;
            String string8 = ibv + "_ai" + string7;
            cgb cgb2 = (cgb)this.ica.get(string8);
            if (cgb2 == null) {
                cgb2 = new cgb();
                cgb2.amg(string8);
                this.ica.put(string8, cgb2);
            }
            try {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                Object object52;
                Object object62;
                String string9 = string3 + ibu + string7 + ".xml";
                lqp.aaf(string4, string9, true);
                DocumentBuilder documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                Document document = documentBuilder.parse(string9);
                Node node = lrq.aaa("SFObjectSpace", (Node)document);
                Set set2 = ner.rzl();
                for (Object object62 : bca2.ice) {
                    object52 = null;
                    object4 = null;
                    object3 = null;
                    if (((String)object62).contains("_spawns")) {
                        Object object7;
                        Object object8;
                        Object object9;
                        object2 = ((String)object62).substring(0, ((String)object62).indexOf("_spawns"));
                        object = (String)object2 + ".lvl";
                        cgb cgb3 = (cgb)this.ica.get(object2);
                        if (cgb3 != null) {
                            object9 = cgb3.fux();
                            object8 = object9.iterator();
                            while (object8.hasNext()) {
                                object7 = (cfp)object8.next();
                                if (!((String)object).equalsIgnoreCase(((cfp)object7).fuc())) continue;
                                object3 = object7;
                                break;
                            }
                        }
                        if (object3 == null) continue;
                        object52 = document.createElement("SpawnPointTemplateReference");
                        object9 = SFSpawnpointDistributionWorker.abt((String)object62);
                        object4 = lrs2.aaa(document, (SFVector3)object9, "Position");
                        object52.appendChild((Node)object4);
                        object8 = documentBuilder.parse(SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/" + (String)object62);
                        object7 = lrq.aab("Radius", (Node)object8);
                        object7 = lqq.aav((Node)object7);
                        float f = Float.parseFloat(object7.getNodeValue());
                        SFRectangle sFRectangle = new SFRectangle((int)(((SFVector3)object9).x - f), (int)(((SFVector3)object9).z - f), (int)(f * 2.0f), (int)(f * 2.0f));
                        if (!((String)object2).contains("_dungeon")) {
                            this.aaa((String)object2, sFRectangle, set2);
                        }
                    } else {
                        object52 = document.createElement("SpawnTileTemplateReference");
                        object3 = (cfp)((cgb)this.ica.get("ff32")).fux().get(0);
                    }
                    object4 = document.createElement("SFInteger");
                    object4.setAttribute("Value", Integer.toString(++n));
                    object2 = document.createElement("Guid");
                    object2.appendChild((Node)object4);
                    object52.appendChild((Node)object2);
                    object4 = lrs2.aaa(document, (String)object62, "DescriptionFilename");
                    object52.appendChild((Node)object4);
                    node.appendChild((Node)object52);
                    lrr.aaa(document, string9);
                    set2.add(object3);
                }
                Set set3 = ner.rzl();
                for (Object object52 : set2) {
                    if (((cfp)object52).fue() != null) {
                        object4 = ((cfp)object52).fue();
                    } else {
                        object4 = new cfo();
                        object3 = ((cfp)object52).fuc();
                        object2 = ((String)object3).substring(0, ((String)object3).indexOf(46));
                        if (((String)object2).contains("_dungeon")) {
                            object2 = ((String)object2).substring(0, ((String)object2).indexOf(95));
                        }
                        object = SFDarkfallConfig.bqr((String)object2);
                        ((cfo)object4).osx = ((SFVector3)object).x;
                        ((cfo)object4).osy = ((SFVector3)object).y - 2000.0f;
                        ((cfo)object4).osz = ((SFVector3)object).z;
                        ((cfo)object4).ota = ((SFVector3)object).x + SFDarkfallConfig.bpkg.x;
                        ((cfo)object4).otb = ((SFVector3)object).y + 2000.0f;
                        ((cfo)object4).otc = ((SFVector3)object).z + SFDarkfallConfig.bpkg.z;
                        ((cfp)object52).aaa((cfo)object4);
                    }
                    set3.add(object52);
                }
                cgb2.ach(new ArrayList());
                cgb2.fux().addAll(set3);
                object62 = string2 + ibx + string7 + ".xml";
                lqp.aaf(string5, (String)object62, true);
                document = documentBuilder.parse((String)object62);
                object52 = lrq.aab("DescriptionFilename", document);
                object52 = lqq.aas((Node)object52);
                object52.setNodeValue(ibv + "/monsterspawns_ai" + string7 + ".xml");
                lrr.aaa(document, (String)object62);
                object4 = string + ibs + string7 + ".xml";
                lqp.aaf(string6, (String)object4, true);
                document = documentBuilder.parse((String)object4);
                node = lrq.aaa("SFConfiguration", (Node)document);
                object3 = lrq.aaa("WorldDataFileAI", node);
                object3 = lqq.aas((Node)object3);
                object3.setNodeValue(ibv + "/worlddata_ai" + string7 + ".xml");
                lrr.aaa(document, (String)object4);
                object3 = lrq.aaa("ActiveZone", node);
                object3 = lqq.aas((Node)object3);
                object3.setNodeValue(string8);
                lrr.aaa(document, (String)object4);
                object3 = lrq.aaa("LoadDynamicAIFromLevel", node);
                object3 = lqq.aat((Node)object3);
                object3.setNodeValue("false");
                lrr.aaa(document, (String)object4);
                object3 = lrq.aaa("GamelogicConfigFileName", node);
                object3 = lqq.aas((Node)object3);
                object3.setNodeValue(ibv + "/gamelogic_configuration_server.xml");
                lrr.aaa(document, (String)object4);
                SFAIConstants.jaj.brp("Saving files for zone: " + string8);
                int n3 = (int)((float)(n2 - this.ibz.size()) / (float)n2 * 100.0f);
                this.setProgress(n3);
            }
            catch (ParserConfigurationException parserConfigurationException) {
                parserConfigurationException.printStackTrace();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            catch (SAXException sAXException) {
                sAXException.printStackTrace();
            }
            catch (acn acn2) {
                acn2.printStackTrace();
            }
        }
        new lwl().abd(this.ica);
        SFAIConstants.jaj.brp("DISTRIBUTION COMPLETED! Have a nice day.");
        return null;
    }

    protected /* synthetic */ Object doInBackground() {
        return this.cqf();
    }
}

