// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class heb
implements fem {
    final /* synthetic */ gus hVx;

    heb(gus gus2) {
        this.hVx = gus2;
    }

    @Override
    public String go(String string) {
        return string;
    }

    @Override
    public void anK() {
        double d2;
        String string = gus.a((gus)this.hVx).fxt.Dq();
        if (string.length() == 0) {
            gus.a((gus)this.hVx).fxt.id(true);
            return;
        }
        try {
            string = string.replaceAll(",", ".");
            d2 = gus.f(this.hVx) > 0 ? Double.parseDouble(string) : (double)Integer.parseInt(string);
        }
        catch (Exception exception) {
            gus.a((gus)this.hVx).fxt.id(true);
            return;
        }
        if (d2 < gus.c(this.hVx) || d2 > gus.d(this.hVx)) {
            gus.a((gus)this.hVx).fxt.id(true);
            return;
        }
        gus.a(this.hVx, d2);
        gus.a((gus)this.hVx).fxt.id(false);
    }

    @Override
    public void anL() {
    }
}

