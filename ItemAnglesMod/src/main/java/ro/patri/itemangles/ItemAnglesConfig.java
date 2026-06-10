package ro.patri.itemangles;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ItemAnglesConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("item-angles.json");

    public TransformSettings mainHand = new TransformSettings();
    public TransformSettings offHand = new TransformSettings();

    public static ItemAnglesConfig load() {
        if (!Files.exists(CONFIG_PATH)) {
            ItemAnglesConfig config = defaults();
            config.save();
            return config;
        }

        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            ItemAnglesConfig config = GSON.fromJson(reader, ItemAnglesConfig.class);
            return config == null ? defaults() : config.withMissingDefaults();
        } catch (IOException exception) {
            return defaults();
        }
    }

    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException ignored) {
        }
    }

    public TransformSettings hand(boolean offHandSelected) {
        return offHandSelected ? offHand : mainHand;
    }

    private ItemAnglesConfig withMissingDefaults() {
        if (mainHand == null) {
            mainHand = new TransformSettings();
        }
        if (offHand == null) {
            offHand = new TransformSettings();
        }
        if (mainHand.scale == 0.0f) {
            mainHand.scale = 1.0f;
        }
        if (offHand.scale == 0.0f) {
            offHand.scale = 1.0f;
        }
        return this;
    }

    private static ItemAnglesConfig defaults() {
        ItemAnglesConfig config = new ItemAnglesConfig();
        config.mainHand.translateX = 0.0f;
        config.mainHand.translateY = 0.0f;
        config.mainHand.translateZ = 0.0f;
        config.offHand = config.mainHand.copy();
        return config;
    }
}
