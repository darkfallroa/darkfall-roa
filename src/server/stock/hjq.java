// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import javax.swing.Action;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.MenuElement;
import javax.swing.ToolTipManager;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

public class hjq
extends JPanel
implements KeyListener {
    protected final String imu = "** TRASHCAN NODE **";
    protected final String imv = "** LOST NODES **";
    protected JTree dSS = null;
    protected DefaultTreeModel imw = null;
    protected og imx = null;
    protected og imy = null;
    protected fwq Wu = null;
    protected JPopupMenu dSX = null;
    protected JPopupMenu imz = null;
    protected Action imA;
    protected Action dTc;
    protected Action dTd;
    protected Action dTe;
    protected Action imB;
    protected Action imC;
    protected Action imD;
    protected Action imE;
    protected Action imF;
    private kwe imG = null;
    private boolean imH = false;

    public hjq(fwq fwq2) {
        this.Wu = fwq2;
    }

    public void init() {
        this.dSS = this.aiL();
        this.setLayout(new BorderLayout());
        this.add((Component)new JScrollPane(this.dSS), "Center");
        this.dSX = this.Mc();
        this.imz = this.brp();
        this.dSS.addKeyListener(this);
    }

    private JTree aiL() {
        this.imw = this.Mb();
        this.dSS = new JTree(this.imw);
        this.dSS.putClientProperty("JTree.lineStyle", "Angled");
        this.dSS.setShowsRootHandles(true);
        this.dSS.setToggleClickCount(0);
        this.dSS.setEditable(false);
        this.dSS.getSelectionModel().setSelectionMode(1);
        ToolTipManager.sharedInstance().registerComponent(this.dSS);
        this.dSS.addTreeSelectionListener(new euc(this));
        this.dSS.addMouseListener(new eud(this));
        return this.dSS;
    }

    protected DefaultTreeModel Mb() {
        this.imx = new og(16, 0, "Root");
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.imx);
        return defaultTreeModel;
    }

    protected void a(MouseEvent mouseEvent) {
        og og2 = (og)this.dSS.getSelectionModel().getSelectionPath().getLastPathComponent();
        if (og2.getName().equals("** TRASHCAN NODE **")) {
            this.imz.show(this.dSS, mouseEvent.getX(), mouseEvent.getY());
        } else if (!this.c(og2)) {
            if (this.b(og2)) {
                MenuElement[] menuElementArray = this.dSX.getSubElements();
                JMenuItem jMenuItem = null;
                for (int i2 = 0; i2 < menuElementArray.length; ++i2) {
                    if (!(menuElementArray[i2] instanceof JMenuItem) || !(jMenuItem = (JMenuItem)menuElementArray[i2]).getText().startsWith("Delete")) continue;
                    jMenuItem.setEnabled(false);
                }
                this.dSX.show(this.dSS, mouseEvent.getX(), mouseEvent.getY());
            } else {
                MenuElement[] menuElementArray = this.dSX.getSubElements();
                JMenuItem jMenuItem = null;
                for (int i3 = 0; i3 < menuElementArray.length; ++i3) {
                    if (!(menuElementArray[i3] instanceof JMenuItem) || !(jMenuItem = (JMenuItem)menuElementArray[i3]).getText().startsWith("Delete")) continue;
                    jMenuItem.setEnabled(true);
                }
                this.dSX.show(this.dSS, mouseEvent.getX(), mouseEvent.getY());
            }
        }
    }

    protected boolean b(og og2) {
        return og2.getNodeType() == 16;
    }

    protected boolean c(og og2) {
        return og2.getNodeType() == 18;
    }

    protected JPopupMenu Mc() {
        this.imA = new ety(this, "Reload Tree");
        this.dTc = new eua(this, "Expand selected");
        this.dTd = new etq(this, "Collapse selected");
        this.dTe = new etr(this, "Search");
        this.imE = new etn(this, "Show content");
        this.imF = new etp(this, "Sort Tree");
        JPopupMenu jPopupMenu = new JPopupMenu();
        jPopupMenu.add(this.imA);
        jPopupMenu.add(this.dTc);
        jPopupMenu.add(this.dTd);
        jPopupMenu.add(this.dTe);
        jPopupMenu.add(this.imE);
        return jPopupMenu;
    }

    protected JPopupMenu brp() {
        this.imB = new ets(this, "Empty TrashCan");
        JPopupMenu jPopupMenu = new JPopupMenu();
        jPopupMenu.add(this.imB);
        return jPopupMenu;
    }

    public void a(TreePath treePath) {
        this.dSS.scrollPathToVisible(treePath);
        this.dSS.setSelectionPath(treePath);
    }

    public List lO(String string) {
        ArrayList arrayList = kvs.cgy();
        if (string != null) {
            this.a(this.imx, string.toLowerCase(), arrayList);
        }
        return arrayList;
    }

    public void brq() {
        if (this.dSS.getSelectionPath() != null) {
            og og2 = (og)this.dSS.getSelectionPath().getLastPathComponent();
            this.imw.reload(og2);
        }
    }

    public boolean R(String string, String string2) {
        List list = this.lO(string);
        TreePath treePath = null;
        og og2 = null;
        Object var6_6 = null;
        int n2 = -1;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            treePath = (TreePath)list.get(i2);
            if (treePath == null || treePath.getParentPath() == null || !(og2 = (og)treePath.getParentPath().getLastPathComponent()).getName().equals(string2)) continue;
            if (n2 == -1) {
                n2 = i2;
                continue;
            }
            return false;
        }
        if (n2 != -1) {
            this.a(treePath);
            return true;
        }
        return false;
    }

    private void a(og og2, String string, List list) {
        if (og2.getName().toLowerCase().indexOf(string, 0) >= 0) {
            list.add(new TreePath(og2.getPath()));
        }
        if (!og2.isLeaf()) {
            og og3 = (og)og2.getFirstChild();
            for (int i2 = 0; i2 < og2.getChildCount(); ++i2) {
                this.a(og3, string, list);
                og3 = (og)og3.getNextSibling();
            }
        }
    }

    public void lP(String string) {
        og og2 = (og)this.dSS.getSelectionModel().getSelectionPath().getLastPathComponent();
        og2.setName(string);
        this.imw.reload(og2);
    }

    public final boolean f(String string, String string2, String string3) {
        og og2 = this.a(this.imx, string);
        og og3 = this.a(this.imx, string2);
        og og4 = this.a(this.imx, string3);
        if (og2 != null && og3 != null && og4 != null) {
            og3.remove(og2);
            og4.add(og2);
            this.imw.reload(og3);
            this.imw.reload(og4);
            return true;
        }
        return false;
    }

    public final void brr() {
        this.dTe.actionPerformed(null);
    }

    protected final og a(og og2, String string) {
        if (og2.getName().equals(string)) {
            return og2;
        }
        og og3 = null;
        Enumeration enumeration = og2.children();
        while (enumeration.hasMoreElements()) {
            og3 = this.a((og)enumeration.nextElement(), string);
            if (og3 == null) continue;
            return og3;
        }
        return null;
    }

    protected final void a(TreePath treePath, og og2) {
        if (!og2.isLeaf()) {
            this.dSS.expandPath(treePath);
            og og3 = (og)og2.getFirstChild();
            TreePath treePath2 = null;
            for (int i2 = 0; i2 < og2.getChildCount(); ++i2) {
                treePath2 = treePath.pathByAddingChild(og3);
                this.a(treePath2, og3);
                og3 = (og)og3.getNextSibling();
            }
        }
    }

    protected final void b(TreePath treePath, og og2) {
        if (!og2.isLeaf()) {
            og og3 = (og)og2.getFirstChild();
            TreePath treePath2 = null;
            for (int i2 = 0; i2 < og2.getChildCount(); ++i2) {
                treePath2 = treePath.pathByAddingChild(og3);
                this.b(treePath2, og3);
                og3 = (og)og3.getNextSibling();
            }
            this.dSS.collapsePath(treePath);
        }
    }

    protected final og a(og og2, og og3) {
        TreePath treePath = new TreePath(og2.getPath());
        Object[] objectArray = treePath.getPath();
        TreePath treePath2 = new TreePath(og3.getPath());
        Object[] objectArray2 = treePath2.getPath();
        og og4 = null;
        og og5 = null;
        for (int i2 = objectArray.length - 1; i2 >= 0; --i2) {
            og4 = (og)objectArray[i2];
            for (int i3 = objectArray2.length - 1; i3 >= 0; --i3) {
                og5 = (og)objectArray2[i3];
                if (og4.getType() != og5.getType()) continue;
                return og4;
            }
        }
        return null;
    }

    protected final void vZ() {
        this.imC.actionPerformed(null);
    }

    protected void Md() {
    }

    public final void brs() {
        ArrayList arrayList = kvs.cgy();
        Enumeration enumeration = this.imx.children();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        this.imx.removeAllChildren();
        Collections.sort(arrayList);
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            this.imx.add((og)arrayList.get(i2));
        }
        this.imw.reload(this.imx);
    }

    protected final void removeNode() {
        this.imD.actionPerformed(null);
    }

    protected void a(og og2) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 17) {
            this.imH = true;
        } else if (keyEvent.getKeyCode() == 127) {
            og og2;
            TreePath treePath = this.dSS.getSelectionModel().getSelectionPath();
            if (treePath != null && (og2 = (og)treePath.getLastPathComponent()) != null && !this.c(og2) && !this.b(og2)) {
                this.removeNode();
            }
        } else if (this.imH) {
            og og3;
            TreePath treePath;
            if (keyEvent.getKeyCode() == 78 && (treePath = this.dSS.getSelectionModel().getSelectionPath()) != null && (og3 = (og)treePath.getLastPathComponent()) != null && !this.c(og3)) {
                this.vZ();
            }
        } else if (keyEvent.getKeyCode() == 116 && this.imG != null) {
            this.imE.actionPerformed(null);
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 17) {
            this.imH = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    static /* synthetic */ kwe a(hjq hjq2) {
        return hjq2.imG;
    }

    static /* synthetic */ kwe a(hjq hjq2, kwe kwe2) {
        hjq2.imG = kwe2;
        return hjq2.imG;
    }
}

