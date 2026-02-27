package coding;

import java.util.*;


public class OnClassScheduler {

    static class Rotation {
        String name;
        int start, end;

        Rotation(String name, int start, int end) {
            this.name = name;
            this.start = start;
            this.end = end;
        }
    }

    static class Event {
        int time;
        String name;
        boolean isStart;

        Event(int time, String name, boolean isStart) {
            this.time = time;
            this.name = name;
            this.isStart = isStart;
        }
    }

    static class Interval {
        int start, end;
        List<String> onCallPeople;

        Interval(int start, int end, List<String> onCallPeople) {
            this.start = start;
            this.end = end;
            this.onCallPeople = new ArrayList<>(onCallPeople);
        }

        @Override
        public String toString() {
            return start + " " + end + " " + String.join(", ", onCallPeople);
        }
    }

    public static List<Interval> mergeRotations(List<Rotation> rotations) {
        List<Event> events = new ArrayList<>();

        for (Rotation r : rotations) {
            if (r.start == r.end) continue;  // Ignore zero-duration
            events.add(new Event(r.start, r.name, true));
            events.add(new Event(r.end, r.name, false));
        }

        // Sort events by time, then end before start at same time
        events.sort((a, b) -> {
            if (a.time != b.time) return Integer.compare(a.time, b.time);
            return Boolean.compare(a.isStart, b.isStart); // false < true => end before start
        });

        List<Interval> result = new ArrayList<>();
        Set<String> active = new TreeSet<>();
        Integer prevTime = null;

        for (Event e : events) {
            if (prevTime != null && e.time != prevTime && !active.isEmpty()) {
                result.add(new Interval(prevTime, e.time, new ArrayList<>(active)));
            }

            if (e.isStart) {
                active.add(e.name);
            } else {
                active.remove(e.name);
            }

            prevTime = e.time;
        }

        return result;
    }

    public static void main(String[] args) {
        List<Rotation> input = Arrays.asList(
                new Rotation("Evy", 10, 100),
                new Rotation("Ben", 50, 70),
                new Rotation("Carla", 60, 120),
                new Rotation("David", 150, 300)
        );

        List<Interval> result = mergeRotations(input);
        for (Interval interval : result) {
            System.out.println(interval);
        }
    }
}
