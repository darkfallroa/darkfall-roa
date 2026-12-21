// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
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
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class hqk
extends dqj
implements ActionListener {
    public static final int iuM = 1;
    public static final int iuN = 2;
    public static final int iuO = 0;
    public static final int iuP = 1;
    public static final int iuQ = 2;
    private static final int iuR = 1;
    private static final int iuS = 2;
    private static final int iuT = 3;
    private int iuU = 0;
    private final bpk hKy = new bpk();
    private final dux ResourceTree = hsj.bvJ();
    private JTree ftS = null;
    private jmf iuV = null;
    private final bwt iuW;
    private final String ftO = "n/a";
    private final cj ftP = new cj("Resource Name", "n/a", false);
    private final cj ftQ = new cj("Resource Type", "n/a", false);
    private final cj ftR = new cj("Has resource file", "n/a", false);
    private boolean iuX = false;
    private kea iuY = null;

    public hqk(int n2, JComponent jComponent) {
        switch (n2) {
            case 2: {
                this.iuY = (kea)jComponent;
                this.iuX = true;
                this.iuU = 0;
                break;
            }
            default: {
                assert (false) : "Unknown Caller :" + n2;
                break;
            }
        }
        this.ftS = new JTree(this.Mb());
        this.ftS.setCellRenderer(new lan(this));
        this.ftS.getSelectionModel().setSelectionMode(1);
        this.ftS.putClientProperty("JTree.lineStyle", "Angled");
        this.iuV = new jmf(this, this.ftS, this);
        this.ftS.addMouseListener(this.iuV);
        this.iuW = new bwt(this);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = -1;
        if (actionEvent.getActionCommand().equals("Create SFFile for Resource from copy")) {
            n2 = 1;
        } else if (actionEvent.getActionCommand().equals("Create SFFile for Resource")) {
            n2 = 2;
        } else if (actionEvent.getActionCommand().equals("Open Resource")) {
            n2 = 3;
        } else assert (false) : "Unknown EventType [" + actionEvent.getActionCommand() + "]";
        this.Ai(n2);
    }

    private void Ai(int n2) {
        TreePath treePath = this.ftS.getPathForRow(this.ftS.getRowForLocation(jmf.a(this.iuV), jmf.b(this.iuV)));
        if (treePath == null) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        if (og2 == null) {
            return;
        }
        cex cex2 = (cex)og2.lj();
        if (cex2 == null) {
            return;
        }
        switch (n2) {
            case 1: {
                int n3;
                String string = cex2.getName();
                jtz jtz2 = this.a(new fez("xml", "Resource Files (*.xml)"), hip.igT + "xml-files/server/resource/");
                if (jtz2 == null) {
                    return;
                }
                if (!jtz2.exists()) {
                    JOptionPane.showMessageDialog(this, "SFFile [" + jtz2 + "] does not exist.. insane!!", "Copy Error", 0);
                    return;
                }
                string = kqo.qI(string);
                jtz jtz3 = new jtz(jtz2.getParent() + "/" + string);
                if (jtz3.exists() && (n3 = JOptionPane.showConfirmDialog(this.iuY, "Target-file [" + jtz3 + "] exists. Overwrite?")) != 0) {
                    return;
                }
                this.a(jtz2, jtz3);
                this.Aj(cex2.getType());
                cex2.eq(true);
                this.ftS.revalidate();
                this.ab(jtz3);
                break;
            }
            case 2: {
                int n4;
                String string = og2.toString() + ".xml";
                jtz jtz4 = new jtz(hip.igT + "xml-files/server/resource/" + string);
                if (jtz4.exists() && (n4 = JOptionPane.showConfirmDialog(this, "Resource [" + jtz4.getName() + "] exists. Overwrite?")) != 0) {
                    return;
                }
                if (!this.f(cex2)) {
                    return;
                }
                this.ab(jtz4);
                break;
            }
            case 3: {
                String string = og2.toString() + ".xml";
                jtz jtz5 = new jtz(hip.igT + "xml-files/server/resource/" + string);
                if (!jtz5.exists()) {
                    JOptionPane.showMessageDialog(this, "Resource [" + jtz5.getName() + "] does not exist!");
                    return;
                }
                this.ab(jtz5);
            }
        }
    }

    private jtz a(fez fez2, String string) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return null;
        }
        jtz jtz2 = null;
        if (n2 == 0) {
            jtz2 = krn2.lR();
        }
        return jtz2;
    }

    private void ab(jtz jtz2) {
        if (this.iuX) {
            this.iuY.aCy();
            this.iuY.ab(jtz2);
            return;
        }
    }

    private void a(jtz jtz2, jtz jtz3) {
        String string;
        int n2;
        kqo.c(jtz3, jtz2);
        if (jtz2 != null && jtz2.exists() && (n2 = (string = jtz2.getName()).lastIndexOf(".")) != -1) {
            string = string.substring(0, n2);
            String string2 = jtz3.getName();
            n2 = string2.lastIndexOf(".");
            if (n2 != -1) {
                string2 = string2.substring(0, n2);
                int n3 = hsj.bvJ().getType(string2);
                if (n3 <= 0) {
                    return;
                }
                Document document = null;
                try {
                    document = jqv.al(jtz3);
                }
                catch (kfc kfc2) {
                    // empty catch block
                }
                if (document != null) {
                    Node node = jqv.c("SFResourceName", document);
                    node = this.m(node);
                    node.setNodeValue(string2);
                    gbw.b(document, jtz3);
                    this.Aj(n3);
                    return;
                }
            }
        }
    }

    private void Aj(int n2) {
        lav lav2 = new lav();
        if (lav2.cjN()) {
            lav2.T(n2, true);
            return;
        }
        JOptionPane.showMessageDialog(this, "Failed To Connect To Database");
    }

    private Node m(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.ResourceTree.awh();
        if (fcv2 == null) {
            return new DefaultTreeModel(new og(16, 0, "RootNode"));
        }
        if (this.iuX) {
            og og2 = new og(16, 0, "Items");
            DefaultTreeModel defaultTreeModel = new DefaultTreeModel(og2);
            dux dux2 = hsj.bvJ();
            fcv2 = dux2.awh();
            this.a(og2, dux2, fcv2);
            return defaultTreeModel;
        }
        og og3 = new og(16, 0, fcv2.getName());
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(og3);
        this.a(fcv2, og3);
        return defaultTreeModel;
    }

    private void a(og og2, dux dux2, fcv fcv2) {
        int n2 = lft.lau;
        int n3 = lft.laN;
        int n4 = lft.laB;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            boolean bl3 = dux2.isDescendant(fcv3.getType(), n3);
            boolean bl4 = dux2.isDescendant(fcv3.getType(), n4);
            if (bl2 || bl3 || bl4) {
                og og3 = new og(15, fcv3.getType(), fcv3.getName());
                og2.add(og3);
                if (dux2.d(fcv3) != null) {
                    this.a(og3, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void e(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = lft.kYg;
        int n3 = lft.kYb;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            boolean bl3 = dux2.isDescendant(fcv3.getType(), n3);
            if (bl3 && !bl2) {
                og og2 = new og(15, fcv3.getType(), fcv3.getName());
                defaultMutableTreeNode.add(og2);
                if (dux2.d(fcv3) != null) {
                    this.e(og2, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void a(fcv fcv2, og og2) {
        fcv fcv3 = this.ResourceTree.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(15, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            this.a(fcv3, og3);
            fcv3 = this.ResourceTree.e(fcv3);
        }
    }

    public static void bue() {
        String string = "\"http://tools.office.aventurine.gr/skill_wizard/massive_actions/trigger_resource_export.php\"";
        hqk.mf(string);
    }

    private static boolean mf(String string) {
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
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    stringBuffer.append((i2 == 0 ? "" : " || ") + stringArray[i2] + " \"" + string + "\" ");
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

    private boolean f(cex cex2) {
        if (this.iuU == 0) {
            gcu gcu2 = new gcu(true);
            gcu2.S(cex2.getType());
            ljh ljh2 = new ljh();
            ljh2.d(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
            gcu2.a(ljh2);
            this.p(gcu2);
            this.a(cex2, gcu2, null);
            return true;
        }
        assert (false);
        return false;
    }

    private void a(cex cex2, gcu gcu2, auo auo2) {
        this.hKy.a(gcu2, "xml-files/server/resource/", cex2.getName(), auo2);
        cex2.eq(true);
        hsj.bwl().put(new Integer(gcu2.br()), auo2);
    }

    public void ie(String string) {
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.ftS.getModel().getRoot();
        TreePath treePath = new TreePath(defaultMutableTreeNode);
        this.ftS.setSelectionPath(treePath);
        this.ftS.setExpandsSelectedPaths(false);
        Enumeration enumeration = defaultMutableTreeNode.depthFirstEnumeration();
        while (enumeration.hasMoreElements()) {
            og og2 = (og)enumeration.nextElement();
            if (!og2.getName().toLowerCase().contains(string.toLowerCase())) continue;
            Object[] objectArray = ((DefaultTreeModel)this.ftS.getModel()).getPathToRoot(og2);
            treePath = new TreePath(objectArray);
            this.ftS.scrollPathToVisible(treePath);
            this.ftS.setSelectionPath(treePath);
            return;
        }
    }

    public void Gw() {
        this.ftS.setModel(this.Mb());
        this.ftS.revalidate();
    }

    public JTree buf() {
        return this.ftS;
    }

    private void a(cgv cgv2) {
        this.p(cgv2);
        dxl dxl2 = cgv2.aup();
        bkh bkh2 = new bkh();
        bkh2.setType(1488);
        dxl2.d(bkh2);
    }

    private void p(gcu gcu2) {
        dxl dxl2 = gcu2.aup();
        this.a(dxl2, 1104);
        this.a(dxl2, 1328, gcu2.getResourceName());
    }

    private void a(dxl dxl2, int n2) {
        if (nc.bl(n2)) {
            efr efr2 = new bka();
            efr2.setType(n2);
            efr2.cL(0.0f);
            dxl2.d(efr2);
            efr2 = new efr();
            efr2.setType(nc.k(n2, 4));
            efr2.cL(10.0f);
            dxl2.d(efr2);
            efr2 = new bka();
            efr2.setType(nc.k(n2, 2));
            efr2.cL(10.0f);
            dxl2.d(efr2);
            efr2 = new efr();
            efr2.setType(nc.k(n2, 1));
            efr2.cL(0.0f);
            dxl2.d(efr2);
        } else {
            efr efr3 = new efr();
            efr3.setType(n2);
            efr3.cL(0.0f);
            dxl2.d(efr3);
        }
    }

    private void a(dxl dxl2, int n2, String string) {
        eme eme2 = new eme();
        eme2.setType(n2);
        eme2.ib(string);
        dxl2.d(eme2);
    }

    static /* synthetic */ cj a(hqk hqk2) {
        return hqk2.ftP;
    }

    static /* synthetic */ cj b(hqk hqk2) {
        return hqk2.ftQ;
    }

    static /* synthetic */ cj c(hqk hqk2) {
        return hqk2.ftR;
    }

    static /* synthetic */ boolean a(hqk hqk2, cex cex2) {
        return hqk2.f(cex2);
    }

    static /* synthetic */ void a(hqk hqk2, jtz jtz2) {
        hqk2.ab(jtz2);
    }

    static /* synthetic */ void a(hqk hqk2, int n2) {
        hqk2.Aj(n2);
    }

    static /* synthetic */ bwt d(hqk hqk2) {
        return hqk2.iuW;
    }
}

