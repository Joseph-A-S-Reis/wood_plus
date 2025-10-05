/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package wood.plus.minecraft.init;

import wood.plus.minecraft.block.WalnutStairsBlock;
import wood.plus.minecraft.block.WalnutSlabBlock;
import wood.plus.minecraft.block.WalnutSaplingBlock;
import wood.plus.minecraft.block.WalnutPressurePlateBlock;
import wood.plus.minecraft.block.WalnutPlanksBlock;
import wood.plus.minecraft.block.WalnutLogBlock;
import wood.plus.minecraft.block.WalnutLeavesBlock;
import wood.plus.minecraft.block.WalnutFenceGateBlock;
import wood.plus.minecraft.block.WalnutFenceBlock;
import wood.plus.minecraft.block.WalnutButtonBlock;
import wood.plus.minecraft.block.RedwoodStairsBlock;
import wood.plus.minecraft.block.RedwoodSlabBlock;
import wood.plus.minecraft.block.RedwoodSaplingBlock;
import wood.plus.minecraft.block.RedwoodPressurePlateBlock;
import wood.plus.minecraft.block.RedwoodPlanksBlock;
import wood.plus.minecraft.block.RedwoodLogBlock;
import wood.plus.minecraft.block.RedwoodLeavesBlock;
import wood.plus.minecraft.block.RedwoodFenceGateBlock;
import wood.plus.minecraft.block.RedwoodFenceBlock;
import wood.plus.minecraft.block.RedwoodButtonBlock;
import wood.plus.minecraft.block.PineStairsBlock;
import wood.plus.minecraft.block.PineSlabBlock;
import wood.plus.minecraft.block.PineSaplingBlock;
import wood.plus.minecraft.block.PinePressurePlateBlock;
import wood.plus.minecraft.block.PinePlanksBlock;
import wood.plus.minecraft.block.PineLogBlock;
import wood.plus.minecraft.block.PineLeavesBlock;
import wood.plus.minecraft.block.PineFenceGateBlock;
import wood.plus.minecraft.block.PineFenceBlock;
import wood.plus.minecraft.block.PineButtonBlock;
import wood.plus.minecraft.block.MapleStairsBlock;
import wood.plus.minecraft.block.MapleSlabBlock;
import wood.plus.minecraft.block.MapleSaplingBlock;
import wood.plus.minecraft.block.MaplePressurePlateBlock;
import wood.plus.minecraft.block.MaplePlanksBlock;
import wood.plus.minecraft.block.MapleLogBlock;
import wood.plus.minecraft.block.MapleLeavesBlock;
import wood.plus.minecraft.block.MapleFenceGateBlock;
import wood.plus.minecraft.block.MapleFenceBlock;
import wood.plus.minecraft.block.MapleButtonBlock;
import wood.plus.minecraft.block.MahonganyFenceBlock;
import wood.plus.minecraft.block.MahoganyStairsBlock;
import wood.plus.minecraft.block.MahoganySlabBlock;
import wood.plus.minecraft.block.MahoganySaplingBlock;
import wood.plus.minecraft.block.MahoganyPressurePlateBlock;
import wood.plus.minecraft.block.MahoganyPlanksBlock;
import wood.plus.minecraft.block.MahoganyLogBlock;
import wood.plus.minecraft.block.MahoganyLeavesBlock;
import wood.plus.minecraft.block.MahoganyFenceGateBlock;
import wood.plus.minecraft.block.MahoganyButtonBlock;
import wood.plus.minecraft.WoodPlusMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

public class WoodPlusModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, WoodPlusMod.MODID);
	public static final RegistryObject<Block> MAPLE_LOG = REGISTRY.register("maple_log", () -> new MapleLogBlock());
	public static final RegistryObject<Block> REDWOOD_LOG = REGISTRY.register("redwood_log", () -> new RedwoodLogBlock());
	public static final RegistryObject<Block> PINE_LOG = REGISTRY.register("pine_log", () -> new PineLogBlock());
	public static final RegistryObject<Block> WALNUT_LOG = REGISTRY.register("walnut_log", () -> new WalnutLogBlock());
	public static final RegistryObject<Block> MAHOGANY_LOG = REGISTRY.register("mahogany_log", () -> new MahoganyLogBlock());
	public static final RegistryObject<Block> MAPLE_PLANKS = REGISTRY.register("maple_planks", () -> new MaplePlanksBlock());
	public static final RegistryObject<Block> REDWOOD_PLANKS = REGISTRY.register("redwood_planks", () -> new RedwoodPlanksBlock());
	public static final RegistryObject<Block> PINE_PLANKS = REGISTRY.register("pine_planks", () -> new PinePlanksBlock());
	public static final RegistryObject<Block> WALNUT_PLANKS = REGISTRY.register("walnut_planks", () -> new WalnutPlanksBlock());
	public static final RegistryObject<Block> MAHOGANY_PLANKS = REGISTRY.register("mahogany_planks", () -> new MahoganyPlanksBlock());
	public static final RegistryObject<Block> MAPLE_SLAB = REGISTRY.register("maple_slab", () -> new MapleSlabBlock());
	public static final RegistryObject<Block> REDWOOD_SLAB = REGISTRY.register("redwood_slab", () -> new RedwoodSlabBlock());
	public static final RegistryObject<Block> PINE_SLAB = REGISTRY.register("pine_slab", () -> new PineSlabBlock());
	public static final RegistryObject<Block> WALNUT_SLAB = REGISTRY.register("walnut_slab", () -> new WalnutSlabBlock());
	public static final RegistryObject<Block> MAHOGANY_SLAB = REGISTRY.register("mahogany_slab", () -> new MahoganySlabBlock());
	public static final RegistryObject<Block> MAPLE_STAIRS = REGISTRY.register("maple_stairs", () -> new MapleStairsBlock());
	public static final RegistryObject<Block> REDWOOD_STAIRS = REGISTRY.register("redwood_stairs", () -> new RedwoodStairsBlock());
	public static final RegistryObject<Block> PINE_STAIRS = REGISTRY.register("pine_stairs", () -> new PineStairsBlock());
	public static final RegistryObject<Block> WALNUT_STAIRS = REGISTRY.register("walnut_stairs", () -> new WalnutStairsBlock());
	public static final RegistryObject<Block> MAHOGANY_STAIRS = REGISTRY.register("mahogany_stairs", () -> new MahoganyStairsBlock());
	public static final RegistryObject<Block> MAPLE_FENCE = REGISTRY.register("maple_fence", () -> new MapleFenceBlock());
	public static final RegistryObject<Block> REDWOOD_FENCE = REGISTRY.register("redwood_fence", () -> new RedwoodFenceBlock());
	public static final RegistryObject<Block> PINE_FENCE = REGISTRY.register("pine_fence", () -> new PineFenceBlock());
	public static final RegistryObject<Block> WALNUT_FENCE = REGISTRY.register("walnut_fence", () -> new WalnutFenceBlock());
	public static final RegistryObject<Block> MAHONGANY_FENCE = REGISTRY.register("mahongany_fence", () -> new MahonganyFenceBlock());
	public static final RegistryObject<Block> MAPLE_LEAVES = REGISTRY.register("maple_leaves", () -> new MapleLeavesBlock());
	public static final RegistryObject<Block> REDWOOD_LEAVES = REGISTRY.register("redwood_leaves", () -> new RedwoodLeavesBlock());
	public static final RegistryObject<Block> PINE_LEAVES = REGISTRY.register("pine_leaves", () -> new PineLeavesBlock());
	public static final RegistryObject<Block> WALNUT_LEAVES = REGISTRY.register("walnut_leaves", () -> new WalnutLeavesBlock());
	public static final RegistryObject<Block> MAHOGANY_LEAVES = REGISTRY.register("mahogany_leaves", () -> new MahoganyLeavesBlock());
	public static final RegistryObject<Block> MAPLE_FENCE_GATE = REGISTRY.register("maple_fence_gate", () -> new MapleFenceGateBlock());
	public static final RegistryObject<Block> REDWOOD_FENCE_GATE = REGISTRY.register("redwood_fence_gate", () -> new RedwoodFenceGateBlock());
	public static final RegistryObject<Block> PINE_FENCE_GATE = REGISTRY.register("pine_fence_gate", () -> new PineFenceGateBlock());
	public static final RegistryObject<Block> WALNUT_FENCE_GATE = REGISTRY.register("walnut_fence_gate", () -> new WalnutFenceGateBlock());
	public static final RegistryObject<Block> MAHOGANY_FENCE_GATE = REGISTRY.register("mahogany_fence_gate", () -> new MahoganyFenceGateBlock());
	public static final RegistryObject<Block> MAPLE_PRESSURE_PLATE = REGISTRY.register("maple_pressure_plate", () -> new MaplePressurePlateBlock());
	public static final RegistryObject<Block> REDWOOD_PRESSURE_PLATE = REGISTRY.register("redwood_pressure_plate", () -> new RedwoodPressurePlateBlock());
	public static final RegistryObject<Block> PINE_PRESSURE_PLATE = REGISTRY.register("pine_pressure_plate", () -> new PinePressurePlateBlock());
	public static final RegistryObject<Block> WALNUT_PRESSURE_PLATE = REGISTRY.register("walnut_pressure_plate", () -> new WalnutPressurePlateBlock());
	public static final RegistryObject<Block> MAHOGANY_PRESSURE_PLATE = REGISTRY.register("mahogany_pressure_plate", () -> new MahoganyPressurePlateBlock());
	public static final RegistryObject<Block> MAPLE_BUTTON = REGISTRY.register("maple_button", () -> new MapleButtonBlock());
	public static final RegistryObject<Block> REDWOOD_BUTTON = REGISTRY.register("redwood_button", () -> new RedwoodButtonBlock());
	public static final RegistryObject<Block> PINE_BUTTON = REGISTRY.register("pine_button", () -> new PineButtonBlock());
	public static final RegistryObject<Block> WALNUT_BUTTON = REGISTRY.register("walnut_button", () -> new WalnutButtonBlock());
	public static final RegistryObject<Block> MAHOGANY_BUTTON = REGISTRY.register("mahogany_button", () -> new MahoganyButtonBlock());
	public static final RegistryObject<Block> MAPLE_SAPLING = REGISTRY.register("maple_sapling", () -> new MapleSaplingBlock());
	public static final RegistryObject<Block> REDWOOD_SAPLING = REGISTRY.register("redwood_sapling", () -> new RedwoodSaplingBlock());
	public static final RegistryObject<Block> PINE_SAPLING = REGISTRY.register("pine_sapling", () -> new PineSaplingBlock());
	public static final RegistryObject<Block> WALNUT_SAPLING = REGISTRY.register("walnut_sapling", () -> new WalnutSaplingBlock());
	public static final RegistryObject<Block> MAHOGANY_SAPLING = REGISTRY.register("mahogany_sapling", () -> new MahoganySaplingBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}