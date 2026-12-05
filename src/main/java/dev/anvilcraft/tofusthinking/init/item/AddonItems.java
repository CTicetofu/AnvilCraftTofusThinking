package dev.anvilcraft.tofusthinking.init.item;

import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.data.recipe.AddonItemRecipeLoader;
import dev.anvilcraft.tofusthinking.item.ExtendItem;
import dev.anvilcraft.tofusthinking.item.armor.BounceBoots;
import dev.anvilcraft.tofusthinking.item.armor.ConcreteArmor;
import dev.anvilcraft.tofusthinking.item.curio.AmethystGoldenRing;
import dev.anvilcraft.tofusthinking.item.curio.CurioBaseItem;
import dev.anvilcraft.tofusthinking.item.curio.EnderCharm;
import dev.anvilcraft.tofusthinking.item.curio.PocketPocket;
import dev.anvilcraft.tofusthinking.item.food.AutoCanItem;
import dev.anvilcraft.tofusthinking.item.tool.HammerItem;
import dev.anvilcraft.tofusthinking.item.tool.LightningHammer;
import dev.anvilcraft.tofusthinking.item.tool.PotionJarItem;
import dev.anvilcraft.tofusthinking.item.weapon.*;
import dev.anvilcraft.tofusthinking.item.weapon.ammo.ExplosionArrowItem;
import dev.anvilcraft.tofusthinking.util.DataClass.AttributeInstance;
import dev.anvilcraft.tofusthinking.util.DataClass.EnchantmentKeyInstance;
import dev.dubhe.anvilcraft.init.item.ModComponents;
import dev.dubhe.anvilcraft.init.item.ModItemTags;
import dev.dubhe.anvilcraft.item.ModTiers;
import dev.dubhe.anvilcraft.util.DataGenUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import top.theillusivec4.curios.api.SlotAttribute;

import static dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking.REGISTRUM;

@SuppressWarnings("unused")
public class AddonItems {
    public static void register() {
    }

    public static final ItemEntry<AutoCanItem> AUTO_CAN = REGISTRUM.item("auto_can", properties ->
                    (AutoCanItem) new AutoCanItem(properties.rarity(Rarity.UNCOMMON).stacksTo(1))
                            .withAttribute(new AttributeInstance(SlotAttribute.getOrCreate("charm"),1, AttributeModifier.Operation.ADD_VALUE,"auto_can"))
            )
            .model(DataGenUtil::noExtraModelOrState)
            .tag(AddonItemTags.CURIOS_CHARM)
            .recipe(AddonItemRecipeLoader::autoCan)
            .register();

    public static final ItemEntry<CurioBaseItem> CHARM_AMULET = REGISTRUM.item("charm_amulet",properties ->
            new CurioBaseItem(properties.stacksTo(1).rarity(Rarity.UNCOMMON)).withAttribute(new AttributeInstance(SlotAttribute.getOrCreate("charm"),3, AttributeModifier.Operation.ADD_VALUE,"charm_amulet")))
            .defaultModel()
            .tag(AddonItemTags.CURIOS_CHARM)
            .register();

    public static final ItemEntry<CurioBaseItem> ELASTIC_ANTI_FIRE_SHIELD = REGISTRUM.item("elastic_anti_fire_shield",properties ->
            (CurioBaseItem) new CurioBaseItem(properties.stacksTo(1).rarity(Rarity.UNCOMMON).fireResistant())
                            .withAttribute(
                                    new AttributeInstance(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE,1, AttributeModifier.Operation.ADD_VALUE,"elastic_anti_fire_shield"),
                                    new AttributeInstance(Attributes.BURNING_TIME,-1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,"elastic_anti_fire_shield")
                            )
                            .addComponent(
                                    Component.translatable("tooltip.anvilcraft_tofus_thinking.elastic_anti_fire_shield_1").withStyle(ChatFormatting.YELLOW),
                                    Component.translatable("tooltip.anvilcraft_tofus_thinking.elastic_anti_fire_shield_2").withStyle(ChatFormatting.YELLOW)
                            )
            )
            .defaultModel()
            .tag(AddonItemTags.CURIOS_HANDS)
            .recipe(AddonItemRecipeLoader::elasticAntiFireShield)
            .register();

    public static final ItemEntry<AmethystGoldenRing> AMETHYST_GOLDEN_RING = REGISTRUM.item("amethyst_golden_ring", properties ->
                    (AmethystGoldenRing) new AmethystGoldenRing(properties.stacksTo(1).rarity(Rarity.UNCOMMON))
                            .withAttribute(
                                    new AttributeInstance(Attributes.LUCK,1, AttributeModifier.Operation.ADD_VALUE,"amethyst_golden_ring"),
                                    new AttributeInstance(Attributes.MINING_EFFICIENCY,8, AttributeModifier.Operation.ADD_VALUE,"amethyst_golden_ring"),
                                    new AttributeInstance(Attributes.ARMOR_TOUGHNESS,2, AttributeModifier.Operation.ADD_VALUE,"amethyst_golden_ring")
                            )
            )
            .defaultModel()
            .tag(AddonItemTags.CURIOS_RING)
            .recipe(AddonItemRecipeLoader::amethystGoldenRIng)
            .register();

    public static final ItemEntry<PocketPocket> POCKET_POCKET = REGISTRUM.item("pocket_pocket", properties ->
                    new PocketPocket(properties.stacksTo(1).rarity(Rarity.UNCOMMON))
            )
            .defaultModel()
            .tag(AddonItemTags.CURIOS_BELT)
            .recipe(AddonItemRecipeLoader::pocketPocket)
            .register();

    public static final ItemEntry<CurioBaseItem> SPEED_CHARM = REGISTRUM.item("speed_charm", properties ->
            (CurioBaseItem)new CurioBaseItem(properties.stacksTo(1).rarity(Rarity.UNCOMMON))
                            .withAttribute(
                                    new AttributeInstance(Attributes.MOVEMENT_SPEED,0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE,"speed_charm"),
                                    new AttributeInstance(Attributes.WATER_MOVEMENT_EFFICIENCY,0.5, AttributeModifier.Operation.ADD_VALUE,"speed_charm"),
                                    new AttributeInstance(Attributes.MOVEMENT_EFFICIENCY,0.4, AttributeModifier.Operation.ADD_VALUE,"speed_charm"),
                                    new AttributeInstance(Attributes.SNEAKING_SPEED,0.3, AttributeModifier.Operation.ADD_VALUE,"speed_charm")
                            ).addComponent(Component.translatable("tooltip.anvilcraft_tofus_thinking.speed_charm").withStyle(ChatFormatting.GRAY))
            )
            .defaultModel()
            .tag(AddonItemTags.CURIOS_CHARM)
            .recipe(AddonItemRecipeLoader::speedCharm)
            .register();

    public static final ItemEntry<CurseSnowballItem> CURSE_SNOWBALL_ITEM = REGISTRUM.item("curse_snowball",properties -> new CurseSnowballItem())
            .defaultModel()
            .recipe(AddonItemRecipeLoader::curseSnowball)
            .register();

    public static final ItemEntry<HammerItem> AMETHYST_HAMMER = REGISTRUM.item("amethyst_hammer",properties -> new HammerItem(ModTiers.AMETHYST,properties.attributes(HammerItem.createAttributes(ModTiers.AMETHYST,8f, -3.3f))))
            .model((ctx, provider) -> provider.handheld(ctx))
            .tag(ItemTags.PICKAXES,ItemTags.AXES,ItemTags.WEAPON_ENCHANTABLE,Tags.Items.MELEE_WEAPON_TOOLS,Tags.Items.MINING_TOOL_TOOLS)
            .recipe(AddonItemRecipeLoader::amethystHammer)
            .register();

    public static final ItemEntry<HammerItem> ROYAL_STEEL_HAMMER = REGISTRUM.item("royal_steel_hammer",properties -> new HammerItem(ModTiers.ROYAL,properties.attributes(HammerItem.createAttributes(ModTiers.ROYAL,8f, -3.2f))))
            .model((ctx, provider) -> provider.handheld(ctx))
            .tag(ItemTags.PICKAXES,ItemTags.AXES,ItemTags.WEAPON_ENCHANTABLE,Tags.Items.MELEE_WEAPON_TOOLS,Tags.Items.MINING_TOOL_TOOLS)
            .recipe(AddonItemRecipeLoader::royalSteelHammer)
            .register();

    public static final ItemEntry<LightningHammer> LIGHTNING_HAMMER = REGISTRUM.item("lightning_hammer", properties -> new LightningHammer(ModTiers.ROYAL,properties.attributes(LightningHammer.createAttributes(ModTiers.ROYAL,9f, 0.5f))))
            .model((ctx, provider) -> provider.handheld(ctx))
            .tag(ItemTags.PICKAXES,ItemTags.AXES,ItemTags.WEAPON_ENCHANTABLE,Tags.Items.MELEE_WEAPON_TOOLS,Tags.Items.MINING_TOOL_TOOLS)
            .recipe(AddonItemRecipeLoader::lightningHammer)
            .register();

    public static final ItemEntry<GemStaff> GEM_STAFF = REGISTRUM.item("gem_staff",properties -> new GemStaff())
            .recipe(AddonItemRecipeLoader::gemStaff)
            .model(DataGenUtil::noExtraModelOrState)
            .tag(AddonItemTags.NORMAL_MOVEMENT_WHEN_USE,ItemTags.WEAPON_ENCHANTABLE,ItemTags.SWORD_ENCHANTABLE)
            .register();

    public static final ItemEntry<StarOfTheSea> STAR_OF_THE_SEA = REGISTRUM.item("star_of_the_sea",properties ->
                    new StarOfTheSea(properties.stacksTo(1).rarity(Rarity.RARE)))
            .recipe(AddonItemRecipeLoader::starOfTheSea)
            .defaultModel()
            .register();

    public static final ItemEntry<ConduitStaff> CONDUIT_STAFF = REGISTRUM.item("conduit_staff",properties ->
                    new ConduitStaff(properties.stacksTo(1).rarity(Rarity.RARE)))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::conduitStaff)
            .tag(AddonItemTags.NORMAL_MOVEMENT_WHEN_USE,ItemTags.WEAPON_ENCHANTABLE,ItemTags.SWORD_ENCHANTABLE)
            .register();

    public static final ItemEntry<OriginalConduitStaff> ORIGINAL_CONDUIT_STAFF = REGISTRUM.item("original_conduit_staff",
            properties -> new OriginalConduitStaff(properties.stacksTo(1).fireResistant().rarity(AnvilCraftTofusThinking.TOFU_RARITY)))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::originalConduitStaff)
            .tag(AddonItemTags.NORMAL_MOVEMENT_WHEN_USE,ItemTags.WEAPON_ENCHANTABLE,ItemTags.SWORD_ENCHANTABLE)
            .register();


    public static final ItemEntry<SonicBoomStaff> SONIC_BOOM_STAFF = REGISTRUM.item("sonic_boom_staff", properties ->
                    new SonicBoomStaff(properties.stacksTo(1).rarity(Rarity.RARE)))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::sonicBoomStaff)
            .tag(AddonItemTags.NORMAL_MOVEMENT_WHEN_USE,ItemTags.CROSSBOW_ENCHANTABLE,ItemTags.SHARP_WEAPON_ENCHANTABLE,ItemTags.SWORD_ENCHANTABLE)
            .register();

    public static final ItemEntry<ElectromagneticCrossbow> ELECTROMAGNETIC_CROSSBOW = REGISTRUM.item("electromagnetic_crossbow", properties ->
                    new ElectromagneticCrossbow(properties.stacksTo(1).rarity(Rarity.RARE)))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::electromagneticCrossbow)
            .tag(AddonItemTags.NORMAL_MOVEMENT_WHEN_USE,ItemTags.CROSSBOW_ENCHANTABLE)
            .register();

    public static final ItemEntry<ExplosionArrowItem> EXPLOSION_ARROW = REGISTRUM.item("explosion_arrow", properties ->
                    new ExplosionArrowItem(properties.stacksTo(64)))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::explosionArrow)
            .tag(ItemTags.ARROWS)
            .register();

    public static final ItemEntry<BookOfEnchantment> BOOK_OF_ENCHANTMENT = REGISTRUM.item("book_of_enchantment", properties ->
                    new BookOfEnchantment(properties.rarity(Rarity.UNCOMMON).stacksTo(1)))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::bookOfEnchantment)
            .register();

    public static final ItemEntry<ExtendItem> WATER_AMULET = REGISTRUM.item("water_amulet", properties -> new ExtendItem(properties).addComponent(Component.translatable("tooltip.anvilcraft_tofus_thing.water_amulet").withStyle(ChatFormatting.GRAY)))
            .properties(properties -> properties.stacksTo(1)
            .component(ModComponents.AMULET, AddonAmulet.WATER.getKey())
                .component(ModComponents.AMULET_WEIGHT, 6))
            .tag(ModItemTags.AMULET)
            .defaultModel()
            .register();

    public static final ItemEntry<TintedSword> TINTED_SWORD = REGISTRUM.item("tinted_sword", TintedSword::new)
            .properties(properties -> properties.stacksTo(1).durability(731))
            .tag(ItemTags.WEAPON_ENCHANTABLE,ItemTags.SWORD_ENCHANTABLE)
            .model((ctx, provider) -> provider.handheld(ctx))
            .recipe(AddonItemRecipeLoader::tintedSword)
            .register();

    public static final ItemEntry<EnderCharm> ENDER_CHARM = REGISTRUM.item("ender_charm", EnderCharm::new)
            .properties(properties -> properties.stacksTo(1).fireResistant().rarity(Rarity.RARE))
            .tag(AddonItemTags.CURIOS_CHARM)
            .tag(AddonItemTags.CURIOS_BELT)
            .defaultModel()
            .recipe(AddonItemRecipeLoader::enderCharm)
            .register();

    public static final ItemEntry<PotionJarItem> POTION_JAR = REGISTRUM.item("potion_jar", PotionJarItem::new)
            .properties(properties -> properties.stacksTo(1).rarity(Rarity.RARE))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::potionJar)
            .register();

    public static final ItemEntry<SprayGun> SPRAY_GUN = REGISTRUM.item("spray_gun", SprayGun::new)
            .properties(properties -> properties.stacksTo(1).rarity(Rarity.RARE))
            .model(DataGenUtil::noExtraModelOrState)
            .recipe(AddonItemRecipeLoader::sprayGun)
            .register();

    public static final ItemEntry<BounceBoots> BOUNCE_BOOTS = REGISTRUM.item("bounce_boots", BounceBoots::new)
            .tag(ItemTags.FOOT_ARMOR, ItemTags.FOOT_ARMOR_ENCHANTABLE, ItemTags.DURABILITY_ENCHANTABLE)
            .defaultModel()
            .recipe(AddonItemRecipeLoader::bounceBoots)
            .register();

    public static final ItemEntry<ConcreteArmor> CONCRETE_HELMET = REGISTRUM.item("concrete_helmet", properties -> new ConcreteArmor(properties, ArmorItem.Type.HELMET))
            .tag(ItemTags.HEAD_ARMOR, ItemTags.HEAD_ARMOR_ENCHANTABLE, ItemTags.DURABILITY_ENCHANTABLE)
            .defaultModel()
            .register();

    public static final ItemEntry<ConcreteArmor> CONCRETE_CHESTPLATE = REGISTRUM.item("concrete_chestplate", properties -> new ConcreteArmor(properties, ArmorItem.Type.CHESTPLATE))
            .tag(ItemTags.CHEST_ARMOR, ItemTags.CHEST_ARMOR_ENCHANTABLE, ItemTags.DURABILITY_ENCHANTABLE)
            .defaultModel()
            .register();

    public static final ItemEntry<ConcreteArmor> CONCRETE_LEGGINGS = REGISTRUM.item("concrete_leggings", properties -> new ConcreteArmor(properties, ArmorItem.Type.LEGGINGS))
            .tag(ItemTags.LEG_ARMOR, ItemTags.LEG_ARMOR, ItemTags.DURABILITY_ENCHANTABLE)
            .defaultModel()
            .register();

    public static final ItemEntry<ConcreteArmor> CONCRETE_BOOTS = REGISTRUM.item("concrete_boots", properties -> new ConcreteArmor(properties, ArmorItem.Type.BOOTS))
            .tag(ItemTags.FOOT_ARMOR, ItemTags.FOOT_ARMOR_ENCHANTABLE, ItemTags.DURABILITY_ENCHANTABLE)
            .defaultModel()
            .register();

    public static ItemStack enchant(ItemLike item, HolderLookup.Provider registries, EnchantmentKeyInstance... instances){
        ItemStack stack = item.asItem().getDefaultInstance();
        return enchantStack(stack,registries,instances);
    }

    public static ItemStack enchantStack(ItemStack stack, HolderLookup.Provider registries, EnchantmentKeyInstance... instances){
        for (EnchantmentKeyInstance instance : instances){
            var holder = registries.holder(instance.enchantment);
            holder.ifPresent(enchantmentReference -> stack.enchant(enchantmentReference, instance.level));
        }
        return stack;
    }
}
