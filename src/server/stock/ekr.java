// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFMessageGuiPersist$DIRECTION;
import spenefett.util.SFGUID;

public class ekr
extends fhu {
    public SFMessageGuiPersist$DIRECTION fqv;

    public static ekr a(sf sf2, SFGUID sFGUID, SFGUID sFGUID2, SFMessageGuiPersist$DIRECTION sFMessageGuiPersist$DIRECTION) {
        ekr ekr2 = (ekr)sf2.bR(2573);
        ekr2.gO = sFGUID;
        ekr2.vj = sFGUID2;
        ekr2.fqv = sFMessageGuiPersist$DIRECTION;
        return ekr2;
    }

    public ekr() {
        super(2573);
    }
}

