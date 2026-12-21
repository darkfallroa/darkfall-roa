// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class pti
implements oas {
    final /* synthetic */ psb cbmk;

    pti(psb psb2) {
        this.cbmk = psb2;
    }

    @Override
    public int tgy() {
        if (this.cbmk.cbkq != null && this.cbmk.cbkq instanceof SFSimpleQuestDefinitionNew) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbmk.cbkq;
            SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
            if (sFQuestMarkerUtilArray != null && sFQuestMarkerUtilArray.length > 0) {
                sFSimpleQuestDefinitionNew.loadMarkers();
                return sFSimpleQuestDefinitionNew.getAllMarkers().size();
            }
        }
        return 0;
    }

    @Override
    public String ebz(int n) {
        if (this.cbmk.cbkq != null && this.cbmk.cbkq instanceof SFSimpleQuestDefinitionNew) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbmk.cbkq;
            List list = sFSimpleQuestDefinitionNew.getAllMarkers();
            if (n >= 0 && n < list.size()) {
                return ((dyj)list.get((int)n)).Caption;
            }
        }
        return "Undefined";
    }

    @Override
    public SFVector3 eca(int n) {
        if (this.cbmk.cbkq != null && this.cbmk.cbkq instanceof SFSimpleQuestDefinitionNew) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.cbmk.cbkq;
            List list = sFSimpleQuestDefinitionNew.getAllMarkers();
            if (n >= 0 && n < list.size()) {
                return ((dyj)list.get((int)n)).Position;
            }
        }
        return null;
    }

    @Override
    public void tgz() {
        this.cbmk.cbkw = null;
    }

    @Override
    public void aab(int n, SFVector3 sFVector3, String string) {
        SFQuestMarkerUtil sFQuestMarkerUtil = new SFQuestMarkerUtil();
        sFQuestMarkerUtil.Caption = "Set Display Text Here";
        switch (n) {
            case 16384: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.FREE.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                this.cbmk.aab(sFQuestMarkerUtil);
                break;
            }
            case 8192: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.SPAWN_POINT.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                this.cbmk.aab(sFQuestMarkerUtil);
                break;
            }
            case 64: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.PORTALS.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                this.cbmk.aab(sFQuestMarkerUtil);
                break;
            }
            case 1024: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.QUEST_ITEMS.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                sFQuestMarkerUtil.Caption = string;
                if (!this.cbmk.cbkx) {
                    this.cbmk.aab(sFQuestMarkerUtil);
                    break;
                }
                this.cbmk.aaa(sFQuestMarkerUtil);
                break;
            }
            case 4096: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.VENDOR.name());
                sFQuestMarkerUtil.Caption = string;
                sFQuestMarkerUtil.setPosition(sFVector3);
                this.cbmk.aaa(sFQuestMarkerUtil);
            }
        }
    }
}

