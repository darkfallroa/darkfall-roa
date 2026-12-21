// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;

public class btx
extends ezp {
    public btx(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, null, ind.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            throw new NumberFormatException(string);
        }
        return new ind(sFGUID);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof ind);
        ind ind2 = (ind)object;
        return new lns(ind2.getNodeID() + "," + ind2.getObjectSpaceGUID() + "," + ind2.getObjectGUID());
    }

    @Override
    protected enm VJ() {
        return null;
    }

    @Override
    protected Object B(Object object) {
        return new ind((ind)object);
    }
}

