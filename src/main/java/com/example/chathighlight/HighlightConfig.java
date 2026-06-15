package com.example.chathighlight;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class HighlightConfig {

    private static final Gson GSON = new Gson();
    private static final Path FILE = Path.of("config/chathighlight.json");

    public static List<String> keywords = new ArrayList<>();

    public static void load() {
        try {
            if (!Files.exists(FILE)) {
                save();
                return;
            }
            Reader r = Files.newBufferedReader(FILE);
            keywords = GSON.fromJson(r, new TypeToken<List<String>>(){}.getType());
            r.close();
            if (keywords == null) keywords = new ArrayList<>();
        } catch (Exception e) {
            keywords = new ArrayList<>();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Writer w = Files.newBufferedWriter(FILE);
            GSON.toJson(keywords, w);
            w.close();
        } catch (Exception ignored) {}
    }

    public static void add(String w) {
        if (!keywords.contains(w)) {
            keywords.add(w);
            save();
        }
    }

    public static void remove(String w) {
        keywords.remove(w);
        save();
    }
}
