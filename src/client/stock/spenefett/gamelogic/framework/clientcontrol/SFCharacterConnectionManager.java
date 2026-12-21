// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;

public class SFCharacterConnectionManager {
    private static final boolean dci = true;
    private SFCharacterConnectionManager$States dcj = SFCharacterConnectionManager$States.INITIALIZING;

    public SFCharacterConnectionManager$States arn() {
        return this.dcj;
    }

    private void aaa(SFCharacterConnectionManager$States sFCharacterConnectionManager$States) {
        this.dcj = sFCharacterConnectionManager$States;
    }

    public boolean aro() {
        return this.dcj == SFCharacterConnectionManager$States.LOGGED_IN;
    }

    public boolean arp() {
        return this.dcj == SFCharacterConnectionManager$States.LOGGED_OUT;
    }

    public boolean arq() {
        return this.dcj == SFCharacterConnectionManager$States.LOGGING_IN;
    }

    public boolean arr() {
        return this.dcj == SFCharacterConnectionManager$States.LOGGING_OUT;
    }

    public void ars() {
        this.aaa(SFCharacterConnectionManager$States.LOGGED_OUT);
    }

    public void art() {
        this.aaa(SFCharacterConnectionManager$States.LOGGED_IN);
    }

    public void aru() {
        this.aaa(SFCharacterConnectionManager$States.LOGGING_IN);
    }

    public void arv() {
        this.aaa(SFCharacterConnectionManager$States.LOGGING_OUT);
    }

    public boolean arw() {
        return this.dcj == SFCharacterConnectionManager$States.INITIALIZING;
    }
}

