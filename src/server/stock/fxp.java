// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fxp
extends fgx {
    private SFVector3 esF = null;

    public SFVector3 aql() {
        return this.esF;
    }

    public void ax(SFVector3 sFVector3) {
        this.esF = sFVector3;
    }

    @Override
    public String aYo() {
        return "SFJumpSkill";
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        fxp fxp2 = (fxp)kor2;
        fxp2.ax(this.esF.createCopy());
    }

    @Override
    protected void Ne() {
        this.HM.bWI().iH().jg();
        this.aOK();
    }
}

