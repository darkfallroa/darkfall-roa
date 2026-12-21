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

public class oik
extends JGraph
implements KeyListener {
    protected nhv ajf = nhv.sgx();
    private nvt bwdk = null;
    private GraphUndoManager bxgi;

    public oik() {
        this.ack();
    }

    public oik(GraphModel graphModel) {
        super(graphModel);
        this.ack();
    }

    private void ack() {
        this.setMarqueeHandler(new oim(this));
        this.setSelectNewCells(true);
        this.setPortsVisible(true);
        this.setGridEnabled(true);
        this.setGridSize(6);
        this.setTolerance(2);
        this.bxgi = new oil(this);
        this.getModel().addUndoableEditListener((UndoableEditListener)this.bxgi);
        ToolTipManager.sharedInstance().registerComponent((JComponent)((Object)this));
        this.addKeyListener(this);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public void aaf(Point point) {
        oin oin2 = new oin();
        oin2.add((MutableTreeNode)new DefaultPort());
        point = this.snap(new Point(point));
        Dimension dimension = new Dimension(25, 25);
        Map map2 = GraphConstants.createMap();
        GraphConstants.setBounds((Map)map2, (Rectangle)new Rectangle(point, dimension));
        GraphConstants.setBorderColor((Map)map2, (Color)Color.black);
        GraphConstants.setBackground((Map)map2, (Color)Color.white);
        GraphConstants.setOpaque((Map)map2, (boolean)true);
        Hashtable<oin, Map> hashtable = new Hashtable<oin, Map>();
        hashtable.put(oin2, map2);
        this.getGraphLayoutCache().insert(new Object[]{oin2}, hashtable, null, null, null);
    }

    public void aaa(Port port, Port port2) {
        this.aaa(port, port2, null, true);
    }

    public void aaa(Port port, Port port2, String string, boolean bl) {
        Hashtable<String, Object[]> hashtable;
        Object object;
        String string2;
        String string3;
        boolean bl2 = true;
        oin oin2 = (oin)((Object)((DefaultPort)port).getParent());
        oin oin3 = (oin)((Object)((DefaultPort)port2).getParent());
        nhv.brk("<> Connecting Source[" + String.valueOf((Object)oin2) + "] and Target[" + String.valueOf((Object)oin3) + "]");
        if (bl) {
            string3 = "GUID Relation";
            string2 = "Listener Relation";
            object = new String[]{string3, string2};
            hashtable = JOptionPane.showInputDialog((Component)((Object)this), "Choose type of Relation:", "Choose relation type", 3, null, object, object[0]);
            if (oin2 != null && oin3 != null && ((Object)hashtable).equals(string3)) {
                nhv.aav(0, this.getClass().getName(), "Sending GUIDRelation Message!");
                gnj gnj2 = (gnj)this.bwdk.aac(769);
                gnj2.bfa(oin3.bsf().getOSGUID());
                gnj2.aal(net.bowf);
                gnj2.gyn = oin3.bsf();
                gnj2.gym = oin2.bsf();
                gnj2.RelationType = 1025;
                this.bwdk.aaa(gnj2);
            } else {
                JOptionPane.showInternalMessageDialog((Component)((Object)this), "RelationType not supported!", "Relation Error", 0);
                bl2 = false;
            }
        }
        if (bl2) {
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

    public void ahq(Object[] objectArray) {
        objectArray = this.getGraphLayoutCache().order(objectArray);
        if (objectArray != null && objectArray.length > 0) {
            int n = this.aaa(this);
            DefaultGraphCell defaultGraphCell = new DefaultGraphCell((Object)new Integer(objectArray.length));
            ParentMap parentMap = new ParentMap();
            int n2 = objectArray.length;
            for (int i = 0; i < n2; ++i) {
                parentMap.addEntry(objectArray[i], (Object)defaultGraphCell);
            }
            this.getGraphLayoutCache().insert(new Object[]{defaultGraphCell}, null, null, parentMap, null);
        }
    }

    protected int aaa(JGraph jGraph) {
        Object[] objectArray = this.getDescendants(this.getRoots());
        return objectArray.length;
    }

    public void ahr(Object[] objectArray) {
        if (objectArray != null && objectArray.length > 0) {
            ArrayList arrayList = ner.rzj();
            ArrayList arrayList2 = ner.rzj();
            int n = objectArray.length;
            for (int i = 0; i < n; ++i) {
                if (!this.aem(objectArray[i])) continue;
                arrayList.add(objectArray[i]);
                for (int j = 0; j < this.getModel().getChildCount(objectArray[i]); ++j) {
                    Object object = this.getModel().getChild(objectArray[i], j);
                    if (object instanceof Port) continue;
                    arrayList2.add(object);
                }
            }
            this.getGraphLayoutCache().remove(arrayList.toArray());
            this.setSelectionCells(arrayList2.toArray());
        }
    }

    public boolean aem(Object object) {
        CellView cellView = this.getGraphLayoutCache().getMapping(object, false);
        if (cellView != null) {
            return !cellView.isLeaf();
        }
        return false;
    }

    public void ahs(Object[] objectArray) {
        this.getGraphLayoutCache().toFront(objectArray);
    }

    public void aht(Object[] objectArray) {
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

