// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class awa
extends avx {
    private String gtf = null;

    public awa() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.PORTAL;
    }

    public void aex(String string) {
        this.gtf = string;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "PortalName";
            }
        }
        return super.ald(n);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.gtf);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.gtf;
                return asu2;
            }
        }
        return super.abi(n, n2);
    }
}

