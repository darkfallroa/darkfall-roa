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
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class jmd
extends esw {
    protected static final gxe eoY = gxe.hMg;
    private final clb jKt = new clb();
    private final aps jKu = new cof(this);
    private final aps jKv = new cog(this);
    private final aps jKw = new coh(this);
    private final aps iDG = new coj(this);
    private final aps jKx = new cnz(this);
    private final aps jKy = new coc(this);
    private boolean Initialized;
    private Map jKz;

    public static hbe a(SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE) {
        switch (sFChatCommandParameter$TYPE) {
            case BOOLEAN: {
                return eab.eWH;
            }
            case DOUBLE: {
                return eab.eWI;
            }
            case FLOAT: {
                return eab.eWJ;
            }
            case INTEGER: {
                return eab.eWK;
            }
            case STRING: {
                return eab.eWL;
            }
            case SINGLE_STRING: {
                return eab.eWL;
            }
        }
        assert (false);
        return null;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        this.jKz = new HashMap();
        this.Initialized = true;
        this.nh(true);
    }

    @Override
    public final void cleanUp() {
        assert (this.Initialized);
        this.nh(false);
        this.jKz = null;
        this.Initialized = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.alC().equals(this.GUID));
        if (this.jKt.G(sFMessageBase)) {
            return;
        }
        assert (false) : sFMessageBase;
    }

    protected void b(int n2, Object[] objectArray, String string) {
        assert (kax.bz(objectArray));
        assert (kax.bz(string));
        switch (n2) {
            default: 
        }
        assert (false);
    }

    protected void g(String string, String string2, String string3) {
        kld kld2 = this.Z(string, string2);
        if (kld2 == null) {
            return;
        }
        evi evi2 = (evi)this.n(2309, kld2.LF);
        evi2.fDp = kld2.kq;
        evi2.fDq = kld2.fDq;
        evi2.bmb = string3;
        this.a(evi2);
    }

    private List pA(String string) {
        LinkedList<String> linkedList = new LinkedList<String>();
        int n2 = 0;
        while (true) {
            if (n2 < string.length() && string.charAt(n2) == ' ') {
                ++n2;
                continue;
            }
            if (n2 >= string.length()) break;
            if (string.charAt(n2) == '\"' || string.charAt(n2) == '\'') {
                StringBuilder stringBuilder = new StringBuilder();
                try {
                    n2 = ivk.a(string, n2, stringBuilder);
                }
                catch (Exception exception) {
                    return null;
                }
                linkedList.add(stringBuilder.toString());
                continue;
            }
            int n3 = n2++;
            while (n2 < string.length() && string.charAt(n2) != ' ') {
                ++n2;
            }
            String string2 = string.substring(n3, n2);
            linkedList.add(string2);
        }
        return linkedList;
    }

    private kld Z(String string, String string2) {
        List list = this.pA(string);
        if (list == null) {
            this.c(string2, eab.eWk);
            return null;
        }
        if (list.size() == 0) {
            return null;
        }
        String string3 = (String)list.remove(0);
        qy qy2 = (qy)this.jKz.get(string3 = string3.toLowerCase());
        if (qy2 == null) {
            this.c(string2, eab.eWl.a(new lns(string3)));
            return null;
        }
        LinkedList<Object> linkedList = new LinkedList<Object>();
        for (aan aan2 : qy2.LH) {
            if (list.isEmpty()) {
                if (aan2.ace) break;
                this.c(string2, eab.eWy.a(new lns(aan2.Name), jmd.a(aan2.acd)));
                return null;
            }
            try {
                Object numberFormatException = this.a(aan2.acd, list);
                linkedList.add(numberFormatException);
            }
            catch (NumberFormatException numberFormatException) {
                this.c(string2, eab.eWx.a(new lns((String)list.get(0)), new lns(aan2.Name), jmd.a(aan2.acd), new lns(qy2.Name)));
                return null;
            }
        }
        if (!list.isEmpty()) {
            this.c(string2, eab.eWw.a(new lns((String)list.get(0))));
            return null;
        }
        kld kld2 = new kld(null);
        kld2.LF = qy2.LF;
        kld2.kq = qy2.kq;
        kld2.fDq = new Object[linkedList.size()];
        linkedList.toArray(kld2.fDq);
        return kld2;
    }

    private Object a(SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE, List list) {
        switch (sFChatCommandParameter$TYPE) {
            case BOOLEAN: {
                String string = (String)list.get(0);
                boolean bl2 = hnz.mb(string);
                list.remove(0);
                return new hnz(bl2);
            }
            case DOUBLE: {
                String string = (String)list.get(0);
                double d2 = hkv.lS(string);
                list.remove(0);
                return new hkv(d2);
            }
            case FLOAT: {
                String string = (String)list.get(0);
                float f2 = koz.parseFloat(string);
                list.remove(0);
                return new koz(f2);
            }
            case INTEGER: {
                String string = (String)list.get(0);
                int n2 = lth.sg(string);
                list.remove(0);
                return new lth(n2);
            }
            case STRING: {
                String string = (String)list.get(0);
                list.remove(0);
                return string;
            }
            case SINGLE_STRING: {
                StringBuilder stringBuilder = new StringBuilder();
                boolean bl3 = true;
                for (String string : list) {
                    if (!bl3) {
                        stringBuilder.append(' ');
                    }
                    stringBuilder.append(string);
                    bl3 = false;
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

    private void l(hbe hbe2) {
        heu heu2 = (heu)this.n(2305, bvd.cXO);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{hbe2};
        this.a(heu2);
    }

    private void a(int n2, String string, hbe hbe2, aan[] aanArray, SFGUID sFGUID) {
        if (string == null) {
            assert (false);
            return;
        }
        if (hbe2 == null) {
            assert (false);
            return;
        }
        if (!eoq.ij(string)) {
            return;
        }
        qy qy2 = (qy)this.jKz.get(string.toLowerCase());
        if (qy2 != null) {
            assert (false);
            return;
        }
        if (this.M(sFGUID, n2) != null) {
            assert (false);
            return;
        }
        if (aanArray == null) {
            aanArray = new aan[]{};
        }
        qy2 = new qy(sFGUID, n2, string, hbe2, aanArray);
        this.jKz.put(qy2.Name, qy2);
    }

    private void L(SFGUID sFGUID, int n2) {
        qy qy2 = this.M(sFGUID, n2);
        if (qy2 == null) {
            assert (false);
            return;
        }
        this.jKz.remove(qy2.Name);
    }

    private qy M(SFGUID sFGUID, int n2) {
        for (String string : this.jKz.keySet()) {
            qy qy2 = (qy)this.jKz.get(string);
            assert (qy2 != null);
            if (qy2.kq != n2 || !qy2.LF.equals(sFGUID)) continue;
            return qy2;
        }
        return null;
    }

    private final SFMessageBase n(int n2, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.MessageDelegator.a(n2, this.GUID, sFGUID);
        assert (sFMessageBase != null);
        assert (sFMessageBase.caC() == -1 || sFMessageBase.caC() == 0 || sFMessageBase.caC() == n2);
        return sFMessageBase;
    }

    private void a(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.cC() != null);
        assert (sFMessageBase.alC() != null);
        this.MessageDelegator.d(sFMessageBase);
    }

    private void pB(String string) {
        Object object;
        String string2 = string.toUpperCase();
        LinkedList<qy> linkedList = new LinkedList<qy>();
        for (String string3 : this.jKz.keySet()) {
            object = (qy)this.jKz.get(string3);
            if (!((qy)object).Name.toUpperCase().startsWith(string2)) continue;
            linkedList.add((qy)object);
        }
        switch (linkedList.size()) {
            case 0: {
                this.l(eab.eWB.a(new lns(string)));
                break;
            }
            case 1: {
                Object[] objectArray = (qy)linkedList.get(0);
                this.l(eab.eWC.a(new lns(objectArray.Name), objectArray.LG));
                if (objectArray.LH.length == 0) {
                    this.l(eab.eWF);
                    break;
                }
                this.l(eab.eWD);
                for (int i2 = 0; i2 < objectArray.LH.length; ++i2) {
                    object = new lns(objectArray.LH[i2].Name);
                    hbe hbe2 = jmd.a(objectArray.LH[i2].acd);
                    hbe hbe3 = objectArray.LH[i2].ace ? eab.eWG : eab.eNT;
                    hbe hbe4 = eab.eWE.a(new hbe[]{object, hbe3, hbe2, objectArray.LH[i2].LG});
                    this.l(hbe4);
                }
                break;
            }
            default: {
                Object[] objectArray = new qy[linkedList.size()];
                linkedList.toArray(objectArray);
                Arrays.sort(objectArray);
                for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    object = objectArray[i3];
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(((qy)object).Name);
                    this.a((qy)object, false, 0, stringBuilder);
                    String string4 = stringBuilder.toString();
                    this.l(eab.eWz.a(new lns(string4)));
                }
            }
        }
    }

    private void a(qy qy2, boolean bl2, int n2, StringBuilder stringBuilder) {
        if (n2 >= qy2.LH.length) {
            return;
        }
        stringBuilder.append(' ');
        if (qy2.LH[n2].ace) {
            bl2 = true;
        }
        if (bl2) {
            stringBuilder.append('[');
        }
        stringBuilder.append(qy2.LH[n2].Name);
        this.a(qy2, bl2, n2 + 1, stringBuilder);
        if (bl2) {
            stringBuilder.append(']');
        }
    }

    private void c(String string, hbe hbe2) {
        hbe hbe3 = string == null ? eab.eWe.a(hbe2) : eab.eWf.a(hbe2, new lns(string));
        this.l(hbe3);
    }

    private static final boolean a(aan[] aanArray) {
        boolean bl2 = false;
        for (int i2 = 0; i2 < aanArray.length; ++i2) {
            if (aanArray[i2].ace) {
                if (!bl2) {
                    bl2 = true;
                }
            } else assert (!bl2);
            if (aanArray[i2].acd == SFChatCommandParameter$TYPE.SINGLE_STRING) assert (i2 == aanArray.length - 1);
        }
        return true;
    }

    private void nh(boolean bl2) {
        apl apl2 = this.jKt.dIH;
        apl2.a(bl2, fvg.class, this.jKu);
        apl2.a(bl2, hyq.class, this.jKv);
        apl2.a(bl2, khd.class, this.jKw);
        apl2.a(bl2, evi.class, this.iDG);
        apl2.a(bl2, kbp.class, this.jKx);
        apl2.a(bl2, lwf.class, this.jKy);
    }

    static /* synthetic */ boolean b(aan[] aanArray) {
        return jmd.a(aanArray);
    }

    static /* synthetic */ void a(jmd jmd2, int n2, String string, hbe hbe2, aan[] aanArray, SFGUID sFGUID) {
        jmd2.a(n2, string, hbe2, aanArray, sFGUID);
    }

    static /* synthetic */ void a(jmd jmd2, SFGUID sFGUID, int n2) {
        jmd2.L(sFGUID, n2);
    }

    static /* synthetic */ void a(jmd jmd2, String string) {
        jmd2.pB(string);
    }

    static /* synthetic */ Map a(jmd jmd2) {
        return jmd2.jKz;
    }

    static /* synthetic */ SFMessageBase a(jmd jmd2, int n2, SFGUID sFGUID) {
        return jmd2.n(n2, sFGUID);
    }

    static /* synthetic */ void a(jmd jmd2, SFMessageBase sFMessageBase) {
        jmd2.a(sFMessageBase);
    }
}

