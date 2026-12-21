// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ifi
extends isj {
    private Map ctec;
    private Set cted = Collections.emptySet();

    public ifi(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ism ism2, int n, List list, ndk ndk2) {
        super(kbr2, string, sFPoint, ism2, n, list, ndk2);
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(23, 2), new SFSize(330, 336), ((SFGuiDarkfall)((Object)kbr2)).annr.crgw);
        this.aal(kvo2);
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(23, 11), new SFSize(330, 16), ((SFGuiDarkfall)((Object)kbr2)).annr.crgx);
        this.aal(kvo3);
        this.aak(sFSize);
        this.aaa(list, ism2, n);
    }

    public void aca(Set set) {
        this.cted = Collections.emptySet();
        if (set != null && !set.isEmpty()) {
            Set set2 = ner.rzl();
            for (String string : set) {
                if (string == null) continue;
                set2.add(string.toLowerCase());
            }
            this.cted = set2;
        }
        if (this.ctec == null) {
            return;
        }
        for (Map.Entry entry : this.ctec.entrySet()) {
            ((sfi)entry.getValue()).setActive(this.cted.contains(entry.getKey()));
        }
    }

    public void cne() {
        this.aca(null);
        super.cne();
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall myh() {
        return this.lyt().mfz();
    }

    protected String bas(String string) {
        if (string.equalsIgnoreCase("Engineering") || string.equalsIgnoreCase("Bloodcraft") || string.equalsIgnoreCase("Shipbuilding")) {
            return "the Blacksmith";
        }
        if (string.equalsIgnoreCase("Shadecraft") || string.equalsIgnoreCase("Dye Crafting")) {
            return "the Arcanist";
        }
        axfu.brn("[SFComponentCraftingMenu] requiredVendor(): Failed to find match: " + string);
        return "<Error>";
    }

    protected List aan(String string, boolean bl) {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        hsa hsa2 = hsa.cxo((int)SFGamelogicInfo.sbz().arm("s_" + string));
        if (hsa2 != null) {
            linkedList.add(new kdu(this.lyt().axba, string));
            linkedList.add(new kdu(this.lyt().axbq, hsa2.mir().fjh()));
            if (!bl) {
                boolean bl2 = true;
                SFTrainingRule sFTrainingRule = dho.byx(hsa2.Type);
                linkedList.add(new kdu(this.lyt().axbu, " "));
                linkedList.add(new kdu(this.lyt().axbu, "Requirements:"));
                if (sFTrainingRule != null) {
                    for (del del2 : sFTrainingRule.Requirements) {
                        float f;
                        hsf hsf2;
                        SFRequirementForSkill sFRequirementForSkill;
                        if (del2 instanceof SFRequirementForSkill) {
                            sFRequirementForSkill = (SFRequirementForSkill)del2;
                            hsf2 = this.myh().aofz.aag(hsa.cxo((int)SFSkillConstants.aqr(sFRequirementForSkill.getSkillName())));
                            float f2 = f = hsf2 == null ? 0.0f : hsf2.mkp();
                            if (sFRequirementForSkill.SkillLevel > f) {
                                linkedList.add(new kdu(this.lyt().axbs, sFRequirementForSkill.getSkillName().replace("s_", "") + " " + sFRequirementForSkill.SkillLevel));
                                bl2 = false;
                            }
                        } else if (del2 instanceof SFRequirementForAttribute && sFRequirementForSkill.AttributeValue > (f = ((nqs)(hsf2 = this.myh().aofz.auoo.btz((sFRequirementForSkill = (SFRequirementForAttribute)del2).getAttributeName().replace("s_", "")))).sta())) {
                            linkedList.add(new kdu(this.lyt().axbs, sFRequirementForSkill.getAttributeName().replace("s_", "") + " " + sFRequirementForSkill.AttributeValue));
                            bl2 = false;
                        }
                        if (!bl2) continue;
                        linkedList.add(new kdu(this.lyt().axbs, "Requirements met, skill must be purchased from " + this.bas(string) + "."));
                        break;
                    }
                }
            }
            return linkedList;
        }
        axfu.brn("[SFComponentCraftingMenu] createTooltips: skill is null. s_" + string);
        return null;
    }

    protected void aaa(List list, ism ism2, int n) {
        int n2;
        if (this.ctec == null) {
            this.ctec = ner.rzk();
        } else {
            this.ctec.clear();
        }
        int n3 = list.size();
        SFSize sFSize = new String[n3];
        for (n2 = 0; n2 < ((String[])sFSize).length; ++n2) {
            sFSize[n2] = ((isl)list.get((int)n2)).arus.fjh();
        }
        n2 = 0;
        int n4 = 0;
        for (String string : sFSize) {
            SFSize sFSize2 = this.axfv.aaa(ism2.aruv.bbug.bapz, string);
            if (sFSize2.H > n4) {
                n4 = sFSize2.H;
            }
            if (sFSize2.W <= n2) continue;
            n2 = sFSize2.W;
        }
        SFSize sFSize3 = new SFSize((int)((float)n2 * ism2.aruy), n4);
        SFSize sFSize4 = ism2.aruv.aaq(sFSize3);
        int n5 = 26;
        int n6 = ism2.aruw.H;
        for (int i = 0; i < n3; ++i) {
            if (i == 0) {
                n6 += ism2.arux + 20;
            } else if (i == 8) {
                n5 += 165;
                n6 = ism2.aruw.H;
                n6 += ism2.arux + 20;
            } else {
                n6 += sFSize4.H + 7;
            }
            lfr lfr2 = new lfr(this.axfv, null, new SFPoint(n5, n6), new SFSize(160, 32), SFControlButton.Mode.Click, this.lyt().awyx, (String)sFSize[i]);
            this.aal((SFComponent)lfr2);
            if (sFSize[i] != null && sFSize[i].length() > 0) {
                String string = sFSize[i].toLowerCase();
                sfi sfi2 = new sfi(this.axfv, (lfp)lfr2, this.lyt().awyx.bbug);
                this.ctec.put(string, sfi2);
                sfi2.setActive(this.cted != null && this.cted.contains(string));
            }
            if (((isl)list.get((int)i)).arur != null) {
                lfr2.bga(false);
                lfr2.aeq(this.aan((String)sFSize[i], true));
                lfr2.pti().aaa(true, (ndm)((isl)list.get((int)i)).arur);
                continue;
            }
            if (sFSize[i] == "") continue;
            lfr2.aeq(this.aan((String)sFSize[i], false));
            lfr2.bga(true);
        }
    }
}

