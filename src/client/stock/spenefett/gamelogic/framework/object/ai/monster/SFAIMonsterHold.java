// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonsterHold$Tick;

public final class SFAIMonsterHold {
    public static final double cmhy = 3.0;
    public static final double cmhz = 3.0;
    public static final double cmia = 2.0;
    public static final float cmib = 0.4f;
    public static final double cmic = 0.75;
    public static final double cmid = 1.5;
    public static final double cmie = 2.5;
    public static final double cmif = 3.0;
    private double cmig = 0.0;
    private double cmih = 0.0;
    private double cmii = 0.0;
    private double cmij = 0.0;
    private double cmik = Double.NEGATIVE_INFINITY;

    public boolean alz(double d) {
        return this.cmig > 0.0 && d < this.cmig;
    }

    public boolean woi() {
        return this.cmig > 0.0 || this.cmii > 0.0;
    }

    public boolean ama(double d) {
        return this.cmii > 0.0 || d - this.cmik <= 0.75;
    }

    public boolean amb(double d) {
        if (d < this.cmih || !this.ama(d)) {
            return false;
        }
        this.cmii = 0.0;
        this.cmik = Double.NEGATIVE_INFINITY;
        this.cmig = d + 3.0;
        this.cmih = this.cmig + 3.0;
        return true;
    }

    public SFAIMonsterHold$Tick aaa(double d, BooleanSupplier booleanSupplier, boolean bl, DoubleSupplier doubleSupplier) {
        if (this.cmig > 0.0) {
            if (d < this.cmig) {
                return SFAIMonsterHold$Tick.HOLD_STUN;
            }
            this.cmig = 0.0;
            this.cmij = d + 3.0;
            return SFAIMonsterHold$Tick.STUN_ENDED;
        }
        if (this.cmii > 0.0) {
            if (d < this.cmii && bl) {
                return SFAIMonsterHold$Tick.HOLD_GUARD;
            }
            this.cmii = 0.0;
            this.cmik = d;
            this.cmij = d + 3.0;
            return SFAIMonsterHold$Tick.GUARD_LOWERED;
        }
        if (d < this.cmij) {
            return SFAIMonsterHold$Tick.FREE;
        }
        this.cmij = d + 2.0;
        if (doubleSupplier.getAsDouble() >= (double)0.4f || !booleanSupplier.getAsBoolean()) {
            return SFAIMonsterHold$Tick.FREE;
        }
        this.cmii = d + 1.5 + doubleSupplier.getAsDouble() * 1.0;
        return SFAIMonsterHold$Tick.GUARD_RAISED;
    }
}

