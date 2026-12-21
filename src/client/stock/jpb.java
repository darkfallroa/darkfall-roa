// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;

public class jpb {
    public static final nhw avgv = hhq.akxy;
    final njj avgw;
    final nfo avgx = new nfo();
    final hou avgy = new hou();
    final Map avgz = new HashMap();
    private final ndf avha = new jpc(this);
    private final ndf avhb = new jpd(this);

    static void aaa(huc huc2, SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage) {
        String string = sFGuiMarkerRequestMessage.ahxs.fjh();
        if (string.contains("::hdr::")) {
            string = string.replace("::hdr::", ": ");
        }
        nly nly2 = new nly(string);
        huc2.cquh = sFGuiMarkerRequestMessage.cquh;
        huc2.aaf(nly2);
        huc2.ahs(sFGuiMarkerRequestMessage.ahxt);
        huc2.aaf(new SFVector2(sFGuiMarkerRequestMessage.ahxt.x, sFGuiMarkerRequestMessage.ahxt.z));
        huc2.asv(sFGuiMarkerRequestMessage.Rotation);
        huc2.aag(sFGuiMarkerRequestMessage.qsc);
        huc2.abn(sFGuiMarkerRequestMessage.ahxu);
        huc2.acd(sFGuiMarkerRequestMessage.afnv);
        huc2.cxt(sFGuiMarkerRequestMessage.dnv);
        huc2.aaa(sFGuiMarkerRequestMessage.pkk);
        huc2.abo(ljc.djo(huc2.aonn.Type));
        huc2.aigi = sFGuiMarkerRequestMessage.aigi;
        if (sFGuiMarkerRequestMessage.dns != null && sFGuiMarkerRequestMessage.dns.length > 0) {
            huc2.aah(sFGuiMarkerRequestMessage.dns);
        }
        if (sFGuiMarkerRequestMessage.ahxv != null) {
            huc2.aag(sFGuiMarkerRequestMessage.ahxv);
        } else {
            huc2.aag((nlg)null);
        }
        huc2.aac(sFGuiMarkerRequestMessage.ahxw);
        if (sFGuiMarkerRequestMessage.dnm != null && !sFGuiMarkerRequestMessage.dnm.isEmpty()) {
            huc2.azi(sFGuiMarkerRequestMessage.dnm);
        }
        if (sFGuiMarkerRequestMessage.afsf != SFRaceAlliance.UNKNOWN.ordinal()) {
            huc2.aad(SFRaceAlliance.getRaceAllianceFromOrdinal(sFGuiMarkerRequestMessage.afsf));
        } else if (SFGamelogicInfo.sby().adz(huc2.aonn.Type, SFResourceConstants.uom) || SFGamelogicInfo.sby().adz(huc2.aonn.Type, SFResourceConstants.uon)) {
            huc2.aad(SFRaceAlliance.UNKNOWN);
        }
    }

    public jpb(njj njj2, SFManagerForCharacter sFManagerForCharacter) {
        assert (nfe.ahn(sFManagerForCharacter));
        this.avgw = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        this.avgz.clear();
        assert (this.avgx.saz());
        assert (this.avgy.saz());
    }

    public final ndi olm() {
        return this.avgx;
    }

    public final ndi oln() {
        return this.avgy;
    }

    public final Collection olo() {
        return Collections.unmodifiableCollection(this.avgz.values());
    }

    private void bal(boolean bl) {
        this.avgw.btpz.aab(bl, SFGuiMarkerRequestMessage.class, this.avha);
        this.avgw.btpz.aab(bl, fpt.class, this.avhb);
    }
}

