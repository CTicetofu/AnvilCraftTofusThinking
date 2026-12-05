package dev.anvilcraft.tofusthinking.data.lang;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.init.AddonMobEffects;
import dev.anvilcraft.tofusthinking.init.block.AddonBlocks;
import dev.anvilcraft.tofusthinking.init.entity.AddonEntities;
import dev.anvilcraft.tofusthinking.init.item.AddonItemGroups;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import dev.anvilcraft.tofusthinking.init.state.AddonStates;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class AddonZnChLangGen extends LanguageProvider {
    public AddonZnChLangGen(PackOutput output) {
        super(output, AnvilCraftTofusThinking.MOD_ID, "zh_cn");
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
        add(AddonItems.AUTO_CAN.asItem(),"自动罐头");
        add(AddonItems.CHARM_AMULET.asItem(),"护符护符");
        add(AddonItems.ELASTIC_ANTI_FIRE_SHIELD.asItem(),"弹性耐火盾");
        add(AddonItems.CURSE_SNOWBALL_ITEM.asItem(),"诅咒雪球");
        add(AddonItems.AMETHYST_GOLDEN_RING.asItem(),"紫水晶金戒指");
        add(AddonItems.SPEED_CHARM.asItem(),"迅捷之符");
        add(AddonItems.AMETHYST_HAMMER.asItem(),"紫水晶锤");
        add(AddonItems.ROYAL_STEEL_HAMMER.asItem(),"皇家钢锤");
        add(AddonItems.LIGHTNING_HAMMER.asItem(),"诅咒金-皇家钢锤");
        add(AddonItems.STAR_OF_THE_SEA.asItem(),"海洋之星");
        add(AddonItems.CONDUIT_STAFF.asItem(),"潮涌核心法杖");
        add(AddonItems.ORIGINAL_CONDUIT_STAFF.asItem(),"原初化潮涌核心法杖");
        add(AddonItems.SONIC_BOOM_STAFF.asItem(),"音爆法杖");
        add(AddonItems.GEM_STAFF.asItem(),"宝石法杖");
        add(AddonItems.ELECTROMAGNETIC_CROSSBOW.asItem(),"电磁弩");
        add(AddonItems.EXPLOSION_ARROW.asItem(),"爆破箭");
        add(AddonItems.BOOK_OF_ENCHANTMENT.asItem(),"附魔之书");
        add(AddonItems.WATER_AMULET.asItem(),"水护符");
        add(AddonItems.TINTED_SWORD.asItem(),"影蔽剑");
        add(AddonItems.ENDER_CHARM.asItem(),"末影护符");
        add(AddonItems.POCKET_POCKET.asItem(),"口袋口袋");
        add(AddonItems.POTION_JAR.asItem(),"药水罐");
        add(AddonItems.BOUNCE_BOOTS.asItem(),"弹跳靴");
        add(AddonItems.SPRAY_GUN.asItem(),"喷枪");
        add(AddonItems.CONCRETE_HELMET.asItem(),"混凝土头盔");
        add(AddonItems.CONCRETE_CHESTPLATE.asItem(),"混凝土胸甲");
        add(AddonItems.CONCRETE_LEGGINGS.asItem(),"混凝土护腿");
        add(AddonItems.CONCRETE_BOOTS.asItem(),"混凝土靴子");
    }
    private void blockName(){
        add(AddonBlocks.STABLE_PRISMARINE_BRICKS.get(),"坚固海晶石砖");
        add(AddonBlocks.ORIGINAL_CONDUIT.get(),"原初化潮涌核心");
        add(AddonBlocks.SMART_POWER_CONVERTER.get(),"智能能量转换器");
        add(AddonBlocks.SMART_POWER_CONVERTER_EXTREMELY_BIG.get(),"智能极大能量转换器");
        add(AddonBlocks.OVERLOAD_GENERATOR.get(),"过载发电机");
        add(AddonBlocks.MUSHROOM_COW_IN_JAR.get(),"罐中蘑菇牛");
        add(AddonBlocks.AUTO_GRINDSTONE.get(),"自动砂轮");
        add(AddonBlocks.STEEL_BARREL.get(), "钢桶");
        add("block.anvilcraft_tofus_thinking.overflow_disposal_steel_barrel","溢出销毁钢桶");
        add(AddonBlocks.TOFU_ANVIL.get(),"豆腐铁砧");
    }
    private void tooltipLang(){
        add("tooltip.anvilcraft_tofus_thinking.auto_can_storage","存储的营养价值: %s/%s");
        add("tooltip.anvilcraft_tofus_thinking.auto_can1","使用该物品右击食物以吸收营养价值");
        add("tooltip.anvilcraft_tofus_thinking.auto_can2","携带时为持有者补充能量");
        add("tooltip.anvilcraft_tofus_thinking.curse_snowball","使目标被诅咒缠身");
        add("tooltip.anvilcraft_tofus_thinking.wither_immune","免疫凋灵破坏");

        add("tooltip.anvilcraft_tofus_thing.amethyst_golden_ring1", "+1 时运，抢夺，斩首等级");
        add("tooltip.anvilcraft_tofus_thing.amethyst_golden_ring2", "猪灵认为你穿戴了金制品");

        add("tooltip.anvilcraft_tofus_thinking.elastic_anti_fire_shield_1","减少50%受到的爆炸伤害，击退攻击者");
        add("tooltip.anvilcraft_tofus_thinking.elastic_anti_fire_shield_2","免疫岩浆块伤害");

        add("tooltip.anvilcraft_tofus_thinking.speed_charm","免疫 缓慢");

        add("tooltip.anvilcraft_tofus_thinking.hammer_mite_undead","对亡灵生物额外造成50%伤害");
        add("tooltip.anvilcraft_tofus_thinking.hammer_interrupt_use","打断目标使用物品的状态");
        add("tooltip.anvilcraft_tofus_thinking.lightning_hammer","攻击进度为满时在目标处释放闪电");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea","在合适的时机举起可以反伤攻击者 \n也可以借此吸收某些魔法或者时间的力量");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_none","空");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_sonic_boom","音爆");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_sonic_boom","进度为满时在物品栏界面可右键激活音爆法杖");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_rewind","回溯");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_rewind","进度为满时在物品栏界面可点击潮涌核心将其原初化");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_rewind_remain","回溯之残留");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_rewind_remain","点击潮涌核心将其原初化");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_lost_in_time","迷失时间");
        add("tooltip.anvilcraft_tofus_thinking.star_of_the_sea_type_effect_lost_in_time","注入到准备状态的凋灵使其变异");

        add("tooltip.anvilcraft_tofus_thinking.smart_power_converter","可更改功率的能量转换器，最大为 %s kW");

        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_ignore_conflict","，同时可忽略附魔间的冲突");
        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_use","使用时随机选择四面的铁砧打开，如果失败则打开自身");
        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_anvil","忽略物品的惩戒等级%s");
        add("tooltip.anvilcraft_tofus_thinking.tofu_anvil_fall","当上方磁铁消磁时，随机选择四面的铁砧的幻影落下");

        add("tooltip.anvilcraft_tofus_thinking.original_conduit","另一种异变的凋灵之力，可以将一些事物还原成本来的样子");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_build", """
                只需要本格有水和八个框架方块即可启动
                当有大于8个坚固海晶石砖时，无论周围生物是否在雨中或者水中都会造成效果
                框架方块不小于24个时攻击附近的敌怪\
                """);
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_warn","不要让它受到另一种时间之力的影响");
        add("tooltip.anvilcraft_tofus_thinking.overload_generator", "使用异常时间加速之力的危险发电机，详情查看jei");
        add("jei.anvilcraft_tofus_thinking.info.overload_generator", """
                当受到时间加速（置于激活的腐化信标上方时）每秒增加一点过载次数
                发电量为 2 ^ (8 * n) n为过载次数，且最大为4
                当过载超过14次或者过载时下方不为激活的腐化信标时爆炸
                其他情况下移除自身不会产生爆炸\
                """);
        add("tooltip.anvilcraft_tofus_thinking.right_switch_in_inventory","在GUI界面右键以改变是否为 %s");
        add("tooltip.anvilcraft_tofus_thinking.auto_hunting_mode","自动攻击模式");
        add("tooltip.anvilcraft_tofus_thinking.high_jump_mode","高跳模式");
        add("tooltip.anvilcraft_tofus_thinking.auto_drink_mode","自动饮用模式");
        add("tooltip.anvilcraft_tofus_thinking.destroy_item_explosion","破坏掉落物模式");

        add("tooltip.anvilcraft_tofus_thinking.conduit_staff_auto","持有时对自动对周围怪物造成伤害");
        add("tooltip.anvilcraft_tofus_thinking.conduit_staff_normal","对准星所指位置附近生物造成伤害");
        add("tooltip.anvilcraft_tofus_thinking.conduit_staff_recovery","在雨中或者水中时缓慢恢复能量");

        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff","更高级的 %s");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff_more_info","，可使用一些方块在物品栏右键该物品以更改能量，按住 [Ctrl] 查看可用物品");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff_available_head","可用玻璃材料：%s");
        add("tooltip.anvilcraft_tofus_thinking.original_conduit_staff_available_grip","可用把手材料：%s");

        add("tooltip.anvilcraft_tofus_thinking.ability_none","无效果");
        add("tooltip.anvilcraft_tofus_thinking.ability_tinned_glass","对目标造成虚弱，遮蔽");
        add("tooltip.anvilcraft_tofus_thinking.ability_royal_glass","能量消耗降低80%");
        add("tooltip.anvilcraft_tofus_thinking.ability_frost_glass","将200血以下的普通生物炼化为经验宝石");
        add("tooltip.anvilcraft_tofus_thinking.ability_ember_glass","在目标点上方召唤流星");
        add("tooltip.anvilcraft_tofus_thinking.ability_curse_gold_block","对目标造成虚弱，缓慢，饥饿，诅咒，并清除正面效果");
        add("tooltip.anvilcraft_tofus_thinking.ability_royal_steel_block","若目标点没有生物，则尝试自动选择附近的怪物作为中心");
        add("tooltip.anvilcraft_tofus_thinking.ability_frost_metal_block","在物品栏时清除火焰和冻结");
        add("tooltip.anvilcraft_tofus_thinking.ability_ember_metal_block","在物品栏时获得抗火，且持有者在炎热的维度或者火焰中也可自动恢复能量");

        add("tooltip.anvilcraft_tofus_thinking.gem_staff_none","没有有效数据");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_amethyst","紫晶自有其道");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_amethyst","射弹会追踪附近目标");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_topaz","黄玉绚烂绽放");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_topaz","射弹在消失时爆炸，伤害为射弹自身一半");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_sapphire","蓝玉成对旋舞");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_sapphire","伤害 * 0.6,产生一个额外射弹,冻结目标");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_emerald","翡翠照亮黑夜");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_emerald","射弹具有两倍速度，+1穿透，因命中方块而消失时滞留");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_ruby","红玉双重闪耀");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_ruby","伤害 * 0.6，每次命中产生一个额外射弹");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_diamond","钻石璀璨生辉");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_diamond","+1穿透，增加射弹的实体碰撞体积");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_amber","琥珀开辟前路");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_shift_amber","+2穿透，射弹可以在实心块上反弹，每次反弹消耗1穿透");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_same","相同材料增加 20% 伤害");
        add("tooltip.anvilcraft_tofus_thinking.gem_staff_change_type","使用紫水晶，黄玉，萨菲，绿宝石，鲁比，钻石，琥珀或者其块在物品栏界面右键改变类型");

        add("tooltip.anvilcraft_tofus_thinking.crossbow_left_count","剩余可射击次数： %s");
        add("tooltip.anvilcraft_tofus_thinking.crossbow","可使用箭，烟花，金属粒，宝石，或者雪球等当作弹药");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_take_out","在物品栏界面右键取出弹药或者清空不消耗的弹药");
        add("tooltip.anvilcraft_tofus_thinking.mass","质量： %s");
        add("tooltip.anvilcraft_tofus_thinking.damage_scale","伤害乘数： %s");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_curse","对目标施加虚弱II(00:10)");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_radiation","对目标施加凋灵II(00:10)，伤害随目标盔甲覆盖率减少而增加");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_ember","额外增加目标点燃时间10秒");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_sliver","对亡灵生物伤害增加50%");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_lightning","在命中点释放九道闪电");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_freeze","对八格内生物造成缓慢III(00:15)，并造成一定冰霜伤害");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_burn","点燃八格内生物，并损坏它们的装备，造成一定火焰伤害");
        add("tooltip.anvilcraft_tofus_thinking.crossbow_chain_mine","连锁命中的树木或者矿物，等同紫水晶工具挖掘");

        add("tooltip.anvilcraft_tofus_thing.mushroom_cow_in_jar1","可无限取出奶和蘑菇煲");
        add("tooltip.anvilcraft_tofus_thing.mushroom_cow_in_jar2","红石启用时可自动输出奶和转化输入物品");

        add("tooltip.anvilcraft_tofus_thing.auto_grindstone1","可从上方或者侧面自动输入不同栏位");
        add("tooltip.anvilcraft_tofus_thing.auto_grindstone2","收到红石信号时进行一次砂轮打磨");
        add("tooltip.anvilcraft_tofus_thing.auto_grindstone.total_xp","暂存经验: %s");

        add("tooltip.anvilcraft_tofus_thing.steel_barrel","压缩紧致的钢桶，可以存储很多物品");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel_shift","可容纳432组物品");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel1","破坏时掉落内容物");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel2","存储超过1000个物品时需要按住Shift破坏");
        add("tooltip.anvilcraft_tofus_thing.steel_barrel3","类似板条箱有溢出销毁功能，但搜索时不能访问临近的钢桶");

        add("tooltip.anvilcraft_tofus_thing.book_of_enchantment","攻击时发射一串长度最多32格的魔法字符");
        add("tooltip.anvilcraft_tofus_thing.book_of_enchantment_charge","吸收附魔物品补充能源，每层附魔提供 %s");

        add("tooltip.anvilcraft_tofus_thing.water_amulet", "熄灭身上火焰，对水过敏生物不会以你为目标");

        add("tooltip.anvilcraft_tofus_thing.tinted_sword1", " 没人知道是你干的");
        add("tooltip.anvilcraft_tofus_thing.tinted_sword2", "造成无实体来源伤害");
        add("tooltip.anvilcraft_tofus_thing.tinted_sword3", "对于生命不满的怪物可能会失手");

        add("tooltip.anvilcraft_tofus_thing.ender_charm", "用于打开末影箱");
        add("tooltip.anvilcraft_tofus_thing.ender_charm_shift", "使用时或者在GUI界面右键以打开末影箱");
        add("tooltip.anvilcraft_tofus_thing.ender_charm1", "当其在物品栏，末影箱，或者饰品栏中时");
        add("tooltip.anvilcraft_tofus_thing.ender_charm2", "按下 %s 也可打开");
        add("tooltip.anvilcraft_tofus_thing.ender_charm3", "在饰品栏中时，看向末影人时不会激怒它们");

        add("tooltip.anvilcraft_tofus_thing.pocket_pocket", "口袋装有物品时不可卸下");

        add("tooltip.anvilcraft_tofus_thinking.potion_jar1", "在GUI界面右键药水以灌注（250MB）");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar2", "每次饮用消耗 %s");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar3", "灌注当超过最大容量时");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar4", "对于超过30s的可酿造的单一效果药水不再消耗");
        add("tooltip.anvilcraft_tofus_thinking.potion_jar_not_consume", "饮用时不消耗");

        add("screen.anvilcraft_tofus_thinking.tooltip.crate.break_requires_shift", "这个钢桶装了太多物品，按住 Shift 破坏！");

        add("tooltip.anvilcraft_tofus_thing.bounce_boots1", "免疫摔落伤害");
        add("tooltip.anvilcraft_tofus_thing.bounce_boots2", "能量足够时可进行额外的两次跳跃");

        add("tooltip.anvilcraft_tofus_thinking.spray_gun", "在GUI界面可取出或者放入流体容器");
        add("tooltip.anvilcraft_tofus_thinking.spray_gun_consume", "射击消耗 %s");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_water", "熄灭目标火焰，如果目标对水过敏则造成伤害");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_lava", "点燃目标，并造成熔岩伤害");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_milk", "清除目标所有可被牛奶清除的效果");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_snow", "造成冰冻伤害并冻结目标");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_potion", "造成对应药水效果");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_oil", "造成涂油，翻倍受到的类火焰伤害");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_honey", "叠加造成活力，翻倍治疗效果");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_gem", "叠加造成晶化");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_cement", "叠加造成固化，使其被混凝土包裹");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_enchantment", "吸收或者赋予目标附魔");
        add("tooltip.anvilcraft_tofus_thinking.fluid_effect_none", "没有效果...");

        add("tooltip.anvilcraft_tofus_thinking.and_more","至少还有 %s 种");
        add("tooltip.anvilcraft_tofus_thinking.need_energy","使用时消耗 %s");
        add("tooltip.anvilcraft_tofus_thinking.not_active","未激活");
        add("tooltip.anvilcraft_tofus_thinking.progress","进度: %s %%");
        add("tooltip.anvilcraft_tofus_thinking.hold_shift_for_more","按住 %s 获取更多信息");
        add("tooltip.anvilcraft_tofus_thinking.permanent","恒久：不灭于世界之侵，漫游于虚空之上，永存于时间之隙");
        add("tooltip.anvilcraft_tofus_thinking.over_heavy","超重：攻击时额外增加一半的下落距离");
        add("tooltip.anvilcraft_tofus_thinking.dense","致密：提升10%护甲和保护的保护性能");
        add("tooltip.anvilcraft_tofus_thinking.antidote","抗毒：减少80%大多数负面效果时间，一半概率免疫");
        add("tooltip.anvilcraft_tofus_thinking.heavy_hit","重击：增加50%暴击伤害");
        add("tooltip.anvilcraft_tofus_thinking.immortal","亘古：免疫绝大多数伤害，不会随时间消逝");
        add("tooltip.anvilcraft_tofus_thinking.magnetic_attraction","磁吸：自动吸收击杀或挖掘产生的掉落物和经验");
    }
    private void entityName(){
        add(AddonEntities.CURSE_SNOWBALL.get(),"诅咒雪球");
        add(AddonEntities.STRANGE_WITHER.get(),"奇怪的凋灵");
        add(AddonEntities.STRANGE_WITHER_SKULL.get(),"奇怪的凋灵之首");
        add(AddonEntities.METEOR.get(),"流星");
        add(AddonEntities.GEM_MISSILE.get(),"宝石飞弹");
        add(AddonEntities.ELECTROMAGNETIC_ARROW.get(),"箭");
        add(AddonEntities.ELECTROMAGNETIC_PROJECTILE.get(),"电磁弹射物");
        add(AddonEntities.EXPLOSION_ARROW.get(),"爆破箭");
    }
    private void addConfig(){
        add("anvilcraft_tofus_thinking.configuration.section.anvilcraft.tofus.thinking.common.toml","铁砧工艺：豆之思维 通用配置");
        add("anvilcraft_tofus_thinking.configuration.section.anvilcraft.tofus.thinking.common.toml.title","铁砧工艺：豆之思维 通用配置");
        add("anvilcraft_tofus_thinking.configuration.section.anvilcraft.tofus.thinking.server.toml","铁砧工艺：豆之思维 服务端配置");
        add("anvilcraft_tofus_thinking.configuration.section.anvilcraft.tofus.thinking.server.toml.title","铁砧工艺：豆之思维 服务端配置");
        addCommonConfig();
        addServerConfig();
    }
    private void addOther(){

        add(AddonMobEffects.CURSE.get().getDescriptionId(),"诅咒");
        add(AddonMobEffects.SHRINK.get().getDescriptionId(),"收缩");
        add(AddonMobEffects.DULL.get().getDescriptionId(),"呆滞");
        add(AddonMobEffects.COVER.get().getDescriptionId(),"遮蔽");
        add(AddonMobEffects.TEMPERATURE_TOLERANCE.get().getDescriptionId(),"温度耐受");
        add(AddonStates.OIL.getDescriptionId(),"涂油");
        add(AddonStates.VITALITY.getDescriptionId(),"活力");
        add(AddonStates.CRYSTALLIZATION.getDescriptionId(),"晶化");
        add(AddonStates.SOLIDIFY.getDescriptionId(),"固化");

        add("death.attack.tofusThinking.rewind","%s 从未诞生过");
        add("death.attack.tofusThinking.rewind_attack","%s 未能被 %s 证明存在");
        add("death.attack.tofusThinking.bounce_wither_skull","%s 被 %s 发射的弹射凋灵骷髅头击杀");
        add("death.attack.tofusThinking.counter","%s 过于冲动的攻击了 %s");
        add("death.attack.tofusThinking.meteor","%s 被 %s 的流星炸的粉碎");
        add("death.attack.tofusThinking.gem_missile","%s 被 %s 的宝石砸晕了");
        add("death.attack.tofusThinking.character","%s 无法解算 %s 的题目");
        add("death.attack.tofusThinking.crystallization","%s 凝固为闪耀的宝石");
        add("death.attack.tofusThinking.nugget","%s 死于急性金属中毒，凶手是 %s");

        add(AddonItemGroups.ITEM_TAB_ID,"铁砧工艺: 豆之思维");

        add("gui.anvilcraft_tofus_thinking.category.rewind","回溯");
        add("gui.anvilcraft_tofus_thinking.category.rewind.need_activated","需要激活");

        add("gui.anvilcraft_tofus_thinking.category.reforge","重铸");
        add("gui.anvilcraft_tofus_thinking.category.reforge.all_fire_resistant","给予物品抗火组件");
        add("gui.anvilcraft_tofus_thinking.category.reforge.can_repair_fire_reforging","需要物品拥有抗火组件");
        add("gui.anvilcraft_tofus_thinking.category.reforge.immortal","需要物品拥有抗火组件");

        add("jei.anvilcraft_tofus_thinking.reforge.any_item","任意符合下面要求（如有）的物品均可作为激活物");
        add("jei.anvilcraft_tofus_thinking.reforge.max_quantity","单次最大重铸数量:%s");
        add("jei.anvilcraft_tofus_thinking.reforge.fluid.not_consumed","流体不会被消耗");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.can_repair","物品可被修复");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.damaged","物品已受损");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.damageable","物品是可损坏的");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.enchantable","物品是可附魔的");
        add("jei.anvilcraft_tofus_thinking.reforge.requirement.enchanted","物品是已附魔的");

        add("jei.anvilcraft_tofus_thinking.info.original_conuit","默认情况下，使用海洋之星吸收奇怪的凋灵的蓝色凋灵之首后将其注入普通的潮涌核心获取，原始状态的它难以精细控制而不太适合直接作为法杖材料。");
        add("jei.anvilcraft_tofus_thinking.info.charm_amulet","默认情况下，使用六个不同的护符经过铁砧冲压获得");

        add("config.jade.plugin_anvilcraft_tofus_thinking.states", "状态");
        add("commands.anvilcraft_tofus_thinking.state.clear.success.single", "已移除%s的所有状态");
        add("commands.anvilcraft_tofus_thinking.state.clear.success.multiple", "已移除%s个对象的所有状态");
        add("commands.anvilcraft_tofus_thinking.state.clear.failed", "对象没有可以移除的状态");
        add("config.jade.plugin_anvilcraft_tofus_thinking.auto_grindstone", "自动砂轮");

        add("anvilcraft_tofus_thinking.container.steel_barrel", "钢桶");
        add("container.anvilcraft_tofus_thinking.deeper_ender_chest", "深层末影箱");
        add("container.anvilcraft_tofus_thinking.ender_charm.switch.hover", "还能点？");

        add("key.anvilcraft_tofus_thinking.open_ender_charm", "打开末影护符");
        add("key.categories.anvilcraft_tofus_thinking", "铁砧工艺：豆之思维");

        add("enhancedtooltips.rarity.anvilcraft_tofus_thinking_tofu","豆之思维");
    }
    private void addCommonConfig(){

    }
    private void addServerConfig(){
        sameAsTipConfig("can_tofu_anvil_ignore_enchantment_conflict","豆腐铁砧是否可以无视附魔冲突");
        configTrans("machines_config","机器配置");
        configTrans("machines_config.button","机器配置");
        configTipTrans("machines_config","更改机器相关行为");
        sameAsTipConfig("machines_config.smart_power_converter_max_input","智能转换器的最大输入能量");
        sameAsTipConfig("machines_config.smart_power_converter_extremely_big_max_input","极大智能转换器的最大输入能量");
        configTrans("machines_config.original_conduit_overload_take_destructive_explosion","原初化潮涌核心过载时是否造成破坏性爆炸");
        configTipTrans("machines_config.original_conduit_overload_take_destructive_explosion","启用时，原初化潮涌核心造成的爆炸会破坏方块");
        sameAsTipConfig("machines_config.original_conduit_can_repair_player_item","原初化潮涌核心能否修复玩家物品");
        configTrans("machines_config.overload_generator_overload_take_destruction","过载发电机过载时是否造成破坏");
        configTipTrans("machines_config.overload_generator_overload_take_destruction","启用时，过载发电机过载时造成破坏");
        configTrans("item_config","物品配置");
        configTrans("item_config.button","物品配置");
        configTipTrans("item_config","更改物品相关行为");
        configTrans("item_config.can_make_magnetic_attraction","能否制造磁吸");
        configTipTrans("item_config.can_make_magnetic_attraction","在铁砧上使用手持磁铁制造磁吸");
        configTrans("item_config.can_potion_jar_infinity","药水罐能否无限");
        configTipTrans("item_config.can_potion_jar_infinity","灌满的药水瓶使用时是否不消耗");
    }
    private static String getConfigName(String name){
        return "anvilcraft_tofus_thinking.configuration." + name;
    }
    private static String getConfigTooltip(String name){
        return getConfigName(name) + ".tooltip";
    }
    private void configTrans(String name,String trans){
        add(getConfigName(name),trans);
    }
    private void configTipTrans(String name,String trans){
        add(getConfigTooltip(name),trans);
    }
    private void sameAsTipConfig(String name,String trans){
        add(getConfigName(name),trans);
        add(getConfigTooltip(name),trans);
    }
}
