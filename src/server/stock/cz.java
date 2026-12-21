// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cz
extends esw {
    protected static final int eC = 0;
    public static final int eD = 0;
    public static final int eE = 0;
    public static final int eF = 1;
    public static final int eG = 2;
    private static final ezp[] eH = new ezp[0];
    protected static final ahr eI = new ahr(cz.class, null, "LogicObjectGeneric", eH, null);
    private int eJ;
    private ahr eK;
    private Object[] eL;

    public static final String A(int n2) {
        switch (n2) {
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
        assert (false) : n2;
        return "Invalid(" + n2 + ")";
    }

    public cz(ahr ahr2) {
        this.eK = ahr2;
        int n2 = this.eK.getPropertyCount();
        this.eL = new Object[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.eL[i2] = this.eK.dM(i2).getDefaultValue();
        }
    }

    public final void B(int n2) {
        assert (!this.Initialized);
        assert (n2 == 1 || n2 == 2);
        assert (this.eJ == 0);
        this.eJ = n2;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (!this.Initialized);
        assert (!this.CleanedUp);
        super.initialize();
        assert (this.Initialized);
        this.A();
        this.Initialized = true;
    }

    @Override
    public final void cleanUp() {
        assert (this.Initialized);
        assert (this.Initialized);
        assert (!this.CleanedUp);
        this.B();
        super.cleanUp();
        assert (this.Initialized);
        assert (this.CleanedUp);
        this.Initialized = false;
    }

    public final ahr bz() {
        return this.eK;
    }

    public final Object C(int n2) {
        return this.eL[n2];
    }

    public final Object q(String string) {
        int n2 = this.bz().bX(string);
        if (n2 == -1) {
            return null;
        }
        return this.eL[n2];
    }

    public final void a(int n2, Object object) {
        assert (this.eK.dM(n2).W(object) == 0);
        if (this.a(this.eL[n2], object)) {
            return;
        }
        Object object2 = this.eL[n2];
        this.eL[n2] = object;
        this.b(n2, object2);
    }

    public final Object[] bA() {
        Object[] objectArray = new Object[this.eL.length];
        System.arraycopy(this.eL, 0, objectArray, 0, this.eL.length);
        return objectArray;
    }

    public final cz bB() {
        cz cz2 = this.bz().wf();
        cz2.a(this);
        return cz2;
    }

    public final void a(cz cz2) {
        assert (cz2.eK.a(this.eK));
        int n2 = this.eK.getPropertyCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(i2, cz2.C(i2));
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
        stringBuilder.append(this.eK.getName());
        stringBuilder.append(",");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof cz)) {
            return false;
        }
        cz cz2 = (cz)object;
        if (!cz2.eK.a(this.eK)) {
            return false;
        }
        int n2 = this.eK.getPropertyCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.a(this.eL[i2], cz2.eL[i2])) continue;
            return false;
        }
        return this.GUID.equals(cz2.getGUID());
    }

    public int compareTo(Object object) {
        assert (object instanceof cz);
        assert (((cz)object).eK.a(this.eK));
        cz cz2 = (cz)object;
        int n2 = this.eK.getPropertyCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            assert (this.eL[i2] instanceof Comparable) : i2;
            assert (cz2.eL[i2] instanceof Comparable);
            int n3 = ((Comparable)this.eL[i2]).compareTo(cz2.eL[i2]);
            if (n3 == 0) continue;
            return n3;
        }
        return 0;
    }

    protected void A() {
        assert (this.Initialized);
    }

    protected void B() {
        assert (this.Initialized);
    }

    protected void b(int n2, Object object) {
        if (!this.bC() || this.Initialized) {
            // empty if block
        }
    }

    protected final boolean bC() {
        return (this.eJ & 2) != 0;
    }

    protected final boolean bD() {
        return (this.eJ & 1) != 0;
    }

    private SFMessageBase a(int n2, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.MessageDelegator.a(n2, this.GUID, sFGUID);
        assert (sFMessageBase != null);
        assert (sFMessageBase.caC() == n2);
        return sFMessageBase;
    }

    private boolean a(Object object, Object object2) {
        if (object == null && object2 == null) {
            return true;
        }
        if (object == null) {
            return false;
        }
        return object.equals(object2);
    }
}

