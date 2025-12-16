package main;

import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        List<LyricLine> lyrics = LyricParser.parse("lyrics.txt");

        TimeController clock = new TimeController();
        ConsoleRenderer renderer = new ConsoleRenderer();

        clock.start();

        int idx = 0;

        while (idx < lyrics.size()) {
            double now = clock.now();

            if (now >= lyrics.get(idx).timestamp) {
                renderer.append(lyrics.get(idx).text);
                idx++;
            }

            Thread.sleep(30);
        }
    }
}
