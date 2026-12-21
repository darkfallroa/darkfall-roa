package dfhost.frontend;

import java.util.HashMap;
import java.util.Map;


final class Roa64CooldownClock {
    private static final class Block { double sourceStart, sourceEnd, start, end; }
    private final Map<Integer, Block> blocks = new HashMap<Integer, Block>();
    synchronized double[] map(int skill, double sourceStart, double sourceEnd, double now) {
        double duration = sourceEnd - sourceStart;
        if (Double.isNaN(duration) || Double.isInfinite(duration) || duration <= 0 || duration > 604800 || now < 0)
            throw new IllegalArgumentException("Invalid cooldown interval");
        Block block = blocks.get(Integer.valueOf(skill));
        if (block == null || block.sourceStart != sourceStart || block.sourceEnd != sourceEnd) {
            if (blocks.size() >= 1024) blocks.clear();
            block = new Block();
            block.sourceStart = sourceStart; block.sourceEnd = sourceEnd;
            block.start = Math.max(.001, now); block.end = block.start + duration;
            blocks.put(Integer.valueOf(skill), block);
        }
        return new double[]{block.start, block.end};
    }
}
