// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class daw
extends dao {
    public daw(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, nir nir2, nlg nlg2) {
        super(sFPlayerAccessLevelType, n, string, bl, nir2, nir.class, nlg2);
    }

    @Override
    protected Object app(String string) {
        return nir.brw(string);
    }

    @Override
    public final nlg aar(Object object) {
        assert (object instanceof nir);
        nir nir2 = (nir)object;
        return new nly(nir2.x + "," + nir2.y + "," + nir2.z + "," + nir2.btms);
    }

    @Override
    protected asq hzv() {
        return new ass();
    }

    @Override
    protected Object aas(Object object) {
        return new nir((nir)object);
    }

    @Override
    protected boolean hzw() {
        return true;
    }

    @Override
    protected Object aad(Object object, Object object2) {
        nir nir2 = (nir)object;
        assert (nir2.isNormalized());
        nir nir3 = (nir)object2;
        assert (nir3.isNormalized());
        nir nir4 = new nir(nir2.x + nir3.x, nir2.y + nir3.y, nir2.z + nir3.z, nir2.btms + nir3.btms);
        nir4.normalize();
        return nir4;
    }

    @Override
    protected boolean hzx() {
        return true;
    }

    @Override
    protected Object aac(Object object, Object object2, float f) {
        return this.aaa((nir)object, (nir)object2, f);
    }

    private nir aaa(nir nir2, nir nir3, float f) {
        nir nir4 = new nir();
        nir4.aac(nir2, nir3, f);
        assert (nir4.isNormalized());
        return nir4;
    }
}

