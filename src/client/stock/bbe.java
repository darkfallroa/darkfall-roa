// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bbe
extends cgf {
    protected static final int hqm = 0;
    public static final int hqn = 0;
    public static final int hqo = 0;
    public static final int hqp = 1;
    public static final int hqq = 2;
    private static final dao[] hqr = new dao[0];
    protected static final bbf hqs = new bbf(bbe.class, null, "LogicObjectGeneric", hqr, null);
    private int hqt;
    private bbf hqu;
    private Object[] hqv;

    public static final String aqi(int n) {
        switch (n) {
            case 0: {
                return "Undefined";
            }
            case 1: {
                return "Client";
            }
            case 2: {
                return "Server";
            }
            case 3: {
                return "Client&Server";
            }
        }
        assert (false) : n;
        return "Invalid(" + n + ")";
    }

    public bbe(bbf bbf2) {
        this.hqu = bbf2;
        int n = this.hqu.cnj();
        this.hqv = new Object[n];
        for (int i = 0; i < n; ++i) {
            this.hqv[i] = this.hqu.aql(i).hzp();
        }
    }

    public final void aqj(int n) {
        assert (!this.Initialized);
        assert (n == 1 || n == 2);
        assert (this.hqt == 0);
        this.hqt = n;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (!this.Initialized);
        assert (!this.CleanedUp);
        super.initialize();
        assert (this.Initialized);
        this.cnd();
        this.Initialized = true;
    }

    @Override
    public final void cleanUp() {
        assert (this.Initialized);
        assert (this.Initialized);
        assert (!this.CleanedUp);
        this.cne();
        super.cleanUp();
        assert (this.Initialized);
        assert (this.CleanedUp);
        this.Initialized = false;
    }

    public final bbf cna() {
        return this.hqu;
    }

    public final Object aqk(int n) {
        return this.hqv[n];
    }

    public final Object agh(String string) {
        int n = this.cna().agi(string);
        if (n == -1) {
            return null;
        }
        return this.hqv[n];
    }

    public final void aaa(int n, Object object) {
        assert (this.hqu.aql(n).aao(object) == 0);
        if (this.aaa(this.hqv[n], object)) {
            return;
        }
        Object object2 = this.hqv[n];
        this.hqv[n] = object;
        this.aab(n, object2);
    }

    public final Object[] cnb() {
        Object[] objectArray = new Object[this.hqv.length];
        System.arraycopy(this.hqv, 0, objectArray, 0, this.hqv.length);
        return objectArray;
    }

    public final bbe cnc() {
        bbe bbe2 = this.cna().cnh();
        bbe2.aaa(this);
        return bbe2;
    }

    public final void aaa(bbe bbe2) {
        assert (bbe2.hqu.aaa(this.hqu));
        int n = this.hqu.cnj();
        for (int i = 0; i < n; ++i) {
            this.aaa(i, bbe2.aqk(i));
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SFLogicObjectGeneric: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("LogicObjectGenericClass.getName()=");
        stringBuilder.append(this.hqu.cni());
        stringBuilder.append(",");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof bbe)) {
            return false;
        }
        bbe bbe2 = (bbe)object;
        if (!bbe2.hqu.aaa(this.hqu)) {
            return false;
        }
        int n = this.hqu.cnj();
        for (int i = 0; i < n; ++i) {
            if (this.aaa(this.hqv[i], bbe2.hqv[i])) continue;
            return false;
        }
        return this.GUID.equals(bbe2.getGUID());
    }

    public int compareTo(Object object) {
        assert (object instanceof bbe);
        assert (((bbe)object).hqu.aaa(this.hqu));
        bbe bbe2 = (bbe)object;
        int n = this.hqu.cnj();
        for (int i = 0; i < n; ++i) {
            assert (this.hqv[i] instanceof Comparable) : i;
            assert (bbe2.hqv[i] instanceof Comparable);
            int n2 = ((Comparable)this.hqv[i]).compareTo(bbe2.hqv[i]);
            if (n2 == 0) continue;
            return n2;
        }
        return 0;
    }

    protected void cnd() {
        assert (this.Initialized);
    }

    protected void cne() {
        assert (this.Initialized);
    }

    public void aab(int n, Object object) {
        if (!this.cnf() || this.Initialized) {
            // empty if block
        }
    }

    protected final boolean cnf() {
        return (this.hqt & 2) != 0;
    }

    protected final boolean cng() {
        return (this.hqt & 1) != 0;
    }

    private SFMessageBase aae(int n, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.MessageDelegator.aap(n, this.GUID, sFGUID);
        assert (sFMessageBase != null);
        assert (sFMessageBase.kor() == n);
        return sFMessageBase;
    }

    private boolean aaa(Object object, Object object2) {
        if (object == null && object2 == null) {
            return true;
        }
        if (object == null) {
            return false;
        }
        return object.equals(object2);
    }
}

