// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class jko
extends djb {
    private String jqX = null;

    public jko() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.PORTAL;
    }

    public void oU(String string) {
        this.jqX = string;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "PortalName";
            }
        }
        return super.av(n2);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.jqX);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.jqX;
                return cho2;
            }
        }
        return super.h(n2, n3);
    }
}

