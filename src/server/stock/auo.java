// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.util.SFGameTime$DayPeriods;

public class auo {
    private boolean[] bit = new boolean[SFGameTime$DayPeriods.Values.size()];
    private boolean biu;
    private int kS;
    private boolean biv;
    private boolean biw;
    private boolean bix;
    private SFAIConstants$SFAIMonsterFOV biy = SFAIConstants$SFAIMonsterFOV.FOV180;
    private float biz = 30.0f;
    private Set biA;
    private String biB;
    private boolean biC;
    private SFAIMonsterInfo$SpecialTypes biD = SFAIMonsterInfo$SpecialTypes.NONE;
    private SFAIConstants$SFAIVisionType biE = SFAIConstants$SFAIVisionType.DEFAULT;

    public SFGameTime$DayPeriods[] EE() {
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < this.bit.length; ++i2) {
            if (this.bit[i2]) continue;
            arrayList.add(SFGameTime$DayPeriods.Values.get(i2));
        }
        return arrayList.toArray(new SFGameTime$DayPeriods[arrayList.size()]);
    }

    public int getAlignment() {
        return this.kS;
    }

    public SFAIConstants$SFAIMonsterFOV EF() {
        return this.biy;
    }

    public float EG() {
        return this.biz;
    }

    public Set EH() {
        return this.biA;
    }

    public String EI() {
        return this.biB;
    }

    public SFAIMonsterInfo$SpecialTypes EJ() {
        return this.biD;
    }

    public SFAIConstants$SFAIVisionType EK() {
        return this.biE;
    }

    public boolean b(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
        return !this.bit[SFGameTime$DayPeriods.getOrdinal(sFGameTime$DayPeriods)];
    }

    public boolean EL() {
        return this.biu;
    }

    public boolean EM() {
        return this.biw;
    }

    public boolean EN() {
        return this.bix;
    }

    public boolean EO() {
        return this.biv;
    }

    public boolean EP() {
        return this.biC;
    }

    public boolean isValid() {
        return this.biA != null;
    }

    public void a(SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray) {
        this.bit = new boolean[SFGameTime$DayPeriods.Values.size()];
        Arrays.fill(this.bit, true);
        for (SFGameTime$DayPeriods sFGameTime$DayPeriods : sFGameTime$DayPeriodsArray) {
            if (sFGameTime$DayPeriods == null) continue;
            this.bit[SFGameTime$DayPeriods.getOrdinal((SFGameTime$DayPeriods)sFGameTime$DayPeriods)] = false;
        }
    }

    public void bI(boolean bl2) {
        this.biu = bl2;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public void bJ(boolean bl2) {
        this.biv = bl2;
    }

    public void bK(boolean bl2) {
        this.bix = bl2;
    }

    public void bL(boolean bl2) {
        this.biw = bl2;
    }

    public void a(SFAIConstants$SFAIMonsterFOV sFAIConstants$SFAIMonsterFOV) {
        this.biy = sFAIConstants$SFAIMonsterFOV;
    }

    public void bE(float f2) {
        this.biz = f2;
    }

    public void h(Set set) {
        this.biA = set;
    }

    public void cK(String string) {
        this.biB = string;
    }

    public void bM(boolean bl2) {
        this.biC = bl2;
    }

    public void a(SFAIMonsterInfo$SpecialTypes sFAIMonsterInfo$SpecialTypes) {
        this.biD = sFAIMonsterInfo$SpecialTypes;
    }

    public void a(SFAIConstants$SFAIVisionType sFAIConstants$SFAIVisionType) {
        this.biE = sFAIConstants$SFAIVisionType;
    }
}

