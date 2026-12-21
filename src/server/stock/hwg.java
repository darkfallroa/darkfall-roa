// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class hwg
extends fli {
    private String Name = null;
    private String iCV = null;
    private SFVector3 Position = null;
    private int dMu = 0;
    private int bwk = 0;
    private int iCW = 0;

    public hwg() {
        super(7);
        this.hdM = SFStateObjectConstants$StateObjectTypes.CITY;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public void mQ(String string) {
        this.iCV = string;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public void setStatus(int n2) {
        this.dMu = n2;
    }

    public void gR(int n2) {
        this.bwk = n2;
    }

    public void Bf(int n2) {
        this.iCW = n2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "Name";
            }
            case 2: {
                return "OwnerClanName";
            }
            case 3: {
                return "Position";
            }
            case 4: {
                return "Status";
            }
            case 5: {
                return "CurrentBindNumber";
            }
            case 6: {
                return "MaxBinds";
            }
        }
        return super.av(n2);
    }

    @Override
    public final void a(cps cps2, int n2) {
        if (cps2.caC() != 12034) {
            return;
        }
        ikx ikx2 = (ikx)cps2;
        boolean bl2 = false;
        if ((ikx2.RV & 1) > 0) {
            this.Name = ikx2.Name;
            this.bg(1, n2);
            bl2 = true;
        }
        if ((ikx2.RV & 2) > 0) {
            this.iCV = ikx2.iCV;
            this.bg(2, n2);
            bl2 = true;
        }
        if ((ikx2.RV & 4) > 0) {
            this.dMu = ikx2.dMu;
            this.bg(4, n2);
            bl2 = true;
        }
        if ((ikx2.RV & 8) > 0) {
            this.bwk = ikx2.bwk;
            this.bg(5, n2);
            bl2 = true;
        }
        if ((ikx2.RV & 0x10) > 0) {
            this.iCW = ikx2.iCW;
            this.bg(6, n2);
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
        stringBuilder.append(this.Name);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.Name;
                return cho2;
            }
            case 2: {
                cho cho3 = new cho();
                cho3.tj = n2;
                cho3.Value = this.iCV;
                return cho3;
            }
            case 3: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = new SFVector3(this.Position);
                return gne2;
            }
            case 4: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.dMu;
                return kyx2;
            }
            case 5: {
                kyx kyx3 = new kyx();
                kyx3.tj = n2;
                kyx3.Value = this.bwk;
                return kyx3;
            }
            case 6: {
                kyx kyx4 = new kyx();
                kyx4.tj = n2;
                kyx4.Value = this.iCW;
                return kyx4;
            }
        }
        return super.h(n2, n3);
    }
}

