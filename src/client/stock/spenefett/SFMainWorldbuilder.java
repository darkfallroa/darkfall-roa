// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett;

import java.util.ArrayList;
import java.util.Set;
import javax.swing.UIManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFMainWorldbuilder
extends abf {
    public static void main(String[] stringArray) {
        System.loadLibrary("SFMiddleWare");
        SFMainWorldbuilder.aaa(stringArray);
        SFMainWorldbuilder.abh();
        new nwx(SFDarkfallConfig.bprh, false);
        nsf.sum().run(3);
        nhv.aav(0, "SFMainWorldbuilder", "main() : ..::Exiting::..");
        System.exit(0);
    }

    private static void aaa(String[] stringArray) {
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].equals("-debug")) {
                if (stringArray[i + 1].equals("VERBOSE")) {
                    nhv.btjc = 1;
                    System.out.print("Verbose level set!");
                    continue;
                }
                if (stringArray[i + 1].equals("INFO")) {
                    nhv.btjc = 2;
                    System.out.print("Info level set!");
                    continue;
                }
                if (stringArray[i + 1].equals("NOTICE")) {
                    nhv.btjc = 3;
                    System.out.print("NOTICE level set!");
                    continue;
                }
                if (stringArray[i + 1].equals("WARNING")) {
                    nhv.btjc = 4;
                    System.out.print("Verbose WARNING set!");
                    continue;
                }
                if (stringArray[i + 1].equals("ERROR")) {
                    nhv.btjc = 5;
                    System.out.print("Verbose ERROR set!");
                    continue;
                }
                System.out.println("Usage: wb.bat -debug <VERBOSE|INFO|NOTICE|WARNING|ERROR>");
                System.exit(0);
                continue;
            }
            if (stringArray[i].equals("-cv")) {
                if (stringArray[i + 1].equals("on")) {
                    SFWorldbuilderGlobals.bvxo = true;
                    System.out.print("Version checking is on.");
                    continue;
                }
                if (!stringArray[i + 1].equals("off")) continue;
                SFWorldbuilderGlobals.bvxo = false;
                System.out.print("Version checking is off!");
                continue;
            }
            if (stringArray[i].equals("-stitchnormals")) {
                SFWorldbuilderGlobals.bvyt = true;
                continue;
            }
            if (stringArray[i].equals("-makelevels")) {
                SFWorldbuilderGlobals.bvyh = true;
                int n = stringArray.length - i;
                ++i;
                while (i < n) {
                    if (stringArray[i].equals("-testingonly")) {
                        SFWorldbuilderGlobals.bvyj = true;
                    } else if (stringArray[i].equals("-bordersonly")) {
                        SFWorldbuilderGlobals.bvyk = true;
                    } else if (stringArray[i].equals("-editzone")) {
                        SFWorldbuilderGlobals.bvyl = true;
                    } else if (stringArray[i].equals("-createempty")) {
                        SFWorldbuilderGlobals.bvym = true;
                        SFWorldbuilderGlobals.bvyl = true;
                    }
                    ++i;
                }
                continue;
            }
            if (stringArray[i].equals("-makecities")) {
                SFWorldbuilderGlobals.bvyg = true;
                continue;
            }
            if (stringArray[i].equals("-makestrips")) {
                SFWorldbuilderGlobals.bvyn = true;
                continue;
            }
            if (stringArray[i].equals("-maketilenavmesh")) {
                SFWorldbuilderGlobals.bvys = true;
                continue;
            }
            if (stringArray[i].equals("-makeallnavmeshes")) {
                SFWorldbuilderGlobals.bvyo = true;
                continue;
            }
            if (stringArray[i].equals("-makenavmeshes")) {
                SFWorldbuilderGlobals.bvyp = true;
                if (i + 1 >= stringArray.length) {
                    System.out.println("To make Spawnpoints' navmeshes you need to specify at least one tile name");
                    System.exit(1);
                    return;
                }
                ArrayList arrayList = ner.rzj();
                while (i + 1 < stringArray.length && !stringArray[i + 1].startsWith("-")) {
                    arrayList.add(stringArray[++i]);
                }
                if (arrayList.size() <= 0) {
                    System.out.println("To make Spawnpoints' navmeshes you need to specify at least one tile name");
                    System.exit(1);
                    return;
                }
                SFWorldbuilderGlobals.bvyq = arrayList;
                continue;
            }
            if (!stringArray[i].equals("-makelevel")) continue;
            SFWorldbuilderGlobals.bvyi = true;
            if (i + 1 >= stringArray.length) {
                System.out.println("To make levels you need to specify a tile name");
                System.exit(1);
                return;
            }
            Set set2 = ner.rzl();
            ++i;
            while (i < stringArray.length) {
                if (stringArray[i].startsWith("-")) {
                    if (stringArray[i].equals("-editzone")) {
                        SFWorldbuilderGlobals.bvyl = true;
                    } else if (stringArray[i].equals("-createempty")) {
                        SFWorldbuilderGlobals.bvym = true;
                        SFWorldbuilderGlobals.bvyl = true;
                    }
                } else {
                    set2.add(stringArray[i]);
                }
                ++i;
            }
            SFWorldbuilderGlobals.bvyr = set2;
            return;
        }
    }

    private static void abh() {
        new UIManager();
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

