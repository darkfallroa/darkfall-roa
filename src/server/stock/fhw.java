// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;

public class fhw
extends iyg {
    private Node gcP;
    private String AttributeName;

    public fhw(Node node, String string) {
        this.gcP = node;
        this.AttributeName = string;
    }

    public fhw(Node node, String string, Throwable throwable) {
        super(null, throwable);
        this.gcP = node;
        this.AttributeName = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Node='" + this.gcP + "', AttributeName='" + this.AttributeName + "'";
    }
}

