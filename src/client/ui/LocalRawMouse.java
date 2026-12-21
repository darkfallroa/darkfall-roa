import java.util.List;

/** Raw axes use their latest cumulative reading, without retaining a smoothing window. */
public final class LocalRawMouse {
    static double latest(List<lou> pending,List<lou> history,double previous){
        double value=previous;
        if(!pending.isEmpty())value=pending.get(pending.size()-1).Value;
        else if(!history.isEmpty())value=history.get(history.size()-1).Value;
        pending.clear();history.clear();
        return value;
    }
    private LocalRawMouse(){}
}
