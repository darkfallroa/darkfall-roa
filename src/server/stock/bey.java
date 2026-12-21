// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bey
extends iyg {
    private String NodeType;
    private String AttributeName;

    public bey(String string, String string2) {
        this.NodeType = string;
        this.AttributeName = string2;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return "NodeType='" + this.NodeType + "', AttributeName='" + this.AttributeName + "'";
    }
}

