// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler$LocationTransition;

class mcv {
    public boolean etZ = false;
    public boolean exK = false;
    public boolean etY = false;
    public boolean lmB = false;
    public boolean lmC = false;
    final /* synthetic */ lkh lmD;

    private mcv(lkh lkh2) {
        this.lmD = lkh2;
    }

    public void a(mcv mcv2) {
        this.etZ = mcv2.etZ;
        this.exK = mcv2.exK;
        this.etY = mcv2.etY;
        this.lmB = false;
        mcv2.lmB = false;
        this.lmC = false;
        mcv2.lmC = false;
    }

    public boolean equals(Object object) {
        if (object instanceof mcv) {
            mcv mcv2 = (mcv)object;
            if (this.etZ != mcv2.etZ) {
                return false;
            }
            if (this.exK != mcv2.exK) {
                return false;
            }
            if (this.etY != mcv2.etY) {
                return false;
            }
            return !this.lmB && !this.lmC;
        }
        return false;
    }

    public SFAlignmentHandler$LocationTransition b(mcv mcv2) {
        if (mcv2 == null) {
            return null;
        }
        if (this.exK) {
            if (mcv2.exK) {
                return SFAlignmentHandler$LocationTransition.FromLawfulAreaOwnedByPlayersToLawfulAreaOwnedByPlayers;
            }
            return mcv2.etZ ? SFAlignmentHandler$LocationTransition.FromLawfulAreaOwnedByPlayersToLawlessArea : SFAlignmentHandler$LocationTransition.FromLawfulAreaOwnedByPlayersToLawfulArea;
        }
        if (mcv2.exK) {
            return this.etZ ? SFAlignmentHandler$LocationTransition.FromLawlessAreaToLawfulAreaOwnedByPlayers : SFAlignmentHandler$LocationTransition.FromLawfulAreaToLawfulAreaOwnedByPlayers;
        }
        if (this.etZ) {
            return mcv2.etZ ? SFAlignmentHandler$LocationTransition.FromLawlessAreaToLawlessArea : SFAlignmentHandler$LocationTransition.FromLawlessAreaToLawfulArea;
        }
        return mcv2.etZ ? SFAlignmentHandler$LocationTransition.FromLawfulAreaToLawlessArea : SFAlignmentHandler$LocationTransition.FromLawfulAreaToLawfulArea;
    }

    /* synthetic */ mcv(lkh lkh2, mcy mcy2) {
        this(lkh2);
    }
}

