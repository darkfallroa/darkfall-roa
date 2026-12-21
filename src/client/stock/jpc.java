// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gui.darkfall.IObserverForMarkers$Type;

class jpc
implements ndf {
    final /* synthetic */ jpb avhd;

    jpc(jpb jpb2) {
        this.avhd = jpb2;
    }

    public void aaa(SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage) {
        switch (sFGuiMarkerRequestMessage.ahxr) {
            case CREATE: {
                if (this.avhd.avgz.containsKey(sFGuiMarkerRequestMessage.lkt)) {
                    this.avhd.avgw.btqb.aah(fpt.aag(this.avhd.avgw.btqa, sFGuiMarkerRequestMessage.aej()));
                    return;
                }
                huc huc2 = sFGuiMarkerRequestMessage.dnm != null && !sFGuiMarkerRequestMessage.dnm.isEmpty() ? new huc(sFGuiMarkerRequestMessage.gnr, sFGuiMarkerRequestMessage.ID, sFGuiMarkerRequestMessage.lkt, hry.cxk(sFGuiMarkerRequestMessage.ResourceType), sFGuiMarkerRequestMessage.dnm) : (sFGuiMarkerRequestMessage.afsf != SFRaceAlliance.UNKNOWN.ordinal() ? new huc(sFGuiMarkerRequestMessage.gnr, sFGuiMarkerRequestMessage.ID, sFGuiMarkerRequestMessage.lkt, hry.cxk(sFGuiMarkerRequestMessage.ResourceType), sFGuiMarkerRequestMessage.afsf) : (sFGuiMarkerRequestMessage.Texture != null ? new huc(sFGuiMarkerRequestMessage.gnr, sFGuiMarkerRequestMessage.ID, sFGuiMarkerRequestMessage.lkt, hry.cxk(sFGuiMarkerRequestMessage.ResourceType), sFGuiMarkerRequestMessage.dnm, sFGuiMarkerRequestMessage.Texture) : new huc(sFGuiMarkerRequestMessage.gnr, sFGuiMarkerRequestMessage.ID, sFGuiMarkerRequestMessage.lkt, hry.cxk(sFGuiMarkerRequestMessage.ResourceType))));
                this.avhd.avgz.put(sFGuiMarkerRequestMessage.lkt, huc2);
                jpb.aaa(huc2, sFGuiMarkerRequestMessage);
                this.avhd.avgx.say();
                this.avhd.avgy.aab(IObserverForMarkers$Type.Created, huc2);
                break;
            }
            case DELETE: {
                huc huc3 = (huc)this.avhd.avgz.get(sFGuiMarkerRequestMessage.lkt);
                if (huc3 == null) {
                    this.avhd.avgw.btqb.aah(fpt.aag(this.avhd.avgw.btqa, sFGuiMarkerRequestMessage.aej()));
                    return;
                }
                this.avhd.avgz.remove(sFGuiMarkerRequestMessage.lkt);
                this.avhd.avgx.say();
                this.avhd.avgy.aab(IObserverForMarkers$Type.Deleted, huc3);
                break;
            }
            case MODIFY: {
                huc huc4 = (huc)this.avhd.avgz.get(sFGuiMarkerRequestMessage.lkt);
                if (huc4 == null) {
                    this.avhd.avgw.btqb.aah(fpt.aag(this.avhd.avgw.btqa, sFGuiMarkerRequestMessage.aej()));
                    return;
                }
                jpb.aaa(huc4, sFGuiMarkerRequestMessage);
                this.avhd.avgx.say();
                this.avhd.avgy.aab(IObserverForMarkers$Type.Updated, huc4);
                break;
            }
            default: {
                this.avhd.avgw.btqb.aah(fpt.aag(this.avhd.avgw.btqa, sFGuiMarkerRequestMessage.aej()));
                return;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((SFGuiMarkerRequestMessage)object);
    }
}

