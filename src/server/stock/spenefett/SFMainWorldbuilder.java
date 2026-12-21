// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett;

import java.util.ArrayList;
import java.util.Set;
import javax.swing.UIManager;

public class SFMainWorldbuilder
extends dqx {
    public static void main(String[] stringArray) {
        System.loadLibrary("SFMiddleWare");
        SFMainWorldbuilder.D(stringArray);
        SFMainWorldbuilder.bVG();
        new krn(hip.igT, false);
        cze.ams().run(3);
        dkh.c(0, "SFMainWorldbuilder", "main() : ..::Exiting::..");
        System.exit(0);
    }

    private static void D(String[] stringArray) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].equals("-debug")) {
                if (stringArray[i2 + 1].equals("VERBOSE")) {
                    dkh.etz = 1;
                    System.out.print("Verbose level set!");
                    continue;
                }
                if (stringArray[i2 + 1].equals("INFO")) {
                    dkh.etz = 2;
                    System.out.print("Info level set!");
                    continue;
                }
                if (stringArray[i2 + 1].equals("NOTICE")) {
                    dkh.etz = 3;
                    System.out.print("NOTICE level set!");
                    continue;
                }
                if (stringArray[i2 + 1].equals("WARNING")) {
                    dkh.etz = 4;
                    System.out.print("Verbose WARNING set!");
                    continue;
                }
                if (stringArray[i2 + 1].equals("ERROR")) {
                    dkh.etz = 5;
                    System.out.print("Verbose ERROR set!");
                    continue;
                }
                System.out.println("Usage: wb.bat -debug <VERBOSE|INFO|NOTICE|WARNING|ERROR>");
                System.exit(0);
                continue;
            }
            if (stringArray[i2].equals("-cv")) {
                if (stringArray[i2 + 1].equals("on")) {
                    act.agU = true;
                    System.out.print("Version checking is on.");
                    continue;
                }
                if (!stringArray[i2 + 1].equals("off")) continue;
                act.agU = false;
                System.out.print("Version checking is off!");
                continue;
            }
            if (stringArray[i2].equals("-stitchnormals")) {
                act.ahA = true;
                continue;
            }
            if (stringArray[i2].equals("-makelevels")) {
                act.aho = true;
                int n2 = stringArray.length - i2;
                ++i2;
                while (i2 < n2) {
                    if (stringArray[i2].equals("-testingonly")) {
                        act.ahq = true;
                    } else if (stringArray[i2].equals("-bordersonly")) {
                        act.ahr = true;
                    } else if (stringArray[i2].equals("-editzone")) {
                        act.ahs = true;
                    } else if (stringArray[i2].equals("-createempty")) {
                        act.aht = true;
                        act.ahs = true;
                    }
                    ++i2;
                }
                continue;
            }
            if (stringArray[i2].equals("-makecities")) {
                act.ahn = true;
                continue;
            }
            if (stringArray[i2].equals("-makestrips")) {
                act.ahu = true;
                continue;
            }
            if (stringArray[i2].equals("-maketilenavmesh")) {
                act.ahz = true;
                continue;
            }
            if (stringArray[i2].equals("-makeallnavmeshes")) {
                act.ahv = true;
                continue;
            }
            if (stringArray[i2].equals("-makenavmeshes")) {
                act.ahw = true;
                if (i2 + 1 >= stringArray.length) {
                    System.out.println("To make Spawnpoints' navmeshes you need to specify at least one tile name");
                    System.exit(1);
                    return;
                }
                ArrayList arrayList = kvs.cgy();
                while (i2 + 1 < stringArray.length && !stringArray[i2 + 1].startsWith("-")) {
                    arrayList.add(stringArray[++i2]);
                }
                if (arrayList.size() <= 0) {
                    System.out.println("To make Spawnpoints' navmeshes you need to specify at least one tile name");
                    System.exit(1);
                    return;
                }
                act.ahx = arrayList;
                continue;
            }
            if (!stringArray[i2].equals("-makelevel")) continue;
            act.ahp = true;
            if (i2 + 1 >= stringArray.length) {
                System.out.println("To make levels you need to specify a tile name");
                System.exit(1);
                return;
            }
            Set set = kvs.cgA();
            ++i2;
            while (i2 < stringArray.length) {
                if (stringArray[i2].startsWith("-")) {
                    if (stringArray[i2].equals("-editzone")) {
                        act.ahs = true;
                    } else if (stringArray[i2].equals("-createempty")) {
                        act.aht = true;
                        act.ahs = true;
                    }
                } else {
                    set.add(stringArray[i2]);
                }
                ++i2;
            }
            act.ahy = set;
            return;
        }
    }

    private static void bVG() {
        new UIManager();
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

