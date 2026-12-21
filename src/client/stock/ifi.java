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
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ifi
extends isj {
    private Map ctec;
    private Set cted = Collections.emptySet();

    public ifi(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ism ism2, int n, List list, ndk ndk2) {
        super(kbr2, string, sFPoint, ism2, n, list, ndk2);
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(23, 2), new SFSize(330, 336), ((SFGuiDarkfall)kbr2).annr.crgw);
        this.aal(kvo2);
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(23, 11), new SFSize(330, 16), ((SFGuiDarkfall)kbr2).annr.crgx);
        this.aal(kvo3);
        this.aak(sFSize);
        this.aaa(list, ism2, n);
    }

    public void aca(Set set2) {
        this.cted = Collections.emptySet();
        if (set2 != null && !set2.isEmpty()) {
            Set set3 = ner.rzl();
            for (String string : set2) {
                if (string == null) continue;
                set3.add(string.toLowerCase());
            }
            this.cted = set3;
        }
        if (this.ctec == null) {
            return;
        }
        for (Map.Entry entry : this.ctec.entrySet()) {
            ((sfi)entry.getValue()).setActive(this.cted.contains(entry.getKey()));
        }
    }

    @Override
    public void cne() {
        this.aca((Set)null);
        super.cne();
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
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
        hsa hsa2 = hsa.cxo(SFGamelogicInfo.sbz().arm("s_" + string));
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
                        Object object;
                        del del3;
                        if (del2 instanceof SFRequirementForSkill) {
                            del3 = (SFRequirementForSkill)del2;
                            object = this.myh().aofz.aag(hsa.cxo(SFSkillConstants.aqr(((SFRequirementForSkill)del3).getSkillName())));
                            float f2 = f = object == null ? 0.0f : ((hsf)object).mkp();
                            if (((SFRequirementForSkill)del3).SkillLevel > f) {
                                linkedList.add(new kdu(this.lyt().axbs, ((SFRequirementForSkill)del3).getSkillName().replace("s_", "") + " " + ((SFRequirementForSkill)del3).SkillLevel));
                                bl2 = false;
                            }
                        } else if (del2 instanceof SFRequirementForAttribute && ((SFRequirementForAttribute)del3).AttributeValue > (f = ((nqs)(object = this.myh().aofz.auoo.btz(((SFRequirementForAttribute)(del3 = (SFRequirementForAttribute)del2)).getAttributeName().replace("s_", "")))).sta())) {
                            linkedList.add(new kdu(this.lyt().axbs, ((SFRequirementForAttribute)del3).getAttributeName().replace("s_", "") + " " + ((SFRequirementForAttribute)del3).AttributeValue));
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

    @Override
    protected void aaa(List list, ism ism2, int n) {
        int n2;
        if (this.ctec == null) {
            this.ctec = ner.rzk();
        } else {
            this.ctec.clear();
        }
        int n3 = list.size();
        String[] stringArray = new String[n3];
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            stringArray[n2] = ((isl)list.get((int)n2)).arus.fjh();
        }
        n2 = 0;
        int n4 = 0;
        for (String n6 : stringArray) {
            SFSize i = this.axfv.aaa(ism2.aruv.bbug.bapz, n6);
            if (i.H > n4) {
                n4 = i.H;
            }
            if (i.W <= n2) continue;
            n2 = i.W;
        }
        SFSize sFSize = new SFSize((int)((float)n2 * ism2.aruy), n4);
        SFSize sFSize2 = ism2.aruv.aaq(sFSize);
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
                n6 += sFSize2.H + 7;
            }
            lfr lfr2 = new lfr(this.axfv, null, new SFPoint(n5, n6), new SFSize(160, 32), SFControlButton$Mode.Click, this.lyt().awyx, stringArray[i]);
            this.aal(lfr2);
            if (stringArray[i] != null && stringArray[i].length() > 0) {
                String string = stringArray[i].toLowerCase();
                sfi sfi2 = new sfi(this.axfv, lfr2, this.lyt().awyx.bbug);
                this.ctec.put(string, sfi2);
                sfi2.setActive(this.cted != null && this.cted.contains(string));
            }
            if (((isl)list.get((int)i)).arur != null) {
                lfr2.bga(false);
                lfr2.aeq(this.aan(stringArray[i], true));
                lfr2.pti().aaa(true, ((isl)list.get((int)i)).arur);
                continue;
            }
            if (stringArray[i] == "") continue;
            lfr2.aeq(this.aan(stringArray[i], false));
            lfr2.bga(true);
        }
    }
}

