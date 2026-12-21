// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class jgr
extends fli {
    private String K = null;

    public jgr() {
        super(2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.CLAN;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "ClanName";
            }
        }
        return super.av(n2);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.K);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.K;
                return cho2;
            }
        }
        return super.h(n2, n3);
    }
}

