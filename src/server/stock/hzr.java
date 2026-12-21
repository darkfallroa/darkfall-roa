// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;

public class hzr {
    private static final boolean bX = true;
    private SFCharacterConnectionManager$States iHm = SFCharacterConnectionManager$States.INITIALIZING;

    public SFCharacterConnectionManager$States bzR() {
        return this.iHm;
    }

    private void a(SFCharacterConnectionManager$States sFCharacterConnectionManager$States) {
        this.iHm = sFCharacterConnectionManager$States;
    }

    public boolean bzS() {
        return this.iHm == SFCharacterConnectionManager$States.LOGGED_IN;
    }

    public boolean bzT() {
        return this.iHm == SFCharacterConnectionManager$States.LOGGED_OUT;
    }

    public boolean bzU() {
        return this.iHm == SFCharacterConnectionManager$States.LOGGING_IN;
    }

    public boolean bzV() {
        return this.iHm == SFCharacterConnectionManager$States.LOGGING_OUT;
    }

    public void bzW() {
        this.a(SFCharacterConnectionManager$States.LOGGED_OUT);
    }

    public void bzX() {
        this.a(SFCharacterConnectionManager$States.LOGGED_IN);
    }

    public void bzY() {
        this.a(SFCharacterConnectionManager$States.LOGGING_IN);
    }

    public void bzZ() {
        this.a(SFCharacterConnectionManager$States.LOGGING_OUT);
    }

    public boolean bAa() {
        return this.iHm == SFCharacterConnectionManager$States.INITIALIZING;
    }
}

