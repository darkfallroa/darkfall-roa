// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class jxf
implements igk {
    final /* synthetic */ clw cFm;

    jxf(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public int bEo() {
        if (clw.a(this.cFm) != null && clw.a(this.cFm) instanceof SFSimpleQuestDefinitionNew) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
            SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
            if (sFQuestMarkerUtilArray != null && sFQuestMarkerUtilArray.length > 0) {
                sFSimpleQuestDefinitionNew.loadMarkers();
                return sFSimpleQuestDefinitionNew.getAllMarkers().size();
            }
        }
        return 0;
    }

    @Override
    public String Ck(int n2) {
        if (clw.a(this.cFm) != null && clw.a(this.cFm) instanceof SFSimpleQuestDefinitionNew) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
            List list = sFSimpleQuestDefinitionNew.getAllMarkers();
            if (n2 >= 0 && n2 < list.size()) {
                return ((fbw)list.get((int)n2)).Caption;
            }
        }
        return "Undefined";
    }

    @Override
    public SFVector3 Cl(int n2) {
        if (clw.a(this.cFm) != null && clw.a(this.cFm) instanceof SFSimpleQuestDefinitionNew) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)clw.a(this.cFm);
            List list = sFSimpleQuestDefinitionNew.getAllMarkers();
            if (n2 >= 0 && n2 < list.size()) {
                return ((fbw)list.get((int)n2)).Position;
            }
        }
        return null;
    }

    @Override
    public void bEp() {
        clw.a(this.cFm, null);
    }

    @Override
    public void a(int n2, SFVector3 sFVector3, String string) {
        SFQuestMarkerUtil sFQuestMarkerUtil = new SFQuestMarkerUtil();
        sFQuestMarkerUtil.Caption = "Set Display Text Here";
        switch (n2) {
            case 16384: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.FREE.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                clw.a(this.cFm, sFQuestMarkerUtil);
                break;
            }
            case 8192: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.SPAWN_POINT.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                clw.a(this.cFm, sFQuestMarkerUtil);
                break;
            }
            case 64: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.PORTALS.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                clw.a(this.cFm, sFQuestMarkerUtil);
                break;
            }
            case 1024: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.QUEST_ITEMS.name());
                sFQuestMarkerUtil.setFileName(string);
                sFQuestMarkerUtil.setPosition(sFVector3);
                sFQuestMarkerUtil.setVisible(true);
                sFQuestMarkerUtil.Caption = string;
                if (!clw.x(this.cFm)) {
                    clw.a(this.cFm, sFQuestMarkerUtil);
                    break;
                }
                clw.b(this.cFm, sFQuestMarkerUtil);
                break;
            }
            case 4096: {
                sFQuestMarkerUtil.setMarkerTargetType(SFMinimapMarker$MarkerTypes.VENDOR.name());
                sFQuestMarkerUtil.Caption = string;
                sFQuestMarkerUtil.setPosition(sFVector3);
                clw.b(this.cFm, sFQuestMarkerUtil);
            }
        }
    }
}

