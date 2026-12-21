// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class ctq
extends cgf {
    protected cog rgz = null;
    protected dpv rha = null;
    protected boolean rhb = true;

    public final void aaa(cog cog2) {
        this.rgz = cog2;
    }

    public final boolean hcm() {
        return this.rhb;
    }

    public final void aop(boolean bl) {
        this.rhb = bl;
    }

    public abstract ctq hci();

    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        super.initialize();
        this.setActive(false);
        this.hcr();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.aaa((get)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aoq(boolean bl) {
    }

    private void aaa(get get2) {
        this.ajv();
        if (this.rha != null) {
            this.setActive(true);
        }
    }

    public void aab(afs afs2) {
    }

    public void aac(afu afu2, float f) {
    }

    public void aab(afx afx2, int n) {
    }

    public void gpv() {
    }

    public void abs(SFGUID sFGUID, int n) {
    }

    public void bij(int n) {
    }

    public void ajl(float f) {
    }

    public void bje(int n) {
    }

    public void bik(int n) {
    }

    public void anw(boolean bl) {
    }

    public void aaa(dmd dmd2, float f) {
    }

    public void aaa(dmd dmd2) {
    }

    protected final int hcn() {
        return this.rgz.gpr().hag().fgb().fmk().aak(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION);
    }

    protected final SFVector3 hco() {
        return this.rha.jht();
    }

    protected final nir hcp() {
        return this.rha.jhu();
    }

    private void ajv() {
        assert (this.rha == null);
        this.rha = (dpv)((dxg)this.MessageDelegator).kbs().aad(net.bbr);
        if (this.rha == null) {
            // empty if block
        }
    }

    protected final SFGUID hcq() {
        return net.CameraRelationGUID;
    }

    private void hcr() {
        assert (this.Initialized);
        assert (this.MessageDelegator != null);
        int n = 1;
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = n;
        gep2.aakf = net.bbr;
        this.MessageDelegator.abd(gep2);
    }
}

