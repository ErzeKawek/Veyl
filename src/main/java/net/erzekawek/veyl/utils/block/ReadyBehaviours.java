package net.erzekawek.veyl.utils.block;

import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class ReadyBehaviours {

    public static BlockBehaviour.Properties applyLogSettings(BlockBehaviour.Properties settings) {
        return settings
                .instrument(NoteBlockInstrument.BASS)
                .sound(BlockSoundSets.WOOD)
                .strength(2.0F)
                .ignitedByLava()
                .setId(settings.blockId());
    }

    public static BlockBehaviour.Properties applyPlankSettings(BlockBehaviour.Properties settings, MapColor color) {
        return settings
                .mapColor(color)
                .instrument(NoteBlockInstrument.BASS)
                .sound(BlockSoundSets.WOOD)
                .strength(2.0F, 3.0F)
                .ignitedByLava()
                .setId(settings.blockId());
    }

    public static BlockBehaviour.Properties applyStoneSettings(BlockBehaviour.Properties settings) {
        return settings
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F)
                .sound(BlockSoundSets.STONE)
                .setId(BlockBehaviour.Properties.of().blockId());
    }

    public static BlockBehaviour.Properties applyDeepslateSettings(BlockBehaviour.Properties settings) {
        return settings
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(3F, 9.0F)
                .sound(BlockSoundSets.DEEPSLATE)
                .setId(BlockBehaviour.Properties.of().blockId());
    }
}
