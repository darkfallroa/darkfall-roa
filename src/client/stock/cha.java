// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cha
extends cgf
implements cgj {
    private Map pad = ner.rzk();
    private Set pae = ner.rzl();
    private Set paf = ner.rzl();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.pae.isEmpty()) {
            return;
        }
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        Iterator iterator = this.pae.iterator();
        while (iterator.hasNext()) {
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)iterator.next();
            if (sFPhysicalObject == null || sFPhysicalObject.gdz() == null || sFPhysicalObject.gdz().gaw() == null) continue;
            iterator.remove();
            String string = "";
            afm afm2 = sFPhysicalObject.gvy().acx(1328);
            if (afm2 != null && afm2 instanceof agi) {
                agi agi2 = (agi)afm2;
                string = agi2.aqc();
            }
            this.aaa(sFPhysicalObject.getGUID(), sFPhysicalObject.gdz().gav(), string, sFPhysicalObject.getResourceType());
        }
    }

    public void aam(SFPhysicalObject sFPhysicalObject) {
        if (this.bdp(sFPhysicalObject.getResourceType()) < 0) {
            return;
        }
        this.pad.put(sFPhysicalObject.getGUID(), sFPhysicalObject);
        this.pae.add(sFPhysicalObject);
    }

    private int bdp(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfu)) {
            return SFResourceConstants.uoc;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfv)) {
            return SFResourceConstants.uod;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfw)) {
            return SFResourceConstants.uoe;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vev)) {
            return SFResourceConstants.upb;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vew)) {
            return SFResourceConstants.upb;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vex)) {
            return SFResourceConstants.upb;
        }
        return -1;
    }

    public void aan(SFPhysicalObject sFPhysicalObject) {
        this.pad.remove(sFPhysicalObject.getGUID());
        this.pae.remove(sFPhysicalObject);
        if (this.paf.contains(sFPhysicalObject.getGUID())) {
            this.auf(sFPhysicalObject.getGUID());
        }
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, String string, int n) {
        if (this.paf.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(string);
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = this.bdp(n);
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.paf.add(sFGUID);
    }

    private void auf(SFGUID sFGUID) {
        if (!this.paf.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.paf.remove(sFGUID);
    }
}

