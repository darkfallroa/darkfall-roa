// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;

public class cou
extends coq {
    private static final boolean qme = false;

    public cou(SFGunTank sFGunTank) {
        super(sFGunTank);
    }

    @Override
    public boolean ano() {
        return true;
    }

    @Override
    protected void aaa(coa coa2) {
        switch (coa2.qjt) {
            case 1: {
                break;
            }
            case 2: {
                break;
            }
            case 3: 
            case 4: {
                if (!this.qly) break;
                this.qly = false;
                break;
            }
            case 5: {
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void aah(int n, String string, String string2) {
    }
}

