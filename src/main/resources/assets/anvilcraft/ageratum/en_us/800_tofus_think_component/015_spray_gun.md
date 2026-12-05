---
navigation:
  title: "Spray Gun"
  icon: "anvilcraft_tofus_thinking:spray_gun"
items:
  - anvilcraft_tofus_thinking:spray_gun
---
# Spray Gun

<item id="anvilcraft_tofus_thinking:spray_gun"/>

> Okay, I admit that this model is too straightforward

- You can right-click on the GUI to load or unload item fluid containers
- Each launch consumes 10mb of fluid, but it is required that the container can extract this amount before launching
- Each shot has a 0.5-second cooldown, and the projectile can penetrate one target
- Some large containers may not render properly, which is a normal phenomenon
- Some containers that have held multiple types of fluids may also fail to extract effective fluid
- Although it cannot naturally enchant, multiple shooting and penetration still take effect
- Different fluids produce different effects, although some fluid have not been added yet

| Ammo | Effect |
| :---: | :---: |
| Water | Extinguish flames and deal damage to water-sensitive mob |
| Lava | Ignites the target and deals Lava damage |
| Oil | Add oiL（00:15） |
| Potion | Cause the potion effect|
| Milk | Eliminate all effects on the target that can be removed by milk |
| Powder Snow | Freeze the target and deals Freezing damage |
| Honey | Stacking add Vitality(00:10),max (01:20) |
| Molten gemstone | Stacking add Crystallization(00:10)，max(1:00:00) |
| Cement | Stacking add Solidify(00:10),max (01:20) |
| Liquid Enchantment | Absorb when blank or enchant the target |

## Special Note
- Oiling: Causes some creatures with innate flame immunity to lose part of their flame immunity. If the target is burning, the effect will prevent it from extinguishing naturally until it ends
- Vitality: Doubles the healing effect. If the duration of this effect is already greater than 60 seconds, the duration will be increased to 90 seconds each time you receive healing
- Crystallization：Level up by 1 every second, resetting to level 1 after 15 seconds. Drops a gem after dealing crystal damage
- Solidify：when at(02:00)，It will randomly equip a piece of concrete armor on the target. If the target's equipment slot is full, it will randomly repair a piece of concrete armor
- Curse Liquid Enchantment has no effect

# Craft

<recipe id="anvilcraft_tofus_thinking:spray_gun"/>
