// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class dkd
extends SFDurationSkillServer {
    private cdi xhp;
    private cdi xhq;
    private cdx ohm = null;
    private ngg xhr;
    private ngg xhs;
    private Map xht = null;

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (this.vul.xol != null && this.vul.xol.length > 0) {
            this.aac(sFDurationSkillServer$PerformingStates);
            return;
        }
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            if (this.vul.xok == null) {
                this.ius();
                return;
            }
            if (this.vul.TargetObjectGUID == null) {
                this.ius();
                return;
            }
            this.ohm = (cdx)this.rcs.isy().hag().fgb();
            if (this.ohm == null) {
                this.ius();
                return;
            }
            this.xhp = this.ohm.ase(this.vul.xok);
            if (this.xhp == null) {
                this.ius();
                return;
            }
            this.xhq = this.ohm.ase(this.vul.TargetObjectGUID);
            if (this.xhq == null) {
                this.ius();
                return;
            }
            this.xhr = this.ohm.fmj().aax(this.xhq.getGUID(), true);
            this.xhs = this.ohm.fmj().aax(this.xhp.getGUID(), true);
            if (this.xhr == null || this.xhs == null) {
                this.ohm.fmj().aaa(this.xhq.getGUID(), this.xhr);
                this.ohm.fmj().aaa(this.xhp.getGUID(), this.xhs);
                this.ius();
                return;
            }
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            Object object;
            Object object2;
            Object object3;
            SFColorRGBA sFColorRGBA = this.aad(this.xhp, this.xhq);
            if (sFColorRGBA == null) {
                this.ius();
                return;
            }
            if (rnf.aab(this.acm(this.xhq), sFColorRGBA, this.vul.xoi)) {
                this.ohm.fmj().aaa(this.xhq.getGUID(), this.xhr);
                this.ohm.fmj().aaa(this.xhp.getGUID(), this.xhs);
                this.imi();
                return;
            }
            SFColorRGBA sFColorRGBA2 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
            SFColorRGBA sFColorRGBA3 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
            float f = 0.0f;
            float f2 = 0.0f;
            agi agi2 = this.xhq.adl(12544);
            if (agi2 != null && agi2.aqc() != null && !agi2.aqc().equals("")) {
                object3 = agi2.aqc();
                object2 = ((String)object3).split(";");
                object = SFColorRGBA.parseColorRGBA_NoException(object2[0]);
                if (object != null) {
                    sFColorRGBA2 = object;
                }
                try {
                    f = Float.parseFloat((String)object2[1]);
                }
                catch (Exception exception) {
                    nhv.aav(5, "SFDyeingSkill", "doPerform() could not parse primary intensity value");
                }
                object = SFColorRGBA.parseColorRGBA_NoException((String)object2[2]);
                if (object != null) {
                    sFColorRGBA3 = object;
                }
                try {
                    f2 = Float.parseFloat((String)object2[3]);
                }
                catch (Exception exception) {
                    nhv.aav(5, "SFDyeingSkill", "doPerform() could not parse secondary intensity value");
                }
            }
            if (!this.vul.xoi) {
                sFColorRGBA2 = sFColorRGBA;
                f = 1.0f;
            } else {
                sFColorRGBA3 = sFColorRGBA;
                f2 = 1.0f;
            }
            object3 = sFColorRGBA2.toStringSimple() + ";" + f + ";" + sFColorRGBA3.toStringSimple() + ";" + f2;
            object2 = new agi();
            ((afm)object2).setType(12544);
            ((agi)object2).ach((String)object3);
            if (!this.ohm.aaa(this.xhp.getGUID(), this.xhs, 1)) {
                nhv.aav(5, "SFDyeingSkill", "doPerform() could not decrease item quantity 1 for item " + String.valueOf(this.xhp));
                this.imi();
                return;
            }
            object = (eof)this.MessageDelegator.aap(10757, this.GUID, this.xhq.getGUID());
            ((eof)object).gqd = object2;
            this.MessageDelegator.abd((SFMessageBase)object);
            this.ohm.fmj().aaa(this.xhq.getGUID(), this.xhr);
            this.ohm.fmj().aaa(this.xhp.getGUID(), this.xhs);
            this.iuk();
            if (this.ilr() == SFActiveSkill$SkillStates.PERFORMING) {
                this.inh();
            }
        }
    }

    private void aac(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            Object object;
            int n = this.vul.xol.length;
            if (this.vul.xom == null || this.vul.xom.length != n || this.vul.xon == null || this.vul.xon.length != n) {
                this.ius();
                return;
            }
            this.ohm = (cdx)this.rcs.isy().hag().fgb();
            if (this.ohm == null) {
                this.ius();
                return;
            }
            HashMap<SFGUID, Integer> hashMap = new HashMap<SFGUID, Integer>();
            for (int i = 0; i < n; ++i) {
                SFGUID entry;
                if (this.vul.xol[i] == null || this.vul.xom[i] == null || this.ohm.ase(this.vul.xol[i]) == null || this.ohm.ase(this.vul.xom[i]) == null) {
                    this.ius();
                    return;
                }
                object = (Integer)hashMap.get(entry = this.vul.xom[i]);
                hashMap.put(entry, object == null ? 1 : (Integer)object + 1);
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                object = this.ohm.ase((SFGUID)entry.getKey());
                if (object != null && ((cdi)object).byd() >= (Integer)entry.getValue()) continue;
                this.ius();
                return;
            }
            this.xht = new HashMap();
            for (int i = 0; i < n; ++i) {
                if (this.bbm(this.vul.xol[i]) && this.bbm(this.vul.xom[i])) continue;
                this.iwg();
                this.ius();
                return;
            }
        } else if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            Object object;
            Object object2;
            int n = this.vul.xol.length;
            HashMap<SFGUID, String> hashMap = new HashMap<SFGUID, String>();
            for (int i = 0; i < n; ++i) {
                String string;
                cdi cdi2 = this.ohm.ase(this.vul.xol[i]);
                object2 = this.ohm.ase(this.vul.xom[i]);
                if (cdi2 == null || object2 == null || (object = this.aad((cdi)object2, cdi2)) == null) continue;
                SFGUID sFGUID = this.vul.xol[i];
                String string2 = string = hashMap.containsKey(sFGUID) ? (String)hashMap.get(sFGUID) : this.acm(cdi2);
                if (rnf.aab(string, (SFColorRGBA)object, this.vul.xon[i])) continue;
                hashMap.put(sFGUID, this.aaa(string, (SFColorRGBA)object, this.vul.xon[i]));
                this.ohm.aaa(((ceh)object2).getGUID(), (ngg)this.xht.get(((ceh)object2).getGUID()), 1);
            }
            if (hashMap.isEmpty()) {
                this.iwg();
                this.imi();
                return;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                object2 = new agi();
                ((afm)object2).setType(12544);
                ((agi)object2).ach((String)entry.getValue());
                object = (eof)this.MessageDelegator.aap(10757, this.GUID, (SFGUID)entry.getKey());
                ((eof)object).gqd = object2;
                this.MessageDelegator.abd((SFMessageBase)object);
            }
            this.iwg();
            this.iuk();
            if (this.ilr() == SFActiveSkill$SkillStates.PERFORMING) {
                this.inh();
            }
        }
    }

    private boolean bbm(SFGUID sFGUID) {
        if (this.xht.containsKey(sFGUID)) {
            return true;
        }
        ngg ngg2 = this.ohm.fmj().aax(sFGUID, true);
        if (ngg2 == null) {
            return false;
        }
        this.xht.put(sFGUID, ngg2);
        return true;
    }

    private void iwg() {
        if (this.xht == null) {
            return;
        }
        for (Map.Entry entry : this.xht.entrySet()) {
            this.ohm.fmj().aaa((SFGUID)entry.getKey(), (ngg)entry.getValue());
        }
        this.xht = null;
    }

    private SFColorRGBA aad(cdi cdi2, cdi cdi3) {
        agi agi2 = cdi2.adl(12560);
        if (agi2 == null) {
            return null;
        }
        SFColor sFColor = SFColorFactory.bcw(agi2.aqc());
        if (sFColor == null) {
            return null;
        }
        float f = SFResourceConstants.bqt(cdi3.getResourceType()) ? 1.0f : 0.0f;
        return new SFColorRGBA(sFColor.R, sFColor.G, sFColor.B, f);
    }

    private String acm(cdi cdi2) {
        agi agi2 = cdi2.adl(12544);
        return agi2 != null ? agi2.aqc() : null;
    }

    private String aaa(String string, SFColorRGBA sFColorRGBA, boolean bl) {
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
        float f = 0.0f;
        float f2 = 0.0f;
        if (string != null && !string.equals("")) {
            SFColorRGBA sFColorRGBA4;
            String[] stringArray = string.split(";");
            if (stringArray.length > 0 && (sFColorRGBA4 = SFColorRGBA.parseColorRGBA_NoException(stringArray[0])) != null) {
                sFColorRGBA2 = sFColorRGBA4;
            }
            if (stringArray.length > 1) {
                try {
                    f = Float.parseFloat(stringArray[1]);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (stringArray.length > 2 && (sFColorRGBA4 = SFColorRGBA.parseColorRGBA_NoException(stringArray[2])) != null) {
                sFColorRGBA3 = sFColorRGBA4;
            }
            if (stringArray.length > 3) {
                try {
                    f2 = Float.parseFloat(stringArray[3]);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        if (!bl) {
            sFColorRGBA2 = sFColorRGBA;
            f = 1.0f;
        } else {
            sFColorRGBA3 = sFColorRGBA;
            f2 = 1.0f;
        }
        return sFColorRGBA2.toStringSimple() + ";" + f + ";" + sFColorRGBA3.toStringSimple() + ";" + f2;
    }
}

