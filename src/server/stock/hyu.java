// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.IllegalFormatException;
import java.util.Map;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;

public class hyu {
    public final em ffv;
    Map iGh = kvs.cgz();
    Map iGi = kvs.cgz();
    Map iGj = kvs.cgz();

    public hyu(em em2) {
        this.ffv = em2;
    }

    private void a(SFPersistence sFPersistence, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Map map2) {
        Object object = this.c(sFChatUIConfig$ChatOption);
        if (object instanceof Boolean) {
            Boolean bl2 = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (Boolean)object);
            if (!bl2.equals(object)) {
                map2.put(sFChatUIConfig$ChatOption, bl2);
            }
        } else if (object instanceof Integer) {
            Integer n2 = sFPersistence.persist(sFChatUIConfig$ChatOption.toString(), (Integer)object);
            if (!n2.equals(object)) {
                map2.put(sFChatUIConfig$ChatOption, n2);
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

    public void l(SFPersistence sFPersistence) {
        Object object;
        Object object2;
        int n2;
        SFPersistence sFPersistence2 = sFPersistence.newScope("Global");
        SFChatUIConfig$ChatOption[] sFChatUIConfig$ChatOptionArray = SFChatUIConfig$ChatOption.VALUES;
        int n3 = sFChatUIConfig$ChatOptionArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            object2 = sFChatUIConfig$ChatOptionArray[n2];
            this.a(sFPersistence2, (SFChatUIConfig$ChatOption)((Object)object2), this.iGh);
        }
        int n4 = sFPersistence.persist("WindowCount", 0);
        sFPersistence2 = sFPersistence.newScope("Windows");
        for (n3 = 0; n3 < n4; ++n3) {
            String string = sFPersistence.persist("Window" + n3 + "ID", "");
            if (string.isEmpty()) continue;
            object2 = sFPersistence2.newScope(string);
            object = (Map)this.iGi.get(string);
            if (object == null) {
                object = kvs.cgz();
                this.iGi.put(string, object);
            } else {
                object.clear();
            }
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : SFChatUIConfig$ChatOption.VALUES) {
                this.a((SFPersistence)object2, sFChatUIConfig$ChatOption, (Map)object);
            }
            if (!object.isEmpty()) continue;
            this.iGi.remove(string);
        }
        n3 = sFPersistence.persist("ViewCount", 0);
        sFPersistence2 = sFPersistence.newScope("Views");
        for (n2 = 0; n2 < n3; ++n2) {
            object2 = sFPersistence.persist("View" + n2 + "ID", "");
            if (((String)object2).isEmpty()) continue;
            object = sFPersistence2.newScope((String)object2);
            Object object3 = (Map)this.iGj.get(object2);
            if (object3 == null) {
                object3 = kvs.cgz();
                this.iGj.put(object2, object3);
            } else {
                object3.clear();
            }
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : SFChatUIConfig$ChatOption.VALUES) {
                this.a((SFPersistence)object, sFChatUIConfig$ChatOption, (Map)object3);
            }
            if (!object3.isEmpty()) continue;
            this.iGj.remove(object2);
        }
    }

    private void a(SFPersistence sFPersistence, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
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

    public void e(SFPersistence sFPersistence) {
        Map map2;
        SFPersistence sFPersistence2;
        SFPersistence sFPersistence3 = sFPersistence.newScope("Global");
        for (Object object : this.iGh.keySet()) {
            Object object2 = this.iGh.get(object);
            this.a(sFPersistence3, (SFChatUIConfig$ChatOption)((Object)object), object2);
        }
        sFPersistence3 = sFPersistence.newScope("Windows");
        int n2 = 0;
        for (Object object2 : this.iGi.keySet()) {
            sFPersistence.persist("Window" + n2 + "ID", (String)object2);
            sFPersistence2 = sFPersistence3.newScope((String)object2);
            map2 = (Map)this.iGi.get(object2);
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : map2.keySet()) {
                this.a(sFPersistence2, sFChatUIConfig$ChatOption, map2.get((Object)sFChatUIConfig$ChatOption));
            }
            ++n2;
        }
        sFPersistence.persist("WindowCount", n2);
        n2 = 0;
        sFPersistence3 = sFPersistence.newScope("Views");
        for (Object object2 : this.iGj.keySet()) {
            sFPersistence.persist("View" + n2 + "ID", (String)object2);
            sFPersistence2 = sFPersistence3.newScope((String)object2);
            map2 = (Map)this.iGj.get(object2);
            for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : map2.keySet()) {
                this.a(sFPersistence2, sFChatUIConfig$ChatOption, map2.get((Object)sFChatUIConfig$ChatOption));
            }
            ++n2;
        }
        sFPersistence.persist("ViewCount", n2);
    }

    public Object c(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        switch (sFChatUIConfig$ChatOption) {
            case GlobalEnterDeactivatesInGameMode: {
                return Boolean.TRUE;
            }
            case GlobalEnterDeactivatesInGUIMode: {
                return Boolean.FALSE;
            }
            case GlobalHistoryLength: {
                return 1000;
            }
            case GlobalHistoryAge: {
                return 24;
            }
            case GlobalLogging: {
                return Boolean.FALSE;
            }
            case GlobalSmallScrollerLocation: {
                return SFChatUIConfig$ScrollerLocation.BottomLeft;
            }
            case GlobalMediumScrollerLocation: {
                return SFChatUIConfig$ScrollerLocation.LowerCenter;
            }
            case GlobalLargeScrollerLocation: {
                return SFChatUIConfig$ScrollerLocation.UpperCenter;
            }
            case GlobalHighlightHighColorName: {
                return "red";
            }
            case GlobalHighlightMediumColorName: {
                return "orange";
            }
            case GlobalHighlightLowColorName: {
                return "green";
            }
            case GlobalMaxRememberedDetachedViews: {
                return 20;
            }
            case GlobalTimestamps: {
                return true;
            }
            case GlobalSecondsInTimestamps: {
                return true;
            }
            case WindowAutoShowOnAttach: {
                return Boolean.TRUE;
            }
            case WindowMaxHighlightLevel: {
                return SFChatHighlightLevel.LEVEL_HIGH;
            }
            case WindowAffectedByMainMenu: {
                return Boolean.TRUE;
            }
            case ViewAutoAttachOnChange: {
                return Boolean.TRUE;
            }
            case ViewAutoAttachOnHighlightRaise: {
                return Boolean.TRUE;
            }
            case ViewMaxHighlightLevel: {
                return SFChatHighlightLevel.LEVEL_HIGH;
            }
            case ViewMaxHistoryLength: {
                return 200;
            }
            case ViewMaxHistoryAge: {
                return 24;
            }
            case ViewRedisplayHistory: {
                return true;
            }
        }
        assert (false);
        return null;
    }

    public boolean d(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        return this.iGh.containsKey((Object)sFChatUIConfig$ChatOption);
    }

    public Object e(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Object v2 = this.iGh.get((Object)sFChatUIConfig$ChatOption);
        if (v2 == null) {
            return this.c(sFChatUIConfig$ChatOption);
        }
        return v2;
    }

    public void a(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (object.equals(this.e(sFChatUIConfig$ChatOption))) {
            return;
        }
        this.iGh.put(sFChatUIConfig$ChatOption, object);
        this.ffv.a(sFChatUIConfig$ChatOption);
    }

    public void f(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        if (!this.iGh.containsKey((Object)sFChatUIConfig$ChatOption)) {
            return;
        }
        this.iGh.remove((Object)sFChatUIConfig$ChatOption);
        this.ffv.a(sFChatUIConfig$ChatOption);
    }

    public boolean c(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.iGi.get(string);
        if (map2 == null) {
            return false;
        }
        return map2.containsKey((Object)sFChatUIConfig$ChatOption);
    }

    public Object d(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.iGi.get(string);
        if (map2 == null) {
            return this.c(sFChatUIConfig$ChatOption);
        }
        Object v2 = map2.get((Object)sFChatUIConfig$ChatOption);
        if (v2 == null) {
            return this.c(sFChatUIConfig$ChatOption);
        }
        return v2;
    }

    public void a(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (this.d(string, sFChatUIConfig$ChatOption).equals(object)) {
            return;
        }
        Map map2 = (Map)this.iGi.get(string);
        if (map2 == null) {
            map2 = kvs.cgz();
            this.iGi.put(string, map2);
        }
        map2.put(sFChatUIConfig$ChatOption, object);
        this.ffv.a(string, sFChatUIConfig$ChatOption);
    }

    public void e(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.iGi.get(string);
        if (map2 == null) {
            return;
        }
        if (!map2.containsKey((Object)sFChatUIConfig$ChatOption)) {
            return;
        }
        map2.remove((Object)sFChatUIConfig$ChatOption);
        this.ffv.a(string, sFChatUIConfig$ChatOption);
    }

    public boolean f(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.iGj.get(string);
        if (map2 == null) {
            return false;
        }
        return map2.containsKey((Object)sFChatUIConfig$ChatOption);
    }

    public Object g(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.iGj.get(string);
        if (map2 == null) {
            return this.c(sFChatUIConfig$ChatOption);
        }
        Object v2 = map2.get((Object)sFChatUIConfig$ChatOption);
        if (v2 == null) {
            return this.c(sFChatUIConfig$ChatOption);
        }
        return v2;
    }

    public void b(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, Object object) {
        if (this.g(string, sFChatUIConfig$ChatOption).equals(object)) {
            return;
        }
        Map map2 = (Map)this.iGj.get(string);
        if (map2 == null) {
            map2 = kvs.cgz();
            this.iGj.put(string, map2);
        }
        map2.put(sFChatUIConfig$ChatOption, object);
        this.ffv.b(string, sFChatUIConfig$ChatOption);
    }

    public void h(String string, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        Map map2 = (Map)this.iGj.get(string);
        if (map2 == null) {
            return;
        }
        if (!map2.containsKey((Object)sFChatUIConfig$ChatOption)) {
            return;
        }
        map2.remove((Object)sFChatUIConfig$ChatOption);
        this.ffv.b(string, sFChatUIConfig$ChatOption);
    }

    public void mX(String string) {
        this.iGi.remove(string);
    }

    public void mY(String string) {
        this.iGj.remove(string);
    }

    public boolean bzo() {
        return (Boolean)this.e(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGameMode);
    }

    public boolean bzp() {
        return (Boolean)this.e(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGUIMode);
    }

    public int bzq() {
        return (Integer)this.e(SFChatUIConfig$ChatOption.GlobalHistoryLength);
    }

    public int bzr() {
        return (Integer)this.e(SFChatUIConfig$ChatOption.GlobalHistoryAge);
    }

    public boolean bzs() {
        return (Boolean)this.e(SFChatUIConfig$ChatOption.GlobalLogging);
    }

    public SFChatUIConfig$ScrollerLocation bzt() {
        return (SFChatUIConfig$ScrollerLocation)((Object)this.e(SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation));
    }

    public SFChatUIConfig$ScrollerLocation bzu() {
        return (SFChatUIConfig$ScrollerLocation)((Object)this.e(SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation));
    }

    public SFChatUIConfig$ScrollerLocation bzv() {
        return (SFChatUIConfig$ScrollerLocation)((Object)this.e(SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation));
    }

    public String bzw() {
        return (String)this.e(SFChatUIConfig$ChatOption.GlobalHighlightHighColorName);
    }

    public String bzx() {
        return (String)this.e(SFChatUIConfig$ChatOption.GlobalHighlightMediumColorName);
    }

    public String bzy() {
        return (String)this.e(SFChatUIConfig$ChatOption.GlobalHighlightLowColorName);
    }

    public int bzz() {
        return (Integer)this.e(SFChatUIConfig$ChatOption.GlobalMaxRememberedDetachedViews);
    }

    public boolean bzA() {
        return (Boolean)this.e(SFChatUIConfig$ChatOption.GlobalTimestamps);
    }

    public boolean bzB() {
        return (Boolean)this.e(SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps);
    }

    public boolean mZ(String string) {
        return (Boolean)this.d(string, SFChatUIConfig$ChatOption.WindowAutoShowOnAttach);
    }

    public SFChatHighlightLevel na(String string) {
        return (SFChatHighlightLevel)((Object)this.d(string, SFChatUIConfig$ChatOption.WindowMaxHighlightLevel));
    }

    public boolean nb(String string) {
        return (Boolean)this.d(string, SFChatUIConfig$ChatOption.WindowAffectedByMainMenu);
    }

    public boolean nc(String string) {
        return (Boolean)this.g(string, SFChatUIConfig$ChatOption.ViewAutoAttachOnChange);
    }

    public boolean nd(String string) {
        return (Boolean)this.g(string, SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise);
    }

    public SFChatHighlightLevel ne(String string) {
        return (SFChatHighlightLevel)((Object)this.g(string, SFChatUIConfig$ChatOption.ViewMaxHighlightLevel));
    }

    public int nf(String string) {
        return (Integer)this.g(string, SFChatUIConfig$ChatOption.ViewMaxHistoryLength);
    }

    public int ng(String string) {
        return (Integer)this.g(string, SFChatUIConfig$ChatOption.ViewMaxHistoryAge);
    }

    public boolean nh(String string) {
        return (Boolean)this.g(string, SFChatUIConfig$ChatOption.ViewRedisplayHistory);
    }

    void a(hab hab2, SFChatUIConfig$ScrollerLocation sFChatUIConfig$ScrollerLocation) {
        float f2 = 0.0f;
        float f3 = 0.0f;
        switch (sFChatUIConfig$ScrollerLocation) {
            case TopLeft: 
            case TopCenter: 
            case TopRight: {
                f3 = 0.02f;
                break;
            }
            case UpperLeft: 
            case UpperCenter: 
            case UpperRight: {
                f3 = 0.3f;
                break;
            }
            case MiddleLeft: 
            case MiddleCenter: 
            case MiddleRight: {
                f3 = 0.5f;
                break;
            }
            case LowerLeft: 
            case LowerCenter: 
            case LowerRight: {
                f3 = 0.7f;
                break;
            }
            case BottomLeft: 
            case BottomCenter: 
            case BottomRight: {
                f3 = 0.98f;
            }
        }
        switch (sFChatUIConfig$ScrollerLocation) {
            case TopLeft: 
            case UpperLeft: 
            case MiddleLeft: 
            case LowerLeft: 
            case BottomLeft: {
                f2 = 0.02f;
                break;
            }
            case TopCenter: 
            case UpperCenter: 
            case MiddleCenter: 
            case LowerCenter: 
            case BottomCenter: {
                f2 = 0.5f;
                break;
            }
            case TopRight: 
            case UpperRight: 
            case MiddleRight: 
            case LowerRight: 
            case BottomRight: {
                f2 = 0.98f;
            }
        }
        hab2.gX(f2);
        hab2.gY(f3);
        hab2.ht(sFChatUIConfig$ScrollerLocation == SFChatUIConfig$ScrollerLocation.Hidden);
    }

    public SFColorRGBA b(SFChatHighlightLevel sFChatHighlightLevel) {
        String string = null;
        switch (sFChatHighlightLevel) {
            case LEVEL_HIGH: {
                string = this.bzw();
                break;
            }
            case LEVEL_MEDIUM: {
                string = this.bzx();
                break;
            }
            case LEVEL_LOW: {
                string = this.bzy();
                break;
            }
            case LEVEL_NONE: {
                assert (false);
                string = "white";
            }
        }
        if (string != null) {
            for (ejn ejn2 : hsj.ixV) {
                if (!ejn2.DisplayName.equalsIgnoreCase(string)) continue;
                return ejn2.Color;
            }
        }
        return SFColorRGBA.BRIGHT_WHITE;
    }
}

