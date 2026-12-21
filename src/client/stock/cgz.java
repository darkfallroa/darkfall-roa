// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.gamelogic.framework.object.level.SFLevelMapMarker;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cgz
extends cgf
implements cgj {
    private static Set ozz = ner.rzl();
    private static Set paa = ner.rzl();
    public static Set pab = ner.rzl();
    private static int cnlt = -1;

    @Override
    public void initialize() {
        super.initialize();
        luk luk2 = new luk();
        try {
            luk2.qpa();
        }
        catch (acn acn2) {
            nhv.aav(5, "SFMapMarkerForCustomObjectsManagerClient", "initialize() Parse Error: " + acn2.getMessage());
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (SFDarkfallConfig.bpii && cnlt != SFDarkfallConfig.cxid) {
            pab.clear();
            cnlt = SFDarkfallConfig.cxid;
        }
        if (!paa.isEmpty()) {
            for (SFLevelMapMarker sFLevelMapMarker : paa) {
                if (ozz.contains(sFLevelMapMarker)) continue;
                if (this.adk(sFLevelMapMarker.getPosition())) {
                    ozz.add(sFLevelMapMarker);
                    continue;
                }
                this.auj(sFLevelMapMarker.getGUID());
                ozz.remove(sFLevelMapMarker);
            }
        }
        if (ozz.isEmpty()) {
            return;
        }
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        Iterator iterator = ozz.iterator();
        while (iterator.hasNext()) {
            SFLevelMapMarker sFLevelMapMarker;
            sFLevelMapMarker = (SFLevelMapMarker)iterator.next();
            if (sFLevelMapMarker == null || sFLevelMapMarker.getPosition() == null) continue;
            iterator.remove();
            String string = sFLevelMapMarker.getUtteredLabel();
            this.aaa(sFLevelMapMarker.getGUID(), sFLevelMapMarker.getPosition(), string, sFLevelMapMarker.getResourceType());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof eor) {
            eor eor2 = (eor)sFMessageBase;
            if (eor2.hqo() == 2) {
                this.auj(eor2.ehs());
            }
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (!pab.isEmpty()) {
            Set set2 = ner.rzl();
            set2.addAll(pab);
            for (SFGUID sFGUID : set2) {
                this.auj(sFGUID);
            }
        }
        ozz.clear();
        paa.clear();
        pab.clear();
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, String string, int n) {
        if (pab.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nmc(string);
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = n;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        pab.add(sFGUID);
    }

    public void auj(SFGUID sFGUID) {
        if (!pab.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        pab.remove(sFGUID);
    }

    public static void aaa(SFLevelMapMarker sFLevelMapMarker) {
        paa.remove(sFLevelMapMarker);
    }

    public static void aab(SFLevelMapMarker sFLevelMapMarker) {
        assert (sFLevelMapMarker != null);
        paa.add(sFLevelMapMarker);
    }

    private boolean adk(SFVector3 sFVector3) {
        float f;
        float f2 = 300.0f;
        SFVector3 sFVector32 = SFManagerForCharacter.cbw();
        float f3 = sFVector3.getX();
        float f4 = sFVector3.getZ();
        float f5 = sFVector32.getX();
        float f6 = sFVector32.getZ();
        float f7 = f5 - f3;
        f7 *= f7;
        float f8 = f6 - f4;
        return (f = (float)Math.sqrt(f7 + (f8 *= f8))) < f2;
    }
}

