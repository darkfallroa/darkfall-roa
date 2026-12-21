// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public final class LocalInventoryScroll {
    private static final Map<SFComponentInventory, State> states = new WeakHashMap<SFComponentInventory, State>();
    private static final boolean smoke = "1".equals(System.getenv("ROA_CRAFTING_SMOKE"));
    private static boolean checked;

    static boolean supported(SFComponentInventory sFComponentInventory) {
        block4: {
            block3: {
                if (sFComponentInventory instanceof qyk) break block3;
                if (false) break block4;
            }
            return false;
        }
        for (kay kay2 = sFComponentInventory.ovj(); kay2 != null && !(kay2 instanceof hus); kay2 = kay2.ovj()) {
            if (!(kay2 instanceof SFComponentViewport)) continue;
            return false;
        }
        return true;
    }

    static int clamp(int n, int n2, int n3) {
        return Math.max(0, Math.min(n, Math.max(0, n2 - n3)));
    }

    static int reserve(SFComponentInventory sFComponentInventory) {
        return LocalInventoryScroll.supported(sFComponentInventory) ? 20 : 0;
    }

    static int offset(SFComponentInventory sFComponentInventory) {
        State state = states.get(sFComponentInventory);
        return state == null ? 0 : state.offset;
    }

    private static void shift(SFComponentInventory sFComponentInventory, int n) {
        if (n == 0) {
            return;
        }
        for (Object e : sFComponentInventory.oxp()) {
            if (!(e instanceof ipi)) continue;
            ipi ipi2 = (ipi)e;
            if (ipi2.ovh()) {
                ipi2.ovi();
            }
            ipi2.ahl(ipi2.ovn(), ipi2.ovo() + n);
        }
    }

    static int begin(SFComponentInventory sFComponentInventory) {
        State state = states.get(sFComponentInventory);
        if (state == null) {
            return 0;
        }
        int n = state.offset;
        LocalInventoryScroll.shift(sFComponentInventory, n);
        state.offset = 0;
        return n;
    }

    static void end(SFComponentInventory sFComponentInventory, int n) {
        Object object;
        if (!LocalInventoryScroll.supported(sFComponentInventory) || !sFComponentInventory.Initialized || sFComponentInventory.ovj() == null) {
            return;
        }
        State state = states.computeIfAbsent(sFComponentInventory, State::new);
        int n2 = 0;
        for (Object object2 : sFComponentInventory.oxp()) {
            if (!(object2 instanceof ipi) || ((ipi)object2).ovr()) continue;
            object = ((ipi)object2).ovv();
            n2 = Math.max(n2, ((SFRectangle)object).Y + state.offset + ((SFRectangle)object).H + 8);
        }
        state.extent = n2;
        state.bar.aaj(sFComponentInventory.ovn() + sFComponentInventory.ovt() - 18, sFComponentInventory.ovo(), 16, Math.max(1, sFComponentInventory.ovu()));
        state.set(n);
        state.bar.bew(!true || n2 <= sFComponentInventory.ovu());
        if (smoke && !checked && sFComponentInventory.ovj() instanceof hum && n2 > sFComponentInventory.ovu()) {
            Object object2;
            checked = true;
            int n3 = state.offset;
            object2 = new ArrayList();
            for (Object object3 : sFComponentInventory.oxp()) {
                if (!(object3 instanceof ipi) || ((ipi)object3).ovr()) continue;
                Object object4 = ((ipi)object3).ovv();
                for (SFRectangle sFRectangle : object2) {
                    if (object4.X >= sFRectangle.X + sFRectangle.W || object4.X + object4.W <= sFRectangle.X || object4.Y >= sFRectangle.Y + sFRectangle.H || object4.Y + object4.H <= sFRectangle.Y) continue;
                    throw new IllegalStateException("Sort overlaps item silhouettes");
                }
                object2.add(object4);
            }
            object = new LinkedHashMap();
            for (Object object4 : sFComponentInventory.oxp()) {
                if (!(object4 instanceof ipi)) continue;
                object.put((ipi)object4, new SFPoint(((ipi)object4).ovn(), ((ipi)object4).ovo() + n3));
            }
            state.set(Integer.MAX_VALUE);
            int n4 = state.offset;
            int n5 = 0;
            for (SFRectangle sFRectangle : object.keySet()) {
                SFPoint sFPoint = (SFPoint)object.get(sFRectangle);
                if (sFPoint.X != sFRectangle.ovn() || sFPoint.Y != sFRectangle.ovo() + n4) {
                    throw new IllegalStateException("Scrolling changed logical item position");
                }
                SFRectangle sFRectangle2 = sFRectangle.ovv();
                n5 = Math.max(n5, sFRectangle2.Y + sFRectangle2.H);
            }
            if (n5 > sFComponentInventory.ovu() - 8) {
                throw new IllegalStateException("Bottom item remains clipped");
            }
            int n6 = LocalInventoryScroll.begin(sFComponentInventory);
            LocalInventoryScroll.end(sFComponentInventory, n6);
            state.set(n3);
            System.out.println("Storage smoke: inventory items=" + object.size() + " content=" + state.extent + " visible=" + sFComponentInventory.ovu() + " bottom-offset=" + n4 + " PASS repeated sort without overlap, scroll and save-coordinate roundtrip");
        }
    }

    static void visibility() {
        Iterator<Map.Entry<SFComponentInventory, State>> iterator = states.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<SFComponentInventory, State> entry = iterator.next();
            SFComponentInventory sFComponentInventory = entry.getKey();
            State state = entry.getValue();
            if (!sFComponentInventory.Initialized) {
                if (state.bar.ouu()) {
                    state.bar.ous();
                }
                iterator.remove();
                continue;
            }
            if (true) continue;
            state.bar.bew(true);
        }
    }

    public static boolean wheel(SFComponentInventory sFComponentInventory, int n) {
        State state = states.get(sFComponentInventory);
        if (state == null || state.extent <= sFComponentInventory.ovu() || sFComponentInventory.nde().anuw.otu()) {
            return false;
        }
        state.move(-Integer.signum(n) * 96);
        return true;
    }

    public static boolean keepLayout(SFComponentInventory sFComponentInventory) {
        return LocalInventoryScroll.supported(sFComponentInventory);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean persist(SFComponentInventory sFComponentInventory, SFPersistence sFPersistence) {
        int n = LocalInventoryScroll.begin(sFComponentInventory);
        try {
            boolean bl = sFComponentInventory.localPersistItems(sFPersistence);
            return bl;
        }
        finally {
            LocalInventoryScroll.end(sFComponentInventory, n);
        }
    }

    private LocalInventoryScroll() {
    }
}

