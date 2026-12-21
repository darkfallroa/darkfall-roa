// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;

public class cxg
extends cxj
implements cdu {
    SFSessionObjectPlayer shi;

    public cxg() {
        this.setObjectType(115);
    }

    public void aac(SFSessionObjectPlayer sFSessionObjectPlayer) {
        this.shi = sFSessionObjectPlayer;
    }

    @Override
    public void aaf(cej cej2) {
        if (this.shi != null) {
            this.shi.bes().aaa(cej2);
        }
    }

    @Override
    public void aag(cej cej2) {
        if (this.shi != null) {
            this.shi.bes().aaa(cej2);
        }
    }

    @Override
    public void aab(cej cej2, int n) {
        if (this.shi != null) {
            this.shi.bes().aaa(cej2);
        }
    }

    @Override
    public void aaa(cej cej2, int n) {
        if (this.shi != null) {
            this.shi.bes().aaa(cej2);
        }
    }

    public SFSessionObjectPlayer bxz() {
        return this.shi;
    }
}

