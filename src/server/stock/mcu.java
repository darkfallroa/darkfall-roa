// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class mcu
extends ib
implements hbm {
    private int bu = -1;
    private int bwE = 0;
    private int efk = 0;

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

    mcu() {
        super(23307);
    }
}

