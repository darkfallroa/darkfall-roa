// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.timer;

import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;

public class SFAITimer {
    private static int jjl = 1;
    private Integer jjm = 0;
    protected SFAITimer$SFAITimerType jjn;

    public SFAITimer(boolean bl, SFAITimer$SFAITimerType sFAITimer$SFAITimerType) {
        if (bl) {
            this.jjm = jjl++;
        }
        this.jjn = sFAITimer$SFAITimerType;
    }

    public SFAITimer(int n, SFAITimer$SFAITimerType sFAITimer$SFAITimerType) {
        this.jjm = n;
        this.jjn = sFAITimer$SFAITimerType;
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
        SFAITimer sFAITimer = (SFAITimer)object;
        if (this.jjm == null ? sFAITimer.jjm != null : !this.jjm.equals(sFAITimer.jjm)) {
            return false;
        }
        return !(this.jjn == null ? sFAITimer.jjn != null : !this.jjn.equals((Object)sFAITimer.jjn));
    }

    public Integer dqj() {
        return this.jjm;
    }

    public SFAITimer$SFAITimerType dqk() {
        return this.jjn;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.jjm == null ? 0 : this.jjm.hashCode());
        n2 = 31 * n2 + (this.jjn == null ? 0 : this.jjn.hashCode());
        return n2;
    }
}

