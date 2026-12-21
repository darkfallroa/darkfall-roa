// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class ivo
extends ieo {
    private String TextureName;
    private SFPoint jja;
    private SFPoint anf;
    private boolean pb = true;
    private boolean anc = true;

    public ivo(how how2, String string) {
        super(how2, string, 1, 64, 0);
    }

    public final void setName(String string) {
        assert (this.bKK());
        assert (string.length() > 0);
        if (this.TextureName.equals(string)) {
            return;
        }
        this.TextureName = string;
        this.BP(8);
    }

    public final void G(SFPoint sFPoint) {
        assert (this.bKK());
        if (this.jja.equals(sFPoint)) {
            return;
        }
        this.jja = sFPoint;
        this.BP(2);
    }

    public final void H(SFPoint sFPoint) {
        if (this.anf.equals(sFPoint)) {
            return;
        }
        this.anf = sFPoint;
        this.BP(4);
    }

    public final void mv(boolean bl2) {
        if (this.pb == bl2) {
            return;
        }
        this.pb = bl2;
        this.BP(32);
    }

    public final void aK(boolean bl2) {
        if (this.anc == bl2) {
            return;
        }
        this.anc = bl2;
        this.BP(16);
    }

    @Override
    protected void uq() {
        assert (this.TextureName.length() > 0);
        jk jk2 = (jk)this.BO(263);
        int n2 = this.bCi();
        if ((n2 & 1) != 0) {
            jk2.ey(true);
        }
        jk2.Type = n2;
        if ((n2 & 1) != 0) {
            jk2.ey(true);
        }
        if ((n2 & 5) != 0) {
            jk2.oZ = this.anf.X;
            jk2.pa = this.anf.Y;
        }
        if ((n2 & 0x21) != 0) {
            jk2.pb = this.pb;
        }
        if ((n2 & 3) != 0) {
            jk2.oX = this.jja.X;
            jk2.oY = this.jja.Y;
        }
        if ((n2 & 9) != 0) {
            jk2.TextureName = this.TextureName;
        }
        if ((n2 & 0x11) != 0) {
            jk2.Visible = this.anc;
        }
        this.c(jk2);
    }

    @Override
    protected void a(ny ny2, cld cld2) {
        if (cld2 instanceof jk) {
            jk jk2 = (jk)cld2;
            if ((jk2.Type & 1) != 0) {
                switch (ny2.getResult()) {
                    case 0: {
                        this.bCj();
                        return;
                    }
                    case -1: {
                        if (jk2.TextureName.equals(this.aHz.itI)) {
                            return;
                        }
                        this.TextureName = this.aHz.itI;
                        this.bCk();
                        return;
                    }
                }
            }
        }
        super.a(ny2, cld2);
    }

    private boolean bKK() {
        return (this.bCi() & 1) != 0;
    }
}

