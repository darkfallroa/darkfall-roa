// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public class npc
extends noz {
    public static final List bvew;
    public final now bvex;
    static final /* synthetic */ boolean bvey;

    public npc(nov nov2, String string, now now2) {
        super(nov2, string);
        if (!bvey && !now2.aac(nov2)) {
            throw new AssertionError();
        }
        if (!bvey && !nov2.aag(now2)) {
            throw new AssertionError();
        }
        this.bvex = now2;
    }

    public npc(nov nov2, String string) {
        this(nov2, string, nov2.sqp());
    }

    static {
        bvey = !npa.class.desiredAssertionStatus();
        bvew = Collections.emptyList();
    }
}

