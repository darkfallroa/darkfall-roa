// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class ktx
extends esw {
    public static final int kKG = 0;
    public static final int kKH = 1;
    public static final int kKI = 2;
    private SFGUID csy = null;
    private SFGUID iHV = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public abstract boolean xd();

    public abstract boolean xe();

    public abstract int Du();

    public SFGUID Mh() {
        return this.csy;
    }

    public void cP(SFGUID sFGUID) {
        this.csy = sFGUID;
    }

    public SFGUID bAt() {
        return this.iHV;
    }

    public void jA(SFGUID sFGUID) {
        this.iHV = sFGUID;
    }
}

