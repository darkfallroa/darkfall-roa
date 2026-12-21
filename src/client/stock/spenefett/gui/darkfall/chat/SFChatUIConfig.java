// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.chat;

import java.util.IllegalFormatException;
import java.util.Map;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;
import spenefett.gui.darkfall.components.SFComponentTextScroller;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;

public class SFChatUIConfig {
    public final hyl apcv;
    Map apcw = ner.rzk();
    Map apcx = ner.rzk();
    Map apcy = ner.rzk();

    public SFChatUIConfig(hyl hyl2) {
        this.apcv = hyl2;
    }

    private void aaa(SFPersistence sFPersistence, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Map map2) {
        Object object = this.aab(sFChatUIConfig$ChatOption);
        if (object instanceof Boolean) {
            Boolean bl = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (Boolean)object);
            if (!bl.equals(object)) {
                map2.put(sFChatUIConfig$ChatOption, bl);
            }
        } else if (object instanceof Integer) {
            Integer n = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (Integer)object);
            if (!n.equals(object)) {
                map2.put(sFChatUIConfig$ChatOption, n);
            }
        } else if (object instanceof String) {
            String string = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (String)object);
            if (!string.equals(object)) {
                map2.put(sFChatUIConfig$ChatOption, string);
            }
        } else if (object instanceof SFChatUIConfig$ScrollerLocation) {
            String string = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), ((SFChatUIConfig$ScrollerLocation)((Object)object)).toString());
            if (string.equals(object.toString())) {
                return;
            }
            try {
                if (SFChatUIConfig$ScrollerLocation.valueOf(string) == null) {
                    return;
                }
            }
            catch (IllegalFormatException illegalFormatException) {
                return;
            }
            map2.put(sFChatUIConfig$ChatOption, SFChatUIConfig$ScrollerLocation.valueOf(string));
        } else if (object instanceof SFChatHighlightLevel) {
            String string = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), ((SFChatHighlightLevel)((Object)object)).toString());
            if (string.equals(object.toString())) {
                return;
            }
            try {
                if (SFChatHighlightLevel.valueOf(string) == null) {
                    return;
                }
            }
            catch (IllegalFormatException illegalFormatException) {
                return;
            }
            map2.put(sFChatUIConfig$ChatOption, SFChatHighlightLevel.valueOf(string));
        }
    }

    static String cpj(String string) {
        if (string == null || string.isEmpty()) {
            return "_";
        }
        if (nle.btf(string)) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length() + 12);
        for (int i = 0; i < string.length(); ++i) {
            boolean bl;
            char c = string.charAt(i);
            boolean bl2 = c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || c == '_';
            boolean bl3 = bl = c >= '0' && c <= '9';
            if (bl2 || bl && stringBuilder.length() > 0) {
                stringBuilder.append(c);
                continue;
            }
            stringBuilder.append('_');
        }
        if (stringBuilder.length() == 0 || !nle.btf(stringBuilder.substring(0, 1))) {
            stringBuilder.insert(0, '_');
        }
        stringBuilder.append('_').append(Integer.toHexString(string.hashCode()));
        return stringBuilder.toString();
    }

    public void aam(SFPersistence sFPersistence) {
        Object object;
        Object object2;
        int n;
        SFPersistence sFPersistence2 = sFPersistence.newScope("Global");
        SFChatUIConfig$ChatOption[] sFChatUIConfig$ChatOptionArray = SFChatUIConfig$ChatOption.VALUES;
        int n2 = sFChatUIConfig$ChatOptionArray.length;
        for (n = 0; n < n2; ++n) {
            object2 = sFChatUIConfig$ChatOptionArray[n];
            this.aaa(sFPersistence2, (SFChatUIConfig$ChatOption)((Object)object2), this.apcw);
        }
        int n3 = sFPersistence.persist("WindowCount", 0);
        sFPersistence2 = sFPersistence.newScope("Windows");
        for (n2 = 0; n2 < n3; ++n2) {
            String string = sFPersistence.persist("Window" + n2 + "ID", "");
            if (string.isEmpty()) continue;
            object2 = sFPersistence2.newScope(SFChatUIConfig.cpj(string));
            object = (Map)this.apcx.get(string);
            if (object == null) {
                object = ner.rzk();
                this.apcx.put(string, object);
            } else {
                object.clear();
            }
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : SFChatUIConfig$ChatOption.VALUES) {
                this.aaa((SFPersistence)object2, sFChatUIConfig$ChatOption, (Map)object);
            }
            if (!object.isEmpty()) continue;
            this.apcx.remove(string);
        }
        n2 = sFPersistence.persist("ViewCount", 0);
        sFPersistence2 = sFPersistence.newScope("Views");
        for (n = 0; n < n2; ++n) {
            object2 = sFPersistence.persist("View" + n + "ID", "");
            if (((String)object2).isEmpty()) continue;
            object = sFPersistence2.newScope(SFChatUIConfig.cpj((String)object2));
            Object object3 = (Map)this.apcy.get(object2);
            if (object3 == null) {
                object3 = ner.rzk();
                this.apcy.put(object2, object3);
            } else {
                object3.clear();
            }
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : SFChatUIConfig$ChatOption.VALUES) {
                this.aaa((SFPersistence)object, sFChatUIConfig$ChatOption, (Map)object3);
            }
            if (!object3.isEmpty()) continue;
            this.apcy.remove(object2);
        }
    }

    private void aaa(SFPersistence sFPersistence, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (object instanceof Boolean) {
            sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (Boolean)object);
        } else if (object instanceof Integer) {
            sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (Integer)object);
        } else if (object instanceof String) {
            sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (String)object);
        } else if (object instanceof SFChatUIConfig$ScrollerLocation) {
            sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), ((SFChatUIConfig$ScrollerLocation)((Object)object)).toString());
        } else if (object instanceof SFChatHighlightLevel) {
            sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), ((SFChatHighlightLevel)((Object)object)).toString());
        }
    }

    public void aab(SFPersistence sFPersistence) {
        Map map2;
        SFPersistence sFPersistence2;
        SFPersistence sFPersistence3 = sFPersistence.newScope("Global");
        for (Object object : this.apcw.keySet()) {
            Object object2 = this.apcw.get(object);
            this.aaa(sFPersistence3, (SFChatUIConfig$ChatOption)((Object)object), object2);
        }
        sFPersistence3 = sFPersistence.newScope("Windows");
        int n = 0;
        for (Object object2 : this.apcx.keySet()) {
            sFPersistence.persist("Window" + n + "ID", (String)object2);
            sFPersistence2 = sFPersistence3.newScope(SFChatUIConfig.cpj(object2));
            map2 = (Map)this.apcx.get(object2);
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : map2.keySet()) {
                this.aaa(sFPersistence2, sFChatUIConfig$ChatOption, map2.get((Object)sFChatUIConfig$ChatOption));
            }
            ++n;
        }
        sFPersistence.persist("WindowCount", n);
        n = 0;
        sFPersistence3 = sFPersistence.newScope("Views");
        for (Object object2 : this.apcy.keySet()) {
            sFPersistence.persist("View" + n + "ID", (String)object2);
            sFPersistence2 = sFPersistence3.newScope(SFChatUIConfig.cpj(object2));
            map2 = (Map)this.apcy.get(object2);
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : map2.keySet()) {
                this.aaa(sFPersistence2, sFChatUIConfig$ChatOption, map2.get((Object)sFChatUIConfig$ChatOption));
            }
            ++n;
        }
        sFPersistence.persist("ViewCount", n);
    }

    public Object aab(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        switch (sFChatUIConfig$ChatOption.ordinal()) {
            case 0: {
                return Boolean.TRUE;
            }
            case 1: {
                return Boolean.FALSE;
            }
            case 2: {
                return 1000;
            }
            case 3: {
                return 24;
            }
            case 4: {
                return Boolean.FALSE;
            }
            case 5: {
                return SFChatUIConfig$ScrollerLocation.BottomLeft;
            }
            case 6: {
                return SFChatUIConfig$ScrollerLocation.LowerCenter;
            }
            case 7: {
                return SFChatUIConfig$ScrollerLocation.UpperCenter;
            }
            case 8: {
                return "red";
            }
            case 9: {
                return "orange";
            }
            case 10: {
                return "green";
            }
            case 11: {
                return 20;
            }
            case 12: {
                return true;
            }
            case 13: {
                return true;
            }
            case 14: {
                return true;
            }
            case 15: {
                return 10;
            }
            case 16: {
                return 90;
            }
            case 17: {
                return Boolean.TRUE;
            }
            case 18: {
                return SFChatHighlightLevel.LEVEL_HIGH;
            }
            case 19: {
                return Boolean.TRUE;
            }
            case 20: {
                return Boolean.TRUE;
            }
            case 21: {
                return Boolean.TRUE;
            }
            case 22: {
                return SFChatHighlightLevel.LEVEL_HIGH;
            }
            case 23: {
                return 200;
            }
            case 24: {
                return 24;
            }
            case 25: {
                return true;
            }
            case 26: {
                return Boolean.TRUE;
            }
            case 27: {
                return Boolean.FALSE;
            }
        }
        assert (false);
        return null;
    }

    public boolean aac(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        return this.apcw.containsKey((Object)sFChatUIConfig$ChatOption);
    }

    public Object aad(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Object v = this.apcw.get((Object)sFChatUIConfig$ChatOption);
        if (v == null) {
            return this.aab(sFChatUIConfig$ChatOption);
        }
        return v;
    }

    public void aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (object.equals(this.aad(sFChatUIConfig$ChatOption))) {
            return;
        }
        this.apcw.put(sFChatUIConfig$ChatOption, object);
        this.apcv.aaf(sFChatUIConfig$ChatOption);
    }

    public void aae(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        if (!this.apcw.containsKey((Object)sFChatUIConfig$ChatOption)) {
            return;
        }
        this.apcw.remove((Object)sFChatUIConfig$ChatOption);
        this.apcv.aaf(sFChatUIConfig$ChatOption);
    }

    public boolean aaa(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.apcx.get(string);
        if (map2 == null) {
            return false;
        }
        return map2.containsKey((Object)sFChatUIConfig$ChatOption);
    }

    public Object aab(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.apcx.get(string);
        if (map2 == null) {
            return this.aab(sFChatUIConfig$ChatOption);
        }
        Object v = map2.get((Object)sFChatUIConfig$ChatOption);
        if (v == null) {
            return this.aab(sFChatUIConfig$ChatOption);
        }
        return v;
    }

    public void aaa(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (this.aab(string, sFChatUIConfig$ChatOption).equals(object)) {
            return;
        }
        Map map2 = (Map)this.apcx.get(string);
        if (map2 == null) {
            map2 = ner.rzk();
            this.apcx.put(string, map2);
        }
        map2.put(sFChatUIConfig$ChatOption, object);
        this.apcv.aag(string, sFChatUIConfig$ChatOption);
    }

    public void aac(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.apcx.get(string);
        if (map2 == null) {
            return;
        }
        if (!map2.containsKey((Object)sFChatUIConfig$ChatOption)) {
            return;
        }
        map2.remove((Object)sFChatUIConfig$ChatOption);
        this.apcv.aag(string, sFChatUIConfig$ChatOption);
    }

    public boolean aad(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.apcy.get(string);
        if (map2 == null) {
            return false;
        }
        return map2.containsKey((Object)sFChatUIConfig$ChatOption);
    }

    public Object aae(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.apcy.get(string);
        if (map2 == null) {
            return this.aab(sFChatUIConfig$ChatOption);
        }
        Object v = map2.get((Object)sFChatUIConfig$ChatOption);
        if (v == null) {
            return this.aab(sFChatUIConfig$ChatOption);
        }
        return v;
    }

    public void aab(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (this.aae(string, sFChatUIConfig$ChatOption).equals(object)) {
            return;
        }
        Map map2 = (Map)this.apcy.get(string);
        if (map2 == null) {
            map2 = ner.rzk();
            this.apcy.put(string, map2);
        }
        map2.put(sFChatUIConfig$ChatOption, object);
        this.apcv.aah(string, sFChatUIConfig$ChatOption);
    }

    public void aaf(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.apcy.get(string);
        if (map2 == null) {
            return;
        }
        if (!map2.containsKey((Object)sFChatUIConfig$ChatOption)) {
            return;
        }
        map2.remove((Object)sFChatUIConfig$ChatOption);
        this.apcv.aah(string, sFChatUIConfig$ChatOption);
    }

    public void azp(String string) {
        this.apcx.remove(string);
    }

    public void azq(String string) {
        this.apcy.remove(string);
    }

    public boolean mrq() {
        return (Boolean)this.aad(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGameMode);
    }

    public boolean mrr() {
        return (Boolean)this.aad(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGUIMode);
    }

    public int mrs() {
        return (Integer)this.aad(SFChatUIConfig$ChatOption.GlobalHistoryLength);
    }

    public int mrt() {
        return (Integer)this.aad(SFChatUIConfig$ChatOption.GlobalHistoryAge);
    }

    public boolean mru() {
        return (Boolean)this.aad(SFChatUIConfig$ChatOption.GlobalLogging);
    }

    public SFChatUIConfig$ScrollerLocation mrv() {
        return (SFChatUIConfig$ScrollerLocation)((Object)this.aad(SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation));
    }

    public SFChatUIConfig$ScrollerLocation mrw() {
        return (SFChatUIConfig$ScrollerLocation)((Object)this.aad(SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation));
    }

    public SFChatUIConfig$ScrollerLocation mrx() {
        return (SFChatUIConfig$ScrollerLocation)((Object)this.aad(SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation));
    }

    public String mry() {
        return (String)this.aad(SFChatUIConfig$ChatOption.GlobalHighlightHighColorName);
    }

    public String mrz() {
        return (String)this.aad(SFChatUIConfig$ChatOption.GlobalHighlightMediumColorName);
    }

    public String msa() {
        return (String)this.aad(SFChatUIConfig$ChatOption.GlobalHighlightLowColorName);
    }

    public int msb() {
        return (Integer)this.aad(SFChatUIConfig$ChatOption.GlobalMaxRememberedDetachedViews);
    }

    public boolean msc() {
        return (Boolean)this.aad(SFChatUIConfig$ChatOption.GlobalTimestamps);
    }

    public boolean msd() {
        return (Boolean)this.aad(SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps);
    }

    public boolean vmr() {
        return (Boolean)this.aad(SFChatUIConfig$ChatOption.GlobalOverheadChat);
    }

    public int wek() {
        return (Integer)this.aad(SFChatUIConfig$ChatOption.GlobalOverheadChatOpacity);
    }

    public int vms() {
        return (Integer)this.aad(SFChatUIConfig$ChatOption.GlobalOverheadChatSeconds);
    }

    public boolean azr(String string) {
        return (Boolean)this.aab(string, SFChatUIConfig$ChatOption.WindowAutoShowOnAttach);
    }

    public SFChatHighlightLevel azs(String string) {
        return (SFChatHighlightLevel)((Object)this.aab(string, SFChatUIConfig$ChatOption.WindowMaxHighlightLevel));
    }

    public boolean azt(String string) {
        return (Boolean)this.aab(string, SFChatUIConfig$ChatOption.WindowAffectedByMainMenu);
    }

    public boolean azu(String string) {
        return (Boolean)this.aae(string, SFChatUIConfig$ChatOption.ViewAutoAttachOnChange);
    }

    public boolean azv(String string) {
        return (Boolean)this.aae(string, SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise);
    }

    public SFChatHighlightLevel azw(String string) {
        return (SFChatHighlightLevel)((Object)this.aae(string, SFChatUIConfig$ChatOption.ViewMaxHighlightLevel));
    }

    public int azx(String string) {
        return (Integer)this.aae(string, SFChatUIConfig$ChatOption.ViewMaxHistoryLength);
    }

    public int azy(String string) {
        return (Integer)this.aae(string, SFChatUIConfig$ChatOption.ViewMaxHistoryAge);
    }

    public boolean azz(String string) {
        return (Boolean)this.aae(string, SFChatUIConfig$ChatOption.ViewRedisplayHistory);
    }

    public boolean ccy(String string) {
        return (Boolean)this.aae(string, SFChatUIConfig$ChatOption.ViewShowCategoryPrefix);
    }

    public boolean ccz(String string) {
        return (Boolean)this.aae(string, SFChatUIConfig$ChatOption.ViewRestrictChannelsToTab);
    }

    public void aaa(SFComponentTextScroller sFComponentTextScroller, SFChatUIConfig$ScrollerLocation sFChatUIConfig$ScrollerLocation) {
        float f = 0.0f;
        float f2 = 0.0f;
        switch (sFChatUIConfig$ScrollerLocation.ordinal()) {
            case 1: 
            case 2: 
            case 3: {
                f2 = 0.02f;
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                f2 = 0.3f;
                break;
            }
            case 7: 
            case 8: 
            case 9: {
                f2 = 0.5f;
                break;
            }
            case 10: 
            case 11: 
            case 12: {
                f2 = 0.7f;
                break;
            }
            case 13: 
            case 14: 
            case 15: {
                f2 = 0.98f;
            }
        }
        switch (sFChatUIConfig$ScrollerLocation.ordinal()) {
            case 1: 
            case 4: 
            case 7: 
            case 10: 
            case 13: {
                f = 0.02f;
                break;
            }
            case 2: 
            case 5: 
            case 8: 
            case 11: 
            case 14: {
                f = 0.5f;
                break;
            }
            case 3: 
            case 6: 
            case 9: 
            case 12: 
            case 15: {
                f = 0.98f;
            }
        }
        sFComponentTextScroller.atf(f);
        sFComponentTextScroller.atg(f2);
        sFComponentTextScroller.bew(sFChatUIConfig$ScrollerLocation == SFChatUIConfig$ScrollerLocation.Hidden);
    }

    public SFColorRGBA aab(SFChatHighlightLevel sFChatHighlightLevel) {
        String string = null;
        switch (sFChatHighlightLevel) {
            case LEVEL_HIGH: {
                string = this.mry();
                break;
            }
            case LEVEL_MEDIUM: {
                string = this.mrz();
                break;
            }
            case LEVEL_LOW: {
                string = this.msa();
                break;
            }
            case LEVEL_NONE: {
                assert (false);
                string = "white";
            }
        }
        if (string != null) {
            for (hyi hyi2 : SFGamelogicInfo.btdi) {
                if (!hyi2.apcl.equalsIgnoreCase(string)) continue;
                return hyi2.apcm;
            }
        }
        return SFColorRGBA.BRIGHT_WHITE;
    }
}

