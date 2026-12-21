// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;

public class hkg {
    private static int inA = 1;
    private Integer inB = 0;
    protected SFAITimer$SFAITimerType inC;

    protected hkg(boolean bl2, SFAITimer$SFAITimerType sFAITimer$SFAITimerType) {
        if (bl2) {
            this.inB = inA++;
        }
        this.inC = sFAITimer$SFAITimerType;
    }

    protected hkg(int n2, SFAITimer$SFAITimerType sFAITimer$SFAITimerType) {
        this.inB = n2;
        this.inC = sFAITimer$SFAITimerType;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        hkg hkg2 = (hkg)object;
        if (this.inB == null ? hkg2.inB != null : !this.inB.equals(hkg2.inB)) {
            return false;
        }
        return !(this.inC == null ? hkg2.inC != null : !this.inC.equals((Object)hkg2.inC));
    }

    public Integer brQ() {
        return this.inB;
    }

    public SFAITimer$SFAITimerType brR() {
        return this.inC;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.inB == null ? 0 : this.inB.hashCode());
        n3 = 31 * n3 + (this.inC == null ? 0 : this.inC.hashCode());
        return n3;
    }
}

