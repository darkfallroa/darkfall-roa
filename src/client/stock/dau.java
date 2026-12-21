// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class dau
extends dav {
    public dau(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, ngj ngj2, int n2, int n3, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, ngj.class, ngj2, new ngj(n2), new ngj(n3), nlg2);
    }

    @Override
    protected Object app(String string) {
        try {
            int n = Integer.parseInt(string);
            return new ngj(n);
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof ngj);
        return new nly(Integer.toString(((ngj)object).sfm()));
    }

    @Override
    protected asq hzv() {
        return new asn();
    }

    @Override
    protected Object aas(Object object) {
        assert (object instanceof ngj);
        return new ngj(((ngj)object).sfm());
    }
}

