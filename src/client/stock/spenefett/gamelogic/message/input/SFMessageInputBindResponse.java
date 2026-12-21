// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.input;

import spenefett.gamelogic.message.input.SFMessageInputBindResponse$Result;
import spenefett.util.SFGUID;

public class SFMessageInputBindResponse
extends fsn {
    private int aide;

    public SFMessageInputBindResponse() {
        super(2841);
    }

    public static SFMessageInputBindResponse aaa(ndj ndj2, SFGUID sFGUID, SFMessageInputBindResponse$Result sFMessageInputBindResponse$Result) {
        assert (sFMessageInputBindResponse$Result != null);
        SFMessageInputBindResponse sFMessageInputBindResponse = (SFMessageInputBindResponse)ndj2.atl(2841);
        sFMessageInputBindResponse.ssa = sFGUID;
        sFMessageInputBindResponse.aaa(sFMessageInputBindResponse$Result);
        return sFMessageInputBindResponse;
    }

    public void aaa(SFMessageInputBindResponse$Result sFMessageInputBindResponse$Result) {
        this.aide = sFMessageInputBindResponse$Result.ordinal();
    }

    public SFMessageInputBindResponse$Result ldw() {
        return (SFMessageInputBindResponse$Result)((Object)SFMessageInputBindResponse$Result.ListOfValue.get(this.aide));
    }
}

