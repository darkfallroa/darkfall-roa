// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ajj {
    private final beo aCY;
    private biu aCZ = null;
    private SFGUID aDa = null;
    private int aDb = 0;

    public ajj(beo beo2) {
        this.aCY = beo2;
    }

    public void initialize() {
        this.aCZ = this.aCY.aup().ju(10400);
        if (this.aCZ != null) {
            this.aCZ.hT(0);
        }
    }

    public void bp(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.aCZ == null) {
            return;
        }
        assert (this.aCZ.NS() >= 0) : this.aCZ.NS();
        assert (this.aCZ.NS() <= 4) : this.aCZ.NS();
        assert (this.aCZ.NS() == this.aDb);
        if (this.aDa != null && this.aDa.equals((Object)sFGUID)) {
            if (this.aDb == 4) {
                this.xI();
                return;
            }
            ++this.aDb;
            this.aCZ.hT(this.aDb);
        } else {
            this.aDa = sFGUID;
            this.aDb = 1;
            this.aCZ.hT(this.aDb);
        }
    }

    public void xI() {
        DfMeleeCritical.reset(this.aCY);
        if (this.aDa == null) {
            return;
        }
        if (this.aCZ == null) {
            return;
        }
        this.aDa = null;
        this.aDb = 0;
        this.aCZ.hT(this.aDb);
    }
}

