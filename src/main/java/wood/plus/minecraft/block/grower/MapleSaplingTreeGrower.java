package wood.plus.minecraft.block.grower;

import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.block.grower.AbstractMegaTreeGrower;
import net.minecraft.util.RandomSource;
import net.minecraft.resources.ResourceKey;
import net.minecraft.data.worldgen.features.FeatureUtils;

public class MapleSaplingTreeGrower extends AbstractMegaTreeGrower {
	protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean hasFlower) {
		if (randomSource.nextFloat() < 0.1) {
			if (hasFlower)
				return FeatureUtils.createKey("oak");
			return FeatureUtils.createKey("oak");
		}
		return hasFlower ? FeatureUtils.createKey("oak") : FeatureUtils.createKey("oak");
	}

	protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredMegaFeature(RandomSource randomSource) {
		return (randomSource.nextFloat() < 0.1) ? FeatureUtils.createKey("fancy_oak") : FeatureUtils.createKey("oak");
	}
}