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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class oip
extends nzd
implements GraphModelListener,
GraphSelectionListener,
KeyEventDispatcher,
ActionListener,
pwa,
pwc {
    private String bxgp = "Game Logic Relation GUI";
    private nvt bwdk = null;
    private DropTarget bxgq = null;
    private pwj bxgr = null;
    private int bxgs = 1;
    Object bxgt = null;
    ojf bxgu = null;
    oik bxgv;
    private JToolBar bxgw;
    private Action bxgx;
    private Action bxgy;
    private Action bxgz;
    private Action bxha;
    private Action bxhb;
    private Action bxhc;
    private Action bxhd;
    private Action bxhe;
    private Action bxhf;
    private Action bxhg;
    String bxhh = SFDarkfallConfig.bprh + "worldbuilder/toolbarButtonGraphics/general/";
    private nhv ajf = nhv.sgx();
    private int bxhi = 20;
    private int bxhj = 20;
    private int bxhk = 4;
    List bxhl = ner.rzj();
    private oje bxhm = null;

    public oip() {
        super(false);
        this.ack();
    }

    private void ack() {
        this.setClosable(true);
        JPanel jPanel = this.bwhv;
        ((Component)jPanel).setBackground(new Color(10, 55, 131));
        this.setBackground(new Color(10, 55, 131));
        this.bxgv = new oik((GraphModel)new oio());
        this.bxgv.aaa(this.bwdk);
        this.bxgv.getSelectionModel().addGraphSelectionListener((GraphSelectionListener)this);
        this.bxgv.getModel().addGraphModelListener((GraphModelListener)this);
        this.bxgw = this.tli();
        JScrollPane jScrollPane = new JScrollPane((Component)((Object)this.bxgv));
        jPanel.setLayout(new BorderLayout());
        jPanel.add((Component)this.bxgw, "North");
        jPanel.add((Component)jScrollPane, "Center");
        this.bxgr = new pwj();
        this.bxgq = new DropTarget((Component)((Object)this.bxgv), this.bxgs, this.bxgr, true);
        this.setTransferHandler(new pwn("[ObjectSpace]"));
        this.setDropTarget(this.bxgq);
        this.bxhm = new oje(this);
        this.bxgv.addMouseListener(this.bxhm);
        this.bxgu = new ojf(this);
        this.setTitle(this.bxgp);
        this.setPreferredSize(new Dimension(600, 600));
        this.setLocation(new Point(100, 100));
        this.setResizable(true);
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bxgv.aaa(this.bwdk);
    }

    @Override
    public void aaa(cgf cgf2, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropObject called");
        this.aac(cgf2);
    }

    @Override
    public void aaa(dxg dxg2, double d, double d2) {
        ArrayList arrayList = new ArrayList(dxg2.kbr());
        this.age(arrayList);
        this.agd(dxg2.kbq());
        nhv.aav(2, this.getClass().getName(), "GOT THE DROP OBJECT! ->" + String.valueOf(dxg2));
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.processKeyEvent(keyEvent);
        return false;
    }

    public void graphChanged(GraphModelEvent graphModelEvent) {
    }

    public void aac(cgf cgf2) {
        if (cgf2 == null || cgf2.getGUID() == null) {
            nhv.aav(5, this.getClass().getName(), "Could not Add Object:" + String.valueOf(cgf2));
            return;
        }
        if (this.bxhl != null) {
            FontMetrics fontMetrics = this.bxgv.getFontMetrics(this.bxgv.getFont());
            double d = (double)this.bxhl.size() / (double)this.bxhk;
            int n = (int)Math.ceil(d);
            int n2 = 0;
            n2 = this.bxhl.size() % this.bxhk;
            nhv.brk("Nr GraphObjects=" + this.bxhl.size() + "Columns = " + this.bxhk + ", Rows=" + n + " Cells of Last Row:" + n2);
            this.bxhl.add(cgf2);
            Dimension dimension = new Dimension(200, fontMetrics.getHeight() + this.bxhj);
            int n3 = 30 + n2 * (dimension.width + 20);
            int n4 = 30 + n * (dimension.height + 20);
            this.aaa((SFObject)cgf2, new Point(n3, n4), new Dimension(dimension.width, dimension.height));
        } else {
            nhv.aav(5, this.getClass().getName(), "Can not add Object to null List!");
        }
    }

    public void agd(List list) {
        nhv.brk("addRelations");
        if (list.isEmpty()) {
            nhv.aav(4, this.getClass().getName(), "Empty Realtion List!");
        }
        dyr dyr2 = null;
        for (int i = 0; i < list.size(); ++i) {
            dyr2 = (dyr)list.get(i);
            oin oin2 = this.bnr(dyr2.ccb());
            oin oin3 = this.bnr(dyr2.ccc());
            if (oin2 != null && oin3 != null) {
                nhv.aav(0, "SpeneGraphPanel", "addRelations() Connecting relations");
                this.bxgv.aaa((Port)oin2.getChildAt(0), (Port)oin3.getChildAt(0), dyr2.toString(), false);
                continue;
            }
            nhv.aav(5, "SpeneGraphPanel", "addRelations() SourceCell and TargetCell is null!");
        }
    }

    public void age(List list) {
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                this.aac((cgf)list.get(i));
            }
        }
    }

    void tlh() {
        Object[] objectArray = this.bxgv.getRoots();
        objectArray = this.bxgv.getDescendants(objectArray);
        this.bxgv.getModel().remove(objectArray);
        this.bxgv.graphDidChange();
    }

    private Dimension agf(List list) {
        cgf cgf2 = null;
        FontMetrics fontMetrics = this.bxgv.getFontMetrics(this.bxgv.getFont());
        Dimension dimension = new Dimension(0, 0);
        for (int i = 0; i < list.size(); ++i) {
            cgf2 = (cgf)list.get(i);
            if (dimension.width >= fontMetrics.stringWidth(cgf2.getObjectDescriptionFilename())) continue;
            dimension.setSize(fontMetrics.stringWidth(cgf2.getObjectDescriptionFilename()), 0);
        }
        dimension.setSize(dimension.width + this.bxhi, fontMetrics.getHeight() + this.bxhj);
        return dimension;
    }

    private Dimension bwb(String string) {
        FontMetrics fontMetrics = this.bxgv.getFontMetrics(this.bxgv.getFont());
        return new Dimension(fontMetrics.stringWidth(string) + this.bxhi, fontMetrics.getHeight() + this.bxhj);
    }

    private oin bnr(SFGUID sFGUID) {
        Object[] objectArray = this.bxgv.getRoots();
        for (int i = 0; i < objectArray.length; ++i) {
            if (objectArray[i] instanceof oin) {
                oin oin2 = (oin)((Object)objectArray[i]);
                if (!oin2.bsf().equals(sFGUID)) continue;
                nhv.aav(0, "SpeneGraphPanel", "getObject() Returning cell  " + String.valueOf(oin2.getUserObject()));
                return oin2;
            }
            nhv.aav(5, "SpeneGraphPanel", "getObject() Current cell is not a SFGraphCell; " + objectArray[i].toString());
        }
        nhv.aav(0, "SpeneGraphPanel", "getObject() Unable to find cell with ObjectGUID = " + sFGUID.toString());
        return null;
    }

    private void aaa(SFObject sFObject, Point point, Dimension dimension) {
        oin oin2 = new oin((cgf)sFObject);
        oin2.add((MutableTreeNode)new DefaultPort());
        Map map2 = GraphConstants.createMap();
        GraphConstants.setBounds((Map)map2, (Rectangle)new Rectangle(point, dimension));
        GraphConstants.setBorderColor((Map)map2, (Color)Color.black);
        GraphConstants.setBackground((Map)map2, (Color)Color.gray);
        GraphConstants.setOpaque((Map)map2, (boolean)true);
        Hashtable<oin, Map> hashtable = new Hashtable<oin, Map>();
        hashtable.put(oin2, map2);
        this.bxgv.getModel().insert(new Object[]{oin2}, hashtable, null, null, null);
    }

    public void valueChanged(GraphSelectionEvent graphSelectionEvent) {
        this.bxgt = graphSelectionEvent.getCell();
        this.bxha.setEnabled(this.bxgv.getSelectionCount() > 1);
        boolean bl = !this.bxgv.isSelectionEmpty();
        this.bxgz.setEnabled(bl);
        this.bxhb.setEnabled(bl);
        this.bxhc.setEnabled(bl);
        this.bxhd.setEnabled(bl);
        this.bxhf.setEnabled(bl);
        this.bxhe.setEnabled(bl);
    }

    private JToolBar tli() {
        JToolBar jToolBar = new JToolBar();
        jToolBar.setFloatable(false);
        ImageIcon imageIcon = null;
        imageIcon = new ImageIcon(this.bxhh + "New16.gif");
        Action action = new oiq(this, "", imageIcon);
        jToolBar.add(this.aaa(action, "New"));
        imageIcon = new ImageIcon(this.bxhh + "Refresh16.gif");
        action = new oiv(this, "", imageIcon);
        jToolBar.add(this.aaa(action, "Refresh"));
        imageIcon = new ImageIcon(this.bxhh + "ConnectOn.gif");
        action = new oiw(this, "", imageIcon);
        jToolBar.add(this.aaa(action, "Toggle connect mode"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.bxhh + "Undo16.gif");
        this.bxgx = new oix(this, "", imageIcon);
        this.bxgx.setEnabled(false);
        jToolBar.add(this.aaa(this.bxgx, "Undo"));
        imageIcon = new ImageIcon(this.bxhh + "Redo16.gif");
        this.bxgy = new oiy(this, "", imageIcon);
        this.bxgy.setEnabled(false);
        jToolBar.add(this.aaa(this.bxgy, "Redo"));
        jToolBar.addSeparator();
        this.bxgv.getTransferHandler();
        action = TransferHandler.getCopyAction();
        imageIcon = new ImageIcon(this.bxhh + "Copy16.gif");
        action.putValue("SmallIcon", imageIcon);
        this.bxhf = new ojd(this, action);
        jToolBar.add(this.aaa(this.bxhf, "Copy"));
        this.bxgv.getTransferHandler();
        action = TransferHandler.getPasteAction();
        imageIcon = new ImageIcon(this.bxhh + "Paste16.gif");
        action.putValue("SmallIcon", imageIcon);
        this.bxhg = new ojd(this, action);
        jToolBar.add(this.aaa(this.bxhg, "Paste"));
        this.bxgv.getTransferHandler();
        action = TransferHandler.getCutAction();
        imageIcon = new ImageIcon(this.bxhh + "Cut16.gif");
        action.putValue("SmallIcon", imageIcon);
        this.bxhe = new ojd(this, action);
        jToolBar.add(this.aaa(this.bxhe, "Cut"));
        imageIcon = new ImageIcon(this.bxhh + "Delete16.gif");
        this.bxgz = new oiz(this, "", imageIcon);
        this.bxgz.setEnabled(false);
        jToolBar.add(this.aaa(this.bxgz, "Delete"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.bxhh + "Zoom16.gif");
        action = new oja(this, "", imageIcon);
        jToolBar.add(this.aaa(action, "Zoom"));
        imageIcon = new ImageIcon(this.bxhh + "ZoomIn16.gif");
        action = new ojb(this, "", imageIcon);
        jToolBar.add(this.aaa(action, "Zoom in"));
        imageIcon = new ImageIcon(this.bxhh + "ZoomOut16.gif");
        action = new ojc(this, "", imageIcon);
        jToolBar.add(this.aaa(action, "Zoom out"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.bxhh + "Group.gif");
        this.bxha = new oir(this, "", imageIcon);
        this.bxha.setEnabled(false);
        jToolBar.add(this.aaa(this.bxha, "Group"));
        imageIcon = new ImageIcon(this.bxhh + "UnGroup.gif");
        this.bxhb = new ois(this, "", imageIcon);
        this.bxhb.setEnabled(false);
        jToolBar.add(this.aaa(this.bxhb, "Ungroup"));
        jToolBar.addSeparator();
        imageIcon = new ImageIcon(this.bxhh + "ToFront.gif");
        this.bxhc = new oit(this, "", imageIcon);
        this.bxhc.setEnabled(false);
        jToolBar.add(this.aaa(this.bxhc, "To front"));
        imageIcon = new ImageIcon(this.bxhh + "ToBack.gif");
        this.bxhd = new oiu(this, "", imageIcon);
        this.bxhd.setEnabled(false);
        jToolBar.add(this.aaa(this.bxhd, "To back"));
        return jToolBar;
    }

    private JButton aaa(Action action, String string) {
        JButton jButton = new JButton(action);
        jButton.setToolTipText(string);
        return jButton;
    }

    void tlj() {
        Object[] objectArray = this.bxgv.getSelectionCells();
        if ((objectArray = this.bxgv.getDescendants(objectArray)) != null) {
            int n = objectArray.length;
            for (int i = 0; i < n; ++i) {
                if (!(objectArray[i] instanceof Edge)) continue;
                Edge edge = (Edge)objectArray[i];
                if (!this.bxgv.getModel().acceptsSource((Object)edge, null) || !this.bxgv.getModel().acceptsTarget((Object)edge, null)) continue;
                oin oin2 = (oin)((Object)((DefaultPort)edge.getSource()).getParent());
                oin oin3 = (oin)((Object)((DefaultPort)edge.getTarget()).getParent());
                nhv.aav(2, "@@@@@@@@@@@@", "Removed Edge. Source: " + String.valueOf((Object)oin2) + ", Target: " + String.valueOf((Object)oin3));
                if (oin2 == null || oin3 == null) continue;
                nhv.aav(0, this.getClass().getName(), "Sending GUIDRelation Message!");
                gnq gnq2 = (gnq)this.bwdk.aac(771);
                gnq2.bfa(oin3.bsf().getOSGUID());
                gnq2.aal(net.bowf);
                gnq2.gyn = oin3.bsf();
                gnq2.gym = oin2.bsf();
                gnq2.RelationType = 1025;
                this.bwdk.aaa(gnq2);
            }
        }
        this.bxgv.getModel().remove(objectArray);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Object Properties")) {
            nhv.brk("SelectedObject is" + String.valueOf(this.bxgt));
            this.tlk();
        }
    }

    private void tlk() {
        nhv.brk("Object:" + this.bxgv.getSelectionCell().getClass().getName());
        oin oin2 = (oin)((Object)this.bxgv.getSelectionCell());
        nhv.brk("SelectedCell:" + oin2.tlg().getClass().getName());
        cgf cgf2 = oin2.tlg();
        int n = cgf2.getObjectType();
        nhv.aav(0, this.getClass().getName(), "Object Properties for Object GUID: " + String.valueOf(cgf2.getGUID()));
        switch (n) {
            case 5: {
                pnk pnk2 = new pnk((duw)cgf2);
                pnk2.aaa(this.bwdk);
                this.getDesktopPane().add(pnk2);
                pnk2.setVisible(true);
                break;
            }
            case 33: {
                pnv pnv2 = new pnv((dvx)cgf2);
                pnv2.aaa(this.bwdk);
                this.getDesktopPane().add(pnv2);
                pnv2.setVisible(true);
                break;
            }
            case 8: 
            case 9: 
            case 10: {
                poz poz2 = new poz((dwf)cgf2);
                poz2.aaa(this.bwdk);
                this.getDesktopPane().add(poz2);
                poz2.setVisible(true);
                break;
            }
            case 36: {
                ppq ppq2 = new ppq((dwj)cgf2);
                ppq2.aaa(this.bwdk);
                this.getDesktopPane().add(ppq2);
                ppq2.setVisible(true);
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "Unknown ObjectType: " + n);
            }
        }
    }
}

