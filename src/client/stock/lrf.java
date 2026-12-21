// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;

public class lrf
extends acf {
    private Node bekw;

    public lrf(Node node) {
        this.bekw = node;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.bekw.getNodeName();
    }
}

