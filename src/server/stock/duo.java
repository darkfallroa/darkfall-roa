// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class duo
extends fli {
    private String FirstName = null;
    private String LastName = null;
    private String K = null;
    private String aFl = null;
    private String egd = null;

    public duo() {
        super(6);
        this.hdM = SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION;
    }

    public void setFirstName(String string) {
        this.FirstName = string;
    }

    public void setLastName(String string) {
        this.LastName = string;
    }

    public void bM(String string) {
        this.K = string;
    }

    public void ht(String string) {
        this.aFl = string;
    }

    public void hu(String string) {
        this.egd = string;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "FirstName";
            }
            case 2: {
                return "LastName";
            }
            case 3: {
                return "ClanName";
            }
            case 4: {
                return "ClanTitle";
            }
            case 5: {
                return "SpecialTitle";
            }
        }
        return super.av(n2);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.FirstName;
                return cho2;
            }
            case 2: {
                cho cho3 = new cho();
                cho3.tj = n2;
                cho3.Value = this.LastName;
                return cho3;
            }
            case 3: {
                cho cho4 = new cho();
                cho4.tj = n2;
                cho4.Value = this.K;
                return cho4;
            }
            case 4: {
                cho cho5 = new cho();
                cho5.tj = n2;
                cho5.Value = this.aFl;
                return cho5;
            }
            case 5: {
                cho cho6 = new cho();
                cho6.tj = n2;
                cho6.Value = this.egd;
                return cho6;
            }
        }
        return super.h(n2, n3);
    }

    @Override
    public final void a(cps cps2, int n2) {
        if (cps2.caC() != 12049) {
            return;
        }
        eet eet2 = (eet)cps2;
        boolean bl2 = false;
        if ((eet2.RV & 1) > 0) {
            this.FirstName = eet2.FirstName;
            this.bg(1, n2);
            bl2 = true;
        }
        if ((eet2.RV & 2) > 0) {
            this.LastName = eet2.LastName;
            this.bg(2, n2);
            bl2 = true;
        }
        if ((eet2.RV & 4) > 0) {
            this.K = eet2.K;
            this.bg(3, n2);
            bl2 = true;
        }
        if ((eet2.RV & 8) > 0) {
            this.aFl = eet2.aFl;
            this.bg(4, n2);
            bl2 = true;
        }
        if ((eet2.RV & 0x10) > 0) {
            this.egd = eet2.egd;
            this.bg(5, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        }
    }
}

