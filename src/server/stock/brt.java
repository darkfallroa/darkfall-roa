// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class brt
extends ezp {
    public brt(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, jei jei2, hbe hbe2) {
        super(sFPlayerAccessLevelType, n2, string, bl2, jei2, jei.class, hbe2);
    }

    @Override
    protected Object ep(String string) {
        return jei.po(string);
    }

    @Override
    public final hbe A(Object object) {
        assert (object instanceof jei);
        jei jei2 = (jei)object;
        return new lns(jei2.x + "," + jei2.y + "," + jei2.z + "," + jei2.jxk);
    }

    @Override
    protected enm VJ() {
        return new bhw();
    }

    @Override
    protected Object B(Object object) {
        return new jei((jei)object);
    }

    @Override
    protected boolean VK() {
        return true;
    }

    @Override
    protected Object d(Object object, Object object2) {
        jei jei2 = (jei)object;
        assert (jei2.isNormalized());
        jei jei3 = (jei)object2;
        assert (jei3.isNormalized());
        jei jei4 = new jei(jei2.x + jei3.x, jei2.y + jei3.y, jei2.z + jei3.z, jei2.jxk + jei3.jxk);
        jei4.normalize();
        return jei4;
    }

    @Override
    protected boolean VL() {
        return true;
    }

    @Override
    protected Object a(Object object, Object object2, float f2) {
        return this.a((jei)object, (jei)object2, f2);
    }

    private jei a(jei jei2, jei jei3, float f2) {
        jei jei4 = new jei();
        jei4.c(jei2, jei3, f2);
        assert (jei4.isNormalized());
        return jei4;
    }
}

