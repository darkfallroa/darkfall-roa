// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;

public class ace
extends acf {
    private Node ahc;
    private String AttributeName;

    public ace(Node node, String string) {
        this.ahc = node;
        this.AttributeName = string;
    }

    public ace(Node node, String string, Throwable throwable) {
        super(null, throwable);
        this.ahc = node;
        this.AttributeName = string;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "Node='" + String.valueOf(this.ahc) + "', AttributeName='" + this.AttributeName + "'";
    }
}

