package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.midget807.disenchanted.registry.DisenchantedBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.world.item.Item;

import static net.midget807.disenchanted.registry.DisenchantedItems.*;

public class DisenchantedModelProvider extends FabricModelProvider {
    public DisenchantedModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialBlock(DisenchantedBlocks.GLISTERING_MELON, TexturedModel.COLUMN);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

        itemModelGenerators.generateFlatItem(HARVEST_TABLET_FRAGMENT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(VAULT_TABLET_FRAGMENT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(FORTRESS_TABLET_FRAGMENT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(BASTION_TABLET_FRAGMENT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(OVERWORLD_TABLET, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(UNDERWORLD_TABLET, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(HEAVY_CRYSTAL, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(CUT_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(COPPER_PLATING, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(GILDED_PLATING, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(CHAIN_MAIL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(REINFORCED_IRON_PLATING, ModelTemplates.FLAT_ITEM);

        this.generateWithCustomHandModel(itemModelGenerators, DRACONIAN_EDGE);
        this.generateWithCustomHandModel(itemModelGenerators, SKY_FRACTURE);
        this.generateWithCustomHandModel(itemModelGenerators, SCYLLA);

        itemModelGenerators.generateFlatItem(INFERNAL_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ABYSSAL_FANG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(FRACTURED_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(CRYSTALLISED_AFFINITY, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateBow(LONGBOW);
        itemModelGenerators.generateCrossbow(HEAVY_CROSSBOW);
        itemModelGenerators.generateBow(TERMINATOR);
        itemModelGenerators.createFlatItemModel(TERMINATOR, ModelTemplates.BOW);
        itemModelGenerators.generateFlatItem(HIGH_TENSILE_STRING, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(HEAVY_CROSSBOW, ModelTemplates.CROSSBOW);
        itemModelGenerators.generateFlatItem(FROST_ARROW, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(EXPLOSIVE_ARROW, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RICOCHET_ARROW, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MAGIC_ARROW, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ECHO_ARROW, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(COBWEB_CLEANERS, ModelTemplates.FLAT_ITEM);

    }

    /** Generates the 16x16 GUI model and allows for a custom handheld model to be used. Append "_handheld" to assign the desired model JSON.
     * <blockquote><pre>
     *     Generated:
     *     "custom_mod:models/item/custom_item.json" -> GUI
     *     Manual:
     *     "custom_mod:models/item/custom_item_handheld.json" -> Handheld
     * </pre></blockquote>
     * */
    public void generateWithCustomHandModel(ItemModelGenerators itemModelGenerators, Item item) {
        ItemModel.Unbaked flatModel = ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(item, ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked handModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_handheld"));
        itemModelGenerators.itemModelOutput.accept(item, ItemModelGenerators.createFlatModelDispatch(flatModel, handModel));
    }
}
