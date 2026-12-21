// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jkk
implements ndf {
    final /* synthetic */ SFManagerForCharacter aury;

    public jkk(SFManagerForCharacter sFManagerForCharacter) {
        this.aury = sFManagerForCharacter;
    }

    public void aaa(fpo fpo2) {
        if (fpo2.lcs()) {
            SFGUID sFGUID;
            String[] stringArray = new String[]{nfb.brpr.fjh(), nfb.brps.fjh()};
            this.aury.aupg = sFGUID = this.aury.oeq().bcao.lwl();
            bpy bpy2 = new bpy(sFGUID, this.aury.auqq.bcal.ryj() + 60.0, nfb.brpp.fjh() + "::" + nfb.brpq.fjh(), stringArray);
            ffc ffc2 = (ffc)this.aury.auoe.btqa.atl(18179);
            ffc2.blt(1);
            ffc2.aal(this.aury.auqq.bcan);
            ffc2.bfa(net.nlu);
            ffc2.ahcr = bpy2;
            this.aury.auoe.btqb.aah(ffc2);
        } else {
            ffb ffb2 = (ffb)this.aury.chs(18182);
            ffb2.aal(this.aury.aupg);
            ffb2.bfa(net.nlu);
            this.aury.abz(ffb2);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpo)object);
    }
}

