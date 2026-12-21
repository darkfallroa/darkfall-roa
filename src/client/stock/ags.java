// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

class ags {
    public static final int dei = 0;
    public static final int dej = 1;
    public static final int dek = 2;
    public int aol;
    public SFGUID del = null;
    public SFGUID dem = null;
    public SFGUID den = null;
    public SFGUID dbz = null;
    public String deo = null;
    public SFPlayerAccessLevelType dep = null;
    public int deq;
    public int der = 0;
    public int dak = 0;
    public Set des = ner.rzl();
    public Set det = ner.rzl();
    public Set cdem = ner.rzl();
    public Set cden = ner.rzl();
    public boolean cder = false;
    public Map deu = ner.rzk();
    public boolean dev = false;
    public boolean cdtb = false;
    public boolean cdtc = false;
    public int cdti = 0;
    public long cefl = 0L;
    public boolean cefm = false;
    public boolean cefn = false;
    public long cefo = 0L;
    public long cefp = 0L;
    public SFChatConstants$ChatNotificationType cefr = null;

    ags(agq agq2) {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SystemOSGUID = ");
        stringBuilder.append(this.del);
        stringBuilder.append(" ChatClientGUID = ");
        stringBuilder.append(this.dem);
        stringBuilder.append(" CharacterObjectGUID = ");
        stringBuilder.append(this.den);
        stringBuilder.append(" PSOGUID = ");
        stringBuilder.append(this.dbz);
        stringBuilder.append(" " + this.deu.size() + " ignores");
        stringBuilder.append(" Nick = ");
        stringBuilder.append(this.deo);
        return stringBuilder.toString();
    }
}

