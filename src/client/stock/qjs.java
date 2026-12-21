// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class qjs
implements ndu {
    private static final String cfiv = "chat_categories.xml";
    private static final char cswg = '\n';
    private static final char cswh = '\t';
    public static final qjs cfjb = new qjs();
    private final Map asoo = new HashMap();
    private final Map cfjc = new HashMap();
    private String ckso = "";

    public String cck(String string) {
        return (String)this.asoo.get(string);
    }

    public String ccl(String string) {
        return (String)this.cfjc.get(string);
    }

    public void aah(String string, String string2, String string3) {
        if (string2 != null) {
            this.asoo.put(string, string2);
        }
        if (string3 != null) {
            this.cfjc.put(string, string3);
        }
    }

    public void ccm(String string) {
        this.asoo.remove(string);
    }

    public void ccn(String string) {
        this.cfjc.remove(string);
    }

    public void cco(String string) {
        this.asoo.remove(string);
        this.cfjc.remove(string);
    }

    public void uyy() {
        this.asoo.clear();
        this.cfjc.clear();
        this.ckso = "";
        nie.aaa(this, SFPersistentStore$Direction.INPUT, cfiv, "GuiPersistence", SFDarkfallConfig.bpim);
        this.yat();
    }

    public void hkh() {
        this.yas();
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, cfiv, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.ckso = sFPersistence.persist("Overrides", this.ckso);
        return true;
    }

    private void yas() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.asoo.keySet());
        hashSet.addAll(this.cfjc.keySet());
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : hashSet) {
            if (string == null || string.length() == 0 || string.indexOf(9) >= 0 || string.indexOf(10) >= 0) continue;
            String string2 = (String)this.asoo.get(string);
            String string3 = (String)this.cfjc.get(string);
            if (qjs.cpe(string2) || qjs.cpe(string3)) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append('\n');
            }
            stringBuilder.append(string).append('\t').append(string2 == null ? "" : string2).append('\t').append(string3 == null ? "" : string3);
        }
        this.ckso = stringBuilder.toString();
    }

    private static boolean cpe(String string) {
        return string != null && (string.indexOf(9) >= 0 || string.indexOf(10) >= 0);
    }

    private void yat() {
        if (this.ckso == null || this.ckso.length() == 0) {
            return;
        }
        String[] stringArray = this.ckso.split(String.valueOf('\n'));
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i].split(String.valueOf('\t'), -1);
            if (stringArray2.length < 3 || stringArray2[0].length() == 0) continue;
            if (stringArray2[1].length() > 0) {
                this.asoo.put(stringArray2[0], stringArray2[1]);
            }
            if (stringArray2[2].length() <= 0) continue;
            this.cfjc.put(stringArray2[0], stringArray2[2]);
        }
    }
}

