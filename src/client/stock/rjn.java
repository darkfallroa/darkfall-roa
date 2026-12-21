// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class rjn
implements rix {
    rjn() {
    }

    public int aao(cem cem2) {
        return cem2.frw() instanceof cdi ? ((cdi)cem2.frw()).getResourceType() : 0;
    }

    public int aap(cem cem2) {
        return ((cdi)cem2.frw()).byd();
    }

    public List aaq(cem cem2) {
        cdi cdi2 = (cdi)cem2.frw();
        return cdi2.fnx() && cem2.frx() ? cem2.frv() : null;
    }

    public String aar(cem cem2) {
        agi agi2 = ((cdi)cem2.frw()).adl(3079);
        return agi2 != null ? agi2.aqc() : null;
    }

    @Override
    public /* synthetic */ String aff(Object object) {
        return this.aar((cem)object);
    }

    @Override
    public /* synthetic */ List afe(Object object) {
        return this.aaq((cem)object);
    }

    @Override
    public /* synthetic */ int afd(Object object) {
        return this.aap((cem)object);
    }

    @Override
    public /* synthetic */ int afc(Object object) {
        return this.aao((cem)object);
    }
}

