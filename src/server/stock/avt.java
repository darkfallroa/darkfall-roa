// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGameTime;

public class avt {
    private int bln = -2147483647;
    private int blo = -2147483647;
    private int blp = -2147483647;
    private StringBuffer blq;
    private String Name;
    private int ID;
    private int[] blr;
    private int[] bls;
    private boolean blt;
    private boolean Active;
    private boolean blu;
    private boolean blv;
    private boolean RestartIfFailed;
    private double StartTime = 0.0;
    private double aDn = 0.0;

    public void a(int n2, int[] nArray, int n3) {
        assert (this.Fw());
        assert (this.E(n2, n3));
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
        this.Active = true;
        this.ID = n2;
        this.Name = sFComplexQuestDefinitionNew.Name;
        this.bls = nArray;
        this.blr = sFSimpleQuestDefinitionNew.getIntArrayTimeLimit();
        this.blq = new StringBuffer();
        this.blt = sFComplexQuestDefinitionNew.HighScoreRecording;
        this.RestartIfFailed = sFComplexQuestDefinitionNew.RestartIfFailed;
        this.blv = sFSimpleQuestDefinitionNew.SurvivalMode;
    }

    public void D(int n2, int n3) {
        assert (this.Fw());
        assert (this.E(n2, n3));
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
        this.Active = true;
        this.ID = n2;
        this.Name = sFComplexQuestDefinitionNew.Name;
        this.bls = sFSimpleQuestDefinitionNew.getIntArrayTimeLimit();
        this.blr = sFSimpleQuestDefinitionNew.getIntArrayTimeLimit();
        this.blq = new StringBuffer();
        this.blt = sFComplexQuestDefinitionNew.HighScoreRecording;
        this.blv = sFSimpleQuestDefinitionNew.SurvivalMode;
        this.RestartIfFailed = sFComplexQuestDefinitionNew.RestartIfFailed;
    }

    private boolean E(int n2, int n3) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
        if (sFComplexQuestDefinitionNew == null) {
            return false;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
        if (sFSimpleQuestDefinitionNew == null) {
            return false;
        }
        return sFSimpleQuestDefinitionNew.isATimeLimitQuest();
    }

    private int Fu() {
        return (int)((double)this.bls[0] * 3600.0 + (double)this.bls[1] * 60.0 + (double)this.bls[2]);
    }

    public boolean E(double d2) {
        if (!this.Active) {
            return false;
        }
        if (this.aDn == 0.0) {
            this.aDn = this.StartTime + (double)this.Fu();
        }
        return this.F(d2);
    }

    private boolean F(double d2) {
        double d3 = this.aDn - d2;
        int n2 = SFGameTime.getNumberOfHours(d3);
        int n3 = SFGameTime.getNumberOfMinutes(d3 -= (double)n2 * 3600.0);
        int n4 = (int)(d3 -= (double)n3 * 60.0);
        if (n2 == this.bln && n3 == this.blo && n4 == this.blp) {
            this.Active = false;
            return false;
        }
        if (n2 <= 0 && n3 <= 0 && n4 <= 0) {
            this.Active = false;
            return false;
        }
        this.bln = n2;
        this.blo = n3;
        this.blp = n4;
        this.bls[0] = this.bln;
        this.bls[1] = this.blo;
        this.bls[2] = this.blp;
        this.Fv();
        return true;
    }

    private void Fv() {
    }

    public void reset() {
        this.Name = null;
        this.ID = 0;
        this.bls = null;
        this.blr = null;
        this.blt = false;
        this.Active = false;
        this.blq = null;
        this.blu = false;
        this.blv = false;
        this.RestartIfFailed = false;
        this.StartTime = 0.0;
        this.aDn = 0.0;
        this.bln = -2147483647;
        this.blo = -2147483647;
        this.blp = -2147483647;
    }

    public boolean Fw() {
        return this.Name == null && this.ID == 0 && this.blr == null && !this.blt && this.bls == null && this.StartTime == 0.0 && this.aDn == 0.0 && !this.Active && this.blq == null;
    }

    public boolean gh(int n2) {
        return n2 == this.ID;
    }

    public boolean isActive() {
        return this.Active;
    }

    public int[] Fx() {
        return (int[])this.bls.clone();
    }

    public int Fy() {
        return this.ID;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public boolean Fz() {
        return this.blu;
    }

    public void bQ(boolean bl2) {
        this.blu = bl2;
    }

    public String getName() {
        return this.Name;
    }

    public boolean isHighscoreEnabled() {
        return this.blt;
    }

    public boolean FA() {
        return this.blv;
    }

    public boolean FB() {
        return this.RestartIfFailed;
    }

    public int[] FC() {
        return (int[])this.blr.clone();
    }

    public void setStartTime(double d2) {
        this.StartTime = d2;
    }
}

