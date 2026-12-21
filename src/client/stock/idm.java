// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idm
implements ndn {
    final /* synthetic */ idl apta;

    idm(idl idl2) {
        this.apta = idl2;
    }

    @Override
    public final boolean lwu() {
        this.apta.apsn.observeEvent();
        return true;
    }
}

