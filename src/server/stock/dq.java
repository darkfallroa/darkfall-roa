// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class dq {
    public final hbw fX;
    public final SFChatFilterPropertyID fY;
    public final SFChatFilterPropertyType fZ;
    public final boolean ga;
    public final boolean gb;
    public Object gc;

    public dq(hbw hbw2, SFChatFilterPropertyID sFChatFilterPropertyID, SFChatFilterPropertyType sFChatFilterPropertyType, boolean bl2, boolean bl3, Object object) {
        this.fX = hbw2;
        this.fY = sFChatFilterPropertyID;
        this.fZ = sFChatFilterPropertyType;
        this.ga = bl2;
        this.gb = bl3;
        this.gc = object;
        assert (this.fZ != null);
        if (this.gc != null) {
            switch (this.fZ) {
                case Boolean: {
                    assert (this.gc instanceof Boolean);
                    break;
                }
                case Integer: {
                    assert (this.gc instanceof Integer);
                    break;
                }
                case String: 
                case StringSet: {
                    assert (this.gc instanceof String);
                    break;
                }
            }
        }
    }
}

