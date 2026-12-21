// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class gqa {
    private List hAe = kvs.cgy();

    public void init() {
        this.hAe.clear();
        this.hAe = kvs.cgy();
    }

    public boolean b(Object object, Field field, String string) {
        String string2 = field.getType().getName();
        Object object2 = this.M(string2, string);
        try {
            field.setAccessible(true);
            field.set(object, object2);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public void a(List list, int n2, String string, String string2) {
        list.set(n2, this.M(string, string2));
    }

    public void a(Map map2, String string, String string2, Object object) {
        map2.put(this.M(string, string2), object);
    }

    public void a(Map map2, Object object, String string, String string2) {
        map2.put(object, this.M(string, string2));
    }

    public void a(Object object, String string, alq alq2) {
        Object object2;
        if (this.hAe.contains(object)) {
            object2 = this.ah(object).getName();
            if (!((String)object2).equals("spenefett.util.SFGUID") && !this.kI((String)object2)) {
                alq2.add(new alq("Loop reference", 7));
                return;
            }
        } else {
            this.hAe.add(object);
        }
        object2 = this.ah(object);
        if (object2 == null) {
            alq2.add(new alq("Unknown objectclass!", 7));
            return;
        }
        if (this.kI(((Class)object2).getName())) {
            alq alq3 = null;
            alq3 = string != null ? new alq(string, 3) : new alq(((Class)object2).getName(), 3);
            alq alq4 = new alq(object.toString(), 4, object);
            alq2.add(alq3);
            alq2.add(alq4);
        } else if (((Class)object2).getName().equals("java.util.List")) {
            alq alq5 = new alq("java.util.List", 1, object);
            alq2.add(alq5);
            this.a((List)object, alq5);
        } else if (((Class)object2).getName().equals("spenefett.util.HashMap")) {
            alq alq6 = new alq("spenefett.util.HashMap", 1, object);
            alq2.add(alq6);
            this.a((HashMap)object, alq6);
        } else if (((Class)object2).getName().equals("java.util.HashMap")) {
            alq alq7 = new alq("java.util.HashMap", 1, object);
            alq2.add(alq7);
            this.b((HashMap)object, alq7);
        } else {
            alq alq8 = new alq(((Class)object2).getName(), 3);
            alq alq9 = new alq(((Class)object2).getName(), 1, object);
            alq2.add(alq8);
            alq2.add(alq9);
            Field[] fieldArray = ((Class)object2).getDeclaredFields();
            Field field = null;
            Object object3 = null;
            for (int i2 = 0; i2 < fieldArray.length; ++i2) {
                field = fieldArray[i2];
                field.setAccessible(true);
                if (this.N(field.getName(), field.getType().getName())) continue;
                Object[] objectArray = new Object[]{object, field};
                alq alq10 = new alq("Field", 7, objectArray);
                alq alq11 = new alq(field.getName(), 2, field);
                alq10.add(alq11);
                alq2.add(alq10);
                try {
                    object3 = fieldArray[i2].get(object);
                    if (object3 == null) {
                        alq10.add(new alq(field.getType().getName(), 3));
                        alq10.add(new alq("null", 7));
                        continue;
                    }
                    this.a(object3, field.getType().getName(), alq10);
                    continue;
                }
                catch (Exception exception) {
                    alq10.add(new alq("Exception: " + exception.toString(), 7));
                }
            }
        }
    }

    private Object M(String string, String string2) {
        Object object = null;
        if (string.equals("java.lang.String")) {
            object = string2;
        } else if (string.equals("int") || string.equals("java.lang.Integer")) {
            object = new Integer(string2);
        } else if (string.equals("float") || string.equals("java.lang.Float")) {
            object = new Float(string2);
        } else if (string.equals("boolean") || string.equals("java.lang.Boolean")) {
            object = Boolean.valueOf(string2);
        } else if (string.equals("java.lang.double") || string.equals("java.lang.Double")) {
            object = new Double(string2);
        } else if (string.equals("long") || string.equals("java.lang.Long")) {
            object = new Long(string2);
        }
        return object;
    }

    private void a(List list, alq alq2) {
        if (list.size() == 0) {
            alq alq3 = new alq("Empty", 7);
            alq2.add(alq3);
        } else {
            Object var3_4 = null;
            alq alq4 = null;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                var3_4 = list.get(i2);
                Object[] objectArray = new Object[]{list, new Integer(i2), this.ah(var3_4).getName()};
                alq4 = new alq("ListItem", 7, objectArray);
                this.a(var3_4, null, alq4);
                alq2.add(alq4);
            }
        }
    }

    private void a(HashMap hashMap, alq alq2) {
        if (hashMap.size() == 0) {
            alq alq3 = new alq("Empty", 7);
            alq2.add(alq3);
        } else {
            Iterator iterator = hashMap.entrySet().iterator();
            Map.Entry entry = null;
            alq alq4 = null;
            while (iterator.hasNext()) {
                entry = iterator.next();
                if (entry.getKey() != null && entry.getValue() != null) {
                    Object[] objectArray = new Object[]{hashMap, this.ah(entry.getKey()).getName(), entry.getKey(), this.ah(entry.getValue()).getName(), entry.getValue()};
                    alq4 = new alq("Entry", 7, objectArray);
                    alq2.add(alq4);
                } else {
                    alq4 = new alq("Entry", 7);
                    alq2.add(alq4);
                }
                if (entry.getKey() != null) {
                    this.a(entry.getKey(), null, alq4);
                } else {
                    alq4.add(new alq("null", 7));
                }
                if (entry.getValue() != null) {
                    this.a(entry.getValue(), null, alq4);
                    continue;
                }
                alq4.add(new alq("null", 7));
            }
        }
    }

    private void b(HashMap hashMap, alq alq2) {
        if (hashMap.size() == 0) {
            alq alq3 = new alq("Empty", 7);
            alq2.add(alq3);
        } else {
            Iterator iterator = hashMap.entrySet().iterator();
            Map.Entry entry = null;
            alq alq4 = null;
            while (iterator.hasNext()) {
                entry = iterator.next();
                if (entry.getKey() != null && entry.getValue() != null) {
                    Object[] objectArray = new Object[]{hashMap, this.ah(entry.getKey()).getName(), entry.getKey(), this.ah(entry.getValue()).getName(), entry.getValue()};
                    alq4 = new alq("Entry", 7, objectArray);
                    alq2.add(alq4);
                } else {
                    alq4 = new alq("Entry", 7);
                    alq2.add(alq4);
                }
                if (entry.getKey() != null) {
                    this.a(entry.getKey(), null, alq4);
                } else {
                    alq4.add(new alq("null", 7));
                }
                if (entry.getValue() != null) {
                    this.a(entry.getValue(), null, alq4);
                    continue;
                }
                alq4.add(new alq("null", 7));
            }
        }
    }

    private Class ah(Object object) {
        Class<?> clazz = null;
        Class<?>[] classArray = object.getClass().getClasses();
        if (classArray.length == 0) {
            return object.getClass();
        }
        for (int i2 = 0; i2 < classArray.length; ++i2) {
            if (classArray[i2].isInterface()) continue;
            clazz = classArray[i2];
        }
        return clazz;
    }

    private boolean kI(String string) {
        return string.equals("java.lang.String") || string.equals("int") || string.equals("float") || string.equals("boolean") || string.equals("java.lang.double") || string.equals("long") || string.equals("java.lang.Integer") || string.equals("java.lang.Float") || string.equals("java.lang.Boolean") || string.equals("java.lang.Double") || string.equals("java.lang.Long");
    }

    private boolean N(String string, String string2) {
        return string2.equals("spenefett.util.SFOut") || string2.equals("spenefett.gamelogic.framework.object.skill.SFActionTable") || string2.equals("spenefett.gamelogic.framework.object.skill.SFSkillTable") || string2.equals("spenefett.gamelogic.framework.object.skill.SFActionSkillMapper") || string2.equals("spenefett.gamelogic.framework.modifier.SFModifierTable") || string.equals("TO_ALL");
    }
}

