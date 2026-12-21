// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class fsh
extends esw
implements lct {
    private Map gQV = kvs.cgz();
    private Set gQW = kvs.cgA();
    private Set gQX = kvs.cgA();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.gQW.isEmpty()) {
            return;
        }
        if (!hip.icS) {
            return;
        }
        Iterator iterator = this.gQW.iterator();
        while (iterator.hasNext()) {
            gcu gcu2 = (gcu)iterator.next();
            if (gcu2 == null || gcu2.bu() == null || gcu2.bu().Js() == null) continue;
            iterator.remove();
            String string = "";
            dsy dsy2 = gcu2.baY().js(1328);
            if (dsy2 != null && dsy2 instanceof eme) {
                eme eme2 = (eme)dsy2;
                string = eme2.getStringValue();
            }
            this.a(gcu2.getGUID(), gcu2.bu().getPosition(), string, gcu2.br());
        }
    }

    public void h(gcu gcu2) {
        if (this.um(gcu2.br()) < 0) {
            return;
        }
        this.gQV.put(gcu2.getGUID(), gcu2);
        this.gQW.add(gcu2);
    }

    private int um(int n2) {
        if (hsj.bvJ().isDescendant(n2, lft.lgH)) {
            return lft.lbI;
        }
        if (hsj.bvJ().isDescendant(n2, lft.lgI)) {
            return lft.lbJ;
        }
        if (hsj.bvJ().isDescendant(n2, lft.lgJ)) {
            return lft.lbK;
        }
        return -1;
    }

    public void i(gcu gcu2) {
        this.gQV.remove(gcu2.getGUID());
        this.gQW.remove(gcu2);
        if (this.gQX.contains(gcu2.getGUID())) {
            this.cj(gcu2.getGUID());
        }
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, String string, int n2) {
        if (this.gQX.contains(sFGUID)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID;
        jly2.Ou = new lns(string);
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = this.um(n2);
        jly2.egB = sFVector3;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
        this.gQX.add(sFGUID);
    }

    private void cj(SFGUID sFGUID) {
        if (!this.gQX.contains(sFGUID)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID;
        this.MessageDelegator.w(jly2);
        this.gQX.remove(sFGUID);
    }
}

