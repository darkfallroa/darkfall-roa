// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Method;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingle3DAudio;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lwu {
    protected final void aaa(Node node, dyl dyl2, Object object) {
        assert (node != null);
        assert (dyl2 != null);
        assert (object != null);
        dyp[] dypArray = dyl2.kel();
        int n = dypArray.length;
        for (int i = 0; i < n; ++i) {
            if (object instanceof SFSpecialEffectSingle3DAudio && "RollOffType".equals(dypArray[i].getName()) && lrq.aaa("SFRollOffType", node) == null) continue;
            Object object2 = this.aaa(node, dypArray[i]);
            try {
                String string = "set" + dypArray[i].getName();
                Method method = object.getClass().getMethod(string, dypArray[i].ker());
                method.invoke(object, object2);
                continue;
            }
            catch (Exception exception) {
                throw new acf("Failed to set value of field '" + dypArray[i].getName() + "' to " + String.valueOf(object2), exception);
            }
        }
    }

    private Object aaa(Node node, dyp dyp2) {
        assert (node != null);
        assert (dyp2 != null);
        String string = "SF" + dyp2.getName();
        Node node2 = lrq.aad(string, node);
        Object object = this.aab(node2, dyp2);
        return object;
    }

    private Object aab(Node node, dyp dyp2) {
        assert (node != null);
        assert (dyp2 != null);
        block0 : switch (dyp2.kem()) {
            case 1: 
            case 4: {
                int n = lrq.abd(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return new Integer(n);
                    }
                    case 2: {
                        if (n < 0) break block0;
                        return new Integer(n);
                    }
                    case 3: {
                        if (n <= 0) break block0;
                        return new Integer(n);
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 2: {
                boolean bl = lrq.abf(node);
                return bl;
            }
            case 3: {
                double d = lrq.abc(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return new Double(d);
                    }
                    case 2: {
                        if (!(d >= 0.0)) break block0;
                        return new Double(d);
                    }
                    case 3: {
                        if (!(d > 0.0)) break block0;
                        return new Double(d);
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 5: {
                float f = lrq.aba(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return new Float(f);
                    }
                    case 2: {
                        if (!(f >= 0.0f)) break block0;
                        return new Float(f);
                    }
                    case 3: {
                        if (!(f > 0.0f)) break block0;
                        return new Float(f);
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 6: {
                int n = lrq.abd(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return new Integer(n);
                    }
                    case 2: {
                        if (n < 0) break block0;
                        return new Integer(n);
                    }
                    case 3: {
                        if (n <= 0) break block0;
                        return new Integer(n);
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 7: {
                long l = lrq.abe(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return new Long(l);
                    }
                    case 2: {
                        if (l < 0L) break block0;
                        return new Long(l);
                    }
                    case 3: {
                        if (l <= 0L) break block0;
                        return new Long(l);
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 8: {
                SFColorRGBA sFColorRGBA = lrq.abl(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return sFColorRGBA;
                    }
                    case 4: {
                        if (sFColorRGBA == null) break block0;
                        return sFColorRGBA;
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 9: {
                SFVector3 sFVector3 = lrq.abh(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return sFVector3;
                    }
                    case 4: {
                        if (sFVector3 == null) break block0;
                        return sFVector3;
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 11: {
                SFVector2 sFVector2 = lrq.abg(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return sFVector2;
                    }
                    case 4: {
                        if (sFVector2 == null) break block0;
                        return sFVector2;
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 10: {
                String string = lrq.aay(node);
                switch (dyp2.keq()) {
                    case 1: {
                        return string;
                    }
                    case 4: {
                        if (string == null) break block0;
                        return string;
                    }
                    default: {
                        throw new aci("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            default: {
                throw new aci("Node '" + node.getNodeName() + "' has invalid ValueType: " + dyp2.kem());
            }
        }
        throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
    }
}

