// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class ftw
extends khb {
    private String fG = null;
    private String dYY = null;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;

    public ftw() {
        super(7);
        this.hdM = SFStateObjectConstants$StateObjectTypes.CLAN_STONE;
    }

    public void bp(String string) {
        this.fG = string;
    }

    public void jF(String string) {
        this.dYY = string;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "CityName";
            }
            case 4: {
                return "CityClanOwnerName";
            }
            case 5: {
                return "CityPosition";
            }
            case 6: {
                return "CityRadius";
            }
        }
        return super.av(n2);
    }

    @Override
    public final void a(cps cps2, int n2) {
        if (cps2.caC() != 12036) {
            super.a(cps2, n2);
            return;
        }
        csv csv2 = (csv)cps2;
        boolean bl2 = false;
        if ((csv2.RV & 1) > 0) {
            this.fG = csv2.fG;
            this.bg(3, n2);
            bl2 = true;
        }
        if ((csv2.RV & 2) > 0) {
            this.dYY = csv2.dYY;
            this.bg(4, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.fG);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.fG;
                return cho2;
            }
            case 4: {
                cho cho3 = new cho();
                cho3.tj = n2;
                cho3.Value = this.dYY;
                return cho3;
            }
            case 5: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = new SFVector3(this.aHb);
                return gne2;
            }
            case 6: {
                fmq fmq2 = new fmq();
                fmq2.tj = n2;
                fmq2.ake = this.aHc;
                return fmq2;
            }
        }
        return super.h(n2, n3);
    }
}

