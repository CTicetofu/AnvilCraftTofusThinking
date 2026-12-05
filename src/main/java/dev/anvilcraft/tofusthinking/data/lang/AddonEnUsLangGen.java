package dev.anvilcraft.tofusthinking.data.lang;

import dev.anvilcraft.lib.v2.config.ConfigData;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.config.AnvilCraftTofusThinkCommonConfig;
import dev.anvilcraft.tofusthinking.config.AnvilCraftTofusThinkServerConfig;
import dev.anvilcraft.tofusthinking.init.AddonMobEffects;
import dev.anvilcraft.tofusthinking.init.block.AddonBlocks;
import dev.anvilcraft.tofusthinking.init.entity.AddonEntities;
import dev.anvilcraft.tofusthinking.init.item.AddonItemGroups;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import dev.anvilcraft.tofusthinking.init.state.AddonStates;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class AddonEnUsLangGen extends LanguageProvider {
    public AddonEnUsLangGen(PackOutput output) {
        super(output, AnvilCraftTofusThinking.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        itemName();
        blockName();
        tooltipLang();
        entityName();
        addConfig();
        addOther();
    }
    private void itemName(){
        add(AddonItems.AUTO_CAN.asItem(),"Auto Can");
        add(AddonItems.CHARM_AMULET.asItem(),"Charm Amulet");
        add(AddonItems.ELASTIC_ANTI_FIRE_SHIELD.asItem(),"Elastic Fireproof shield");
        add(AddonItems.CURSE_SNOWBALL_ITEM.asItem(),"Curse Snowball");
        add(AddonItems.AMETHYST_GOLDEN_RING.asItem(),"Amethyst Golden Ring");
        add(AddonItems.SPEED_CHARM.asItem(),"Speed Charm");
        add(AddonItems.AMETHYST_HAMMER.asItem(),"Amethyst Hammer");
        add(AddonItems.ROYAL_STEEL_HAMMER.asItem(),"Royal Steel Hammer");
        add(AddonItems.LIGHTNING_HAMMER.asItem(),"Curse Gold-Royal Steel Hammer");
        add(AddonItems.STAR_OF_THE_SEA.asItem(),"Star of the Sea");
        add(AddonItems.CONDUIT_STAFF.asItem(),"Conduit Staff");
        add(AddonItems.ORIGINAL_CONDUIT_STAFF.asItem(),"Original Conduit Staff");
        add(AddonItems.SONIC_BOOM_STAFF.asItem(),"Sonic Boom Staff");
        add(AddonItems.GEM_STAFF.asItem(),"Gem Staff");
        add(AddonItems.ELECTROMAGNETIC_CROSSBOW.asItem(),"Electromagnetic Crossbow");
        add(AddonItems.EXPLOSION_ARROW.asItem(),"Explosion Arrow");
        add(AddonItems.BOOK_OF_ENCHANTMENT.asItem(),"Book Of Enchantment");
        add(AddonItems.WATER_AMULET.asItem(),"Water Amulet");
        add(AddonItems.TINTED_SWORD.asItem(),"Tinted Sword");
        add(AddonItems.ENDER_CHARM.asItem(),"Ender Charm");
        add(AddonItems.POCKET_POCKET.asItem(),"Pocket Pocket");
        add(AddonItems.POTION_JAR.asItem(),"Potion Jar");
        add(AddonItems.BOUNCE_BOOTS.asItem(),"Bounce Boots");
        add(AddonItems.SPRAY_GUN.asItem(),"Spray Gun");
        add(AddonItems.CONCRETE_HELMET.asItem(),"Concrete Helmet");
        add(AddonItems.CONCRETE_CHESTPLATE.asItem(),"Concrete Chestplate");
        add(AddonItems.CONCRETE_LEGGINGS.asItem(),"Concrete Leggings");
        add(AddonItems.CONCRETE_BOOTS.asItem(),"Concrete Boots");
    }
    private void blockName(){
        add(AddonBlocks.STABLE_PRISMARINE_BRICKS.get(),"Stable Prismarine Bricks");
        add(AddonBlocks.ORIGINAL_CONDUIT.get(),"Originalization Conduit");
        add(AddonBlocks.SMART_POWER_CONVERTER.get(),"Smart Power Converter");
        add(AddonBlocks.SMART_POWER_CONVERTER_EXTREMELY_BIG.get(),"Smart Power Converter Extremely Big");
        add(AddonBlocks.OVERLOAD_GENERATOR.get(),"Overload Generator");
        add(AddonBlocks.MUSHROOM_COW_IN_JAR.get(),"Mushroom Cow In Jar");
        add(AddonBlocks.AUTO_GRINDSTONE.get(),"Auto Grindstone");
        add(AddonBlocks.STEEL_BARREL.get(), "Steel Barrel");
        add("block.anvilcraft_tofus_thinking.overflow_disposal_steel_barrel","Overflow Disposal Steel Barrel");
        add(AddonBlocks.TOFU_ANVIL.get(),"Tofu Anvil");
    }
    private void tooltipLang(){
        add("tooltip.anvilcraft_tofus_thinking.auto_can_storage","The nutritional value of storage: %s/%s");
        add("tooltip.anvilcraft_tofus_thinking.auto_can1","Right-click the item on food to absorb its nutritional value");
        add("tooltip.anvilcraft_tofus_thinking.auto_can2","which will replenish the energy of the holder when carried");
        add("tooltip.anvilcraft_tofus_thinking.curse_snowball","Cause the target to be cursed and haunted");
        add("tooltip.anvilcraft_tofus_thinking.wither_immune","Immune to Wither");

        add("tooltip.anvilcraft_tofus_thing.amethyst_golden_ring1", "+1 Fortune, Looting, Beheading Level");
        add("tooltip.anvilcraft_tofus_thing.amethyst_golden_ring2", "Piglins thinks you wear a gold thing");

        add("tooltip.anvilcraft_tofus_thinking.elastic_anti_fire_shield_1","Reduce explosion damage by 50% and repel attackers");
        add("tooltip.anvilcraft_tofus_thinking.elastic_anti_fire_shield_2","Immune magma block damage");

        add("tooltip.anvilcraft_tofus_thinking.speed_charm","Immune to Slowness");

        add("tooltip.anvilcraft_tofus_thinking.hammer_mite_undead","Deal an additional 50% damage to undead creatures");
        add("tooltip.anvilcraft_tofus_thinking.hammer_interrupt_use","Interrupting the target's use of an item");
        add("tooltip.anvilcraft_tofus_thinking.lightning_hammer","Release lightning at the target when the attack progress is full");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea","Used at the right time, it can backfire on the attacker. \nIt can also be used to absorb certain magic or the power of time");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_none","Empty");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_sonic_boom","Sonic Boom");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_sonic_boom","When full progress, right-click to activate the Sonic Boom Staff in the inventory");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_rewind","Rewind");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_rewind","When full progress, right-click to original the Conduit in the inventory");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_rewind_remain","Rewind Remain");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_rewind_remain","right-click to original the Conduit in the inventory again");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_lost_in_time","Lost In Time");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_lost_in_time","Injecting it into a prepared Wither causes it to mutate");

        add("tooltip.anvilcraft_tofus_thinking.smart_power_converter"," Adjustable Power converter, with a maximum of %s kW");

        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_ignore_conflict",",conflicts between enchantments can also be ignored");
        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_use","Randomly select the four sides of the anvil to open during use, and if it fails, open itself");
        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_anvil","Ignore the repair cost of the item%s");
        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_fall","When the upper magnet demagnetizes, the phantom of randomly selected four sided anvil falls down");

        add("tooltip.anvilcraft_tofus_thinking.original_conduit","Another mutated power of Wither can restore some things to their original state");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_build", """
                It can be activated as long as there is water on its pos and eight frame blocks on this layer
                When there are more than 8 Stable Prismarine Bricks
                the effect will be triggered regardless of whether the surrounding living entity are in the rain or water
                Attack nearby enemy monsters when there are no fewer than 24 frame blocks\
                """);
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_warn","Don't let it be influenced by another kind of time power");
        add("tooltip.anvilcraft_tofus_thinking.overload_generator", "The dangerous generator that utilizes the power of abnormal time acceleration. \nFor details, please refer to JEI");
        add("jei.anvilcraft_tofus_thinking.info.overload_generator", """
                When exposed to time acceleration (positioned above an activated Corruption Beacon), the number of overload times increases by one per second
                The power generation is 2 raised to the power of (8 * n), where n represents the number of overload times, with a maximum of 4
                Explode when overloaded more than 14 times or when the corrupted beacon below is not activated
                In other cases, removing oneself will not cause an explosion\
                """);
        add("tooltip.anvilcraft_tofus_thinking.right_switch_in_inventory","Right-click in the GUI to toggle whether it is in %s");
        add("tooltip.anvilcraft_tofus_thinking.auto_hunting_mode","Auto Attack Mode");
        add("tooltip.anvilcraft_tofus_thinking.high_jump_mode","High Jump Mode");
        add("tooltip.anvilcraft_tofus_thinking.auto_drink_mode","Auto Drink Mode");
        add("tooltip.anvilcraft_tofus_thinking.destroy_item_explosion","Destroy Item Mode");

        add("tooltip.anvilcraft_tofus_thinking.conduit_staff_auto","it automatically deals damage to nearby monsters when holding");
        add("tooltip.anvilcraft_tofus_thinking.conduit_staff_normal","Deal damage to nearby creatures pointed by the crosshair");
        add("tooltip.anvilcraft_tofus_thinking.conduit_staff_recovery","Restore energy slowly when in the rain or water");

        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff","Advanced %s");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff_more_info",".Can use some blocks to right-click on the item in the inventory to change its energy, and hold [Ctrl] to view available items");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff_available_head","Available Glass Items:");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff_available_grip","Available Grip Items:");

        add("tooltip.anvilcraft_tofus_thinking.ability_none","No Effect");
        add("tooltip.anvilcraft_tofus_thinking.ability_tinned_glass","Weaken and cover the target");
        add("tooltip.anvilcraft_tofus_thinking.ability_royal_glass","Reduce energy consumption by 80%");
        add("tooltip.anvilcraft_tofus_thinking.ability_frost_glass","Refining ordinary mob with less than 200 HP into exp gems");
        add("tooltip.anvilcraft_tofus_thinking.ability_ember_glass","Summon a meteor above the target point");
        add("tooltip.anvilcraft_tofus_thinking.ability_curse_gold_block","Causes weakness, slowness, hunger, curse to the target, and clears positive effects");
        add("tooltip.anvilcraft_tofus_thinking.ability_royal_steel_block","If there are no creatures at the target point, try automatically selecting nearby monsters as the center");
        add("tooltip.anvilcraft_tofus_thinking.ability_frost_metal_block","Clear flames and freeze while in the inventory");
        add("tooltip.anvilcraft_tofus_thinking.ability_ember_metal_block","Obtain fire resistance while in the inventory, and the holder can automatically recover energy in hot dimensions or flames");

        add("tooltip.anvilcraft_tofus_thinking.gem_staff_none","No valid data available");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_amethyst","Amethysts find their path");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_amethyst","The projectile will track nearby targets");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_topaz","Topazes burst brightly");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_topaz","The projectile explodes when it disappears, causing half the damage to itself");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_sapphire","Sapphires swirl in pairs");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_sapphire","Damage * 0.6, generate an additional projectile,and freeze target");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_emerald","Emeralds light the night");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_emerald","The projectile has twice the speed,+1 Pierce, and remains when it disappears due to hitting a block");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_ruby","Rubies flash double");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_ruby","Damage * 0.6, each hit produces an additional projectile");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_diamond","Diamonds shine brilliantly");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_diamond","+1 Pierce and increasing the physical collision volume of the projectile");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_amber","Ambers carve a path");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_amber","+2 Pierce, the projectile can rebound on a solid block, consuming 1 Pierce per rebound");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_same","Increase damage by 20% with the same material");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_change_type","Right click on amethyst, topaz, sapphire, emerald, ruby, diamond, amber, or their blocks in the inventory to change the type");

        add("tooltip.anvilcraft_tofus_thinking.crossbow_left_count","Remaining shooting times： %s");
        add("tooltip.anvilcraft_tofus_thinking.crossbow","Arrows, fireworks, metal particles, gems, or snowballs can be used as ammunition");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_take_out","Right click on the inventory to retrieve ammunition or clear unused ammunition");
        add("tooltip.anvilcraft_tofus_thinking.mass","Mass： %s");
        add("tooltip.anvilcraft_tofus_thinking.damage_scale","Damage Scale： %s");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_curse","Apply Weakness II(00:10) to the Target");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_radiation","Apply Wither II(00:10) to the Target，Damage increases as target armor coverage decreases");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_ember","Extra target ignition time of 10 seconds");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_sliver","Increases damage to undead mob by 50%");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_lightning","Release nine lightning bolts at the hit point");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_freeze","Deal Slowness III (00:15) to mob within the Eight Grids and inflict some frost damage");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_burn","Ignite the mob within the eight squares and damage their equipment, causing certain flame damage");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_chain_mine","Chain hit trees or minerals as use amethyst tool");

        add("tooltip.anvilcraft_tofus_thing.mushroom_cow_in_jar1","Unlimited access to milk and mushroom stew");
        add("tooltip.anvilcraft_tofus_thing.mushroom_cow_in_jar2","When activated by redstone can automatically output milk and convert input items");

        add("tooltip.anvilcraft_tofus_thing.auto_grindstone1","Different fields can be automatically inputted from above or from the side");
        add("tooltip.anvilcraft_tofus_thing.auto_grindstone2","Perform a grinding operation with a grinding upon receiving a redstone signal");
        add("tooltip.anvilcraft_tofus_thing.auto_grindstone.total_xp","Temporarily Stored Experience: %s");

        add("tooltip.anvilcraft_tofus_thing.steel_barrel","The compact and tightly packed steel barrel can store a lot of items");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel_shift","It can accommodate 432 units of items");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel1","Contents dropped during destruction");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel2","When storing more than 1000 items, hold down Shift to destroy");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel3","Similar to the crate, it has an overflow disposal, but during search, it cannot access nearby steel barrel");

        add("tooltip.anvilcraft_tofus_thing.book_of_enchantment","When attacking, launch a string of magic characters with a maximum length of 32");
        add("tooltip.anvilcraft_tofus_thing.book_of_enchantment_charge","Absorb enchanted items to replenish energy, each level providing %s");

        add("tooltip.anvilcraft_tofus_thing.water_amulet", "Put out the flames, and mob sensitive to water will not target you");

        add("tooltip.anvilcraft_tofus_thing.tinted_sword1", "  No one knows it was you who did it");
        add("tooltip.anvilcraft_tofus_thing.tinted_sword2", "Cause damage without a entity source");
        add("tooltip.anvilcraft_tofus_thing.tinted_sword3", "Monsters dissatisfied with life may make mistakes");

        add("tooltip.anvilcraft_tofus_thing.ender_charm", "Used to open the Ender Chest");
        add("tooltip.anvilcraft_tofus_thing.ender_charm_shift", "When in use, or by right-clicking on the GUI, you can open the Ender Chest");
        add("tooltip.anvilcraft_tofus_thing.ender_charm1", "When it is in the inventory, the Ender Chest, or the Curios slot");
        add("tooltip.anvilcraft_tofus_thing.ender_charm2", "Pressing %s can also open it");
        add("tooltip.anvilcraft_tofus_thing.ender_charm3", "When in the Curios Inventory, looking at EnderMan will not provoke them");

        add("tooltip.anvilcraft_tofus_thing.pocket_pocket", "Cant unequip when Pocket has any items");

        add("tooltip.anvilcraft_tofus_thinking.potion_jar1", "Right-click on the potion in the GUI to infuse(250MB)");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar2", "Each consumption consumes %s");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar3", "When the filling exceeds the maximum capacity");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar4", "No longer consume for brewing single-effect potions that last for more than 30 seconds");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar_not_consume", "Not Consume When Drink");

        add("tooltip.anvilcraft_tofus_thinking.spray_gun", "In the GUI interface, fluid containers can be taken out or placed in");
        add("tooltip.anvilcraft_tofus_thinking.spray_gun_consume", "Shot consume %s");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_water", "Extinguish the target's flames, causing damage if the target is sensitive to water");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_lava", "Ignites the target and deals Lava damage");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_milk", "Eliminate all effects on the target that can be removed by milk");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_snow", "Freeze the target and deals Freezing damage");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_potion", "Cause the potion effect");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_oil", "Causes oiling and doubles the received fire-like damage");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_honey", "Stacking creates vitality, doubling the healing effect");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_gem", "Stacking creates crystallization, doubling the healing effect");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_cement", "Stacking creates solidify, which is then encapsulated by concrete");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_enchantment", "Absorb or enchant the target");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_none", "No Effect...");

        add("tooltip.anvilcraft_tofus_thinking.and_more","has %s more at least");
        add("tooltip.anvilcraft_tofus_thinking.need_energy","Consume %s when use");
        add("tooltip.anvilcraft_tofus_thinking.not_active","Not Active");
        add("tooltip.anvilcraft_tofus_thinking.progress","Progress: %s %%");
        add("tooltip.anvilcraft_tofus_thinking.hold_shift_for_more","Hold  %s  for more info");
        add("tooltip.anvilcraft_tofus_thinking.permanent", """
                Permanent: Indestructible to the world's assaults
                Wandering idly above the hollow Void
                Everlasting within the crevice of Time\
                """);

        add("screen.anvilcraft_tofus_thinking.tooltip.crate.break_requires_shift", "This steel barrel is overloaded with items. Hold Shift to destroy it!");

        add("tooltip.anvilcraft_tofus_thing.bounce_boots1", "Immune to fall");
        add("tooltip.anvilcraft_tofus_thing.bounce_boots2", "Can Jump twice when has enough energy");

        add("tooltip.anvilcraft_tofus_thinking.over_heavy","Over Heavy: During an attack, the fall distance is increased by half");
        add("tooltip.anvilcraft_tofus_thinking.dense","Dense: Increases armor and protection performance by 10%");
        add("tooltip.anvilcraft_tofus_thinking.antidote","Antidote: Reduces most negative effects by 80%, with a 50% chance to immunity");
        add("tooltip.anvilcraft_tofus_thinking.heavy_hit","Heavy Hit: add 50% Crit Damage");
        add("tooltip.anvilcraft_tofus_thinking.immortal","Immortal: Immunity to the vast majority of damage, will not fade away over time");
        add("tooltip.anvilcraft_tofus_thinking.magnetic_attraction","Magnetic Attraction: Automatically absorb loot and experience gained from killing or mining");
    }
    private void entityName(){
        add(AddonEntities.CURSE_SNOWBALL.get(),"Curse Snowball");
        add(AddonEntities.STRANGE_WITHER.get(),"Strange Wither");
        add(AddonEntities.STRANGE_WITHER_SKULL.get(),"Strange Wither Skull");
        add(AddonEntities.METEOR.get(),"Meteor");
        add(AddonEntities.GEM_MISSILE.get(),"Gem Missile");
        add(AddonEntities.ELECTROMAGNETIC_ARROW.get(),"Arrow");
        add(AddonEntities.ELECTROMAGNETIC_PROJECTILE.get(),"Electromagnetic Projectile");
        add(AddonEntities.EXPLOSION_ARROW.get(),"Explosion Arrow");
    }
    private void addConfig(){
        ConfigData.readConfigClass(this, AnvilCraftTofusThinkCommonConfig.class);
        ConfigData.readConfigClass(this, AnvilCraftTofusThinkServerConfig.class);
    }
    private void addOther(){

        add(AddonMobEffects.CURSE.get().getDescriptionId(),"Curse");
        add(AddonMobEffects.SHRINK.get().getDescriptionId(),"Shrink");
        add(AddonMobEffects.DULL.get().getDescriptionId(),"Dull");
        add(AddonMobEffects.COVER.get().getDescriptionId(),"Cover");
        add(AddonMobEffects.TEMPERATURE_TOLERANCE.get().getDescriptionId(),"Temperature Tolerance");
        add(AddonStates.OIL.getDescriptionId(),"Oil");
        add(AddonStates.VITALITY.getDescriptionId(),"Vitality");
        add(AddonStates.CRYSTALLIZATION.getDescriptionId(),"Crystallization");
        add(AddonStates.SOLIDIFY.getDescriptionId(),"Solidify");

        add("death.attack.tofusThinking.rewind","%s has never been born");
        add("death.attack.tofusThinking.rewind_attack","%s has not been proven to exist by %s");
        add("death.attack.tofusThinking.bounce_wither_skull","%s was killed by the wither skull %s had launch");
        add("death.attack.tofusThinking.counter","%s impulsively attacked %s");
        add("death.attack.tofusThinking.meteor","%s It was shattered by the meteor from %s explosion");
        add("death.attack.tofusThinking.gem_missile","%s didn't get a clear look to gem by %s");
        add("death.attack.tofusThinking.character","%s can't understand what %s say");
        add("death.attack.tofusThinking.crystallization","%s become a shiny gem");
        add("death.attack.tofusThinking.nugget","%s die for acute metal poisoning,the murderer is %s");

        add(AddonItemGroups.ITEM_TAB_ID,"AnvilCraft: Tofu's Thinking");

        add("gui.anvilcraft_tofus_thinking.category.rewind","Rewind");
        add("gui.anvilcraft_tofus_thinking.category.rewind.need_activated","Need Activated");
        add("gui.anvilcraft_tofus_thinking.category.reforge","Reforge");
        add("gui.anvilcraft_tofus_thinking.category.reforge.all_fire_resistant","Give Item Fire Resistance");
        add("gui.anvilcraft_tofus_thinking.category.reforge.can_repair_fire_reforging","Need Item Has Fire Resistance");
        add("gui.anvilcraft_tofus_thinking.category.reforge.immortal","Need Item Has Fire Resistance");

        add("jei.anvilcraft_tofus_thinking.reforge.any_item","Any item that meets the following requirements (if any) can serve as an activator");
        add("jei.anvilcraft_tofus_thinking.reforge.max_quantity","Max reforge:%s");
        add("jei.anvilcraft_tofus_thinking.reforge.fluid.not_consumed","The fluid is not consumed");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.can_repair","The item can be repaired");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.repairable","The item can be repaired");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.damaged","The item is damaged");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.damageable","The item can take damage");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.enchantable","The item is enchantable");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.enchanted","The item is enchanted");

        add("jei.anvilcraft_tofus_thinking.info.original_conuit","By default, the Star Of The Sea is used to absorb the blue Wither Head of a strange Wither and inject it into an Conduit to obtain it. In its original state, it is difficult to control precisely and is not suitable for direct use as a wand material.");
        add("jei.anvilcraft_tofus_thinking.info.charm_amulet","By default, it is obtained by stamping with six different charms on an anvil");

        add("config.jade.plugin_anvilcraft_tofus_thinking.states", "States");
        add("commands.anvilcraft_tofus_thinking.state.clear.success.single", "Removed every state from %s");
        add("commands.anvilcraft_tofus_thinking.state.clear.success.multiple", "Removed every state from %s entities");
        add("commands.anvilcraft_tofus_thinking.state.clear.failed", "Targets have no states to remove");
        add("config.jade.plugin_anvilcraft_tofus_thinking.auto_grindstone", "Auto Grindstone");

        add("anvilcraft_tofus_thinking.container.steel_barrel", "Steel Barrel");
        add("container.anvilcraft_tofus_thinking.deeper_ender_chest", "Deeper Ender Chest");
        add("container.anvilcraft_tofus_thinking.ender_charm.switch.hover", "It can be clicked?");

        add("key.anvilcraft_tofus_thinking.open_ender_charm", "Open Ender Charm");
        add("key.categories.anvilcraft_tofus_thinking", "AnvilCraft: Tofu's Thinking");

        add("enhancedtooltips.rarity.anvilcraft_tofus_thinking_tofu","Tofu's Thinking");
    }
}
