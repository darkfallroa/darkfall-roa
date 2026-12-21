// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class acz {
    private List ajd = ner.rzj();

    public void ack() {
        this.ajd.clear();
        this.ajd = ner.rzj();
    }

    public boolean aaa(Object object, Field field, String string) {
        String string2 = field.getType().getName();
        Object object2 = this.aaa(string2, string);
        try {
            field.setAccessible(true);
            field.set(object, object2);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public void aaa(List list, int n, String string, String string2) {
        list.set(n, this.aaa(string, string2));
    }

    public void aaa(Map map2, String string, String string2, Object object) {
        map2.put(this.aaa(string, string2), object);
    }

    public void aaa(Map map2, Object object, String string, String string2) {
        map2.put(object, this.aaa(string, string2));
    }

    public void aaa(Object object, String string, acy acy2) {
        Object object2;
        if (this.ajd.contains(object)) {
            object2 = this.aac(object).getName();
            if (!((String)object2).equals("spenefett.util.SFGUID") && !this.aan((String)object2)) {
                acy2.add(new acy("Loop reference", 7));
                return;
            }
        } else {
            this.ajd.add(object);
        }
        object2 = this.aac(object);
        if (object2 == null) {
            acy2.add(new acy("Unknown objectclass!", 7));
            return;
        }
        if (this.aan(((Class)object2).getName())) {
            acy acy3 = null;
            acy3 = string != null ? new acy(string, 3) : new acy(((Class)object2).getName(), 3);
            acy acy4 = new acy(object.toString(), 4, object);
            acy2.add(acy3);
            acy2.add(acy4);
        } else if (((Class)object2).getName().equals("java.util.List")) {
            acy acy5 = new acy("java.util.List", 1, object);
            acy2.add(acy5);
            this.aaa((List)object, acy5);
        } else if (((Class)object2).getName().equals("spenefett.util.HashMap")) {
            acy acy6 = new acy("spenefett.util.HashMap", 1, object);
            acy2.add(acy6);
            this.aaa((HashMap)object, acy6);
        } else if (((Class)object2).getName().equals("java.util.HashMap")) {
            acy acy7 = new acy("java.util.HashMap", 1, object);
            acy2.add(acy7);
            this.aab((HashMap)object, acy7);
        } else {
            acy acy8 = new acy(((Class)object2).getName(), 3);
            acy acy9 = new acy(((Class)object2).getName(), 1, object);
            acy2.add(acy8);
            acy2.add(acy9);
            Field[] fieldArray = ((Class)object2).getDeclaredFields();
            Field field = null;
            Object object3 = null;
            for (int i = 0; i < fieldArray.length; ++i) {
                field = fieldArray[i];
                field.setAccessible(true);
                if (this.aab(field.getName(), field.getType().getName())) continue;
                Object[] objectArray = new Object[]{object, field};
                acy acy10 = new acy("Field", 7, objectArray);
                acy acy11 = new acy(field.getName(), 2, field);
                acy10.add(acy11);
                acy2.add(acy10);
                try {
                    object3 = fieldArray[i].get(object);
                    if (object3 == null) {
                        acy10.add(new acy(field.getType().getName(), 3));
                        acy10.add(new acy("null", 7));
                        continue;
                    }
                    this.aaa(object3, field.getType().getName(), acy10);
                    continue;
                }
                catch (Exception exception) {
                    acy10.add(new acy("Exception: " + exception.toString(), 7));
                }
            }
        }
    }

    private Object aaa(String string, String string2) {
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

    private void aaa(List list, acy acy2) {
        if (list.size() == 0) {
            acy acy3 = new acy("Empty", 7);
            acy2.add(acy3);
        } else {
            Object var3_4 = null;
            acy acy4 = null;
            for (int i = 0; i < list.size(); ++i) {
                var3_4 = list.get(i);
                Object[] objectArray = new Object[]{list, new Integer(i), this.aac(var3_4).getName()};
                acy4 = new acy("ListItem", 7, objectArray);
                this.aaa(var3_4, null, acy4);
                acy2.add(acy4);
            }
        }
    }

    private void aaa(HashMap hashMap, acy acy2) {
        if (hashMap.size() == 0) {
            acy acy3 = new acy("Empty", 7);
            acy2.add(acy3);
        } else {
            Iterator iterator = hashMap.entrySet().iterator();
            Map.Entry entry = null;
            acy acy4 = null;
            while (iterator.hasNext()) {
                entry = iterator.next();
                if (entry.getKey() != null && entry.getValue() != null) {
                    Object[] objectArray = new Object[]{hashMap, this.aac(entry.getKey()).getName(), entry.getKey(), this.aac(entry.getValue()).getName(), entry.getValue()};
                    acy4 = new acy("Entry", 7, objectArray);
                    acy2.add(acy4);
                } else {
                    acy4 = new acy("Entry", 7);
                    acy2.add(acy4);
                }
                if (entry.getKey() != null) {
                    this.aaa(entry.getKey(), null, acy4);
                } else {
                    acy4.add(new acy("null", 7));
                }
                if (entry.getValue() != null) {
                    this.aaa(entry.getValue(), null, acy4);
                    continue;
                }
                acy4.add(new acy("null", 7));
            }
        }
    }

    private void aab(HashMap hashMap, acy acy2) {
        if (hashMap.size() == 0) {
            acy acy3 = new acy("Empty", 7);
            acy2.add(acy3);
        } else {
            Iterator iterator = hashMap.entrySet().iterator();
            Map.Entry entry = null;
            acy acy4 = null;
            while (iterator.hasNext()) {
                entry = iterator.next();
                if (entry.getKey() != null && entry.getValue() != null) {
                    Object[] objectArray = new Object[]{hashMap, this.aac(entry.getKey()).getName(), entry.getKey(), this.aac(entry.getValue()).getName(), entry.getValue()};
                    acy4 = new acy("Entry", 7, objectArray);
                    acy2.add(acy4);
                } else {
                    acy4 = new acy("Entry", 7);
                    acy2.add(acy4);
                }
                if (entry.getKey() != null) {
                    this.aaa(entry.getKey(), null, acy4);
                } else {
                    acy4.add(new acy("null", 7));
                }
                if (entry.getValue() != null) {
                    this.aaa(entry.getValue(), null, acy4);
                    continue;
                }
                acy4.add(new acy("null", 7));
            }
        }
    }

    private Class aac(Object object) {
        Class<?> clazz = null;
        Class<?>[] classArray = object.getClass().getClasses();
        if (classArray.length == 0) {
            return object.getClass();
        }
        for (int i = 0; i < classArray.length; ++i) {
            if (classArray[i].isInterface()) continue;
            clazz = classArray[i];
        }
        return clazz;
    }

    private boolean aan(String string) {
        return string.equals("java.lang.String") || string.equals("int") || string.equals("float") || string.equals("boolean") || string.equals("java.lang.double") || string.equals("long") || string.equals("java.lang.Integer") || string.equals("java.lang.Float") || string.equals("java.lang.Boolean") || string.equals("java.lang.Double") || string.equals("java.lang.Long");
    }

    private boolean aab(String string, String string2) {
        return string2.equals("spenefett.util.SFOut") || string2.equals("spenefett.gamelogic.framework.object.skill.SFActionTable") || string2.equals("spenefett.gamelogic.framework.object.skill.SFSkillTable") || string2.equals("spenefett.gamelogic.framework.object.skill.SFActionSkillMapper") || string2.equals("spenefett.gamelogic.framework.modifier.SFModifierTable") || string.equals("TO_ALL");
    }
}

