package net.manmaed.antiblocksrechiseled.datagen;

import net.manmaed.antiblocksrechiseled.AntiBlocksReChiseled;
import net.manmaed.antiblocksrechiseled.blocks.*;
import net.manmaed.antiblocksrechiseled.tag.ABRCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlocksTagsProvider extends BlockTagsProvider {

    public ModBlocksTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(packOutput, completableFuture, AntiBlocksReChiseled.MOD_ID);
    }

    public static final ResourceKey[] BRIGHT_BLOCKS_WITH_BORDER = {
        ABRCBrightColors.BRIGHT_WHITE_BORDER.key(),
                ABRCBrightColors.BRIGHT_ORANGE_BORDER.key(),
                ABRCBrightColors.BRIGHT_MAGENTA_BORDER.key(),
                ABRCBrightColors.BRIGHT_YELLOW_BORDER.key(),
                ABRCBrightColors.BRIGHT_CYAN_BORDER.key(),
                ABRCBrightColors.BRIGHT_BLUE_BORDER.key(),
                ABRCBrightColors.BRIGHT_GREEN_BORDER.key(),
                ABRCBrightColors.BRIGHT_RED_BORDER.key(),
                ABRCBrightColors.BRIGHT_BLACK_BORDER.key()
    };
    public static final ResourceKey[] BRIGHT_BLOCKS_WITHOUT_BORDER = {
            //Bright Colors
            ABRCBrightColors.BRIGHT_WHITE.key(),
            ABRCBrightColors.BRIGHT_ORANGE.key(),
            ABRCBrightColors.BRIGHT_MAGENTA.key(),
            ABRCBrightColors.BRIGHT_YELLOW.key(),
            ABRCBrightColors.BRIGHT_CYAN.key(),
            ABRCBrightColors.BRIGHT_BLUE.key(),
            ABRCBrightColors.BRIGHT_GREEN.key(),
            ABRCBrightColors.BRIGHT_RED.key(),
            ABRCBrightColors.BRIGHT_BLACK.key()
    };
    public static final ResourceKey[] WOOL_BLOCKS_WITH_BORDER = {
            //Wool Colors
            ABRCWoolColors.WOOL_WHITE_BORDER.key(),
            ABRCWoolColors.WOOL_ORANGE_BORDER.key(),
            ABRCWoolColors.WOOL_MAGENTA_BORDER.key(),
            ABRCWoolColors.WOOL_LIGHT_BLUE_BORDER.key(),
            ABRCWoolColors.WOOL_YELLOW_BORDER.key(),
            ABRCWoolColors.WOOL_LIME_BORDER.key(),
            ABRCWoolColors.WOOL_PINK_BORDER.key(),
            ABRCWoolColors.WOOL_GRAY_BORDER.key(),
            ABRCWoolColors.WOOL_LIGHT_GRAY_BORDER.key(),
            ABRCWoolColors.WOOL_CYAN_BORDER.key(),
            ABRCWoolColors.WOOL_PURPLE_BORDER.key(),
            ABRCWoolColors.WOOL_BLUE_BORDER.key(),
            ABRCWoolColors.WOOL_BROWN_BORDER.key(),
            ABRCWoolColors.WOOL_GREEN_BORDER.key(),
            ABRCWoolColors.WOOL_RED_BORDER.key()
    };

    public static final ResourceKey[] WOOL_BLOCKS_WITHOUT_BORDER = {
            //Wool Colors
            ABRCWoolColors.WOOL_WHITE.key(),
            ABRCWoolColors.WOOL_ORANGE.key(),
            ABRCWoolColors.WOOL_MAGENTA.key(),
            ABRCWoolColors.WOOL_LIGHT_BLUE.key(),
            ABRCWoolColors.WOOL_YELLOW.key(),
            ABRCWoolColors.WOOL_LIME.key(),
            ABRCWoolColors.WOOL_PINK.key(),
            ABRCWoolColors.WOOL_GRAY.key(),
            ABRCWoolColors.WOOL_LIGHT_GRAY.key(),
            ABRCWoolColors.WOOL_CYAN.key(),
            ABRCWoolColors.WOOL_PURPLE.key(),
            ABRCWoolColors.WOOL_BLUE.key(),
            ABRCWoolColors.WOOL_BROWN.key(),
            ABRCWoolColors.WOOL_GREEN.key(),
            ABRCWoolColors.WOOL_RED.key()
    };

    public static final ResourceKey[] SLABS = {
            //Slabs
            ABRCSlabs.SLAB_BRIGHT_WHITE.key(),
            ABRCSlabs.SLAB_BRIGHT_BLACK.key(),
            ABRCSlabs.SLAB_BRIGHT_ORANGE.key(),
            ABRCSlabs.SLAB_BRIGHT_MAGENTA.key(),
            ABRCSlabs.SLAB_BRIGHT_YELLOW.key(),
            ABRCSlabs.SLAB_BRIGHT_CYAN.key(),
            ABRCSlabs.SLAB_BRIGHT_BLUE.key(),
            ABRCSlabs.SLAB_BRIGHT_GREEN.key(),
            ABRCSlabs.SLAB_BRIGHT_RED.key(),
            ABRCSlabs.SLAB_WOOL_WHITE.key(),
            ABRCSlabs.SLAB_WOOL_ORANGE.key(),
            ABRCSlabs.SLAB_WOOL_MAGENTA.key(),
            ABRCSlabs.SLAB_WOOL_LIGHT_BLUE.key(),
            ABRCSlabs.SLAB_WOOL_YELLOW.key(),
            ABRCSlabs.SLAB_WOOL_LIME.key(),
            ABRCSlabs.SLAB_WOOL_PINK.key(),
            ABRCSlabs.SLAB_WOOL_GRAY.key(),
            ABRCSlabs.SLAB_WOOL_LIGHT_GRAY.key(),
            ABRCSlabs.SLAB_WOOL_CYAN.key(),
            ABRCSlabs.SLAB_WOOL_PURPLE.key(),
            ABRCSlabs.SLAB_WOOL_BLUE.key(),
            ABRCSlabs.SLAB_WOOL_BROWN.key(),
            ABRCSlabs.SLAB_WOOL_GREEN.key(),
            ABRCSlabs.SLAB_WOOL_RED.key()
};
    public static final ResourceKey[] STAIRS = {
            //Stairs
            ABRCStairs.STAIR_BRIGHT_WHITE.key(),
            ABRCStairs.STAIR_BRIGHT_BLACK.key(),
            ABRCStairs.STAIR_BRIGHT_ORANGE.key(),
            ABRCStairs.STAIR_BRIGHT_MAGENTA.key(),
            ABRCStairs.STAIR_BRIGHT_YELLOW.key(),
            ABRCStairs.STAIR_BRIGHT_CYAN.key(),
            ABRCStairs.STAIR_BRIGHT_BLUE.key(),
            ABRCStairs.STAIR_BRIGHT_GREEN.key(),
            ABRCStairs.STAIR_BRIGHT_RED.key(),
            ABRCStairs.STAIR_WOOL_WHITE.key(),
            ABRCStairs.STAIR_WOOL_ORANGE.key(),
            ABRCStairs.STAIR_WOOL_MAGENTA.key(),
            ABRCStairs.STAIR_WOOL_LIGHT_BLUE.key(),
            ABRCStairs.STAIR_WOOL_YELLOW.key(),
            ABRCStairs.STAIR_WOOL_LIME.key(),
            ABRCStairs.STAIR_WOOL_PINK.key(),
            ABRCStairs.STAIR_WOOL_GRAY.key(),
            ABRCStairs.STAIR_WOOL_LIGHT_GRAY.key(),
            ABRCStairs.STAIR_WOOL_CYAN.key(),
            ABRCStairs.STAIR_WOOL_PURPLE.key(),
            ABRCStairs.STAIR_WOOL_BLUE.key(),
            ABRCStairs.STAIR_WOOL_BROWN.key(),
            ABRCStairs.STAIR_WOOL_GREEN.key(),
            ABRCStairs.STAIR_WOOL_RED.key()
};
    public static final ResourceKey[] BUTTONS = {
            ABRCButtons.BUTTON_BRIGHT_WHITE.key(),
            ABRCButtons.BUTTON_BRIGHT_ORANGE.key(),
            ABRCButtons.BUTTON_BRIGHT_MAGENTA.key(),
            ABRCButtons.BUTTON_BRIGHT_YELLOW.key(),
            ABRCButtons.BUTTON_BRIGHT_CYAN.key(),
            ABRCButtons.BUTTON_BRIGHT_BLUE.key(),
            ABRCButtons.BUTTON_BRIGHT_GREEN.key(),
            ABRCButtons.BUTTON_BRIGHT_RED.key(),
            ABRCButtons.BUTTON_BRIGHT_BLACK.key(),
            ABRCButtons.BUTTON_WOOL_WHITE.key(),
            ABRCButtons.BUTTON_WOOL_ORANGE.key(),
            ABRCButtons.BUTTON_WOOL_MAGENTA.key(),
            ABRCButtons.BUTTON_WOOL_LIGHT_BLUE.key(),
            ABRCButtons.BUTTON_WOOL_YELLOW.key(),
            ABRCButtons.BUTTON_WOOL_LIME.key(),
            ABRCButtons.BUTTON_WOOL_PINK.key(),
            ABRCButtons.BUTTON_WOOL_GRAY.key(),
            ABRCButtons.BUTTON_WOOL_LIGHT_GRAY.key(),
            ABRCButtons.BUTTON_WOOL_CYAN.key(),
            ABRCButtons.BUTTON_WOOL_PURPLE.key(),
            ABRCButtons.BUTTON_WOOL_BLUE.key(),
            ABRCButtons.BUTTON_WOOL_BROWN.key(),
            ABRCButtons.BUTTON_WOOL_GREEN.key(),
            ABRCButtons.BUTTON_WOOL_RED.key()
};
    public static final ResourceKey[] PRESSURE_PLATES = {
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_WHITE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_ORANGE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_MAGENTA.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_YELLOW.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_CYAN.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_BLUE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_GREEN.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_RED.key(),
            ABRCPressurePlates.PRESSURE_PLATE_BRIGHT_BLACK.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_WHITE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_ORANGE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_MAGENTA.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_LIGHT_BLUE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_YELLOW.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_LIME.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_PINK.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_GRAY.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_LIGHT_GRAY.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_CYAN.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_PURPLE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_BLUE.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_BROWN.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_GREEN.key(),
            ABRCPressurePlates.PRESSURE_PLATE_WOOL_RED.key()
};
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BRIGHT_BLOCKS_WITH_BORDER).add(BRIGHT_BLOCKS_WITHOUT_BORDER).add(WOOL_BLOCKS_WITH_BORDER).add(WOOL_BLOCKS_WITHOUT_BORDER).add(SLABS).add(STAIRS).add(BUTTONS).add(PRESSURE_PLATES);
        tag(BlockTags.NEEDS_IRON_TOOL).add(BRIGHT_BLOCKS_WITH_BORDER).add(BRIGHT_BLOCKS_WITHOUT_BORDER).add(WOOL_BLOCKS_WITH_BORDER).add(WOOL_BLOCKS_WITHOUT_BORDER).add(SLABS).add(STAIRS).add(BUTTONS).add(PRESSURE_PLATES);
        tag(BlockTags.BUTTONS).add(BUTTONS);
        tag(BlockTags.STAIRS).add(STAIRS);
        tag(BlockTags.SLABS).add(SLABS);
        tag(BlockTags.PRESSURE_PLATES).add(PRESSURE_PLATES);
        tag(ABRCTags.ANTIBLOCK_BUTTONS).add(BUTTONS);
        tag(ABRCTags.ANTIBLOCK_STAIRS).add(STAIRS);
        tag(ABRCTags.ANTIBLOCK_SLABS).add(SLABS);
        tag(ABRCTags.ANTIBLOCK_PRESSURE_PLATES).add(PRESSURE_PLATES);
        tag(ABRCTags.ANTIBLOCK_WITHOUT_BORDERS).add(BRIGHT_BLOCKS_WITHOUT_BORDER).add(WOOL_BLOCKS_WITHOUT_BORDER);
        tag(ABRCTags.ANTIBLOCK_WITH_BORDERS).add(BRIGHT_BLOCKS_WITH_BORDER).add(WOOL_BLOCKS_WITH_BORDER);
        tag(ABRCTags.ANTIBLOCK_WOOL_COLORS).add(WOOL_BLOCKS_WITH_BORDER).add(WOOL_BLOCKS_WITHOUT_BORDER);
        tag(ABRCTags.ANTIBLOCK_BRIGHT_COLORS).add(BRIGHT_BLOCKS_WITH_BORDER).add(BRIGHT_BLOCKS_WITH_BORDER);
    }
}
