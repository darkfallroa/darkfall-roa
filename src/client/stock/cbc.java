// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class cbc
extends cgf {
    public static final int oaf = 0;
    public static final int oag = 1;
    public static final int oah = 2;
    private SFGUID oai = null;
    private SFGUID oaj = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public abstract boolean fil();

    public abstract boolean fim();

    public abstract int fin();

    public SFGUID fio() {
        return this.oai;
    }

    public void arp(SFGUID sFGUID) {
        this.oai = sFGUID;
    }

    public SFGUID fip() {
        return this.oaj;
    }

    public void arq(SFGUID sFGUID) {
        this.oaj = sFGUID;
    }
}

