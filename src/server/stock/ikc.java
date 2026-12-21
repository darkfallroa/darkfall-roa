// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Method;
import org.w3c.dom.Node;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class ikc {
    protected final void a(Node node, bqk bqk2, Object object) {
        assert (node != null);
        assert (bqk2 != null);
        assert (object != null);
        gor[] gorArray = bqk2.Vh();
        int n2 = gorArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object2 = this.a(node, gorArray[i2]);
            try {
                String string = "set" + gorArray[i2].getName();
                Method method = object.getClass().getMethod(string, gorArray[i2].bht());
                method.invoke(object, object2);
                continue;
            }
            catch (Exception exception) {
                throw new iyg("Failed to set value of field '" + gorArray[i2].getName() + "' to " + object2, exception);
            }
        }
    }

    private Object a(Node node, gor gor2) {
        assert (node != null);
        assert (gor2 != null);
        String string = "SF" + gor2.getName();
        Node node2 = jqv.i(string, node);
        Object object = this.b(node2, gor2);
        return object;
    }

    private Object b(Node node, gor gor2) {
        assert (node != null);
        assert (gor2 != null);
        block0 : switch (gor2.vp()) {
            case 1: 
            case 4: {
                int n2 = jqv.dO(node);
                switch (gor2.JV()) {
                    case 1: {
                        return new Integer(n2);
                    }
                    case 2: {
                        if (n2 < 0) break block0;
                        return new Integer(n2);
                    }
                    case 3: {
                        if (n2 <= 0) break block0;
                        return new Integer(n2);
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 2: {
                boolean bl2 = jqv.dQ(node);
                return bl2;
            }
            case 3: {
                double d2 = jqv.dN(node);
                switch (gor2.JV()) {
                    case 1: {
                        return new Double(d2);
                    }
                    case 2: {
                        if (!(d2 >= 0.0)) break block0;
                        return new Double(d2);
                    }
                    case 3: {
                        if (!(d2 > 0.0)) break block0;
                        return new Double(d2);
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 5: {
                float f2 = jqv.dL(node);
                switch (gor2.JV()) {
                    case 1: {
                        return new Float(f2);
                    }
                    case 2: {
                        if (!(f2 >= 0.0f)) break block0;
                        return new Float(f2);
                    }
                    case 3: {
                        if (!(f2 > 0.0f)) break block0;
                        return new Float(f2);
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 6: {
                int n3 = jqv.dO(node);
                switch (gor2.JV()) {
                    case 1: {
                        return new Integer(n3);
                    }
                    case 2: {
                        if (n3 < 0) break block0;
                        return new Integer(n3);
                    }
                    case 3: {
                        if (n3 <= 0) break block0;
                        return new Integer(n3);
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 7: {
                long l2 = jqv.dP(node);
                switch (gor2.JV()) {
                    case 1: {
                        return new Long(l2);
                    }
                    case 2: {
                        if (l2 < 0L) break block0;
                        return new Long(l2);
                    }
                    case 3: {
                        if (l2 <= 0L) break block0;
                        return new Long(l2);
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 8: {
                SFColorRGBA sFColorRGBA = jqv.dW(node);
                switch (gor2.JV()) {
                    case 1: {
                        return sFColorRGBA;
                    }
                    case 4: {
                        if (sFColorRGBA == null) break block0;
                        return sFColorRGBA;
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 9: {
                SFVector3 sFVector3 = jqv.dS(node);
                switch (gor2.JV()) {
                    case 1: {
                        return sFVector3;
                    }
                    case 4: {
                        if (sFVector3 == null) break block0;
                        return sFVector3;
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 11: {
                SFVector2 sFVector2 = jqv.dR(node);
                switch (gor2.JV()) {
                    case 1: {
                        return sFVector2;
                    }
                    case 4: {
                        if (sFVector2 == null) break block0;
                        return sFVector2;
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            case 10: {
                String string = jqv.dJ(node);
                switch (gor2.JV()) {
                    case 1: {
                        return string;
                    }
                    case 4: {
                        if (string == null) break block0;
                        return string;
                    }
                    default: {
                        throw new fwd("Node '" + node.getNodeName() + "' has invalid ConstraintType.");
                    }
                }
            }
            default: {
                throw new fwd("Node '" + node.getNodeName() + "' has invalid ValueType: " + gor2.vp());
            }
        }
        throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
    }
}

