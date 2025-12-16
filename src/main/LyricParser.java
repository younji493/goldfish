package main;

import java.io.*;
import java.util.*;

class LyricParser {

    static List<LyricLine> parse(String filename) throws IOException {
        List<LyricLine> result = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            if (!line.contains("|")) continue;

            String[] parts = line.split("\\|", 2); // ⭐ 핵심 수정

            double time = Double.parseDouble(parts[0]);
            String text = parts[1]; // 공백도 안전

            if (text.length() == 0) {
                text = " ";
            } else if (text.equals("\\n")) {
                text = "\n";
            }

            result.add(new LyricLine(time, text));
        }

        br.close();
        return result;
    }
}
