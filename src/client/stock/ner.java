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

public class ner {
    public static ArrayList rzj() {
        return new ArrayList();
    }

    public static ArrayList dwb(int n) {
        return new ArrayList(n);
    }

    public static ArrayList ahm(Object[] objectArray) {
        return new ArrayList<Object>(Arrays.asList(objectArray));
    }

    public static Map aab(Class clazz) {
        return new EnumMap(clazz);
    }

    public static EnumSet aac(Class clazz) {
        return EnumSet.noneOf(clazz);
    }

    public static Map rzk() {
        return new HashMap();
    }

    public static Map dwc(int n) {
        return new HashMap(n);
    }

    public static Set rzl() {
        return new HashSet();
    }

    public static Map rzm() {
        return new Hashtable();
    }

    public static Map dwd(int n) {
        return new Hashtable(n);
    }

    public static Map bpa(boolean bl) {
        return new LinkedHashMap(16, 0.75f, bl);
    }

    public static Set rzn() {
        return new LinkedHashSet();
    }

    public static LinkedList rzo() {
        return new LinkedList();
    }

    public static nea rzp() {
        return new nea();
    }

    public static nhh rzq() {
        return new nhh();
    }

    public static SortedMap rzr() {
        return new TreeMap();
    }

    public static SortedMap aaa(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static SortedSet rzs() {
        return new TreeSet();
    }

    public static SortedSet aab(Comparator comparator) {
        return new TreeSet(comparator);
    }

    public static TreeMap rzt() {
        return new TreeMap();
    }

    public static TreeMap aac(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static TreeSet rzu() {
        return new TreeSet();
    }

    public static TreeSet aad(Comparator comparator) {
        return new TreeSet(comparator);
    }

    public static List rzv() {
        return new Vector();
    }

    public static WeakHashMap rzw() {
        return new WeakHashMap();
    }

    public static String abb(Collection collection) {
        if (collection == null) {
            return null;
        }
        Object[] objectArray = collection.toArray();
        if (objectArray.length == 0) {
            return "[]";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('[');
        for (int i = 0; i < objectArray.length - 1; ++i) {
            stringBuilder.append(objectArray[i]);
            stringBuilder.append(',');
            stringBuilder.append(' ');
        }
        stringBuilder.append(objectArray[objectArray.length - 1]);
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    private ner() {
    }
}

