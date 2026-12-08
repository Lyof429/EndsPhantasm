package net.lyof.phantasm.world.feature.custom.tree.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.lyof.phantasm.world.feature.custom.tree.ModTreePlacerTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class PreamTrunkPlacer extends TrunkPlacer {
    public static final Codec<PreamTrunkPlacer> CODEC = RecordCodecBuilder.create(instance ->
            trunkPlacerParts(instance).apply(instance, PreamTrunkPlacer::new));

    public PreamTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) {
        super(baseHeight, firstRandomHeight, secondRandomHeight);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTreePlacerTypes.PREAM_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader world, BiConsumer<BlockPos, BlockState> replacer, RandomSource random,
                                                 int height, BlockPos startPos, TreeConfiguration config) {

        StraightTrunkPlacer.setDirtAt(world, replacer, random, startPos.below(), config);

        height = this.getTreeHeight(random);

        int f = height >= this.getTreeHeight(random) ? random.nextIntBetweenInclusive(3, height) : -1;
        List<FoliagePlacer.FoliageAttachment> foliages = new ArrayList<>();

        for (int i = 0; i < height; ++i)
            this.placeLog(world, replacer, random, startPos.above(i), config);

        if (f >= 0)
            foliages.add(new FoliagePlacer.FoliageAttachment(startPos.above(f), 0, false));
        foliages.add(new FoliagePlacer.FoliageAttachment(startPos.above(height), 0, false));
        return foliages;
    }
}
