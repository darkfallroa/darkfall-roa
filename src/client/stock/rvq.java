// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public final class rvq
implements ndu {
    public static final rvq csef = new rvq();
    private static final String cseg = "voice_volumes.xml";
    private static final int cseh = 200;
    private String ckso = "";
    private boolean jcl = false;

    private rvq() {
    }

    public synchronized List slf() {
        this.vwl();
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        if (this.ckso == null || this.ckso.length() == 0) {
            return arrayList;
        }
        String[] stringArray = this.ckso.split("\n");
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2;
            if (stringArray[i].length() == 0 || (stringArray2 = stringArray[i].split("\t", -1)).length < 2 || stringArray2[0].length() == 0 || stringArray2[1].length() == 0) continue;
            arrayList.add(new String[]{stringArray2[0], stringArray2[1], stringArray2.length > 2 && stringArray2[2].length() > 0 ? stringArray2[2] : null});
        }
        return arrayList;
    }

    public synchronized void aab(String string, int n, long l) {
        if (string == null || string.length() == 0) {
            return;
        }
        this.vwl();
        List list = this.slf();
        for (int i = list.size() - 1; i >= 0; --i) {
            if (!string.equals(((String[])list.get(i))[0])) continue;
            list.remove(i);
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = n != 100 ? Math.max(0, list.size() + 1 - 200) : 0;
        for (int i = 0; i < list.size(); ++i) {
            if (n2 > 0) {
                --n2;
                continue;
            }
            rvq.aaa(stringBuilder, ((String[])list.get(i))[0], ((String[])list.get(i))[1], ((String[])list.get(i))[2]);
        }
        if (n != 100) {
            rvq.aaa(stringBuilder, string, Integer.toString(n), Long.toString(l));
        }
        this.ckso = stringBuilder.toString();
        this.hkh();
    }

    private static void aaa(StringBuilder stringBuilder, String string, String string2, String string3) {
        if (stringBuilder.length() > 0) {
            stringBuilder.append('\n');
        }
        stringBuilder.append(string);
        stringBuilder.append('\t').append(string2);
        stringBuilder.append('\t').append(string3 == null ? "" : string3);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        this.ckso = sFPersistence.persist("SpeakerVolumes", this.ckso);
        return true;
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, cseg, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, cseg, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

