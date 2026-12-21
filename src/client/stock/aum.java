// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class aum
extends awr {
    private String fjk = null;

    public aum() {
        super(2);
        this.gyt = SFStateObjectConstants$StateObjectTypes.CLAN;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "ClanName";
            }
        }
        return super.ald(n);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.fjk);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.fjk;
                return asu2;
            }
        }
        return super.abi(n, n2);
    }
}

