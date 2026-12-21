// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cgi
extends all {
    public int SkillType = 0;
    public int[] dCQ = null;

    public cgi() {
        super(31);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        cgi cgi2 = (cgi)enm2;
        cgi2.SkillType = this.SkillType;
        if (this.dCQ != null) {
            int[] nArray = new int[this.dCQ.length];
            System.arraycopy(this.dCQ, 0, nArray, 0, this.dCQ.length);
            cgi2.dCQ = nArray;
        }
    }
}

