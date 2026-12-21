// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class PortalCrossings {
    private final Map<Integer, State> players = new HashMap<Integer, State>();
    private List<Gate> gates = Collections.emptyList();

    public void configure(List<Gate> list) {
        this.gates = new ArrayList<Gate>(list);
        for (State state : this.players.values()) {
            state.prior = false;
            state.armed = false;
        }
    }

    static boolean inside(Gate gate, float f, float f2, float f3) {
        double d = f - gate.x;
        double d2 = f3 - gate.z;
        return f2 >= gate.y - 1.0f && (double)f2 <= (double)gate.y + 4.2 && d * d + d2 * d2 <= 1.5625;
    }

    static boolean crossed(Gate gate, float f, float f2, float f3, float f4, float f5, float f6) {
        double d;
        double d2;
        double d3 = 0.0;
        double d4 = 1.0;
        double d5 = f5 - f2;
        if (Math.abs(d5) < 1.0E-6 ? f2 < gate.y - 1.0f || (double)f2 > (double)gate.y + 4.2 : (d3 = Math.max(0.0, Math.min(d2 = (double)(gate.y - 1.0f - f2) / d5, d = ((double)gate.y + 4.2 - (double)f2) / d5))) > (d4 = Math.min(1.0, Math.max(d2, d)))) {
            return false;
        }
        d2 = f4 - f;
        d = f6 - f3;
        double d6 = d2 * d2 + d * d;
        double d7 = d6 < 1.0E-8 ? d3 : Math.max(d3, Math.min(d4, ((double)(gate.x - f) * d2 + (double)(gate.z - f3) * d) / d6));
        double d8 = (double)f + d7 * d2 - (double)gate.x;
        double d9 = (double)f3 + d7 * d - (double)gate.z;
        return d8 * d8 + d9 * d9 <= 1.5625;
    }

    public String select(int n, float f, float f2, float f3, long l, boolean bl) {
        String string;
        block5: {
            State state;
            block7: {
                boolean bl2;
                block6: {
                    double d;
                    double d2;
                    double d3;
                    block4: {
                        state = this.players.get(n);
                        if (state == null) {
                            state = new State();
                            this.players.put(n, state);
                        }
                        state.seen = l;
                        bl2 = false;
                        for (Gate gate : this.gates) {
                            if (!PortalCrossings.inside(gate, f, f2, f3)) continue;
                            bl2 = true;
                            break;
                        }
                        d3 = f - state.x;
                        d2 = f2 - state.y;
                        d = f3 - state.z;
                        string = null;
                        if (bl) break block4;
                        state.armed = false;
                        break block5;
                    }
                    if (state.prior && l - state.at <= 1000L && !(d3 * d3 + d2 * d2 + d * d > 144.0)) break block6;
                    state.armed = !bl2 && l >= state.until;
                    break block5;
                }
                if (state.armed) break block7;
                if (bl2 || l < state.until) break block5;
                state.armed = true;
                break block5;
            }
            if (l >= state.until) {
                for (Gate gate : this.gates) {
                    if (!PortalCrossings.crossed(gate, state.x, state.y, state.z, f, f2, f3)) continue;
                    string = gate.id;
                    state.armed = false;
                    break;
                }
            }
        }
        state.x = f;
        state.y = f2;
        state.z = f3;
        state.at = l;
        state.prior = true;
        return string;
    }

    public void teleported(int n, long l) {
        State state = this.players.get(n);
        if (state != null) {
            state.armed = false;
            state.prior = false;
            state.until = l + 3000L;
        }
    }

    public void prune(long l) {
        Iterator<State> iterator = this.players.values().iterator();
        while (iterator.hasNext()) {
            if (l - iterator.next().seen <= 300000L) continue;
            iterator.remove();
        }
    }

    private static final class State {
        float x;
        float y;
        float z;
        long at;
        long until;
        long seen;
        boolean prior;
        boolean armed;

        private State() {
        }
    }

    public static final class Gate {
        public final String id;
        public final float x;
        public final float y;
        public final float z;

        public Gate(String string, float f, float f2, float f3) {
            this.id = string;
            this.x = f;
            this.y = f2;
            this.z = f3;
        }
    }
}

