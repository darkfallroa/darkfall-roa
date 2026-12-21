// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class mct
extends ib
implements hbm {
    private int bu = -1;
    private int bwE = 0;
    private int efk = 0;
    private int kS = 0;
    private boolean etX = false;

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFPlayerAccessLevelType cwO() {
        return SFPlayerAccessLevelType.getAccessLevelType(this.bwE);
    }

    public void e(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.bwE = sFPlayerAccessLevelType.ordinal();
    }

    public int hb() {
        return this.efk;
    }

    public void MI(int n2) {
        this.efk = n2;
    }

    public int getAlignment() {
        return this.kS;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public boolean gZ() {
        return this.etX;
    }

    public void qb(boolean bl2) {
        this.etX = bl2;
    }

    mct() {
        super(23305);
    }
}

