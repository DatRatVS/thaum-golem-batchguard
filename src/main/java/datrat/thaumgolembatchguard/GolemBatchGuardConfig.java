package datrat.thaumgolembatchguard;

import java.io.File;
import net.minecraftforge.common.config.Configuration;

public final class GolemBatchGuardConfig {
    private static final String CATEGORY_GENERAL = Configuration.CATEGORY_GENERAL;

    public static boolean enableBatchGuard = true;
    public static int minBatchSize = 1;
    public static boolean debugLogging = false;

    private GolemBatchGuardConfig() {
    }

    public static void load(File file) {
        Configuration config = new Configuration(file);

        try {
            config.load();
            enableBatchGuard = config.getBoolean(
                "enableBatchGuard",
                CATEGORY_GENERAL,
                true,
                "Enable guarded smaller-batch insertion for Thaumcraft golem item placement."
            );
            minBatchSize = config.getInt(
                "minBatchSize",
                CATEGORY_GENERAL,
                1,
                1,
                64,
                "Smallest batch size used while searching for an accepted insertion amount."
            );
            debugLogging = config.getBoolean(
                "debugLogging",
                CATEGORY_GENERAL,
                false,
                "Log guarded insertion decisions."
            );
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
}
