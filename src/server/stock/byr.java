// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse$Result;
import spenefett.util.SFGUID;

public class byr
extends kze {
    private int dpO;

    public byr() {
        super(2841);
    }

    public static byr a(sf sf2, SFGUID sFGUID, SFMessageInputBindResponse$Result sFMessageInputBindResponse$Result) {
        assert (sFMessageInputBindResponse$Result != null);
        byr byr2 = (byr)sf2.bR(2841);
        byr2.vj = sFGUID;
        byr2.a(sFMessageInputBindResponse$Result);
        return byr2;
    }

    public void a(SFMessageInputBindResponse$Result sFMessageInputBindResponse$Result) {
        this.dpO = sFMessageInputBindResponse$Result.ordinal();
    }

    public SFMessageInputBindResponse$Result ZB() {
        return (SFMessageInputBindResponse$Result)((Object)SFMessageInputBindResponse$Result.ListOfValue.get(this.dpO));
    }
}

