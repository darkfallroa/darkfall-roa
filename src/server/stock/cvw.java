// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.DefaultGraphModel;
import com.jgraph.graph.DefaultPort;
import com.jgraph.graph.Edge;

public class cvw
extends DefaultGraphModel {
    private dkh Ua = dkh.aqz();

    public boolean acceptsSource(Object object, Object object2) {
        dkh.print("acceptsSource()");
        Edge edge = (Edge)object;
        if (edge.getTarget() == object2) {
            dkh.print("acceptsSource() --> Oops.. SAME");
            return false;
        }
        DefaultPort defaultPort = (DefaultPort)object2;
        if (defaultPort != null) {
            jke jke2 = (jke)((Object)defaultPort.getParent());
            dkh.c(0, "SFGraphModel", "acceptsSource() Source = " + jke2.getUserObject().toString());
        }
        return true;
    }

    public boolean acceptsTarget(Object object, Object object2) {
        dkh.print("acceptsTarget()");
        Edge edge = (Edge)object;
        if (edge.getSource() == object2) {
            dkh.print("acceptsTarget() --> Oops.. SAME");
            return false;
        }
        DefaultPort defaultPort = (DefaultPort)object2;
        if (defaultPort != null) {
            jke jke2 = (jke)((Object)defaultPort.getParent());
            dkh.c(0, "SFGraphModel", "acceptsTarget() Target = " + jke2.getUserObject().toString());
        }
        return true;
    }
}

