// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.DefaultGraphModel;
import com.jgraph.graph.DefaultPort;
import com.jgraph.graph.Edge;

public class oio
extends DefaultGraphModel {
    private nhv ajf = nhv.sgx();

    public boolean acceptsSource(Object object, Object object2) {
        nhv.brk("acceptsSource()");
        Edge edge = (Edge)object;
        if (edge.getTarget() == object2) {
            nhv.brk("acceptsSource() --> Oops.. SAME");
            return false;
        }
        DefaultPort defaultPort = (DefaultPort)object2;
        if (defaultPort != null) {
            oin oin2 = (oin)((Object)defaultPort.getParent());
            nhv.aav(0, "SFGraphModel", "acceptsSource() Source = " + oin2.getUserObject().toString());
        }
        return true;
    }

    public boolean acceptsTarget(Object object, Object object2) {
        nhv.brk("acceptsTarget()");
        Edge edge = (Edge)object;
        if (edge.getSource() == object2) {
            nhv.brk("acceptsTarget() --> Oops.. SAME");
            return false;
        }
        DefaultPort defaultPort = (DefaultPort)object2;
        if (defaultPort != null) {
            oin oin2 = (oin)((Object)defaultPort.getParent());
            nhv.aav(0, "SFGraphModel", "acceptsTarget() Target = " + oin2.getUserObject().toString());
        }
        return true;
    }
}

