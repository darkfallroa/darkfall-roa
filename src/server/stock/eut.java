// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.JGraph;
import com.jgraph.graph.CellView;
import com.jgraph.graph.ConnectionSet;
import com.jgraph.graph.DefaultEdge;
import com.jgraph.graph.DefaultGraphCell;
import com.jgraph.graph.DefaultPort;
import com.jgraph.graph.GraphConstants;
import com.jgraph.graph.GraphModel;
import com.jgraph.graph.GraphUndoManager;
import com.jgraph.graph.ParentMap;
import com.jgraph.graph.Port;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Map;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.ToolTipManager;
import javax.swing.event.UndoableEditListener;
import javax.swing.tree.MutableTreeNode;

public class eut
extends JGraph
implements KeyListener {
    protected dkh Ua = dkh.aqz();
    private frh fx = null;
    private GraphUndoManager fBS;

    public eut() {
        this.init();
    }

    public eut(GraphModel graphModel) {
        super(graphModel);
        this.init();
    }

    private void init() {
        this.setMarqueeHandler(new bpd(this));
        this.setSelectNewCells(true);
        this.setPortsVisible(true);
        this.setGridEnabled(true);
        this.setGridSize(6);
        this.setTolerance(2);
        this.fBS = new bmj(this);
        this.getModel().addUndoableEditListener((UndoableEditListener)this.fBS);
        ToolTipManager.sharedInstance().registerComponent((JComponent)((Object)this));
        this.addKeyListener(this);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public void f(Point point) {
        jke jke2 = new jke();
        jke2.add((MutableTreeNode)new DefaultPort());
        point = this.snap(new Point(point));
        Dimension dimension = new Dimension(25, 25);
        Map map2 = GraphConstants.createMap();
        GraphConstants.setBounds((Map)map2, (Rectangle)new Rectangle(point, dimension));
        GraphConstants.setBorderColor((Map)map2, (Color)Color.black);
        GraphConstants.setBackground((Map)map2, (Color)Color.white);
        GraphConstants.setOpaque((Map)map2, (boolean)true);
        Hashtable<jke, Map> hashtable = new Hashtable<jke, Map>();
        hashtable.put(jke2, map2);
        this.getGraphLayoutCache().insert(new Object[]{jke2}, hashtable, null, null, null);
    }

    public void a(Port port, Port port2) {
        this.a(port, port2, null, true);
    }

    public void a(Port port, Port port2, String string, boolean bl2) {
        Hashtable<String, Object[]> hashtable;
        Object object;
        String string2;
        String string3;
        boolean bl3 = true;
        jke jke2 = (jke)((Object)((DefaultPort)port).getParent());
        jke jke3 = (jke)((Object)((DefaultPort)port2).getParent());
        dkh.print("<> Connecting Source[" + (Object)((Object)jke2) + "] and Target[" + (Object)((Object)jke3) + "]");
        if (bl2) {
            string3 = "GUID Relation";
            string2 = "Listener Relation";
            object = new String[]{string3, string2};
            hashtable = JOptionPane.showInputDialog((Component)((Object)this), "Choose type of Relation:", "Choose relation type", 3, null, object, object[0]);
            if (jke2 != null && jke3 != null && ((Object)hashtable).equals(string3)) {
                dkh.c(0, this.getClass().getName(), "Sending GUIDRelation Message!");
                das das2 = (das)this.fx.g(769);
                das2.hD(jke3.aj().getOSGUID());
                das2.l(bvd.cUO);
                das2.wd = jke3.aj();
                das2.wc = jke2.aj();
                das2.RelationType = 1025;
                this.fx.a(das2);
            } else {
                JOptionPane.showInternalMessageDialog((Component)((Object)this), "RelationType not supported!", "Relation Error", 0);
                bl3 = false;
            }
        }
        if (bl3) {
            string3 = new ConnectionSet();
            string2 = null;
            string2 = string != null ? new DefaultEdge((Object)string) : new DefaultEdge();
            string3.connect((Object)string2, (Object)port, (Object)port2);
            object = GraphConstants.createMap();
            GraphConstants.setLineEnd((Map)object, (int)4);
            hashtable = new Hashtable<String, Object[]>();
            hashtable.put(string2, (Object[])object);
            this.getGraphLayoutCache().insert(new Object[]{string2}, hashtable, (ConnectionSet)string3, null, null);
        }
    }

    public void U(Object[] objectArray) {
        objectArray = this.getGraphLayoutCache().order(objectArray);
        if (objectArray != null && objectArray.length > 0) {
            int n2 = this.a(this);
            DefaultGraphCell defaultGraphCell = new DefaultGraphCell((Object)new Integer(objectArray.length));
            ParentMap parentMap = new ParentMap();
            int n3 = objectArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                parentMap.addEntry(objectArray[i2], (Object)defaultGraphCell);
            }
            this.getGraphLayoutCache().insert(new Object[]{defaultGraphCell}, null, null, parentMap, null);
        }
    }

    protected int a(JGraph jGraph) {
        Object[] objectArray = this.getDescendants(this.getRoots());
        return objectArray.length;
    }

    public void V(Object[] objectArray) {
        if (objectArray != null && objectArray.length > 0) {
            ArrayList arrayList = kvs.cgy();
            ArrayList arrayList2 = kvs.cgy();
            int n2 = objectArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.V(objectArray[i2])) continue;
                arrayList.add(objectArray[i2]);
                for (int i3 = 0; i3 < this.getModel().getChildCount(objectArray[i2]); ++i3) {
                    Object object = this.getModel().getChild(objectArray[i2], i3);
                    if (object instanceof Port) continue;
                    arrayList2.add(object);
                }
            }
            this.getGraphLayoutCache().remove(arrayList.toArray());
            this.setSelectionCells(arrayList2.toArray());
        }
    }

    public boolean V(Object object) {
        CellView cellView = this.getGraphLayoutCache().getMapping(object, false);
        if (cellView != null) {
            return !cellView.isLeaf();
        }
        return false;
    }

    public void toFront(Object[] objectArray) {
        this.getGraphLayoutCache().toFront(objectArray);
    }

    public void toBack(Object[] objectArray) {
        this.getGraphLayoutCache().toBack(objectArray);
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
    }
}

