// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class ble {
    public final bkw kub;
    public final SFChatFilterPropertyID kuc;
    public final SFChatFilterPropertyType kud;
    public final boolean kue;
    public final boolean kuf;
    public Object kug;

    public ble(bkw bkw2, SFChatFilterPropertyID sFChatFilterPropertyID, SFChatFilterPropertyType sFChatFilterPropertyType, boolean bl, boolean bl2, Object object) {
        this.kub = bkw2;
        this.kuc = sFChatFilterPropertyID;
        this.kud = sFChatFilterPropertyType;
        this.kue = bl;
        this.kuf = bl2;
        this.kug = object;
        assert (this.kud != null);
        if (this.kug != null) {
            switch (this.kud) {
                case Boolean: {
                    assert (this.kug instanceof Boolean);
                    break;
                }
                case Integer: {
                    assert (this.kug instanceof Integer);
                    break;
                }
                case String: 
                case StringSet: {
                    assert (this.kug instanceof String);
                    break;
                }
            }
        }
    }
}

