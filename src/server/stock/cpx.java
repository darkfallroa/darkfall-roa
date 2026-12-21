// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.dnd.DropTarget;
import java.awt.event.MouseEvent;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.Action;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.ToolTipManager;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

public class cpx
extends dqj
implements amo {
    private JTree dSS;
    private DefaultTreeModel dST;
    private alq dSU;
    private Object dSV = null;
    private gqa dSW = new gqa();
    private dkh Ua = dkh.aqz();
    private JPopupMenu dSX = null;
    private Action dSY;
    private Action dSZ;
    private Action dTa;
    private Action dTb;
    private Action dTc;
    private Action dTd;
    private Action dTe;
    private Action dTf;
    private DropTarget azi = null;
    private fxe azj = null;
    private int azk = 1;

    public cpx() {
        super(false);
        this.init();
    }

    private void init() {
        this.setClosable(true);
        Container container = this.getContentPane();
        container.setBackground(new Color(10, 55, 131));
        this.dSS = this.aiL();
        container.setLayout(new BorderLayout());
        JScrollPane jScrollPane = new JScrollPane(this.dSS);
        container.add((Component)jScrollPane, "Center");
        this.dSX = this.Mc();
        this.azj = new fxe();
        this.azi = new DropTarget(this.dSS, this.azk, this.azj, true);
        this.setTransferHandler(new cop("[LogicObject]"));
        this.setDropTarget(this.azi);
        this.setTitle("SFObjectReflectorFrame");
        this.setSize(new Dimension(600, 600));
        this.setLocation(new Point(100, 100));
        this.setResizable(true);
    }

    @Override
    public void a(esw esw2, double d2, double d3) {
        if (this.dSV == null) {
            this.a(esw2, true);
        } else {
            this.a(this.dSU, esw2);
        }
    }

    public alq a(Object object, boolean bl2) {
        if (object != null) {
            this.dSW.init();
            alq alq2 = new alq("Test", 7);
            this.dSW.a(object, null, alq2);
            if (bl2) {
                this.dSU = alq2;
                this.dSV = object;
                this.dST.setRoot(this.dSU);
            }
            return alq2;
        }
        dkh.c(5, "SFObjectReflectorFrame", "createObjectTree() Object is null!");
        return null;
    }

    public void a(alq alq2, Object object) {
        if (alq2.equals(this.dSU)) {
            dkh.c(0, "SFObjectReflectorFrame", "refreshObjectTree() Refreshing rootnode.");
            this.a(object, true);
        } else {
            dkh.c(0, "SFObjectReflectorFrame", "refreshObjectTree() Refreshing node [" + alq2.getNodeName() + "]");
            alq alq3 = (alq)alq2.getParent();
            alq3.remove(alq2);
            alq alq4 = this.a(object, false);
            alq3.add(alq4);
            this.dST.reload(alq4);
        }
    }

    public void a(TreePath treePath) {
        this.dSS.scrollPathToVisible(treePath);
        this.dSS.setSelectionPath(treePath);
    }

    public List j(String string, int n2) {
        ArrayList arrayList = kvs.cgy();
        if (string == null && n2 == -1) {
            dkh.c(0, "SFObjectReflectorFrame", "findNodes() No search parameters provided!");
        } else {
            dkh.c(0, "SFObjectReflectorFrame", "findNodes() Searching for node (" + string + ", " + n2 + ")");
            this.a(this.dSU, string, n2, arrayList);
            dkh.c(0, "SFObjectReflectorFrame", "findNodes() ResultList contains " + arrayList.size() + " TreePaths.");
        }
        return arrayList;
    }

    private void a(alq alq2, String string, int n2, List list) {
        boolean bl2 = false;
        boolean bl3 = false;
        if (string == null) {
            bl2 = true;
        } else if (alq2.getNodeName().startsWith(string)) {
            bl2 = true;
        } else if (alq2.getClassName().startsWith(string)) {
            bl2 = true;
        }
        if (n2 == -1) {
            bl3 = true;
        } else if (alq2.getNodeType() == n2) {
            bl3 = true;
        }
        if (bl2 && bl3) {
            list.add(new TreePath(alq2.getPath()));
        }
        if (!alq2.isLeaf()) {
            alq alq3 = (alq)alq2.getFirstChild();
            for (int i2 = 0; i2 < alq2.getChildCount(); ++i2) {
                this.a(alq3, string, n2, list);
                alq3 = (alq)alq3.getNextSibling();
            }
        }
    }

    private JTree aiL() {
        this.dST = new DefaultTreeModel(new alq("Empty", 7));
        this.dSS = new JTree(this.dST);
        this.dSS.putClientProperty("JTree.lineStyle", "Angled");
        this.dSS.setShowsRootHandles(true);
        this.dSS.setToggleClickCount(2);
        this.dSS.setEditable(true);
        this.dSS.getSelectionModel().setSelectionMode(1);
        fpq fpq2 = new fpq(this);
        this.dSS.setCellRenderer(fpq2);
        this.dSS.setCellEditor(new jnk(this, this.dSS, fpq2));
        ToolTipManager.sharedInstance().registerComponent(this.dSS);
        this.dSS.addMouseListener(new agw(this));
        return this.dSS;
    }

    private JPopupMenu Mc() {
        this.dSY = new agv(this, "Refresh tree");
        this.dSZ = new agt(this, "Refresh selected");
        this.dTa = new ahm(this, "java.util.List all unique names");
        this.dTb = new ahk(this, "List all unique types");
        this.dTc = new ahj(this, "Expand selected");
        this.dTd = new ahi(this, "Collapse selected");
        this.dTf = new ahh(this, "Toggle show full path");
        this.dTe = new ahf(this, "Search");
        JPopupMenu jPopupMenu = new JPopupMenu();
        jPopupMenu.add(this.dSY);
        jPopupMenu.add(this.dSZ);
        jPopupMenu.add(this.dTa);
        jPopupMenu.add(this.dTb);
        jPopupMenu.add(this.dTc);
        jPopupMenu.add(this.dTd);
        jPopupMenu.add(this.dTf);
        jPopupMenu.add(this.dTe);
        return jPopupMenu;
    }

    private void a(MouseEvent mouseEvent) {
        this.dSX.show(this.dSS, mouseEvent.getX(), mouseEvent.getY());
    }

    private void aiM() {
        dsl dsl2 = new dsl(this);
    }

    private void n(String string, String string2) {
        JOptionPane.showMessageDialog(this.dSS, string2, string, 1);
    }

    private void a(TreePath treePath, alq alq2, int n2, boolean bl2, List list) {
        if ((!list.contains(alq2.getNodeName()) || list.contains(alq2.getNodeName()) && !bl2) && alq2.getNodeType() == n2) {
            list.add(alq2.getNodeName());
        }
        if (!alq2.isLeaf()) {
            alq alq3 = (alq)alq2.getFirstChild();
            TreePath treePath2 = null;
            for (int i2 = 0; i2 < alq2.getChildCount(); ++i2) {
                treePath2 = treePath.pathByAddingChild(alq3);
                this.a(treePath2, alq3, n2, bl2, list);
                alq3 = (alq)alq3.getNextSibling();
            }
        }
    }

    private void a(TreePath treePath, alq alq2) {
        if (!alq2.isLeaf()) {
            this.dSS.expandPath(treePath);
            alq alq3 = (alq)alq2.getFirstChild();
            TreePath treePath2 = null;
            for (int i2 = 0; i2 < alq2.getChildCount(); ++i2) {
                treePath2 = treePath.pathByAddingChild(alq3);
                this.a(treePath2, alq3);
                alq3 = (alq)alq3.getNextSibling();
            }
        }
    }

    private void b(TreePath treePath, alq alq2) {
        if (!alq2.isLeaf()) {
            alq alq3 = (alq)alq2.getFirstChild();
            TreePath treePath2 = null;
            for (int i2 = 0; i2 < alq2.getChildCount(); ++i2) {
                treePath2 = treePath.pathByAddingChild(alq3);
                this.b(treePath2, alq3);
                alq3 = (alq)alq3.getNextSibling();
            }
            this.dSS.collapsePath(treePath);
        }
    }

    private void a(TreePath treePath, alq alq2, boolean bl2) {
        alq2.bj(bl2);
        if (!alq2.isLeaf()) {
            alq alq3 = (alq)alq2.getFirstChild();
            TreePath treePath2 = null;
            for (int i2 = 0; i2 < alq2.getChildCount(); ++i2) {
                treePath2 = treePath.pathByAddingChild(alq3);
                this.a(treePath2, alq3, bl2);
                alq3 = (alq)alq3.getNextSibling();
            }
        }
    }

    private void a(Object object, Field field, String string) {
        if (object == null || field == null || string == null) {
            dkh.c(5, "SFObjectReflectorFrame", "setFieldValue() Invalid parameters provided!");
        } else {
            dkh.c(0, "SFObjectReflectorFrame", "setFieldValue() Setting the field value.");
            this.dSW.b(object, field, string);
        }
    }

    private void a(List list, int n2, String string, String string2) {
        if (list == null || n2 < 0 || string2 == null) {
            dkh.c(5, "SFObjectReflectorFrame", "setListItemValue() Invalid parameters provided!");
        } else {
            dkh.c(0, "SFObjectReflectorFrame", "setListItemValue() Setting the listitem value.");
            this.dSW.a(list, n2, string, string2);
        }
    }

    private void a(Map map2, String string, String string2, Object object) {
        if (map2 == null || string == null || string2 == null || object == null) {
            dkh.c(5, "SFObjectReflectorFrame", "setEntryKeyValue() Invalid parameters provided!");
        } else {
            dkh.c(0, "SFObjectReflectorFrame", "setEntryKeyValue() Setting the entrykey value.");
            this.dSW.a(map2, string, string2, object);
        }
    }

    private void a(Map map2, Object object, String string, String string2) {
        if (map2 == null || object == null || string == null || string2 == null) {
            dkh.c(5, "SFObjectReflectorFrame", "setEntryValueValue() Invalid parameters provided!");
        } else {
            dkh.c(0, "SFObjectReflectorFrame", "setEntryValueValue() Setting the entryvalue value.");
            this.dSW.a(map2, object, string, string2);
        }
    }

    static /* synthetic */ JTree a(cpx cpx2) {
        return cpx2.dSS;
    }

    static /* synthetic */ void a(cpx cpx2, MouseEvent mouseEvent) {
        cpx2.a(mouseEvent);
    }

    static /* synthetic */ Object b(cpx cpx2) {
        return cpx2.dSV;
    }

    static /* synthetic */ void a(cpx cpx2, TreePath treePath, alq alq2, int n2, boolean bl2, List list) {
        cpx2.a(treePath, alq2, n2, bl2, list);
    }

    static /* synthetic */ void a(cpx cpx2, String string, String string2) {
        cpx2.n(string, string2);
    }

    static /* synthetic */ void a(cpx cpx2, TreePath treePath, alq alq2) {
        cpx2.a(treePath, alq2);
    }

    static /* synthetic */ void b(cpx cpx2, TreePath treePath, alq alq2) {
        cpx2.b(treePath, alq2);
    }

    static /* synthetic */ alq c(cpx cpx2) {
        return cpx2.dSU;
    }

    static /* synthetic */ void a(cpx cpx2, TreePath treePath, alq alq2, boolean bl2) {
        cpx2.a(treePath, alq2, bl2);
    }

    static /* synthetic */ DefaultTreeModel d(cpx cpx2) {
        return cpx2.dST;
    }

    static /* synthetic */ void e(cpx cpx2) {
        cpx2.aiM();
    }

    static /* synthetic */ void a(cpx cpx2, Object object, Field field, String string) {
        cpx2.a(object, field, string);
    }

    static /* synthetic */ void a(cpx cpx2, List list, int n2, String string, String string2) {
        cpx2.a(list, n2, string, string2);
    }

    static /* synthetic */ void a(cpx cpx2, Map map2, String string, String string2, Object object) {
        cpx2.a(map2, string, string2, object);
    }

    static /* synthetic */ void a(cpx cpx2, Map map2, Object object, String string, String string2) {
        cpx2.a(map2, object, string, string2);
    }
}

