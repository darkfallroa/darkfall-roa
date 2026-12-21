// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class bim
extends cgf {
    protected static final bkr jrd = bkr.ksq;
    private final nfg jre = new nfg();
    private final ndf jrf = new bin(this);
    private final ndf jrg = new bio(this);
    private final ndf jrh = new bip(this);
    private final ndf jri = new biq(this);
    private final ndf jrj = new bir(this);
    private final ndf jrk = new bis(this);
    private boolean Initialized;
    Map jrl;

    public static nlg aaa(SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE) {
        switch (sFChatCommandParameter$TYPE) {
            case BOOLEAN: {
                return nfb.bram;
            }
            case DOUBLE: {
                return nfb.bran;
            }
            case FLOAT: {
                return nfb.brao;
            }
            case INTEGER: {
                return nfb.brap;
            }
            case STRING: {
                return nfb.braq;
            }
            case SINGLE_STRING: {
                return nfb.braq;
            }
        }
        assert (false);
        return null;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        this.jrl = new HashMap();
        this.Initialized = true;
        this.ahn(true);
    }

    @Override
    public final void cleanUp() {
        assert (this.Initialized);
        this.ahn(false);
        this.jrl = null;
        this.Initialized = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.ess().equals(this.GUID));
        if (this.jre.abs(sFMessageBase)) {
            return;
        }
        assert (false) : sFMessageBase;
    }

    protected void aaa(int n, Object[] objectArray, String string) {
        assert (nfe.ahn(objectArray));
        assert (nfe.ahn(string));
        switch (n) {
            default: 
        }
        assert (false);
    }

    protected void aaa(String string, String string2, String string3) {
        biv biv2 = this.aaq(string, string2);
        if (biv2 == null) {
            return;
        }
        eub eub2 = (eub)this.aaf(2309, biv2.jru);
        eub2.agat = biv2.jrv;
        eub2.jry = biv2.jry;
        eub2.jtj = string3;
        this.aaa(eub2);
    }

    private List ahs(String string) {
        LinkedList<String> linkedList = new LinkedList<String>();
        int n = 0;
        while (true) {
            if (n < string.length() && string.charAt(n) == ' ') {
                ++n;
                continue;
            }
            if (n >= string.length()) break;
            if (string.charAt(n) == '\"' || string.charAt(n) == '\'') {
                StringBuilder stringBuilder = new StringBuilder();
                try {
                    n = njy.aaa(string, n, stringBuilder);
                }
                catch (Exception exception) {
                    return null;
                }
                linkedList.add(stringBuilder.toString());
                continue;
            }
            int n2 = n++;
            while (n < string.length() && string.charAt(n) != ' ') {
                ++n;
            }
            String string2 = string.substring(n2, n);
            linkedList.add(string2);
        }
        return linkedList;
    }

    private biv aaq(String string, String string2) {
        List list = this.ahs(string);
        if (list == null) {
            this.aac(string2, nfb.bqzp);
            return null;
        }
        if (list.size() == 0) {
            return null;
        }
        String string3 = (String)list.remove(0);
        biu biu2 = (biu)this.jrl.get(string3 = string3.toLowerCase());
        if (biu2 == null) {
            this.aac(string2, nfb.bqzq.aad(new nly(string3)));
            return null;
        }
        LinkedList<Object> linkedList = new LinkedList<Object>();
        for (SFChatCommandParameter sFChatCommandParameter : biu2.jrw) {
            if (list.isEmpty()) {
                if (sFChatCommandParameter.jqs) break;
                this.aac(string2, nfb.brad.aad(new nly(sFChatCommandParameter.Name), bim.aaa(sFChatCommandParameter.kfe)));
                return null;
            }
            try {
                Object numberFormatException = this.aaa(sFChatCommandParameter.kfe, list);
                linkedList.add(numberFormatException);
            }
            catch (NumberFormatException numberFormatException) {
                this.aac(string2, nfb.brac.aad(new nly((String)list.get(0)), new nly(sFChatCommandParameter.Name), bim.aaa(sFChatCommandParameter.kfe), new nly(biu2.Name)));
                return null;
            }
        }
        if (!list.isEmpty()) {
            this.aac(string2, nfb.brab.aad(new nly((String)list.get(0))));
            return null;
        }
        biv biv2 = new biv();
        biv2.jru = biu2.jru;
        biv2.jrv = biu2.jrv;
        biv2.jry = new Object[linkedList.size()];
        linkedList.toArray(biv2.jry);
        return biv2;
    }

    private Object aaa(SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE, List list) {
        switch (sFChatCommandParameter$TYPE) {
            case BOOLEAN: {
                String string = (String)list.get(0);
                boolean bl = nek.bqj(string);
                list.remove(0);
                return new nek(bl);
            }
            case DOUBLE: {
                String string = (String)list.get(0);
                double d = nfi.bqv(string);
                list.remove(0);
                return new nfi(d);
            }
            case FLOAT: {
                String string = (String)list.get(0);
                float f = nfu.bqz(string);
                list.remove(0);
                return new nfu(f);
            }
            case INTEGER: {
                String string = (String)list.get(0);
                int n = ngj.brd(string);
                list.remove(0);
                return new ngj(n);
            }
            case STRING: {
                String string = (String)list.get(0);
                list.remove(0);
                return string;
            }
            case SINGLE_STRING: {
                StringBuilder stringBuilder = new StringBuilder();
                boolean bl = true;
                for (String string : list) {
                    if (!bl) {
                        stringBuilder.append(' ');
                    }
                    stringBuilder.append(string);
                    bl = false;
                }
                list.clear();
                Object object = stringBuilder.toString();
                if (((String)object).length() >= 2 && ((String)object).startsWith("\"") && ((String)object).endsWith("\"")) {
                    object = ((String)object).substring(1, ((String)object).length() - 1);
                }
                return object;
            }
        }
        assert (false);
        return null;
    }

    private void aaa(nlg nlg2) {
        euj euj2 = (euj)this.aaf(2305, net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nlg2};
        this.aaa(euj2);
    }

    void aaa(int n, String string, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray, SFGUID sFGUID) {
        if (string == null) {
            assert (false);
            return;
        }
        if (nlg2 == null) {
            assert (false);
            return;
        }
        if (!nle.btf(string)) {
            return;
        }
        biu biu2 = (biu)this.jrl.get(string.toLowerCase());
        if (biu2 != null) {
            assert (false);
            return;
        }
        if (this.aar(sFGUID, n) != null) {
            assert (false);
            return;
        }
        if (sFChatCommandParameterArray == null) {
            sFChatCommandParameterArray = new SFChatCommandParameter[]{};
        }
        biu2 = new biu(sFGUID, n, string, nlg2, sFChatCommandParameterArray);
        this.jrl.put(biu2.Name, biu2);
    }

    void aaq(SFGUID sFGUID, int n) {
        biu biu2 = this.aar(sFGUID, n);
        if (biu2 == null) {
            assert (false);
            return;
        }
        this.jrl.remove(biu2.Name);
    }

    private biu aar(SFGUID sFGUID, int n) {
        for (String string : this.jrl.keySet()) {
            biu biu2 = (biu)this.jrl.get(string);
            assert (biu2 != null);
            if (biu2.jrv != n || !biu2.jru.equals(sFGUID)) continue;
            return biu2;
        }
        return null;
    }

    final SFMessageBase aaf(int n, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.MessageDelegator.aap(n, this.GUID, sFGUID);
        assert (sFMessageBase != null);
        assert (sFMessageBase.kor() == -1 || sFMessageBase.kor() == 0 || sFMessageBase.kor() == n);
        return sFMessageBase;
    }

    void aaa(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.aej() != null);
        assert (sFMessageBase.ess() != null);
        this.MessageDelegator.abc(sFMessageBase);
    }

    void aht(String string) {
        Object object;
        String string2 = string.toUpperCase();
        LinkedList<biu> linkedList = new LinkedList<biu>();
        for (String string3 : this.jrl.keySet()) {
            object = (biu)this.jrl.get(string3);
            if (!((biu)object).Name.toUpperCase().startsWith(string2)) continue;
            linkedList.add((biu)object);
        }
        switch (linkedList.size()) {
            case 0: {
                this.aaa(nfb.brag.aad(new nly(string)));
                break;
            }
            case 1: {
                Object[] objectArray = (biu)linkedList.get(0);
                this.aaa(nfb.brah.aad(new nly(objectArray.Name), objectArray.arz));
                if (objectArray.jrw.length == 0) {
                    this.aaa(nfb.brak);
                    break;
                }
                this.aaa(nfb.brai);
                for (int i = 0; i < objectArray.jrw.length; ++i) {
                    object = new nly(objectArray.jrw[i].Name);
                    nlg nlg2 = bim.aaa(objectArray.jrw[i].kfe);
                    nlg nlg3 = objectArray.jrw[i].jqs ? nfb.bral : nfb.bqdp;
                    nlg nlg4 = nfb.braj.aad(new nlg[]{object, nlg3, nlg2, objectArray.jrw[i].arz});
                    this.aaa(nlg4);
                }
                break;
            }
            default: {
                Object[] objectArray = new biu[linkedList.size()];
                linkedList.toArray(objectArray);
                Arrays.sort(objectArray);
                for (int i = 0; i < objectArray.length; ++i) {
                    object = objectArray[i];
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(((biu)object).Name);
                    this.aaa((biu)object, false, 0, stringBuilder);
                    String string4 = stringBuilder.toString();
                    this.aaa(nfb.brae.aad(new nly(string4)));
                }
            }
        }
    }

    private void aaa(biu biu2, boolean bl, int n, StringBuilder stringBuilder) {
        if (n >= biu2.jrw.length) {
            return;
        }
        stringBuilder.append(' ');
        if (biu2.jrw[n].jqs) {
            bl = true;
        }
        if (bl) {
            stringBuilder.append('[');
        }
        stringBuilder.append(biu2.jrw[n].Name);
        this.aaa(biu2, bl, n + 1, stringBuilder);
        if (bl) {
            stringBuilder.append(']');
        }
    }

    private void aac(String string, nlg nlg2) {
        nlg nlg3 = string == null ? nfb.bqzd.aad(nlg2) : nfb.bqze.aad(nlg2, new nly(string));
        this.aaa(nlg3);
    }

    static final boolean aaa(SFChatCommandParameter[] sFChatCommandParameterArray) {
        boolean bl = false;
        for (int i = 0; i < sFChatCommandParameterArray.length; ++i) {
            if (sFChatCommandParameterArray[i].jqs) {
                if (!bl) {
                    bl = true;
                }
            } else assert (!bl);
            if (sFChatCommandParameterArray[i].kfe == SFChatCommandParameter$TYPE.SINGLE_STRING) assert (i == sFChatCommandParameterArray.length - 1);
        }
        return true;
    }

    private void ahn(boolean bl) {
        ndh ndh2 = this.jre.bsyj;
        ndh2.aab(bl, etq.class, this.jrf);
        ndh2.aab(bl, etp.class, this.jrg);
        ndh2.aab(bl, eua.class, this.jrh);
        ndh2.aab(bl, eub.class, this.jri);
        ndh2.aab(bl, etx.class, this.jrj);
        ndh2.aab(bl, etu.class, this.jrk);
    }
}

