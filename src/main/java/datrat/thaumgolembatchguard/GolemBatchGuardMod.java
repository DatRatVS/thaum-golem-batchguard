package datrat.thaumgolembatchguard;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(
    modid = GolemBatchGuardMod.MODID,
    name = GolemBatchGuardMod.NAME,
    version = GolemBatchGuardMod.VERSION,
    dependencies = "required-after:Thaumcraft;after:hqm-dontvoidmyitems@[1.0.2,)"
)
public final class GolemBatchGuardMod {
    public static final String MODID = "thaum-golem-batchguard";
    public static final String NAME = "Thaumcraft: Golem Batch Guard";
    public static final String VERSION = "1.0.0";

    public static Logger logger;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        GolemBatchGuardConfig.load(event.getSuggestedConfigurationFile());
        logger.info("Loaded {}", NAME);
    }
}
