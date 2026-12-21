// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class crn
extends esw
implements lct {
    public static final boolean bX = true;
    private double dXB = 0.0;
    private LinkedList dXC = kvs.cgD();
    private LinkedList dXD = kvs.cgD();
    private Set dXE = kvs.cgA();
    private Set dXF = kvs.cgA();

    protected crn() {
        this.GUID = bvd.cEh;
    }

    protected abstract void aiX();

    protected void a(jqk jqk2) {
        this.dXD.add(jqk2);
    }

    protected void a(jqk jqk2, String string) {
        this.dXC.add(new gms(jqk2, string));
    }

    public void eN(SFGUID sFGUID) {
        this.dXF.add(sFGUID);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Iterator iterator;
        if (!this.dXF.isEmpty()) {
            iterator = this.dXF.iterator();
            while (iterator.hasNext()) {
                object = (SFGUID)iterator.next();
                iterator.remove();
                this.MessageDelegator.gA((SFGUID)object);
            }
        }
        while (!this.dXC.isEmpty()) {
            iterator = (gms)this.dXC.pollFirst();
            ((jqk)((gms)((Object)iterator)).fGI).pI((String)((gms)((Object)iterator)).fGJ);
        }
        if (!this.dXD.isEmpty()) {
            iterator = (jqk)this.dXD.pollFirst();
            ((jqk)((Object)iterator)).jOa = true;
            ((jqk)((Object)iterator)).y();
            ((jqk)((Object)iterator)).jOa = false;
        }
        if (!this.dXE.isEmpty()) {
            iterator = this.dXE.iterator();
            while (iterator.hasNext()) {
                object = (jqk)iterator.next();
                if (!((jqk)object).bTB()) continue;
                iterator.remove();
                this.e((jqk)object);
            }
        }
        if (sFGameTime.TotalTime - this.dXB > 30.0) {
            this.dXB = sFGameTime.TotalTime;
            this.aiX();
        }
    }

    protected final void fatalError(String string) {
        dkh.c(5, "SFPersistenceManagerNew(" + this.getClass().getSimpleName() + ")", "fatalError: FATAL ERROR " + string);
        assert (false);
        cze.ams().errorExit(string);
    }

    protected final void b(jqk jqk2) {
        if (jqk2 != null && jqk2.isInitialized()) {
            this.MessageDelegator.bv(jqk2.getGUID());
        }
    }

    protected final jqk c(jqk jqk2) {
        if (!jqk2.isInitialized()) {
            jqk2.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(jqk2);
        }
        return jqk2;
    }

    protected void aiY() {
        for (jqk jqk2 : this.dXE) {
            if (!(jqk2 instanceof liu)) continue;
            ((liu)jqk2).KM(0);
        }
    }

    protected final void d(jqk jqk2) {
        if (jqk2.bTA()) {
            dkh.c(5, "SFPersistenceManagerNew", "startChildWorker(): Child already working");
            assert (false);
            return;
        }
        this.dXE.add(jqk2);
        jqk2.start();
    }

    protected void e(jqk jqk2) {
    }
}

