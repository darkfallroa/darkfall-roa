// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.controller;

import java.util.Arrays;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.util.SFGUID;

public class SFAICombatController$SFAIAttackInfo {
    public SFActiveSkill[] ijq;
    public SFActiveSkill[] ijr;
    public SFActiveSkill ijs;
    public SFActiveSkill[] ijt;
    public SFActiveSkill[] iju;
    public SFGUID ijv;
    public SFGUID ijw;
    public SFActiveSkill[] ijx;
    public SFActiveSkill ijy;
    public SFActiveSkill ijz;
    public SFActiveSkill ika;
    public SFAICombatController$SFAIAttackInfo$AttackInfoType ikb;
    public SFGUID ikc;
    public float ikd;

    public void cww() {
        if (this.ijq != null) {
            Arrays.fill(this.ijq, null);
            this.ijq = null;
        }
        if (this.ijr != null) {
            Arrays.fill(this.ijr, null);
            this.ijr = null;
        }
        if (this.ijt != null) {
            Arrays.fill(this.ijt, null);
            this.ijt = null;
        }
        if (this.iju != null) {
            Arrays.fill(this.iju, null);
            this.iju = null;
        }
        if (this.ijx != null) {
            Arrays.fill(this.ijx, null);
            this.ijx = null;
        }
        this.ijs = null;
        this.ijv = null;
        this.ijw = null;
        this.ijy = null;
        this.ijz = null;
        this.ika = null;
        this.ikc = null;
    }
}

