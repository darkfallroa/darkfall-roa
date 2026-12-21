// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class aul
extends awr {
    private String Name = null;
    private String gqh = null;
    private SFVector3 Position = null;
    private int gqi = 0;
    private int gqj = 0;
    private int gqk = 0;

    public aul() {
        super(7);
        this.gyt = SFStateObjectConstants$StateObjectTypes.CITY;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public void aeu(String string) {
        this.gqh = string;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public void alm(int n) {
        this.gqi = n;
    }

    public void aln(int n) {
        this.gqj = n;
    }

    public void alo(int n) {
        this.gqk = n;
    }

    @Override
    public String ald(int n) {
        switch (n) {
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
        return super.ald(n);
    }

    @Override
    public final void aaa(hec hec2, int n) {
        if (hec2.kor() != 12034) {
            return;
        }
        hdn hdn2 = (hdn)hec2;
        boolean bl = false;
        if ((hdn2.afnn & 1) > 0) {
            this.Name = hdn2.Name;
            this.abo(1, n);
            bl = true;
        }
        if ((hdn2.afnn & 2) > 0) {
            this.gqh = hdn2.gqh;
            this.abo(2, n);
            bl = true;
        }
        if ((hdn2.afnn & 4) > 0) {
            this.gqi = hdn2.gqi;
            this.abo(4, n);
            bl = true;
        }
        if ((hdn2.afnn & 8) > 0) {
            this.gqj = hdn2.gqj;
            this.abo(5, n);
            bl = true;
        }
        if ((hdn2.afnn & 0x10) > 0) {
            this.gqk = hdn2.gqk;
            this.abo(6, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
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
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.Name;
                return asu2;
            }
            case 2: {
                asu asu3 = new asu();
                asu3.dhv = n;
                asu3.Value = this.gqh;
                return asu3;
            }
            case 3: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = new SFVector3(this.Position);
                return asw2;
            }
            case 4: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.gqi;
                return asn2;
            }
            case 5: {
                asn asn3 = new asn();
                asn3.dhv = n;
                asn3.Value = this.gqj;
                return asn3;
            }
            case 6: {
                asn asn4 = new asn();
                asn4.dhv = n;
                asn4.Value = this.gqk;
                return asn4;
            }
        }
        return super.abi(n, n2);
    }
}

