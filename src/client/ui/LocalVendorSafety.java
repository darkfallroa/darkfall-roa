import java.util.*;

/** Refuse malformed catalog rows rather than crashing the entire native GUI. */
public final class LocalVendorSafety {
    private static final Set<Integer> reported=new HashSet<Integer>();
    public static boolean invalid(cfh row){
        if(row!=null && row.fso()!=null)return false;
        int type=row instanceof cfj?((cfj)row).getResourceType():-1;
        if(reported.size()<32 && reported.add(type))System.err.println("Vendor/catalog row skipped: missing resource definition, type="+type);
        return true;
    }
    private LocalVendorSafety(){}
}
