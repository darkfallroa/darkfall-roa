// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gwu
extends jt {
    private Enum hLE;

    public gwu(eox eox2) {
        this(eox2, ((Enum[])eox2.hNl.getEnumConstants())[0]);
    }

    public gwu(eox eox2, Enum enum_) {
        super(eox2);
        this.hLE = enum_;
    }

    public gwu(gwu gwu2) {
        this(gwu2.blh(), gwu2.hLE);
    }

    public final eox blh() {
        return (eox)this.bLE();
    }

    @Override
    protected final Enum gN() {
        return this.hLE;
    }

    @Override
    protected final void b(Enum enum_) {
        this.hLE = enum_;
    }
}

