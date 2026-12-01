package dev.anvilcraft.tofusthinking.config;

import com.google.gson.annotations.SerializedName;
import dev.anvilcraft.lib.v2.config.BoundedDiscrete;
import dev.anvilcraft.lib.v2.config.CollapsibleObject;
import dev.anvilcraft.lib.v2.config.Comment;
import dev.anvilcraft.lib.v2.config.Config;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import net.neoforged.fml.config.ModConfig;

@Config(name = AnvilCraftTofusThinking.MOD_ID,type = ModConfig.Type.SERVER)
public class AnvilCraftTofusThinkServerConfig {

    @Comment("Can Tofu Anvil Ignore Enchantment Conflict")
    public boolean canTofuAnvilIgnoreEnchantmentConflict = true;

    @SerializedName("Item Config")
    @Comment("Adjusts settings related to item behavior")
    @CollapsibleObject
    public ItemConfigs itemConfig = new ItemConfigs();

    public static class ItemConfigs {
        @Comment("Can apply Magnetic Attraction when use Magnet on anvil")
        public boolean canMakeMagneticAttraction = true;

        @Comment("Can Potion Jar Not Consumer when filled fully")
        public boolean canPotionJarInfinity = true;
    }

    @SerializedName("Machine Config")
    @Comment("Adjusts settings related to machines behavior")
    @CollapsibleObject
    public MachinesConfigs machinesConfig = new MachinesConfigs();

    public static class MachinesConfigs {
        @Comment("Original Conduit which Overload will make a Explosion,When true,It will break blocks")
        public boolean originalConduitOverloadTakeDestructiveExplosion = true;

        @Comment("Original Conduit can repair player's items")
        public boolean originalConduitCanRepairPlayerItem = true;

        @Comment("Overload Generator which Overload will make destruction when true")
        public boolean overloadGeneratorOverloadTakeDestruction = true;

        @Comment("Smart Power Converter Max Input")
        @BoundedDiscrete(min = 1, max = Integer.MAX_VALUE)
        public int smartPowerConverterMaxInput = 4096;

        @Comment("Smart Power Converter Extremely Big Max Input")
        @BoundedDiscrete(min = 1, max = Integer.MAX_VALUE)
        public int smartPowerConverterExtremelyBigMaxInput = 1048567;
    }
}
