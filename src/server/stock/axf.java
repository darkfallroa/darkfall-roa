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

public class axf
extends esw
implements lct {
    private Map boc = kvs.cgz();
    private Set bod = kvs.cgA();
    private Set boe = kvs.cgA();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bod.isEmpty()) {
            return;
        }
        if (!hip.icS) {
            return;
        }
        Iterator iterator = this.bod.iterator();
        while (iterator.hasNext()) {
            ifc ifc2 = (ifc)iterator.next();
            if (ifc2 == null || ifc2.bu() == null || ifc2.bu().Js() == null) continue;
            iterator.remove();
            String string = "";
            dsy dsy2 = ifc2.baY().js(1328);
            if (dsy2 != null && dsy2 instanceof eme) {
                eme eme2 = (eme)dsy2;
                string = eme2.getStringValue();
            }
            this.a(ifc2.getGUID(), ifc2.bu().getPosition(), string);
        }
    }

    public void a(ifc ifc2) {
        this.boc.put(ifc2.getGUID(), ifc2);
        this.bod.add(ifc2);
    }

    public void b(ifc ifc2) {
        this.boc.remove(ifc2.getGUID());
        this.bod.remove(ifc2);
        if (this.boe.contains(ifc2.getGUID())) {
            this.cj(ifc2.getGUID());
        }
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, String string) {
        if (this.boe.contains(sFGUID)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID;
        jly2.Ou = new lns(string);
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = lft.lbO;
        jly2.egB = sFVector3;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
        this.boe.add(sFGUID);
    }

    private void cj(SFGUID sFGUID) {
        if (!this.boe.contains(sFGUID)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID;
        this.MessageDelegator.w(jly2);
        this.boe.remove(sFGUID);
    }
}

