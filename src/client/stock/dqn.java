// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dqn {
    private dqd yvf = null;
    private float yvg = 0.0f;
    private static final float yvh = 100.0f;
    private static final float yvi = 0.1f;

    public dqn(dqd dqd2) {
        assert (dqd2 != null);
        this.yvf = dqd2;
        this.yvg = (float)Math.random() * 100.0f;
        if (this.yvg >= 100.0f) {
            this.yvg = 99.0f;
        }
    }

    public void aaa(fdn fdn2) {
        if (fdn2.agtl > 0) {
            this.cdg(fdn2.agtl);
        } else assert (false);
    }

    private void cdg(int n) {
        if (this.yvf.dxv().dxf() == null || this.yvf.getMessageDelegator() == null || this.yvf.gbc() == null) {
            return;
        }
        this.yvg += 0.1f;
        if (this.yvg >= 100.0f) {
            ewf ewf2 = (ewf)this.yvf.getMessageDelegator().aap(18731, this.yvf.dxv().getGUID(), this.yvf.dxv().dxf());
            ewf2.lms = this.yvf.dxv().getGUID();
            ewf2.gjm = (int)this.yvg;
            ewf2.vkw = this.yvf.gbc().getResourceType();
            this.yvf.getMessageDelegator().abd(ewf2);
            this.yvg = 0.0f;
        }
    }
}

