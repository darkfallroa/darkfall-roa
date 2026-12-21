// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class gei
implements hcz {
    final /* synthetic */ aks hgl;

    gei(aks aks2) {
        this.hgl = aks2;
    }

    @Override
    public final void w() {
        double d2 = aks.a(this.hgl).atZ() * 4.0;
        boolean bl2 = false;
        if (d2 > 1.0) {
            aks.a(this.hgl).reset();
            d2 = 1.0;
            bl2 = true;
        }
        aks.b(this.hgl).b(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d2));
        if (bl2) {
            aks.c(this.hgl);
        }
    }
}

