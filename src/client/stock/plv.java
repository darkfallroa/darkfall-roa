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

public class plv
extends nzd
implements pwa {
    JTree bolh;
    DefaultTreeModel caoy;
    acy caoz;
    Object capa = null;
    private acz capb = new acz();
    private nhv ajf = nhv.sgx();
    private JPopupMenu boll = null;
    private Action capc;
    private Action capd;
    private Action cape;
    private Action capf;
    private Action bolo;
    private Action bolp;
    private Action bolq;
    private Action capg;
    private DropTarget bxgq = null;
    private pwj bxgr = null;
    private int bxgs = 1;

    public plv() {
        super(false);
        this.ack();
    }

    private void ack() {
        this.setClosable(true);
        Container container = this.getContentPane();
        container.setBackground(new Color(10, 55, 131));
        this.bolh = this.rxv();
        container.setLayout(new BorderLayout());
        JScrollPane jScrollPane = new JScrollPane(this.bolh);
        container.add((Component)jScrollPane, "Center");
        this.boll = this.rum();
        this.bxgr = new pwj();
        this.bxgq = new DropTarget(this.bolh, this.bxgs, this.bxgr, true);
        this.setTransferHandler(new pwm("[LogicObject]"));
        this.setDropTarget(this.bxgq);
        this.setTitle("SFObjectReflectorFrame");
        this.setSize(new Dimension(600, 600));
        this.setLocation(new Point(100, 100));
        this.setResizable(true);
    }

    @Override
    public void aaa(cgf cgf2, double d, double d2) {
        if (this.capa == null) {
            this.aab(cgf2, true);
        } else {
            this.aaa(this.caoz, cgf2);
        }
    }

    public acy aab(Object object, boolean bl) {
        if (object != null) {
            this.capb.ack();
            acy acy2 = new acy("Test", 7);
            this.capb.aaa(object, null, acy2);
            if (bl) {
                this.caoz = acy2;
                this.capa = object;
                this.caoy.setRoot(this.caoz);
            }
            return acy2;
        }
        nhv.aav(5, "SFObjectReflectorFrame", "createObjectTree() Object is null!");
        return null;
    }

    public void aaa(acy acy2, Object object) {
        if (acy2.equals(this.caoz)) {
            nhv.aav(0, "SFObjectReflectorFrame", "refreshObjectTree() Refreshing rootnode.");
            this.aab(object, true);
        } else {
            nhv.aav(0, "SFObjectReflectorFrame", "refreshObjectTree() Refreshing node [" + acy2.acb() + "]");
            acy acy3 = (acy)acy2.getParent();
            acy3.remove(acy2);
            acy acy4 = this.aab(object, false);
            acy3.add(acy4);
            this.caoy.reload(acy4);
        }
    }

    public void aaa(TreePath treePath) {
        this.bolh.scrollPathToVisible(treePath);
        this.bolh.setSelectionPath(treePath);
    }

    public List abs(String string, int n) {
        ArrayList arrayList = ner.rzj();
        if (string == null && n == -1) {
            nhv.aav(0, "SFObjectReflectorFrame", "findNodes() No search parameters provided!");
        } else {
            nhv.aav(0, "SFObjectReflectorFrame", "findNodes() Searching for node (" + string + ", " + n + ")");
            this.aaa(this.caoz, string, n, arrayList);
            nhv.aav(0, "SFObjectReflectorFrame", "findNodes() ResultList contains " + arrayList.size() + " TreePaths.");
        }
        return arrayList;
    }

    private void aaa(acy acy2, String string, int n, List list) {
        boolean bl = false;
        boolean bl2 = false;
        if (string == null) {
            bl = true;
        } else if (acy2.acb().startsWith(string)) {
            bl = true;
        } else if (acy2.acj().startsWith(string)) {
            bl = true;
        }
        if (n == -1) {
            bl2 = true;
        } else if (acy2.aca() == n) {
            bl2 = true;
        }
        if (bl && bl2) {
            list.add(new TreePath(acy2.getPath()));
        }
        if (!acy2.isLeaf()) {
            acy acy3 = (acy)acy2.getFirstChild();
            for (int i = 0; i < acy2.getChildCount(); ++i) {
                this.aaa(acy3, string, n, list);
                acy3 = (acy)acy3.getNextSibling();
            }
        }
    }

    private JTree rxv() {
        this.caoy = new DefaultTreeModel(new acy("Empty", 7));
        this.bolh = new JTree(this.caoy);
        this.bolh.putClientProperty("JTree.lineStyle", "Angled");
        this.bolh.setShowsRootHandles(true);
        this.bolh.setToggleClickCount(2);
        this.bolh.setEditable(true);
        this.bolh.getSelectionModel().setSelectionMode(1);
        pmg pmg2 = new pmg(this);
        this.bolh.setCellRenderer(pmg2);
        this.bolh.setCellEditor(new pmf(this, this.bolh, pmg2));
        ToolTipManager.sharedInstance().registerComponent(this.bolh);
        this.bolh.addMouseListener(new plw(this));
        return this.bolh;
    }

    private JPopupMenu rum() {
        this.capc = new plx(this, "Refresh tree");
        this.capd = new ply(this, "Refresh selected");
        this.cape = new plz(this, "java.util.List all unique names");
        this.capf = new pma(this, "List all unique types");
        this.bolo = new pmb(this, "Expand selected");
        this.bolp = new pmc(this, "Collapse selected");
        this.capg = new pmd(this, "Toggle show full path");
        this.bolq = new pme(this, "Search");
        JPopupMenu jPopupMenu = new JPopupMenu();
        jPopupMenu.add(this.capc);
        jPopupMenu.add(this.capd);
        jPopupMenu.add(this.cape);
        jPopupMenu.add(this.capf);
        jPopupMenu.add(this.bolo);
        jPopupMenu.add(this.bolp);
        jPopupMenu.add(this.capg);
        jPopupMenu.add(this.bolq);
        return jPopupMenu;
    }

    void aam(MouseEvent mouseEvent) {
        this.boll.show(this.bolh, mouseEvent.getX(), mouseEvent.getY());
    }

    void rsj() {
        pmh pmh2 = new pmh(this);
    }

    void adn(String string, String string2) {
        JOptionPane.showMessageDialog(this.bolh, string2, string, 1);
    }

    void aaa(TreePath treePath, acy acy2, int n, boolean bl, List list) {
        if ((!list.contains(acy2.acb()) || list.contains(acy2.acb()) && !bl) && acy2.aca() == n) {
            list.add(acy2.acb());
        }
        if (!acy2.isLeaf()) {
            acy acy3 = (acy)acy2.getFirstChild();
            TreePath treePath2 = null;
            for (int i = 0; i < acy2.getChildCount(); ++i) {
                treePath2 = treePath.pathByAddingChild(acy3);
                this.aaa(treePath2, acy3, n, bl, list);
                acy3 = (acy)acy3.getNextSibling();
            }
        }
    }

    void aaa(TreePath treePath, acy acy2) {
        if (!acy2.isLeaf()) {
            this.bolh.expandPath(treePath);
            acy acy3 = (acy)acy2.getFirstChild();
            TreePath treePath2 = null;
            for (int i = 0; i < acy2.getChildCount(); ++i) {
                treePath2 = treePath.pathByAddingChild(acy3);
                this.aaa(treePath2, acy3);
                acy3 = (acy)acy3.getNextSibling();
            }
        }
    }

    void aab(TreePath treePath, acy acy2) {
        if (!acy2.isLeaf()) {
            acy acy3 = (acy)acy2.getFirstChild();
            TreePath treePath2 = null;
            for (int i = 0; i < acy2.getChildCount(); ++i) {
                treePath2 = treePath.pathByAddingChild(acy3);
                this.aab(treePath2, acy3);
                acy3 = (acy)acy3.getNextSibling();
            }
            this.bolh.collapsePath(treePath);
        }
    }

    void aaa(TreePath treePath, acy acy2, boolean bl) {
        acy2.aaf(bl);
        if (!acy2.isLeaf()) {
            acy acy3 = (acy)acy2.getFirstChild();
            TreePath treePath2 = null;
            for (int i = 0; i < acy2.getChildCount(); ++i) {
                treePath2 = treePath.pathByAddingChild(acy3);
                this.aaa(treePath2, acy3, bl);
                acy3 = (acy)acy3.getNextSibling();
            }
        }
    }

    void aab(Object object, Field field, String string) {
        if (object == null || field == null || string == null) {
            nhv.aav(5, "SFObjectReflectorFrame", "setFieldValue() Invalid parameters provided!");
        } else {
            nhv.aav(0, "SFObjectReflectorFrame", "setFieldValue() Setting the field value.");
            this.capb.aaa(object, field, string);
        }
    }

    void aaa(List list, int n, String string, String string2) {
        if (list == null || n < 0 || string2 == null) {
            nhv.aav(5, "SFObjectReflectorFrame", "setListItemValue() Invalid parameters provided!");
        } else {
            nhv.aav(0, "SFObjectReflectorFrame", "setListItemValue() Setting the listitem value.");
            this.capb.aaa(list, n, string, string2);
        }
    }

    void aaa(Map map2, String string, String string2, Object object) {
        if (map2 == null || string == null || string2 == null || object == null) {
            nhv.aav(5, "SFObjectReflectorFrame", "setEntryKeyValue() Invalid parameters provided!");
        } else {
            nhv.aav(0, "SFObjectReflectorFrame", "setEntryKeyValue() Setting the entrykey value.");
            this.capb.aaa(map2, string, string2, object);
        }
    }

    void aaa(Map map2, Object object, String string, String string2) {
        if (map2 == null || object == null || string == null || string2 == null) {
            nhv.aav(5, "SFObjectReflectorFrame", "setEntryValueValue() Invalid parameters provided!");
        } else {
            nhv.aav(0, "SFObjectReflectorFrame", "setEntryValueValue() Setting the entryvalue value.");
            this.capb.aaa(map2, object, string, string2);
        }
    }
}

