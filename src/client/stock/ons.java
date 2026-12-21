// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ons
extends nzd
implements ActionListener {
    public static final int bxst = 1;
    public static final int bxsu = 2;
    public static final int bxsv = 0;
    public static final int bxsw = 1;
    public static final int bxsx = 2;
    private static final int bxsy = 1;
    private static final int bxsz = 2;
    private static final int bxta = 3;
    private int bxtb = 0;
    private final lxy bxtc = new lxy();
    private final SFListItemTree bxtd = SFGamelogicInfo.sby();
    private JTree bxte = null;
    private ont bxtf = null;
    final pfu bxtg;
    private final String bxth = "n/a";
    final nyf bxti = new nyf("Resource Name", "n/a", false);
    final nyf bxtj = new nyf("Resource Type", "n/a", false);
    final nyf bxtk = new nyf("Has resource file", "n/a", false);
    private boolean bxtl = false;
    private ped bxtm = null;

    public ons(int n, JComponent jComponent) {
        switch (n) {
            case 2: {
                this.bxtm = (ped)jComponent;
                this.bxtl = true;
                this.bxtb = 0;
                break;
            }
            default: {
                assert (false) : "Unknown Caller :" + n;
                break;
            }
        }
        this.bxte = new JTree(this.rul());
        this.bxte.setCellRenderer(new onu(this));
        this.bxte.getSelectionModel().setSelectionMode(1);
        this.bxte.putClientProperty("JTree.lineStyle", "Angled");
        this.bxtf = new ont(this, this.bxte, this);
        this.bxte.addMouseListener(this.bxtf);
        this.bxtg = new pfu(this);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = -1;
        if (actionEvent.getActionCommand().equals("Create SFFile for Resource from copy")) {
            n = 1;
        } else if (actionEvent.getActionCommand().equals("Create SFFile for Resource")) {
            n = 2;
        } else if (actionEvent.getActionCommand().equals("Open Resource")) {
            n = 3;
        } else assert (false) : "Unknown EventType [" + actionEvent.getActionCommand() + "]";
        this.ecv(n);
    }

    private void ecv(int n) {
        TreePath treePath = this.bxte.getPathForRow(this.bxte.getRowForLocation(this.bxtf.X, this.bxtf.Y));
        if (treePath == null) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        if (mys2 == null) {
            return;
        }
        njb njb2 = (njb)mys2.rwi();
        if (njb2 == null) {
            return;
        }
        switch (n) {
            case 1: {
                int n2;
                String string = njb2.getName();
                lqo lqo2 = this.aaa(new pxa("xml", "Resource Files (*.xml)"), SFDarkfallConfig.bprh + "xml-files/server/resource/");
                if (lqo2 == null) {
                    return;
                }
                if (!lqo2.exists()) {
                    JOptionPane.showMessageDialog(this, "SFFile [" + String.valueOf(lqo2) + "] does not exist.. insane!!", "Copy Error", 0);
                    return;
                }
                string = lqq.bfa(string);
                lqo lqo3 = new lqo(lqo2.getParent() + "/" + string);
                if (lqo3.exists() && (n2 = JOptionPane.showConfirmDialog(this.bxtm, "Target-file [" + String.valueOf(lqo3) + "] exists. Overwrite?")) != 0) {
                    return;
                }
                this.aab(lqo2, lqo3);
                this.ecw(njb2.getType());
                njb2.bph(true);
                this.bxte.revalidate();
                this.abr(lqo3);
                break;
            }
            case 2: {
                int n3;
                String string = mys2.toString() + ".xml";
                lqo lqo4 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resource/" + string);
                if (lqo4.exists() && (n3 = JOptionPane.showConfirmDialog(this, "Resource [" + lqo4.getName() + "] exists. Overwrite?")) != 0) {
                    return;
                }
                if (!this.aag(njb2)) {
                    return;
                }
                this.abr(lqo4);
                break;
            }
            case 3: {
                String string = mys2.toString() + ".xml";
                lqo lqo5 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resource/" + string);
                if (!lqo5.exists()) {
                    JOptionPane.showMessageDialog(this, "Resource [" + lqo5.getName() + "] does not exist!");
                    return;
                }
                this.abr(lqo5);
            }
        }
    }

    private lqo aaa(pxa pxa2, String string) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return null;
        }
        lqo lqo2 = null;
        if (n == 0) {
            lqo2 = nwx2.tfa();
        }
        return lqo2;
    }

    void abr(lqo lqo2) {
        if (this.bxtl) {
            this.bxtm.tpf();
            this.bxtm.abr(lqo2);
            return;
        }
    }

    private void aab(lqo lqo2, lqo lqo3) {
        String string;
        int n;
        lqq.aaa(lqo3, lqo2);
        if (lqo2 != null && lqo2.exists() && (n = (string = lqo2.getName()).lastIndexOf(".")) != -1) {
            string = string.substring(0, n);
            String string2 = lqo3.getName();
            n = string2.lastIndexOf(".");
            if (n != -1) {
                string2 = string2.substring(0, n);
                int n2 = SFGamelogicInfo.sby().arm(string2);
                if (n2 <= 0) {
                    return;
                }
                Document document = null;
                try {
                    document = lrq.aan(lqo3);
                }
                catch (acn acn2) {
                    // empty catch block
                }
                if (document != null) {
                    Node node = lrq.aaa("SFResourceName", document);
                    node = this.aas(node);
                    node.setNodeValue(string2);
                    lrr.aaa(document, lqo3);
                    this.ecw(n2);
                    return;
                }
            }
        }
    }

    void ecw(int n) {
        mwn mwn2 = new mwn();
        if (mwn2.ruf()) {
            mwn2.abx(n, true);
            return;
        }
        JOptionPane.showMessageDialog(this, "Failed To Connect To Database");
    }

    private Node aas(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    protected DefaultTreeModel rul() {
        ngx ngx2 = this.bxtd.sgl();
        if (ngx2 == null) {
            return new DefaultTreeModel(new mys(16, 0, "RootNode"));
        }
        if (this.bxtl) {
            mys mys2 = new mys(16, 0, "Items");
            DefaultTreeModel defaultTreeModel = new DefaultTreeModel(mys2);
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            ngx2 = sFListItemTree.sgl();
            this.aaa(mys2, sFListItemTree, ngx2);
            return defaultTreeModel;
        }
        mys mys3 = new mys(16, 0, ngx2.getName());
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(mys3);
        this.aaa(ngx2, mys3);
        return defaultTreeModel;
    }

    private void aaa(mys mys2, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = SFResourceConstants.uky;
        int n2 = SFResourceConstants.ulv;
        int n3 = SFResourceConstants.ulj;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            boolean bl2 = sFListItemTree.adz(ngx3.getType(), n2);
            boolean bl3 = sFListItemTree.adz(ngx3.getType(), n3);
            if (bl || bl2 || bl3) {
                mys mys3 = new mys(15, ngx3.getType(), ngx3.getName());
                mys2.add(mys3);
                if (sFListItemTree.aag(ngx3) != null) {
                    this.aaa(mys3, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aab(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = SFResourceConstants.ucs;
        int n2 = SFResourceConstants.ucl;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            boolean bl2 = sFListItemTree.adz(ngx3.getType(), n2);
            if (bl2 && !bl) {
                mys mys2 = new mys(15, ngx3.getType(), ngx3.getName());
                defaultMutableTreeNode.add(mys2);
                if (sFListItemTree.aag(ngx3) != null) {
                    this.aab(mys2, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aaa(ngx ngx2, mys mys2) {
        ngx ngx3 = this.bxtd.aag(ngx2);
        mys mys3 = null;
        while (ngx3 != null) {
            mys3 = new mys(15, ngx3.getType(), ngx3.getName());
            mys2.add(mys3);
            this.aaa(ngx3, mys3);
            ngx3 = this.bxtd.aah(ngx3);
        }
    }

    public static void toc() {
        String string = "\"http://tools.office.bigpicturegames.gr/skill_wizard/massive_actions/trigger_resource_export.php\"";
        ons.bwg(string);
    }

    private static boolean bwg(String string) {
        String string2 = System.getProperty("os.name").toLowerCase();
        Runtime runtime = Runtime.getRuntime();
        try {
            if (string2.indexOf("win") >= 0) {
                runtime.exec("rundll32 url.dll,FileProtocolHandler " + string);
                return true;
            }
            if (string2.indexOf("mac") >= 0) {
                runtime.exec("open " + string);
                return true;
            }
            if (string2.indexOf("nix") >= 0 || string2.indexOf("nux") >= 0) {
                String[] stringArray = new String[]{"epiphany", "firefox", "mozilla", "konqueror", "netscape", "opera", "links", "lynx"};
                StringBuffer stringBuffer = new StringBuffer();
                for (int i = 0; i < stringArray.length; ++i) {
                    stringBuffer.append((i == 0 ? "" : " || ") + stringArray[i] + " \"" + string + "\" ");
                }
                runtime.exec(new String[]{"sh", "-c", stringBuffer.toString()});
                return true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
        return false;
    }

    boolean aag(njb njb2) {
        if (this.bxtb == 0) {
            SFPhysicalObject sFPhysicalObject = new SFPhysicalObject(true);
            sFPhysicalObject.bhn(njb2.getType());
            cqv cqv2 = new cqv();
            cqv2.aae(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
            sFPhysicalObject.aaa(cqv2);
            this.aba(sFPhysicalObject);
            this.aaa(njb2, sFPhysicalObject, null);
            return true;
        }
        assert (false);
        return false;
    }

    private void aaa(njb njb2, SFPhysicalObject sFPhysicalObject, SFAIMonsterInfo sFAIMonsterInfo) {
        this.bxtc.aaa(sFPhysicalObject, "xml-files/server/resource/", njb2.getName(), sFAIMonsterInfo);
        njb2.bph(true);
        SFGamelogicInfo.scz().put(new Integer(sFPhysicalObject.getResourceType()), sFAIMonsterInfo);
    }

    public void nco() {
        this.bxte.setModel(this.rul());
        this.bxte.revalidate();
    }

    public JTree tod() {
        return this.bxte;
    }

    private void aaa(ctn ctn2) {
        this.aba(ctn2);
        afo afo2 = ctn2.gvx();
        agg agg2 = new agg();
        agg2.setType(1488);
        afo2.aab(agg2);
    }

    private void aba(SFPhysicalObject sFPhysicalObject) {
        afo afo2 = sFPhysicalObject.gvx();
        this.aab(afo2, 1104);
        this.aaa(afo2, 1328, sFPhysicalObject.gwa());
    }

    private void aab(afo afo2, int n) {
        if (SFAttributeTypes.aec(n)) {
            afu afu2 = new aga();
            afu2.setType(n);
            afu2.aak(0.0f);
            afo2.aab(afu2);
            afu2 = new afu();
            afu2.setType(SFAttributeTypes.aan(n, 4));
            afu2.aak(10.0f);
            afo2.aab(afu2);
            afu2 = new aga();
            afu2.setType(SFAttributeTypes.aan(n, 2));
            afu2.aak(10.0f);
            afo2.aab(afu2);
            afu2 = new afu();
            afu2.setType(SFAttributeTypes.aan(n, 1));
            afu2.aak(0.0f);
            afo2.aab(afu2);
        } else {
            afu afu3 = new afu();
            afu3.setType(n);
            afu3.aak(0.0f);
            afo2.aab(afu3);
        }
    }

    private void aaa(afo afo2, int n, String string) {
        agi agi2 = new agi();
        agi2.setType(n);
        agi2.ach(string);
        afo2.aab(agi2);
    }
}

