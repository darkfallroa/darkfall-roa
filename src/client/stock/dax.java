// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;

public class dax
extends dao {
    public dax(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, null, njr.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            throw new NumberFormatException(string);
        }
        return new njr(sFGUID);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof njr);
        njr njr2 = (njr)object;
        return new nly(njr2.getNodeID() + "," + njr2.getObjectSpaceGUID() + "," + njr2.getObjectGUID());
    }

    @Override
    protected asq hzv() {
        return null;
    }

    @Override
    protected Object aas(Object object) {
        return new njr((njr)object);
    }
}

