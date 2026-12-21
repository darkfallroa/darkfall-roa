// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;
import java.util.WeakHashMap;
import org.apache.commons.collections.MultiHashMap;
import org.apache.commons.collections.MultiMap;
import org.apache.commons.collections.bag.TreeBag;

public class kvs {
    public static ArrayList cgy() {
        return new ArrayList();
    }

    public static ArrayList Il(int n2) {
        return new ArrayList(n2);
    }

    public static ArrayList bA(Object[] objectArray) {
        return new ArrayList<Object>(Arrays.asList(objectArray));
    }

    public static Map d(Class clazz) {
        return new EnumMap(clazz);
    }

    public static EnumSet e(Class clazz) {
        return EnumSet.noneOf(clazz);
    }

    public static Map cgz() {
        return new HashMap();
    }

    public static Map Im(int n2) {
        return new HashMap(n2);
    }

    public static Set cgA() {
        return new HashSet();
    }

    public static Map cgB() {
        return new Hashtable();
    }

    public static Map In(int n2) {
        return new Hashtable(n2);
    }

    public static Map oi(boolean bl2) {
        return new LinkedHashMap(16, 0.75f, bl2);
    }

    public static Set cgC() {
        return new LinkedHashSet();
    }

    public static LinkedList cgD() {
        return new LinkedList();
    }

    public static MultiMap cgE() {
        return new MultiHashMap();
    }

    public static MultiMap cgF() {
        return new fgc();
    }

    public static SortedMap cgG() {
        return new TreeMap();
    }

    public static SortedMap a(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static SortedSet cgH() {
        return new TreeSet();
    }

    public static SortedSet b(Comparator comparator) {
        return new TreeSet(comparator);
    }

    public static TreeBag cgI() {
        return new TreeBag();
    }

    public static TreeMap cgJ() {
        return new TreeMap();
    }

    public static TreeMap c(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static TreeSet cgK() {
        return new TreeSet();
    }

    public static TreeSet d(Comparator comparator) {
        return new TreeSet(comparator);
    }

    public static List cgL() {
        return new Vector();
    }

    public static WeakHashMap cgM() {
        return new WeakHashMap();
    }

    public static String q(Collection collection) {
        if (collection == null) {
            return null;
        }
        Object[] objectArray = collection.toArray();
        if (objectArray.length == 0) {
            return "[]";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('[');
        for (int i2 = 0; i2 < objectArray.length - 1; ++i2) {
            stringBuilder.append(objectArray[i2]);
            stringBuilder.append(',');
            stringBuilder.append(' ');
        }
        stringBuilder.append(objectArray[objectArray.length - 1]);
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    private kvs() {
    }
}

