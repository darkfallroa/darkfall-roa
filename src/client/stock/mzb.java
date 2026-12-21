// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

class mzb
extends AbstractAction {
    static final /* synthetic */ boolean bofb;
    final /* synthetic */ myz bofc;

    mzb(myz myz2) {
        this.bofc = myz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = SFPaperdollConstants.aoc((String)this.bofc.boeo.getSelectedItem());
        if (n < 0) {
            nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() SubsetID is invalid.");
            return;
        }
        String string = (String)this.bofc.boep.getSelectedItem();
        switch (this.bofc.boex.grk()) {
            case ATTACHED_MESHITEM: {
                SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = SFPaperdollConstants$AttachedMeshPriorityLevels.getAttachedMeshPriorityLevel(string);
                if (sFPaperdollConstants$AttachedMeshPriorityLevels == null) {
                    nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() PriorityLevel is null.");
                    return;
                }
                String string2 = (String)this.bofc.boeq.getSelectedItem();
                if (string2 == null || string2.trim().equals("")) {
                    nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() AttachPointName is invalid.");
                    return;
                }
                String string3 = this.bofc.boen.getText();
                if (string3 == null || string3.trim().equals("")) {
                    nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() FileName is invalid.");
                    return;
                }
                cox cox2 = (cox)this.bofc.boex;
                cox2.bgv(n);
                cox2.aaa(sFPaperdollConstants$AttachedMeshPriorityLevels);
                cox2.setAttachPointName(string2);
                cox2.anw(string3);
                break;
            }
            case DUMMY_MESHITEM: {
                SFPaperdollConstants$DummyMeshPriorityLevels sFPaperdollConstants$DummyMeshPriorityLevels = SFPaperdollConstants$DummyMeshPriorityLevels.getDummyMeshPriorityLevel(string);
                if (sFPaperdollConstants$DummyMeshPriorityLevels == null) {
                    nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() PriorityLevel is null.");
                    return;
                }
                cpd cpd2 = (cpd)this.bofc.boex;
                cpd2.bgv(n);
                cpd2.aaa(sFPaperdollConstants$DummyMeshPriorityLevels);
                break;
            }
            case SUBSET_MESHITEM: {
                SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels = SFPaperdollConstants$SubsetMeshPriorityLevels.getSubsetMeshPriorityLevel(string);
                if (sFPaperdollConstants$SubsetMeshPriorityLevels == null) {
                    nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() PriorityLevel is null.");
                    return;
                }
                String string4 = this.bofc.boen.getText();
                if (string4 == null || string4.trim().equals("")) {
                    nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() FileName is invalid.");
                    return;
                }
                cqb cqb2 = (cqb)this.bofc.boex;
                cqb2.bgv(n);
                cqb2.aaa(sFPaperdollConstants$SubsetMeshPriorityLevels);
                cqb2.aoe(string4);
                break;
            }
            default: {
                nhv.aav(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() Invalid meshitemtype provided: " + String.valueOf((Object)this.bofc.boex.grk()));
                if (!bofb) {
                    throw new AssertionError();
                }
                return;
            }
        }
        this.bofc.bnxs.rva();
    }

    static {
        bofb = !myz.class.desiredAssertionStatus();
    }
}

