// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyr
extends kay {
    public final hul assx;
    private final kvo assy;
    private final iyq assz;
    private final SFGuiDarkfall asta;
    private final nkh astb = new nkh(24, 24, "gui/mapindicator/mm_marker_teleportation_pad.dds");

    public iyr(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hul hul2, iyq iyq2) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(24, 24));
        this.assx = hul2;
        this.assz = iyq2;
        this.asta = sFGuiDarkfall;
        hry hry2 = hry.cxk(hul2.ResourceType);
        this.assy = new kvo((kbr)sFGuiDarkfall, "Exit Point " + this.assx.gql, SFPoint.ZERO, this.astb.btxx, this.astb);
        this.aal(this.assy);
    }

    @Override
    public void lzu() {
        ArrayList arrayList = ner.rzj();
        arrayList.add(new kdu(this.asta.axbn, this.assx.gql));
        arrayList.add(new kdu(this.asta.axba, SFDarkfallConfig.ajo(this.assx.Position)));
        hry hry2 = hry.cxk(this.assx.ResourceType);
        this.asta.aaa(hry2.fja(), arrayList, null);
    }

    @Override
    public void lyq() {
        if (!this.ouu()) {
            return;
        }
        if (this.axfv.paf()) {
            this.assz.aaa(this.assx);
        }
    }
}

