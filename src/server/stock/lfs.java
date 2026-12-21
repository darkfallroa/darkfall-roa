// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfs
extends alc {
    public final hje kXN;
    private final att aEX;
    private final bwy kXO;
    private final bcs aK;
    private final lzk kXP = new lzk(64, 64, "gui/mapindicator/mm_marker_teleportation_pad.dds");

    public lfs(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hje hje2, bwy bwy2) {
        super(bcs2, string, sFPoint, aur.gb((int)hje2.ResourceType).kS().ang);
        this.kXN = hje2;
        this.kXO = bwy2;
        this.aK = bcs2;
        aur aur2 = aur.gb(hje2.ResourceType);
        this.aEX = new att((hnf)bcs2, "Exit Point " + this.kXN.fG, SFPoint.ZERO, this.kXP.ang, this.kXP);
        this.c(this.aEX);
    }

    @Override
    public void cK() {
        ArrayList arrayList = kvs.cgy();
        arrayList.add(new az(this.aK.kEC, this.kXN.fG));
        arrayList.add(new az(this.aK.dED, hip.ce(this.kXN.Position)));
        aur aur2 = aur.gb(this.kXN.ResourceType);
        this.aK.a(aur2.kS(), arrayList, null);
    }

    @Override
    public void G() {
        if (!this.isInitialized()) {
            return;
        }
        if (this.fvt.btn()) {
            this.kXO.a(this.kXN);
        }
    }
}

