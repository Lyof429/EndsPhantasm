package net.lyof.phantasm.setup.datagen.fabric;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.lyof.phantasm.setup.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.GameEventTagsProvider;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.concurrent.CompletableFuture;

public class ModGameEventTagProvider extends GameEventTagsProvider {
    public ModGameEventTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void addTags(HolderLookup.Provider arg) {
        this.tag(ModTags.GameEvents.BEHEMOTH_CAN_LISTEN).add(
                GameEvent.STEP,
                GameEvent.JUKEBOX_PLAY,
                GameEvent.JUKEBOX_STOP_PLAY,
                GameEvent.NOTE_BLOCK_PLAY
        );

        this.tag(ModTags.GameEvents.DORMANT_POLYPPIE_CAN_LISTEN).add(
                GameEvent.JUKEBOX_PLAY
        );
    }
}