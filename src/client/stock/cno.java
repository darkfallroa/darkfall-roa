// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cno
extends col {
    private boolean qfv = false;

    public boolean gnb() {
        return this.qfv;
    }

    public void anq(boolean bl) {
        this.qfv = bl;
    }

    public boolean equals(Object object) {
        cno cno2;
        return object instanceof cno && this.qjv == (cno2 = (cno)object).gpy() && this.qfv == cno2.gnb();
    }

    @Override
    public boolean aaa(cnx cnx2) {
        if (this.qjv) {
            return this.qfv != cnx2.goz();
        }
        return this.qfv == cnx2.goz();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFJumpSkillRequirement: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" JumpSkillTriggered=");
        stringBuilder.append(this.qfv);
        return stringBuilder.toString();
    }

    @Override
    protected void aaa(col col2) {
        super.aaa(col2);
        cno cno2 = (cno)col2;
        cno2.anq(this.qfv);
    }
}

