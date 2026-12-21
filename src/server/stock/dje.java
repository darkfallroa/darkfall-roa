// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dje
extends evf {
    private SFVector3 esF = null;

    public SFVector3 aql() {
        return this.esF;
    }

    public void ax(SFVector3 sFVector3) {
        this.esF = sFVector3;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        dje dje2 = (dje)kor2;
        dje2.ax(this.esF.createCopy());
    }

    @Override
    protected void Ne() {
        this.HM.bWI().iH().jg();
        this.HM.bWI().atF().jg();
    }
}

