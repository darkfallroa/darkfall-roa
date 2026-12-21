// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;

public class cun
extends cgf {
    private final cuv rol;
    private SFGUID rom = null;

    public cun(cuv cuv2) {
        this.rol = cuv2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hfe();
    }

    public void gpw() {
        if (this.rom != null) {
            this.hfe();
        }
    }

    public void aac(afs afs2) {
        if (afs2.aoa() && this.rom == null) {
            this.bjs(SFSpecialEffectConstants.yha);
        } else if (!afs2.aoa() && this.rom != null) {
            this.hfe();
        }
    }

    private void bjs(int n) {
        assert (this.rom == null);
        if (this.rol.gdz() == null) {
            return;
        }
        this.rom = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.rom;
        gsk2.TargetObjectGUID = this.rol.gdz().getGUID();
        gsk2.TargetPosition = this.rol.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }

    private void hfe() {
        if (this.rom == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.rom;
        this.MessageDelegator.abd(gsm2);
        this.rom = null;
    }
}

