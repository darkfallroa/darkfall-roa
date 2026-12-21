// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esx {
    private final Object fAm;
    private boolean isSelected;
    final /* synthetic */ con eIe;

    public esx(con con2, Object object) {
        this.eIe = con2;
        this.fAm = object;
        this.isSelected = true;
    }

    public void setSelected(boolean bl2) {
        this.isSelected = bl2;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        return this.fAm.toString();
    }

    public Object aIa() {
        return this.fAm;
    }

    static /* synthetic */ boolean a(esx esx2) {
        return esx2.isSelected;
    }
}

