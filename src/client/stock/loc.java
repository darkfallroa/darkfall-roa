// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class loc {
    public boolean[] qjl = new boolean[6];
    public SFVector3 Rotation = new SFVector3();
    public int beal = 1;
    public int beam = 0;
    public int bean = 1;
    public int beao = 0;
    public boolean beap = false;
    public boolean beaq = false;
    public boolean bear = false;
    public boolean beas = false;
    public boolean beat = false;
    public boolean beau = false;
    public boolean beav = false;
    public boolean beaw = false;
    public boolean bdxl = false;
    public boolean beax = false;
    private SFGamelogicActionHandler pcz = null;
    public lnn beay = null;
    public loe beaz = null;
    public static volatile boolean cxfl = true;
    public boolean cxfm = false;
    private int cxfn = -1;

    public loc(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.pcz = sFGamelogicActionHandler;
        this.beay = new lnn(this.pcz);
        this.beaz = new loe(this.pcz);
    }

    public boolean qjc() {
        int n = 0;
        n = this.beau ? 6 : 4;
        for (int i = 0; i < n; ++i) {
            if (!this.qjl[i]) continue;
            return true;
        }
        return false;
    }

    public boolean qjd() {
        return this.beav != this.beaw;
    }

    public void aad(int n, double d) {
        if (n != 4) {
            this.cxfn = n;
        }
        if (n == 4) {
            if (this.pcz.qis().qje().haf().jbw()) {
                this.beay.ahx(d);
            }
        } else if (SFSkillConstants.aaa(this.qjl, n) && this.pcz.qis().qje().haf().aad(SFSkillExtension$ExtensionType.SIDE_STEP)) {
            if (this.cxfm) {
                this.beaz.aar(n, d);
            } else if (cxfl) {
                this.beaz.aad(n, d);
            }
        }
    }

    public void aah(boolean bl, double d) {
        this.cxfm = bl;
        if (!bl) {
            return;
        }
        int n = this.yre();
        if (n < 0 || !SFSkillConstants.aaa(this.qjl, n)) {
            return;
        }
        if (this.pcz.qis().qje().haf().aad(SFSkillExtension$ExtensionType.SIDE_STEP)) {
            this.beaz.aar(n, d);
        }
    }

    private int yre() {
        if (this.cxfn >= 0 && this.qjl[this.cxfn]) {
            return this.cxfn;
        }
        int[] nArray = new int[]{0, 1, 2, 3};
        for (int i = 0; i < nArray.length; ++i) {
            if (!this.qjl[nArray[i]]) continue;
            return nArray[i];
        }
        return -1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMovementStateInfo:");
        stringBuilder.append(" [");
        if (this.qjl[0]) {
            stringBuilder.append(" Forward");
        }
        if (this.qjl[1]) {
            stringBuilder.append(" Backward");
        }
        if (this.qjl[2]) {
            stringBuilder.append(" Left");
        }
        if (this.qjl[3]) {
            stringBuilder.append(" Right");
        }
        stringBuilder.append(" ]");
        stringBuilder.append(" NewMovementSkill='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.beam));
        stringBuilder.append("' OldMovementSkill='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.beao));
        stringBuilder.append("'");
        stringBuilder.append(" PlayerWasMoving=");
        stringBuilder.append(this.beax);
        return stringBuilder.toString();
    }

    private String dkq(int n) {
        switch (this.beal) {
            case 1: {
                return "Idle";
            }
            case 2: {
                return "Slow";
            }
            case 3: {
                return "Normal";
            }
            case 4: {
                return "Fast";
            }
        }
        nhv.aav(5, "SFMovementStateInfo", "getMovementStateName() MovementState is invalid: " + n);
        return "Unknown";
    }
}

