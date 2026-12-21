// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class biq {
    public static final boolean Xi = false;
    private Map cuK = kvs.cgz();
    private bga cuL = null;
    private keb aYI = new keb();

    public biq() {
        this.aYI.setDefaultValues();
    }

    public Map NL() {
        return this.cuK;
    }

    public void c(bga bga2) {
        assert (this.cuL == null);
        assert (bga2 != null);
        this.cuL = bga2;
    }

    public keb LI() {
        return this.aYI;
    }

    public void b(keb keb2) {
        this.aYI = keb2;
    }

    public void a(biq biq2) {
        for (List list : this.cuK.values()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aqf aqf2 = (aqf)list.get(i2);
                biq2.a(aqf2.BC());
            }
        }
    }

    public void a(keb keb2, boolean bl2, boolean bl3) {
        if (this.aYI.equals(keb2)) {
            return;
        }
        if (bl2) {
            if (this.aYI.bXH() != keb2.bXH()) {
                this.a(1, keb2.bXH(), bl3);
            }
            if (this.aYI.bXI() != keb2.bXI()) {
                this.a(2, keb2.bXI(), bl3);
            }
            if (this.aYI.aYG() != keb2.aYG()) {
                this.a(4, keb2.aYG(), bl3);
            }
            if (this.aYI.aYH() != keb2.aYH()) {
                this.a(5, keb2.aYH(), bl3);
            }
            if (this.aYI.bXJ() != keb2.bXJ()) {
                this.a(6, keb2.bXJ(), bl3);
            }
        } else if (this.aYI.bBF() != keb2.bBF()) {
            this.a(3, keb2.bBF(), bl3);
        }
    }

    public void c(keb keb2) {
        if (this.aYI.equals(keb2)) {
            return;
        }
        if (this.aYI.bXH() != keb2.bXH()) {
            this.a(1, keb2.bXH(), true);
        }
        if (this.aYI.aYG() != keb2.aYG()) {
            this.a(4, keb2.aYG(), true);
        }
        if (this.aYI.bXJ() != keb2.bXJ()) {
            this.a(6, keb2.bXJ(), true);
        }
    }

    public void a(aqf aqf2) {
        if (aqf2 == null) {
            dkh.c(5, "SFStateMachine", "addOperationRule() OperationRule is null.");
            return;
        }
        int n2 = aqf.g(aqf2.ll(), aqf2.By(), aqf2.lm());
        Integer n3 = new Integer(n2);
        List list = (List)this.cuK.get(n3);
        if (list == null) {
            list = kvs.Il(5);
            this.cuK.put(n3, list);
        }
        if (list.contains(aqf2)) {
            dkh.c(5, "SFStateMachine", "addOperationRule() Rule has already been added to rules list.");
            dkh.c(5, "SFStateMachine", "addOperationRule() " + aqf2);
            return;
        }
        list.add(aqf2);
    }

    public void M(int n2, int n3) {
        boolean bl2 = this.a(this.cuL.isServerObject(), n2);
        this.a(n2, n3, bl2);
    }

    private void h(ikp ikp2) {
        int n2 = aqf.g(ikp2.JK, 0, 0);
        this.a(n2, ikp2);
        n2 = aqf.g(ikp2.JK, ikp2.aOE, 0);
        this.a(n2, ikp2);
        n2 = aqf.g(ikp2.JK, 0, ikp2.JL);
        this.a(n2, ikp2);
        n2 = aqf.g(ikp2.JK, ikp2.aOE, ikp2.JL);
        this.a(n2, ikp2);
    }

    private void a(int n2, ikp ikp2) {
        Integer n3 = new Integer(n2);
        List list = (List)this.cuK.get(n3);
        if (list != null) {
            if (list.isEmpty()) {
                this.cuK.remove(n3);
                return;
            }
            int n4 = list.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                aqf aqf2 = (aqf)list.get(i2);
                if (!aqf2.g(ikp2)) continue;
                SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray = aqf2.BA();
                int n5 = sFObjectStateConstants$OperationTypesArray.length;
                for (int i3 = 0; i3 < n5; ++i3) {
                    this.cuL.a(sFObjectStateConstants$OperationTypesArray[i3], ikp2);
                }
                SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = aqf2.BB();
                if (sFObjectStateConstants$EventTypesArray == null) continue;
                int n6 = sFObjectStateConstants$EventTypesArray.length;
                for (n5 = 0; n5 < n6; ++n5) {
                    this.cuL.a(sFObjectStateConstants$EventTypesArray[n5]);
                }
            }
        }
    }

    private String N(int n2, int n3) {
        return bwm.N(n2, n3);
    }

    private boolean a(boolean bl2, int n2) {
        if (bl2) {
            switch (n2) {
                case 3: 
                case 7: {
                    return true;
                }
            }
            return false;
        }
        switch (n2) {
            case 1: 
            case 2: 
            case 4: 
            case 5: 
            case 6: {
                return true;
            }
        }
        return false;
    }

    private void a(int n2, int n3, boolean bl2) {
        if (this.cuL.isServerObject()) {
            // empty if block
        }
        int n4 = 0;
        switch (n2) {
            case 1: {
                if (this.aYI.bXH() == n3) {
                    return;
                }
                n4 = this.aYI.bXH();
                this.aYI.GK(n3);
                break;
            }
            case 2: {
                if (this.aYI.bXI() == n3) {
                    return;
                }
                n4 = this.aYI.bXI();
                this.aYI.GL(n3);
                break;
            }
            case 3: {
                if (this.aYI.bBF() == n3) {
                    return;
                }
                n4 = this.aYI.bBF();
                this.aYI.GM(n3);
                break;
            }
            case 4: {
                if (this.aYI.aYG() == n3) {
                    return;
                }
                n4 = this.aYI.aYG();
                this.aYI.GN(n3);
                break;
            }
            case 5: {
                if (this.aYI.aYH() == n3) {
                    return;
                }
                n4 = this.aYI.aYH();
                this.aYI.GO(n3);
                break;
            }
            case 6: {
                if (this.aYI.bXJ() == n3) {
                    return;
                }
                n4 = this.aYI.bXJ();
                this.aYI.GP(n3);
                break;
            }
            case 7: {
                if (this.aYI.bXK() == n3) {
                    return;
                }
                n4 = this.aYI.bXK();
                this.aYI.GQ(n3);
                break;
            }
            default: {
                dkh.c(5, "SFStateMachine", "performStateChange() ModeType is invalid: " + n2);
                assert (false);
                return;
            }
        }
        ikp ikp2 = new ikp();
        ikp2.JK = n2;
        ikp2.aOE = n4;
        ikp2.JL = n3;
        ikp2.iVa = bl2;
        this.h(ikp2);
        this.cuL.a(this.aYI.bXL(), ikp2.iVa);
    }

    private void c(int n2, String string, String string2) {
    }
}

