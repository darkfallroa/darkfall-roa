// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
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
import spenefett.util.SFRectangle;
import spenefett.util.SFVector3;

public class gja
extends SwingWorker {
    public static final String hpy = "./DarkFall/Run/Tools/SFHeightMapper/";
    private static final String hpz = "configuration_server_ai";
    private static final String FILENAME = "./DarkFall/Run/Tools/SFHeightMapper/spawnpoints_nodes.xml";
    private static final String hpA = "monsterspawns_ai";
    private static String hpB = SFSpawnpointDistributionWorker$SFAIDistributionServers.EU1.toString();
    private static final egs hpC = new egs();
    private static final String hpD = "worlddata_ai";
    private static final Comparator hpE = new ggr();
    private final TreeSet hpF = kvs.cgK();
    private final Map hpG = kvs.a(hpE);

    private static void K(String string, String string2) {
        File[] fileArray;
        File file = new File(string);
        for (File file2 : fileArray = file.listFiles(new ggq(string2))) {
            file2.delete();
        }
    }

    private static SFVector3 fe(String string) {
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
        object = jqv.pK(stringBuilder.toString());
        Node node = jqv.f("SFObjectSpace", (Node)object);
        Node node2 = jqv.f("SpawnPointTemplateReference", node);
        Node node3 = jqv.f("Position", node2);
        return jqv.dS(node3);
    }

    public gja(File file, SFSpawnpointDistributionWorker$SFAIDistributionServers sFSpawnpointDistributionWorker$SFAIDistributionServers) {
        hpB = sFSpawnpointDistributionWorker$SFAIDistributionServers != null && !"".equalsIgnoreCase(sFSpawnpointDistributionWorker$SFAIDistributionServers.toString()) ? sFSpawnpointDistributionWorker$SFAIDistributionServers.toString() : hpB;
        this.e(file);
        this.beP();
        as as2 = new as();
        try {
            as2.R();
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        this.hpG.putAll(krb.iYS);
        if (this.hpG.size() != krb.iYS.size()) {
            hpf.aP.error("initialize() The comparator has fucked up!: " + this.hpG.size() + " " + krb.iYS.size());
            System.exit(1);
        }
        Iterator iterator = this.hpG.keySet().iterator();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (!string.contains(hpB + "_ai")) continue;
            iterator.remove();
        }
    }

    private void a(String string, SFRectangle sFRectangle, Set set) {
        SFRectangle sFRectangle2;
        SFVector3 sFVector3;
        String string2;
        o o2 = hip.lH(string);
        int n2 = 31;
        if (o2.getY() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX(), o2.getY() - 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getY() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX(), o2.getY() + 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.Y < sFRectangle2.Y) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getX() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() - 1, o2.getY())).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getX() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() + 1, o2.getY())).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.X < sFRectangle2.X) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getX() > 0 && o2.getY() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() - 1, o2.getY() - 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getX() < 31 && o2.getY() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() + 1, o2.getY() - 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X < sFRectangle2.X) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getX() > 0 && o2.getY() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() - 1, o2.getY() + 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.a(string2, sFRectangle, set);
            }
        }
        if (o2.getX() < 31 && o2.getY() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() + 1, o2.getY() + 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, (int)hip.idN.x, (int)hip.idN.z);
            if (sFRectangle2.intersects(sFRectangle) && set.add(new kic(string2 + ".lvl", this.ky(string2))) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X < sFRectangle2.X) {
                this.a(string2, sFRectangle, set);
            }
        }
    }

    private void beP() {
        for (qk qk2 : dxo.axq()) {
            Set set = (Set)qk2.mi();
            int n2 = set.size();
            for (cli cli2 : this.hpF) {
                Object object2;
                for (Object object2 : cli2.dJd) {
                    if (!set.contains((String)object2 + ".xml")) continue;
                    --n2;
                }
                if (n2 == set.size() || n2 <= 0) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Node");
                stringBuilder.append(' ');
                stringBuilder.append(cli2.dJc);
                stringBuilder.append(' ');
                stringBuilder.append("has a broken linked group:");
                object2 = set.iterator();
                while (object2.hasNext()) {
                    String string = (String)object2.next();
                    stringBuilder.append(' ');
                    stringBuilder.append(string);
                }
                hpf.aP.error(stringBuilder.toString());
                System.exit(1);
            }
        }
    }

    private int ky(String string) {
        return hpC.hX(string);
    }

    private void e(File file) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, cli.class);
        String string = null;
        try {
            string = kqo.qH(file == null || "".equalsIgnoreCase(file.getName()) ? FILENAME : file.getAbsolutePath());
            Object object = xStream.fromXML(string);
            this.hpF.addAll((Collection)object);
        }
        catch (Exception exception) {
            System.err.println("Parsing of file './DarkFall/Run/Tools/SFHeightMapper/spawnpoints_nodes.xml' failed.");
        }
    }

    protected Void doInBackground() {
        String string = hip.igT + "xml-files/config/" + hpB + "/";
        String string2 = hip.igT + "xml-files/worlddata/" + hpB + "/";
        String string3 = hip.igT + "xml-files/objectspace/" + hpB + "/";
        gja.K(string, hpz);
        gja.K(string2, hpD);
        gja.K(string3, hpA);
        String string4 = hip.igT + "xml-files/objectspace/" + hpA + "_template" + ".xml";
        String string5 = hip.igT + "xml-files/worlddata/" + hpD + "_template" + ".xml";
        String string6 = hip.igT + "xml-files/config/" + hpz + "_template" + ".xml";
        cuj cuj2 = new cuj();
        int n2 = 10000;
        int n3 = this.hpF.size();
        this.setProgress(0);
        while (!this.hpF.isEmpty()) {
            cli cli2 = (cli)this.hpF.pollFirst();
            String string7 = "" + cli2.dJc;
            String string8 = hpB + "_ai" + string7;
            fzs fzs2 = (fzs)this.hpG.get(string8);
            if (fzs2 == null) {
                fzs2 = new fzs();
                fzs2.kd(string8);
                this.hpG.put(string8, fzs2);
            }
            try {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                Object object52;
                Object object62;
                String string9 = string3 + hpA + string7 + ".xml";
                wv.a(string4, string9, true);
                DocumentBuilder documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                Document document = documentBuilder.parse(string9);
                Node node = jqv.f("SFObjectSpace", document);
                Set set = kvs.cgA();
                for (Object object62 : cli2.dJd) {
                    object52 = null;
                    object4 = null;
                    object3 = null;
                    if (((String)object62).contains("_spawns")) {
                        Object object7;
                        Object object8;
                        Object object9;
                        object2 = ((String)object62).substring(0, ((String)object62).indexOf("_spawns"));
                        object = (String)object2 + ".lvl";
                        fzs fzs3 = (fzs)this.hpG.get(object2);
                        if (fzs3 != null) {
                            object9 = fzs3.aZL();
                            object8 = object9.iterator();
                            while (object8.hasNext()) {
                                object7 = (kic)object8.next();
                                if (!((String)object).equalsIgnoreCase(((kic)object7).cbi())) continue;
                                object3 = object7;
                                break;
                            }
                        }
                        if (object3 == null) continue;
                        object52 = document.createElement("SpawnPointTemplateReference");
                        object9 = gja.fe((String)object62);
                        object4 = cuj2.a(document, (SFVector3)object9, "Position");
                        object52.appendChild((Node)object4);
                        object8 = documentBuilder.parse(hip.igT + "xml-files/object/spawnpoint/" + (String)object62);
                        object7 = jqv.g("Radius", (Node)object8);
                        object7 = kqo.eE((Node)object7);
                        float f2 = Float.parseFloat(object7.getNodeValue());
                        SFRectangle sFRectangle = new SFRectangle((int)(((SFVector3)object9).x - f2), (int)(((SFVector3)object9).z - f2), (int)(f2 * 2.0f), (int)(f2 * 2.0f));
                        if (!((String)object2).contains("_dungeon")) {
                            this.a((String)object2, sFRectangle, set);
                        }
                    } else {
                        object52 = document.createElement("SpawnTileTemplateReference");
                        object3 = (kic)((fzs)this.hpG.get("ff32")).aZL().get(0);
                    }
                    object4 = document.createElement("SFInteger");
                    object4.setAttribute("Value", Integer.toString(++n2));
                    object2 = document.createElement("Guid");
                    object2.appendChild((Node)object4);
                    object52.appendChild((Node)object2);
                    object4 = cuj2.a(document, (String)object62, "DescriptionFilename");
                    object52.appendChild((Node)object4);
                    node.appendChild((Node)object52);
                    gbw.p(document, string9);
                    set.add(object3);
                }
                Set set2 = kvs.cgA();
                for (Object object52 : set) {
                    if (((kic)object52).cbk() != null) {
                        object4 = ((kic)object52).cbk();
                    } else {
                        object4 = new jra();
                        object3 = ((kic)object52).cbi();
                        object2 = ((String)object3).substring(0, ((String)object3).indexOf(46));
                        if (((String)object2).contains("_dungeon")) {
                            object2 = ((String)object2).substring(0, ((String)object2).indexOf(95));
                        }
                        object = hip.lI((String)object2);
                        ((jra)object4).jOm = ((SFVector3)object).x;
                        ((jra)object4).jOn = ((SFVector3)object).y - 2000.0f;
                        ((jra)object4).jOo = ((SFVector3)object).z;
                        ((jra)object4).jOp = ((SFVector3)object).x + hip.idN.x;
                        ((jra)object4).jOq = ((SFVector3)object).y + 2000.0f;
                        ((jra)object4).jOr = ((SFVector3)object).z + hip.idN.z;
                        ((kic)object52).a((jra)object4);
                    }
                    set2.add(object52);
                }
                fzs2.ax(new ArrayList());
                fzs2.aZL().addAll(set2);
                object62 = string2 + hpD + string7 + ".xml";
                wv.a(string5, (String)object62, true);
                document = documentBuilder.parse((String)object62);
                object52 = jqv.g("DescriptionFilename", document);
                object52 = kqo.m((Node)object52);
                object52.setNodeValue(hpB + '/' + hpA + string7 + ".xml");
                gbw.p(document, (String)object62);
                object4 = string + hpz + string7 + ".xml";
                wv.a(string6, (String)object4, true);
                document = documentBuilder.parse((String)object4);
                node = jqv.f("SFConfiguration", document);
                object3 = jqv.f("WorldDataFileAI", node);
                object3 = kqo.m((Node)object3);
                object3.setNodeValue(hpB + '/' + hpD + string7 + ".xml");
                gbw.p(document, (String)object4);
                object3 = jqv.f("ActiveZone", node);
                object3 = kqo.m((Node)object3);
                object3.setNodeValue(string8);
                gbw.p(document, (String)object4);
                object3 = jqv.f("LoadDynamicAIFromLevel", node);
                object3 = kqo.eD((Node)object3);
                object3.setNodeValue("false");
                gbw.p(document, (String)object4);
                object3 = jqv.f("GamelogicConfigFileName", node);
                object3 = kqo.m((Node)object3);
                object3.setNodeValue(hpB + "/gamelogic_configuration_server.xml");
                gbw.p(document, (String)object4);
                hpf.aP.info("Saving files for zone: " + string8);
                int n4 = (int)((float)(n3 - this.hpF.size()) / (float)n3 * 100.0f);
                this.setProgress(n4);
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
            catch (kfc kfc2) {
                kfc2.printStackTrace();
            }
        }
        new aah().a(this.hpG);
        hpf.aP.info("DISTRIBUTION COMPLETED! Have a nice day.");
        return null;
    }
}

