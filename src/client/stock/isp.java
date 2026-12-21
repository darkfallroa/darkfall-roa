// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class isp
extends kuh {
    public static final int arvj = 0;
    public static final int arvk = 1;
    public static final int arvl = 2;
    public static final int arvm = 3;
    public static final int arvn = 0;
    public static final int arvo = 1;
    public static final int arvp = 2;
    public final SFComponentText arvq;
    public final SFComponentText arvr;
    public final SFComponentText arvs;
    public final SFComponentText arvt;
    public final SFComponentText arvu;
    public final SFComponentText arvv;
    public final SFComponentText arvw;
    public final SFComponentText arvx;
    public final SFComponentText arvy;
    public final SFComponentText arvz;
    public final SFComponentText arwa;
    public final SFComponentText arwb;
    public final SFComponentText arwc;
    public final SFComponentText arwd;
    public final SFComponentText arwe;
    public final SFComponentText arwf;
    public final SFComponentText arwg;
    public final SFComponentText arwh;
    public final SFComponentText arwi;
    public final SFComponentText arwj;
    public final SFComponentText arwk;
    public final SFComponentText[] arwl;
    public final SFComponentText arwm;
    public final SFComponentText[] arwn;
    public final lfp arwo;
    public final lfp arwp;
    public final lfp arwq;
    public final SFGuiDarkfall arwr;
    private Map arws = ner.rzk();
    private final cle arwt;
    private ndk arwu = new isq(this);
    private ndk arwv = new isr(this);
    private ndk arww = new iss(this);

    public isp(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, cle cle2) {
        super(kbr2, string, sFPoint, sFSize, lbb2);
        SFComponentText sFComponentText;
        int n;
        this.arwr = (SFGuiDarkfall)kbr2;
        this.arwt = cle2;
        int n2 = 10;
        int n3 = 130;
        int n4 = 10;
        int n5 = sFSize.W - 2 * n2;
        int n6 = n3 - 2 * n2;
        int n7 = sFSize.W - n3 - n2;
        int n8 = n2 + (n3 - n2) / 2;
        int n9 = n5 - n2 - n8;
        n8 = n3;
        n9 = n7;
        int n10 = 15;
        int n11 = 5;
        this.arvq = new SFComponentText(kbr2, "Label PlayerInfo", new SFPoint(n2, n4), new SFSize(n6, n10), this.arwr.awtv, "Player:");
        this.aal(this.arvq);
        this.arvr = new SFComponentText(kbr2, "Text PlayerInfo", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arvr);
        this.arvs = new SFComponentText(kbr2, "Label Online", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Online:");
        this.aal(this.arvs);
        this.arvt = new SFComponentText(kbr2, "Text Online", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arvt);
        this.arvu = new SFComponentText(kbr2, "Label Clan", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Clan:");
        this.aal(this.arvu);
        this.arvv = new SFComponentText(kbr2, "Text Clan", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arvv);
        this.arvw = new SFComponentText(kbr2, "Label Modes", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Modes:");
        this.aal(this.arvw);
        this.arvx = new SFComponentText(kbr2, "Text Modes", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arvx);
        this.arvy = new SFComponentText(kbr2, "Label VitalStats", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Vital Stats:");
        this.aal(this.arvy);
        this.arvz = new SFComponentText(kbr2, "Text VitalStatsHealth", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arvz);
        this.arwa = new SFComponentText(kbr2, "Text VitalStatsStamina", new SFPoint(n3, n4 += n10), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwa);
        this.arwb = new SFComponentText(kbr2, "Text VitalStatsMana", new SFPoint(n3, n4 += n10), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwb);
        this.arwc = new SFComponentText(kbr2, "Label ResourceTypeAboveBelow", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Closest objects:");
        this.aal(this.arwc);
        this.arwd = new SFComponentText(kbr2, "Text ResourceTypeAbove", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwd);
        this.arwe = new SFComponentText(kbr2, "Text ResourceTypeBelow", new SFPoint(n3, n4 += n10), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwe);
        this.arwf = new SFComponentText(kbr2, "Label Position", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Position:");
        this.aal(this.arwf);
        this.arwg = new SFComponentText(kbr2, "Text Position", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwg);
        this.arwh = new SFComponentText(kbr2, "Label Velocity", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Velocity:");
        this.aal(this.arwh);
        this.arwi = new SFComponentText(kbr2, "Text Velocity", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwi);
        this.arwj = new SFComponentText(kbr2, "Label AnimationState", new SFPoint(n2, n4 += n10 + n11), new SFSize(n6, n10), this.arwr.awtv, "Animation States:");
        this.aal(this.arwj);
        this.arwk = new SFComponentText(kbr2, "Text Velocity", new SFPoint(n3, n4), new SFSize(n7, n10), this.arwr.awty, "");
        this.aal(this.arwk);
        n4 += n10;
        this.arwl = new SFComponentText[10];
        for (n = 0; n < this.arwl.length; ++n) {
            sFComponentText = new SFComponentText(kbr2, "Text AnimationState " + n, new SFPoint(n8, n4), new SFSize(n9, n10), this.arwr.awty, "");
            this.aal(sFComponentText);
            this.arwl[9 - n] = sFComponentText;
            n4 += n10;
        }
        this.arwm = new SFComponentText(kbr2, "Label SkillHistory", new SFPoint(n2, n4 += n11), new SFSize(n6, n10), this.arwr.awtv, "Skills:");
        this.aal(this.arwm);
        this.arwn = new SFComponentText[10];
        for (n = 0; n < this.arwn.length; ++n) {
            sFComponentText = new SFComponentText(kbr2, "Text SkillHistory " + n, new SFPoint(n8, n4), new SFSize(n9, n10), this.arwr.awty, "");
            this.aal(sFComponentText);
            this.arwn[9 - n] = sFComponentText;
            n4 += n10;
        }
        n4 += n11;
        this.arwo = new lfp(kbr2, "Button Attach", new SFPoint(5, this.ovu() - 35 - 40 - 40), new SFSize(80, 30), SFControlButton$Mode.Click, this.arwr.awyx, "Attach");
        this.aal(this.arwo);
        this.arwo.pti().aaa(true, this.arww);
        this.arwq = new lfp(kbr2, "Button ItemList", new SFPoint(5, this.ovu() - 35 - 40), new SFSize(80, 30), SFControlButton$Mode.Click, this.arwr.awyx, "Item List");
        this.aal(this.arwq);
        this.arwq.pti().aaa(true, this.arwv);
        this.arwp = new lfp(kbr2, "Button Teleport", new SFPoint(5, this.ovu() - 35), new SFSize(80, 30), SFControlButton$Mode.Click, this.arwr.awyx, "Teleport");
        this.aal(this.arwp);
        this.arwp.pti().aaa(true, this.arwu);
        this.aaa(0, this.arwi);
        this.aaa(0, this.arwk);
        this.aaa(1, this.arwa);
        this.aaa(1, this.arwk);
        this.aaa(2, this.arwd);
        this.aaa(2, this.arwe);
    }

    private final void aaa(int n, SFComponentText sFComponentText) {
        Set set2 = (Set)this.arws.get(n);
        if (set2 == null) {
            set2 = ner.rzl();
            this.arws.put(n, set2);
        }
        set2.add(sFComponentText);
    }

    public void aab(String string, String string2, int n, int n2) {
        String string3 = "[" + string + "] " + string2 + " (" + SFDarkfallConstants.aal(n) + " " + SFDarkfallConstants.aau(n2) + ")";
        this.arvr.bdx(string3);
    }

    public void aab(boolean bl, double d) {
        Object object = bl ? "Online " + this.aab(d, false) : "Offline";
        this.arvt.bdx((String)object);
    }

    public void setPosition(SFVector3 sFVector3) {
        int n;
        if (sFVector3 == null) {
            sFVector3 = SFVector3.ZERO;
        }
        ngk ngk2 = SFDarkfallConfig.ajn(sFVector3);
        Object object = "";
        if (ngk2.qdc() < 0) {
            n = -ngk2.qdc();
            object = (String)object + n / 60 + "'" + n % 60 + "\"W";
        } else {
            n = ngk2.qdc();
            object = (String)object + n / 60 + "'" + n % 60 + "\"E";
        }
        object = (String)object + " ";
        if (ngk2.qdd() < 0) {
            n = -ngk2.qdd();
            object = (String)object + n / 60 + "'" + n % 60 + "\"N";
        } else {
            n = ngk2.qdd();
            object = (String)object + n / 60 + "'" + n % 60 + "\"S";
        }
        object = (String)object + " (" + SFDarkfallConfig.ajh(sFVector3) + " - " + SFDarkfallConfig.ajk(sFVector3) + ")";
        this.arwg.bdx((String)object);
    }

    public void aaa(double d, double d2, boolean bl) {
        String string = String.format("%1.2f", d) + " m/sec total, " + String.format("%1.2f", d2) + " m/sec horizontal ";
        if (bl) {
            string = string + " (Encumbered)";
        }
        this.arwi.bdx(string);
    }

    public void aaa(cla cla2) {
        if (cla2 == null) {
            this.arwk.bdx("");
        } else {
            this.arwk.bdx(cla2.getName());
        }
    }

    public void adp(List list) {
        int n = 0;
        int n2 = list.size() - this.arwl.length;
        while (n < this.arwl.length) {
            if (n2 < 0 || n2 >= list.size()) {
                this.arwl[n].bdx("");
            } else {
                cla cla2 = (cla)list.get(n2);
                String string = "[" + this.aab(cla2.pwy, true) + "] " + cla2.getName();
                this.arwl[n].bdx(string);
            }
            ++n;
            ++n2;
        }
    }

    public void adq(List list) {
        int n = 0;
        int n2 = list.size() - this.arwn.length;
        while (n < this.arwn.length) {
            if (n2 < 0 || n2 >= list.size()) {
                this.arwn[n].bdx("");
            } else {
                clj clj2 = (clj)list.get(n2);
                String string = "[" + this.aab(clj2.pzn, true) + "]";
                string = clj2.pzk ? string + " Start " : string + " Stop ";
                string = string + SFSkillConstants.bwo(clj2.pzl) + " (" + String.format("%1.1f", Float.valueOf(clj2.pzm)) + ")";
                boolean bl = false;
                if (clj2.pzo != null) {
                    for (int i = 0; i < clj2.pzo.length; ++i) {
                        int n3 = clj2.pzo[i];
                        if (n3 < 0 || n3 >= SFSkillExtension$ExtensionType.values().length) continue;
                        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.values()[n3];
                        string = !bl ? string + "[" : string + ",";
                        bl = true;
                        string = string + sFSkillExtension$ExtensionType.toString();
                    }
                }
                if (bl) {
                    string = string + "]";
                }
                this.arwn[n].bdx(string);
            }
            ++n;
            ++n2;
        }
    }

    public void aau(String string, int n) {
        Object object = string == null ? "<none>" : SFClanAccessLevelType.getClanAccessLevelTypeFromType(n).fjh() + " of '" + string + "'";
        this.arvv.bdx((String)object);
    }

    private final String czo(int n) {
        String string;
        switch (n) {
            case -1: {
                string = "<unknown>";
                break;
            }
            case 0: {
                string = "none";
                break;
            }
            default: {
                njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
                if (njb2 == null) {
                    string = "<invalid>";
                    break;
                }
                string = njb2.getName();
                if (string != null && !string.trim().isEmpty()) break;
                string = "<no desc>";
            }
        }
        return string;
    }

    public void agq(int n, int n2) {
        this.arwd.bdx(this.czo(n) + " above player");
        this.arwe.bdx(this.czo(n2) + " below player");
    }

    public void aaa(float f, float f2, float f3, float f4, float f5, float f6) {
        this.arvz.bdx(String.format("%1.1f / %1.1f health", Float.valueOf(f), Float.valueOf(f2)));
        this.arwa.bdx(String.format("%1.1f / %1.1f stamina", Float.valueOf(f3), Float.valueOf(f4)));
        this.arwb.bdx(String.format("%1.1f / %1.1f mana", Float.valueOf(f5), Float.valueOf(f6)));
    }

    private String aab(double d, boolean bl) {
        int n = (int)d;
        int n2 = (int)((d - (double)n) * 1000.0);
        int n3 = n % 60;
        int n4 = (n /= 60) % 60;
        int n5 = n /= 60;
        if (bl) {
            return String.format("%02d:%02d:%02d.%03d", n5, n4, n3, n2);
        }
        return String.format("%02d:%02d:%02d", n5, n4, n3);
    }

    private String aaj(String string, int n, int n2) {
        Object object = SFObjectStateConstants.add(n2, n);
        if (object == null) {
            object = "<Invalid " + n2 + "/" + n + ">";
        } else {
            int n3 = ((String)object).indexOf(32);
            if (n3 > 0) {
                object = ((String)object).substring(n3 + 1);
            }
        }
        if (string == null || string.isEmpty()) {
            return object;
        }
        return string + ", " + (String)object;
    }

    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        String string = null;
        string = this.aaj(string, n3, 3);
        string = this.aaj(string, n5, 5);
        string = this.aaj(string, n4, 4);
        string = this.aaj(string, n, 1);
        string = this.aaj(string, n7, 7);
        if (n6 != 1) {
            string = this.aaj(string, n6, 6);
        }
        this.arvx.bdx(string);
    }

    public void acf(int[] nArray) {
        Object object;
        Iterator iterator;
        IdentityHashMap<Object, Integer> identityHashMap = new IdentityHashMap<Object, Integer>();
        for (Object object2 : this.arws.values()) {
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                object = (SFComponentText)iterator.next();
                identityHashMap.put(object, 0);
            }
        }
        for (int i = 0; i < nArray.length; ++i) {
            Object object2;
            if (nArray[i] == 0 || (object2 = (Set)this.arws.get(i)) == null) continue;
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                object = (SFComponentText)iterator.next();
                if (nArray[i] <= (Integer)identityHashMap.get(object)) continue;
                identityHashMap.put(object, nArray[i]);
            }
        }
        for (Object object2 : identityHashMap.keySet()) {
            int n = (Integer)identityHashMap.get(object2);
            object = null;
            switch (n) {
                case 0: {
                    object = this.arwr.awty;
                    break;
                }
                case 1: {
                    object = this.arwr.awtz;
                    break;
                }
                case 2: {
                    object = this.arwr.awua;
                    break;
                }
                default: {
                    object = ((SFComponentText)object2).pqp();
                }
            }
            ((SFComponentText)object2).aab((kwy)object);
        }
    }

    final void nlb() {
        this.arwt.gis();
    }

    final void nlc() {
        this.arwt.giu();
    }

    final void nld() {
        this.arwt.git();
    }
}

