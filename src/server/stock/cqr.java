// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;

public class cqr
extends iyg {
    private Node dTD;

    public cqr(Node node) {
        this.dTD = node;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.dTD.getNodeName();
    }
}

