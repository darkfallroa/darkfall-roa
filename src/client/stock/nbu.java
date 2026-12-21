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

public class nbu
extends JPanel
implements KeyListener {
    protected final String bolf = "** TRASHCAN NODE **";
    protected final String bolg = "** LOST NODES **";
    protected JTree bolh = null;
    protected DefaultTreeModel boli = null;
    protected mys bolj = null;
    protected mys bolk = null;
    protected mxm bnxs = null;
    protected JPopupMenu boll = null;
    protected JPopupMenu bolm = null;
    protected Action boln;
    protected Action bolo;
    protected Action bolp;
    protected Action bolq;
    protected Action bolr;
    protected Action bols;
    protected Action bolt;
    protected Action bolu;
    protected Action bolv;
    myt bolw = null;
    private boolean bolx = false;

    public nbu(mxm mxm2) {
        this.bnxs = mxm2;
    }

    public void ack() {
        this.bolh = this.rxv();
        this.setLayout(new BorderLayout());
        this.add((Component)new JScrollPane(this.bolh), "Center");
        this.boll = this.rum();
        this.bolm = this.rxw();
        this.bolh.addKeyListener(this);
    }

    private JTree rxv() {
        this.boli = this.rul();
        this.bolh = new JTree(this.boli);
        this.bolh.putClientProperty("JTree.lineStyle", "Angled");
        this.bolh.setShowsRootHandles(true);
        this.bolh.setToggleClickCount(0);
        this.bolh.setEditable(false);
        this.bolh.getSelectionModel().setSelectionMode(1);
        ToolTipManager.sharedInstance().registerComponent(this.bolh);
        this.bolh.addTreeSelectionListener(new nbv(this));
        this.bolh.addMouseListener(new nbw(this));
        return this.bolh;
    }

    protected DefaultTreeModel rul() {
        this.bolj = new mys(16, 0, "Root");
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.bolj);
        return defaultTreeModel;
    }

    protected void aam(MouseEvent mouseEvent) {
        mys mys2 = (mys)this.bolh.getSelectionModel().getSelectionPath().getLastPathComponent();
        if (mys2.getName().equals("** TRASHCAN NODE **")) {
            this.bolm.show(this.bolh, mouseEvent.getX(), mouseEvent.getY());
        } else if (!this.aac(mys2)) {
            if (this.aab(mys2)) {
                MenuElement[] menuElementArray = this.boll.getSubElements();
                JMenuItem jMenuItem = null;
                for (int i = 0; i < menuElementArray.length; ++i) {
                    if (!(menuElementArray[i] instanceof JMenuItem) || !(jMenuItem = (JMenuItem)menuElementArray[i]).getText().startsWith("Delete")) continue;
                    jMenuItem.setEnabled(false);
                }
                this.boll.show(this.bolh, mouseEvent.getX(), mouseEvent.getY());
            } else {
                MenuElement[] menuElementArray = this.boll.getSubElements();
                JMenuItem jMenuItem = null;
                for (int i = 0; i < menuElementArray.length; ++i) {
                    if (!(menuElementArray[i] instanceof JMenuItem) || !(jMenuItem = (JMenuItem)menuElementArray[i]).getText().startsWith("Delete")) continue;
                    jMenuItem.setEnabled(true);
                }
                this.boll.show(this.bolh, mouseEvent.getX(), mouseEvent.getY());
            }
        }
    }

    protected boolean aab(mys mys2) {
        return mys2.aca() == 16;
    }

    protected boolean aac(mys mys2) {
        return mys2.aca() == 18;
    }

    protected JPopupMenu rum() {
        this.boln = new nbx(this, "Reload Tree");
        this.bolo = new nby(this, "Expand selected");
        this.bolp = new nbz(this, "Collapse selected");
        this.bolq = new nca(this, "Search");
        this.bolu = new ncb(this, "Show content");
        this.bolv = new ncc(this, "Sort Tree");
        JPopupMenu jPopupMenu = new JPopupMenu();
        jPopupMenu.add(this.boln);
        jPopupMenu.add(this.bolo);
        jPopupMenu.add(this.bolp);
        jPopupMenu.add(this.bolq);
        jPopupMenu.add(this.bolu);
        return jPopupMenu;
    }

    protected JPopupMenu rxw() {
        this.bolr = new ncd(this, "Empty TrashCan");
        JPopupMenu jPopupMenu = new JPopupMenu();
        jPopupMenu.add(this.bolr);
        return jPopupMenu;
    }

    public void aaa(TreePath treePath) {
        this.bolh.scrollPathToVisible(treePath);
        this.bolh.setSelectionPath(treePath);
    }

    public List bpx(String string) {
        ArrayList arrayList = ner.rzj();
        if (string != null) {
            this.aaa(this.bolj, string.toLowerCase(), arrayList);
        }
        return arrayList;
    }

    public void rxx() {
        if (this.bolh.getSelectionPath() != null) {
            mys mys2 = (mys)this.bolh.getSelectionPath().getLastPathComponent();
            this.boli.reload(mys2);
        }
    }

    public boolean act(String string, String string2) {
        List list = this.bpx(string);
        TreePath treePath = null;
        mys mys2 = null;
        Object var6_6 = null;
        int n = -1;
        for (int i = 0; i < list.size(); ++i) {
            treePath = (TreePath)list.get(i);
            if (treePath == null || treePath.getParentPath() == null || !(mys2 = (mys)treePath.getParentPath().getLastPathComponent()).getName().equals(string2)) continue;
            if (n == -1) {
                n = i;
                continue;
            }
            return false;
        }
        if (n != -1) {
            this.aaa(treePath);
            return true;
        }
        return false;
    }

    private void aaa(mys mys2, String string, List list) {
        if (mys2.getName().toLowerCase().indexOf(string, 0) >= 0) {
            list.add(new TreePath(mys2.getPath()));
        }
        if (!mys2.isLeaf()) {
            mys mys3 = (mys)mys2.getFirstChild();
            for (int i = 0; i < mys2.getChildCount(); ++i) {
                this.aaa(mys3, string, list);
                mys3 = (mys)mys3.getNextSibling();
            }
        }
    }

    public void bpy(String string) {
        mys mys2 = (mys)this.bolh.getSelectionModel().getSelectionPath().getLastPathComponent();
        mys2.setName(string);
        this.boli.reload(mys2);
    }

    public final boolean aaf(String string, String string2, String string3) {
        mys mys2 = this.aaa(this.bolj, string);
        mys mys3 = this.aaa(this.bolj, string2);
        mys mys4 = this.aaa(this.bolj, string3);
        if (mys2 != null && mys3 != null && mys4 != null) {
            mys3.remove(mys2);
            mys4.add(mys2);
            this.boli.reload(mys3);
            this.boli.reload(mys4);
            return true;
        }
        return false;
    }

    public final void rxy() {
        this.bolq.actionPerformed(null);
    }

    protected final mys aaa(mys mys2, String string) {
        if (mys2.getName().equals(string)) {
            return mys2;
        }
        mys mys3 = null;
        Enumeration enumeration = mys2.children();
        while (enumeration.hasMoreElements()) {
            mys3 = this.aaa((mys)enumeration.nextElement(), string);
            if (mys3 == null) continue;
            return mys3;
        }
        return null;
    }

    protected final void aaa(TreePath treePath, mys mys2) {
        if (!mys2.isLeaf()) {
            this.bolh.expandPath(treePath);
            mys mys3 = (mys)mys2.getFirstChild();
            TreePath treePath2 = null;
            for (int i = 0; i < mys2.getChildCount(); ++i) {
                treePath2 = treePath.pathByAddingChild(mys3);
                this.aaa(treePath2, mys3);
                mys3 = (mys)mys3.getNextSibling();
            }
        }
    }

    protected final void aab(TreePath treePath, mys mys2) {
        if (!mys2.isLeaf()) {
            mys mys3 = (mys)mys2.getFirstChild();
            TreePath treePath2 = null;
            for (int i = 0; i < mys2.getChildCount(); ++i) {
                treePath2 = treePath.pathByAddingChild(mys3);
                this.aab(treePath2, mys3);
                mys3 = (mys)mys3.getNextSibling();
            }
            this.bolh.collapsePath(treePath);
        }
    }

    protected final mys aaa(mys mys2, mys mys3) {
        TreePath treePath = new TreePath(mys2.getPath());
        Object[] objectArray = treePath.getPath();
        TreePath treePath2 = new TreePath(mys3.getPath());
        Object[] objectArray2 = treePath2.getPath();
        mys mys4 = null;
        mys mys5 = null;
        for (int i = objectArray.length - 1; i >= 0; --i) {
            mys4 = (mys)objectArray[i];
            for (int j = objectArray2.length - 1; j >= 0; --j) {
                mys5 = (mys)objectArray2[j];
                if (mys4.getType() != mys5.getType()) continue;
                return mys4;
            }
        }
        return null;
    }

    protected final void rxz() {
        this.bols.actionPerformed(null);
    }

    protected void ruo() {
    }

    public final void rya() {
        ArrayList arrayList = ner.rzj();
        Enumeration enumeration = this.bolj.children();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        this.bolj.removeAllChildren();
        Collections.sort(arrayList);
        for (int i = 0; i < arrayList.size(); ++i) {
            this.bolj.add((mys)arrayList.get(i));
        }
        this.boli.reload(this.bolj);
    }

    protected final void ryb() {
        this.bolt.actionPerformed(null);
    }

    protected void aaa(mys mys2) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 17) {
            this.bolx = true;
        } else if (keyEvent.getKeyCode() == 127) {
            mys mys2;
            TreePath treePath = this.bolh.getSelectionModel().getSelectionPath();
            if (treePath != null && (mys2 = (mys)treePath.getLastPathComponent()) != null && !this.aac(mys2) && !this.aab(mys2)) {
                this.ryb();
            }
        } else if (this.bolx) {
            mys mys3;
            TreePath treePath;
            if (keyEvent.getKeyCode() == 78 && (treePath = this.bolh.getSelectionModel().getSelectionPath()) != null && (mys3 = (mys)treePath.getLastPathComponent()) != null && !this.aac(mys3)) {
                this.rxz();
            }
        } else if (keyEvent.getKeyCode() == 116 && this.bolw != null) {
            this.bolu.actionPerformed(null);
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 17) {
            this.bolx = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

