// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.event.GraphModelEvent;
import com.jgraph.event.GraphModelListener;
import com.jgraph.event.GraphSelectionEvent;
import com.jgraph.event.GraphSelectionListener;
import com.jgraph.graph.DefaultPort;
import com.jgraph.graph.Edge;
import com.jgraph.graph.GraphConstants;
import com.jgraph.graph.GraphModel;
import com.jgraph.graph.Port;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.KeyEventDispatcher;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.TransferHandler;
import javax.swing.tree.MutableTreeNode;
import spenefett.util.SFGUID;

public class aia
extends dqj
implements amo,
GraphModelListener,
GraphSelectionListener,
faw,
KeyEventDispatcher,
ActionListener {
    private String azh = "Game Logic Relation GUI";
    private frh fx = null;
    private DropTarget azi = null;
    private fxe azj = null;
    private int azk = 1;
    Object azl = null;
    private ath azm = null;
    private eut azn;
    private JToolBar azo;
    private Action azp;
    private Action azq;
    private Action azr;
    private Action azs;
    private Action azt;
    private Action azu;
    private Action azv;
    private Action azw;
    private Action azx;
    private Action azy;
    private String azz = hip.igT + "worldbuilder/" + "toolbarButtonGraphics" + "/" + "general" + "/";
    private dkh Ua = dkh.aqz();
    private int azA = 20;
    private int azB = 20;
    private int azC = 4;
    private List azD = kvs.cgy();
    private cuq azE = null;

    public aia() {
        super(false);
        this.init();
    }

    private void init() {
        this.setClosable(true);
        JPanel jPanel = this.ezQ;
        ((Component)jPanel).setBackground(new Color(10, 55, 131));
        this.setBackground(new Color(10, 55, 131));
        this.azn = new eut((GraphModel)new cvw());
        this.azn.a(this.fx);
        this.azn.getSelectionModel().addGraphSelectionListener((GraphSelectionListener)this);
        this.azn.getModel().addGraphModelListener((GraphModelListener)this);
        this.azo = this.wE();
        JScrollPane jScrollPane = new JScrollPane((Component)((Object)this.azn));
        jPanel.setLayout(new BorderLayout());
        jPanel.add((Component)this.azo, "North");
        jPanel.add((Component)jScrollPane, "Center");
        this.azj = new fxe();
        this.azi = new DropTarget((Component)((Object)this.azn), this.azk, this.azj, true);
        this.setTransferHandler(new kgh("[ObjectSpace]"));
        this.setDropTarget(this.azi);
        this.azE = new cuq(this);
        this.azn.addMouseListener(this.azE);
        this.azm = new ath(this);
        this.setTitle(this.azh);
        this.setPreferredSize(new Dimension(600, 600));
        this.setLocation(new Point(100, 100));
        this.setResizable(true);
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.azn.a(this.fx);
    }

    @Override
    public void a(esw esw2, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropObject called");
        this.a(esw2);
    }

    @Override
    public void a(guv guv2, double d2, double d3) {
        ArrayList arrayList = new ArrayList(guv2.bky());
        this.s(arrayList);
        this.r(guv2.DU());
        dkh.c(2, this.getClass().getName(), "GOT THE DROP OBJECT! ->" + guv2);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.processKeyEvent(keyEvent);
        return false;
    }

    public void graphChanged(GraphModelEvent graphModelEvent) {
    }

    public void a(esw esw2) {
        if (esw2 == null || esw2.getGUID() == null) {
            dkh.c(5, this.getClass().getName(), "Could not Add Object:" + esw2);
            return;
        }
        if (this.azD != null) {
            FontMetrics fontMetrics = this.azn.getFontMetrics(this.azn.getFont());
            double d2 = (double)this.azD.size() / (double)this.azC;
            int n2 = (int)Math.ceil(d2);
            int n3 = 0;
            n3 = this.azD.size() % this.azC;
            dkh.print("Nr GraphObjects=" + this.azD.size() + "Columns = " + this.azC + ", Rows=" + n2 + " Cells of Last Row:" + n3);
            this.azD.add(esw2);
            Dimension dimension = new Dimension(200, fontMetrics.getHeight() + this.azB);
            int n4 = 30 + n3 * (dimension.width + 20);
            int n5 = 30 + n2 * (dimension.height + 20);
            this.a((kof)esw2, new Point(n4, n5), new Dimension(dimension.width, dimension.height));
        } else {
            dkh.c(5, this.getClass().getName(), "Can not add Object to null List!");
        }
    }

    public void r(List list) {
        dkh.print("addRelations");
        if (list.isEmpty()) {
            dkh.c(4, this.getClass().getName(), "Empty Realtion List!");
        }
        abg abg2 = null;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            abg2 = (abg)list.get(i2);
            jke jke2 = this.bl(abg2.rG());
            jke jke3 = this.bl(abg2.rH());
            if (jke2 != null && jke3 != null) {
                dkh.c(0, "SpeneGraphPanel", "addRelations() Connecting relations");
                this.azn.a((Port)jke2.getChildAt(0), (Port)jke3.getChildAt(0), abg2.toString(), false);
                continue;
            }
            dkh.c(5, "SpeneGraphPanel", "addRelations() SourceCell and TargetCell is null!");
        }
    }

    public void s(List list) {
        if (list != null) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a((esw)list.get(i2));
            }
        }
    }

    private void wD() {
        Object[] objectArray = this.azn.getRoots();
        objectArray = this.azn.getDescendants(objectArray);
        this.azn.getModel().remove(objectArray);
        this.azn.graphDidChange();
    }

    private Dimension t(List list) {
        esw esw2 = null;
        FontMetrics fontMetrics = this.azn.getFontMetrics(this.azn.getFont());
        Dimension dimension = new Dimension(0, 0);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            esw2 = (esw)list.get(i2);
            if (dimension.width >= fontMetrics.stringWidth(esw2.getObjectDescriptionFilename())) continue;
            dimension.setSize(fontMetrics.stringWidth(esw2.getObjectDescriptionFilename()), 0);
        }
        dimension.setSize(dimension.width + this.azA, fontMetrics.getHeight() + this.azB);
        return dimension;
    }

    private Dimension cb(String string) {
        FontMetrics fontMetrics = this.azn.getFontMetrics(this.azn.getFont());
        return new Dimension(fontMetrics.stringWidth(string) + this.azA, fontMetrics.getHeight() + this.azB);
    }

    private jke bl(SFGUID sFGUID) {
        Object[] objectArray = this.azn.getRoots();
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (objectArray[i2] instanceof jke) {
                jke jke2 = (jke)((Object)objectArray[i2]);
                if (!jke2.aj().equals(sFGUID)) continue;
                dkh.c(0, "SpeneGraphPanel", "getObject() Returning cell  " + jke2.getUserObject());
                return jke2;
            }
            dkh.c(5, "SpeneGraphPanel", "getObject() Current cell is not a SFGraphCell; " + objectArray[i2].toString());
        }
        dkh.c(0, "SpeneGraphPanel", "getObject() Unable to find cell with ObjectGUID = " + sFGUID.toString());
        return null;
    }

    private void a(kof kof2, Point point, Dimension dimension) {
        jke jke2 = new jke((esw)kof2);
        jke2.add((MutableTreeNode)new DefaultPort());
        Map map2 = GraphConstants.createMap();
        GraphConstants.setBounds((Map)map2, (Rectangle)new Rectangle(point, dimension));
        GraphConstants.setBorderColor((Map)map2, (Color)Color.black);
        GraphConstants.setBackground((Map)map2, (Color)Color.gray);
        GraphConstants.setOpaque((Map)map2, (boolean)true);
        Hashtable<jke, Map> hashtable = new Hashtable<jke, Map>();
        hashtable.put(jke2, map2);
        this.azn.getModel().insert(new Object[]{jke2}, hashtable, null, null, null);
    }

    public void valueChanged(GraphSelectionEvent graphSelectionEvent) {
        this.azl = graphSelectionEvent.getCell();
        this.azs.setEnabled(this.azn.getSelectionCount() > 1);
        boolean bl2 = !this.azn.isSelectionEmpty();
        this.azr.setEnabled(bl2);
        this.azt.setEnabled(bl2);
        this.azu.setEnabled(bl2);
        this.azv.setEnabled(bl2);
        this.azx.setEnabled(bl2);
        this.azw.setEnabled(bl2);
    }

    private JToolBar wE() {
        JToolBar jToolBar = new JToolBar();
        jToolBar.setFloatable(false);
        ImageIcon imageIcon = null;
        imageIcon = new ImageIcon(this.azz + "New16.gif");
        Action action = new gpf(this, "", imageIcon);
        jToolBar.add(this.a(action, "New"));
        imageIcon = new ImageIcon(this.azz + "Refresh16.gif");
        action = new gpd(this, "", imageIcon);
        jToolBar.add(this.a(action, "Refresh"));
        imageIcon = new ImageIcon(this.azz + "ConnectOn.gif");
        action = new gpn(this, "", imageIcon);
        jToolBar.add(this.a(action, "Toggle connect mode"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.azz + "Undo16.gif");
        this.azp = new gpm(this, "", imageIcon);
        this.azp.setEnabled(false);
        jToolBar.add(this.a(this.azp, "Undo"));
        imageIcon = new ImageIcon(this.azz + "Redo16.gif");
        this.azq = new gpl(this, "", imageIcon);
        this.azq.setEnabled(false);
        jToolBar.add(this.a(this.azq, "Redo"));
        jToolBar.addSeparator();
        this.azn.getTransferHandler();
        action = TransferHandler.getCopyAction();
        imageIcon = new ImageIcon(this.azz + "Copy16.gif");
        action.putValue("SmallIcon", imageIcon);
        this.azx = new cqj(this, action);
        jToolBar.add(this.a(this.azx, "Copy"));
        this.azn.getTransferHandler();
        action = TransferHandler.getPasteAction();
        imageIcon = new ImageIcon(this.azz + "Paste16.gif");
        action.putValue("SmallIcon", imageIcon);
        this.azy = new cqj(this, action);
        jToolBar.add(this.a(this.azy, "Paste"));
        this.azn.getTransferHandler();
        action = TransferHandler.getCutAction();
        imageIcon = new ImageIcon(this.azz + "Cut16.gif");
        action.putValue("SmallIcon", imageIcon);
        this.azw = new cqj(this, action);
        jToolBar.add(this.a(this.azw, "Cut"));
        imageIcon = new ImageIcon(this.azz + "Delete16.gif");
        this.azr = new gpk(this, "", imageIcon);
        this.azr.setEnabled(false);
        jToolBar.add(this.a(this.azr, "Delete"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.azz + "Zoom16.gif");
        action = new gpa(this, "", imageIcon);
        jToolBar.add(this.a(action, "Zoom"));
        imageIcon = new ImageIcon(this.azz + "ZoomIn16.gif");
        action = new goz(this, "", imageIcon);
        jToolBar.add(this.a(action, "Zoom in"));
        imageIcon = new ImageIcon(this.azz + "ZoomOut16.gif");
        action = new goy(this, "", imageIcon);
        jToolBar.add(this.a(action, "Zoom out"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.azz + "Group.gif");
        this.azs = new kip(this, "", imageIcon);
        this.azs.setEnabled(false);
        jToolBar.add(this.a(this.azs, "Group"));
        imageIcon = new ImageIcon(this.azz + "UnGroup.gif");
        this.azt = new kio(this, "", imageIcon);
        this.azt.setEnabled(false);
        jToolBar.add(this.a(this.azt, "Ungroup"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.azz + "ToFront.gif");
        this.azu = new kjt(this, "", imageIcon);
        this.azu.setEnabled(false);
        jToolBar.add(this.a(this.azu, "To front"));
        imageIcon = new ImageIcon(this.azz + "ToBack.gif");
        this.azv = new kju(this, "", imageIcon);
        this.azv.setEnabled(false);
        jToolBar.add(this.a(this.azv, "To back"));
        return jToolBar;
    }

    private JButton a(Action action, String string) {
        JButton jButton = new JButton(action);
        jButton.setToolTipText(string);
        return jButton;
    }

    private void wF() {
        Object[] objectArray = this.azn.getSelectionCells();
        if ((objectArray = this.azn.getDescendants(objectArray)) != null) {
            int n2 = objectArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!(objectArray[i2] instanceof Edge)) continue;
                Edge edge = (Edge)objectArray[i2];
                if (!this.azn.getModel().acceptsSource((Object)edge, null) || !this.azn.getModel().acceptsTarget((Object)edge, null)) continue;
                jke jke2 = (jke)((Object)((DefaultPort)edge.getSource()).getParent());
                jke jke3 = (jke)((Object)((DefaultPort)edge.getTarget()).getParent());
                dkh.c(2, "@@@@@@@@@@@@", "Removed Edge. Source: " + (Object)((Object)jke2) + ", Target: " + (Object)((Object)jke3));
                if (jke2 == null || jke3 == null) continue;
                dkh.c(0, this.getClass().getName(), "Sending GUIDRelation Message!");
                fzd fzd2 = (fzd)this.fx.g(771);
                fzd2.hD(jke3.aj().getOSGUID());
                fzd2.l(bvd.cUO);
                fzd2.wd = jke3.aj();
                fzd2.wc = jke2.aj();
                fzd2.RelationType = 1025;
                this.fx.a(fzd2);
            }
        }
        this.azn.getModel().remove(objectArray);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Object Properties")) {
            dkh.print("SelectedObject is" + this.azl);
            this.wG();
        }
    }

    private void wG() {
        dkh.print("Object:" + this.azn.getSelectionCell().getClass().getName());
        jke jke2 = (jke)((Object)this.azn.getSelectionCell());
        dkh.print("SelectedCell:" + jke2.bRV().getClass().getName());
        esw esw2 = jke2.bRV();
        int n2 = esw2.getObjectType();
        dkh.c(0, this.getClass().getName(), "Object Properties for Object GUID: " + esw2.getGUID());
        switch (n2) {
            case 5: {
                fdw fdw2 = new fdw((izh)esw2);
                fdw2.a(this.fx);
                this.getDesktopPane().add(fdw2);
                fdw2.setVisible(true);
                break;
            }
            case 33: {
                emu emu2 = new emu((izm)esw2);
                emu2.a(this.fx);
                this.getDesktopPane().add(emu2);
                emu2.setVisible(true);
                break;
            }
            case 8: 
            case 9: 
            case 10: {
                dxd dxd2 = new dxd((uj)esw2);
                dxd2.a(this.fx);
                this.getDesktopPane().add(dxd2);
                dxd2.setVisible(true);
                break;
            }
            case 36: {
                drp drp2 = new drp((bjs)esw2);
                drp2.a(this.fx);
                this.getDesktopPane().add(drp2);
                drp2.setVisible(true);
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "Unknown ObjectType: " + n2);
            }
        }
    }

    static /* synthetic */ eut a(aia aia2) {
        return aia2.azn;
    }

    static /* synthetic */ void b(aia aia2) {
        aia2.wD();
    }

    static /* synthetic */ List c(aia aia2) {
        return aia2.azD;
    }

    static /* synthetic */ String d(aia aia2) {
        return aia2.azz;
    }

    static /* synthetic */ void e(aia aia2) {
        aia2.wF();
    }

    static /* synthetic */ ath f(aia aia2) {
        return aia2.azm;
    }
}

