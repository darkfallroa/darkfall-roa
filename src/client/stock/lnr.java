// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class lnr
implements lmh {
    final /* synthetic */ lnp bdyt;

    lnr(lnp lnp2) {
        this.bdyt = lnp2;
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (bl) {
            cgf cgf2 = (cgf)((dxg)lnp.aaa(this.bdyt)).kbs().aad(net.bbr);
            if (cgf2 == null || !(cgf2 instanceof dpv)) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleAction() : Found no camera Object. Obj = " + String.valueOf(cgf2));
                return;
            }
            SFVector3 sFVector3 = ((dpv)cgf2).getPosition();
            this.bdyt.bes("say \".Camera Pos = " + String.valueOf(sFVector3) + ". Result also in console for Copy&Paste. \"");
            nhv.brk("\n CamPos = " + String.valueOf(sFVector3) + ",  For XML :  <SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/> \n");
        }
    }
}

