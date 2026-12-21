// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dto
extends ieo {
    private String Name = "";
    private int Size;
    private int erc;
    private boolean erd;

    public dto(how how2, String string) {
        super(how2, string, 1, 2, 0);
    }

    public final void setName(String string) {
        assert ((this.bCi() & 1) != 0);
        assert (string.length() > 0);
        if (this.Name.equals(string)) {
            return;
        }
        this.Name = string;
    }

    public final void setSize(int n2) {
        assert ((this.bCi() & 1) != 0);
        if (this.Size == n2) {
            return;
        }
        this.Size = n2;
    }

    public final void oO(int n2) {
        assert ((this.bCi() & 1) != 0);
        if (this.erc == n2) {
            return;
        }
        this.erc = n2;
    }

    public final void setItalic(boolean bl2) {
        assert ((this.bCi() & 1) != 0);
        if (this.erd == bl2) {
            return;
        }
        this.erd = bl2;
    }

    @Override
    protected void uq() {
        assert (this.Name.length() > 0);
        ieg ieg2 = (ieg)this.BO(261);
        int n2 = this.bCi();
        if ((n2 & 1) != 0) {
            ieg2.ey(true);
        }
        ieg2.BM(n2);
        if ((n2 & 1) != 0) {
            ieg2.setTheFont(this.Name);
            ieg2.setFontSize(this.Size);
            ieg2.setFontWeight(this.erc);
            ieg2.setItalic(this.erd);
            ieg2.setFontPitch(0);
        }
        this.c(ieg2);
    }

    @Override
    protected void a(ny ny2, cld cld2) {
        ieg ieg2;
        if (cld2 instanceof ieg && ((ieg2 = (ieg)cld2).bCc() & 1) != 0) {
            switch (ny2.getResult()) {
                case 0: {
                    this.bCj();
                    return;
                }
            }
        }
        super.a(ny2, cld2);
    }
}

