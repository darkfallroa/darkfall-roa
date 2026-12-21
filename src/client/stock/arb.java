// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class arb {
    private int gbx = -2147483647;
    private int gby = -2147483647;
    private int gbz = -2147483647;
    private StringBuffer gca;
    private String Name;
    private int ID;
    private int[] gcb;
    private int[] gcc;
    private boolean gcd;
    private boolean Active;
    private boolean gce;
    private boolean gcf;
    private boolean RestartIfFailed;
    private double StartTime = 0.0;
    private double gcg = 0.0;

    public void aaa(int n, int[] nArray, int n2) {
        assert (this.bwn());
        assert (this.abf(n, n2));
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        this.Active = true;
        this.ID = n;
        this.Name = sFComplexQuestDefinitionNew.Name;
        this.gcc = nArray;
        this.gcb = sFSimpleQuestDefinitionNew.getIntArrayTimeLimit();
        this.gca = new StringBuffer();
        this.gcd = sFComplexQuestDefinitionNew.HighScoreRecording;
        this.RestartIfFailed = sFComplexQuestDefinitionNew.RestartIfFailed;
        this.gcf = sFSimpleQuestDefinitionNew.SurvivalMode;
    }

    public void abe(int n, int n2) {
        assert (this.bwn());
        assert (this.abf(n, n2));
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        this.Active = true;
        this.ID = n;
        this.Name = sFComplexQuestDefinitionNew.Name;
        this.gcc = sFSimpleQuestDefinitionNew.getIntArrayTimeLimit();
        this.gcb = sFSimpleQuestDefinitionNew.getIntArrayTimeLimit();
        this.gca = new StringBuffer();
        this.gcd = sFComplexQuestDefinitionNew.HighScoreRecording;
        this.gcf = sFSimpleQuestDefinitionNew.SurvivalMode;
        this.RestartIfFailed = sFComplexQuestDefinitionNew.RestartIfFailed;
    }

    private boolean abf(int n, int n2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        if (sFComplexQuestDefinitionNew == null) {
            return false;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        if (sFSimpleQuestDefinitionNew == null) {
            return false;
        }
        return sFSimpleQuestDefinitionNew.isATimeLimitQuest();
    }

    private int bwl() {
        return (int)((double)this.gcc[0] * 3600.0 + (double)this.gcc[1] * 60.0 + (double)this.gcc[2]);
    }

    public boolean aaw(double d) {
        if (!this.Active) {
            return false;
        }
        if (this.gcg == 0.0) {
            this.gcg = this.StartTime + (double)this.bwl();
        }
        return this.aax(d);
    }

    private boolean aax(double d) {
        double d2 = this.gcg - d;
        int n = SFGameTime.getNumberOfHours(d2);
        int n2 = SFGameTime.getNumberOfMinutes(d2 -= (double)n * 3600.0);
        int n3 = (int)(d2 -= (double)n2 * 60.0);
        if (n == this.gbx && n2 == this.gby && n3 == this.gbz) {
            this.Active = false;
            return false;
        }
        if (n <= 0 && n2 <= 0 && n3 <= 0) {
            this.Active = false;
            return false;
        }
        this.gbx = n;
        this.gby = n2;
        this.gbz = n3;
        this.gcc[0] = this.gbx;
        this.gcc[1] = this.gby;
        this.gcc[2] = this.gbz;
        this.bwm();
        return true;
    }

    private void bwm() {
    }

    public void reset() {
        this.Name = null;
        this.ID = 0;
        this.gcc = null;
        this.gcb = null;
        this.gcd = false;
        this.Active = false;
        this.gca = null;
        this.gce = false;
        this.gcf = false;
        this.RestartIfFailed = false;
        this.StartTime = 0.0;
        this.gcg = 0.0;
        this.gbx = -2147483647;
        this.gby = -2147483647;
        this.gbz = -2147483647;
    }

    public boolean bwn() {
        return this.Name == null && this.ID == 0 && this.gcb == null && !this.gcd && this.gcc == null && this.StartTime == 0.0 && this.gcg == 0.0 && !this.Active && this.gca == null;
    }

    public boolean akc(int n) {
        return n == this.ID;
    }

    public boolean isActive() {
        return this.Active;
    }

    public int[] bwo() {
        return (int[])this.gcc.clone();
    }

    public int bwp() {
        return this.ID;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public boolean bwq() {
        return this.gce;
    }

    public void aer(boolean bl) {
        this.gce = bl;
    }

    public String getName() {
        return this.Name;
    }

    public boolean isHighscoreEnabled() {
        return this.gcd;
    }

    public boolean bwr() {
        return this.gcf;
    }

    public boolean bws() {
        return this.RestartIfFailed;
    }

    public int[] bwt() {
        return (int[])this.gcb.clone();
    }

    public void setStartTime(double d) {
        this.StartTime = d;
    }
}

