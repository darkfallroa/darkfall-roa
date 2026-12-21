// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController;
import spenefett.util.SFGUID;

public class dny {
    public loa[] exd;
    public loa[] exe;
    public loa exf;
    public loa[] exg;
    public loa[] exh;
    public SFGUID exi;
    public SFGUID exj;
    public loa[] exk;
    public loa exl;
    public loa exm;
    public loa exn;
    public SFAICombatController.SFAIAttackInfo.AttackInfoType exo;
    public SFGUID exp;
    public float exq;

    public void terminate() {
        if (this.exd != null) {
            Arrays.fill(this.exd, null);
            this.exd = null;
        }
        if (this.exe != null) {
            Arrays.fill(this.exe, null);
            this.exe = null;
        }
        if (this.exg != null) {
            Arrays.fill(this.exg, null);
            this.exg = null;
        }
        if (this.exh != null) {
            Arrays.fill(this.exh, null);
            this.exh = null;
        }
        if (this.exk != null) {
            Arrays.fill(this.exk, null);
            this.exk = null;
        }
        this.exf = null;
        this.exi = null;
        this.exj = null;
        this.exl = null;
        this.exm = null;
        this.exn = null;
        this.exp = null;
    }
}

