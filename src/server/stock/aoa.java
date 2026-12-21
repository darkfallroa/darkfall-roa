// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

class aoa
extends AbstractAction {
    static final /* synthetic */ boolean s;
    final /* synthetic */ etb aLL;

    aoa(etb etb2) {
        this.aLL = etb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2 = ctf.fK((String)etb.g(this.aLL).getSelectedItem());
        if (n2 < 0) {
            dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() SubsetID is invalid.");
            return;
        }
        String string = (String)etb.h(this.aLL).getSelectedItem();
        switch (etb.i(this.aLL).bQk()) {
            case ATTACHED_MESHITEM: {
                SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = SFPaperdollConstants$AttachedMeshPriorityLevels.getAttachedMeshPriorityLevel(string);
                if (sFPaperdollConstants$AttachedMeshPriorityLevels == null) {
                    dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() PriorityLevel is null.");
                    return;
                }
                String string2 = (String)etb.j(this.aLL).getSelectedItem();
                if (string2 == null || string2.trim().equals("")) {
                    dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() AttachPointName is invalid.");
                    return;
                }
                String string3 = etb.k(this.aLL).getText();
                if (string3 == null || string3.trim().equals("")) {
                    dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() FileName is invalid.");
                    return;
                }
                gxi gxi2 = (gxi)etb.i(this.aLL);
                gxi2.dK(n2);
                gxi2.a(sFPaperdollConstants$AttachedMeshPriorityLevels);
                gxi2.setAttachPointName(string2);
                gxi2.setFileName(string3);
                break;
            }
            case DUMMY_MESHITEM: {
                SFPaperdollConstants$DummyMeshPriorityLevels sFPaperdollConstants$DummyMeshPriorityLevels = SFPaperdollConstants$DummyMeshPriorityLevels.getDummyMeshPriorityLevel(string);
                if (sFPaperdollConstants$DummyMeshPriorityLevels == null) {
                    dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() PriorityLevel is null.");
                    return;
                }
                hdh hdh2 = (hdh)etb.i(this.aLL);
                hdh2.dK(n2);
                hdh2.a(sFPaperdollConstants$DummyMeshPriorityLevels);
                break;
            }
            case SUBSET_MESHITEM: {
                SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels = SFPaperdollConstants$SubsetMeshPriorityLevels.getSubsetMeshPriorityLevel(string);
                if (sFPaperdollConstants$SubsetMeshPriorityLevels == null) {
                    dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() PriorityLevel is null.");
                    return;
                }
                String string4 = etb.k(this.aLL).getText();
                if (string4 == null || string4.trim().equals("")) {
                    dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() FileName is invalid.");
                    return;
                }
                cca cca2 = (cca)etb.i(this.aLL);
                cca2.dK(n2);
                cca2.a(sFPaperdollConstants$SubsetMeshPriorityLevels);
                cca2.setFileName(string4);
                break;
            }
            default: {
                dkh.c(5, "SFXMLPaperDollPropertyView.createMeshItemPane()", "actionPerformed() Invalid meshitemtype provided: " + (Object)((Object)etb.i(this.aLL).bQk()));
                if (!s) {
                    throw new AssertionError();
                }
                return;
            }
        }
        etb.f(this.aLL).aXm();
    }

    static {
        s = !etb.class.desiredAssertionStatus();
    }
}

