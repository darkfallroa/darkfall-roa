// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class iof
implements fak {
    final /* synthetic */ icj jaq;

    iof(icj icj2) {
        this.jaq = icj2;
    }

    @Override
    public void a(cef cef2, boolean bl2) {
        if (bl2) {
            esw esw2 = (esw)((guv)icj.a(this.jaq)).bkz().br(bvd.cyr);
            if (esw2 == null || !(esw2 instanceof gqz)) {
                dkh.c(5, this.getClass().getSimpleName(), "handleAction() : Found no camera Object. Obj = " + esw2);
                return;
            }
            SFVector3 sFVector3 = ((gqz)esw2).getPosition();
            icj.a(this.jaq, "say \".Camera Pos = " + sFVector3 + ". Result also in console for Copy&Paste. \"");
            dkh.print("\n CamPos = " + sFVector3 + ",  For XML :  <SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/> \n");
        }
    }
}

