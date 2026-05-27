import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CarTollCollector {
        public record State(int x, int y, Dir facing) {}
        public enum Dir {
            EAST(1, 0),
            NORTH(0, 1),
            WEST(-1, 0),
            SOUTH(0, -1);
            final int dx;
            final int dy;
            Dir(int dx, int dy) {
                this.dx = dx;
                this.dy = dy;
            }
            Dir left() {
                return switch (this) {
                    case EAST -> NORTH;
                    case NORTH -> WEST;
                    case WEST -> SOUTH;
                    case SOUTH -> EAST;
                };
            }
            Dir right() {
                return switch (this) {
                    case EAST -> SOUTH;
                    case SOUTH -> WEST;
                    case WEST -> NORTH;
                    case NORTH -> EAST;
                };
            }
        }
        public static State run(List<String> commands) {
            int x = 0, y = 0;
            Dir d = Dir.EAST;
            Pattern forward = Pattern.compile("^F(\\d+)$", Pattern.CASE_INSENSITIVE);
            for (String raw : commands) {
                String token = raw.trim().toUpperCase();
                if (token.isEmpty()) continue;
                if ("TL".equals(token)) {
                    d = d.left();
                    continue;
                }
                if ("TR".equals(token)) {
                    d = d.right();
                    continue;
                }
                Matcher m = forward.matcher(token);
                if (m.matches()) {
                    int steps = Integer.parseInt(m.group(1));
                    x += d.dx * steps;
                    y += d.dy * steps;
                    continue;
                }
                throw new IllegalArgumentException("Unknown command: " + raw);
            }
            return new State(x, y, d);
        }
        public static void main(String[] args) {
            List<String> path = List.of("F1", "TL", "F2", "TL", "F4", "TL","F4","TL", "F3", "TL", "F5");
            System.out.println(run(path));
        }
}
