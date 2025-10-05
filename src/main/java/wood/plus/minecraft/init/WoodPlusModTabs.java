/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package wood.plus.minecraft.init;

import wood.plus.minecraft.WoodPlusMod;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class WoodPlusModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WoodPlusMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(WoodPlusModBlocks.MAPLE_LOG.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_LOG.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_LOG.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_LOG.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_LOG.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_LEAVES.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_LEAVES.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_LEAVES.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_LEAVES.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_LEAVES.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_SAPLING.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_SAPLING.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_SAPLING.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_SAPLING.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_SAPLING.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(WoodPlusModBlocks.MAPLE_PLANKS.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_PLANKS.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_PLANKS.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_PLANKS.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_PLANKS.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_SLAB.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_SLAB.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_SLAB.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_SLAB.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_SLAB.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_STAIRS.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_STAIRS.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_STAIRS.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_STAIRS.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_STAIRS.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_FENCE.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_FENCE.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_FENCE.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_FENCE.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHONGANY_FENCE.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_FENCE_GATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_FENCE_GATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_FENCE_GATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_FENCE_GATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_FENCE_GATE.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(WoodPlusModBlocks.MAPLE_PRESSURE_PLATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_PRESSURE_PLATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_PRESSURE_PLATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_PRESSURE_PLATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_PRESSURE_PLATE.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAPLE_BUTTON.get().asItem());
			tabData.accept(WoodPlusModBlocks.REDWOOD_BUTTON.get().asItem());
			tabData.accept(WoodPlusModBlocks.PINE_BUTTON.get().asItem());
			tabData.accept(WoodPlusModBlocks.WALNUT_BUTTON.get().asItem());
			tabData.accept(WoodPlusModBlocks.MAHOGANY_BUTTON.get().asItem());
		}
	}
}