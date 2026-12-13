package moth.mercurium.interaction;

import moth.mercurium.MercuriumMod;
import moth.mercurium.item.ModItems;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.BlockItem;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public final class FerrumArmorReachLogic {
    private static final double BLOCK_INTERACTION_RANGE_PER_ARMOR_PIECE = 0.25;
    private static final Identifier HOLDING_BLOCK_REACH_MODIFIER_ID =
            MercuriumMod.id("ferrum_armor_holding_block_interaction_range");

    private FerrumArmorReachLogic() {
    }

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server ->
                server.getPlayerManager().getPlayerList().forEach(FerrumArmorReachLogic::updateBlockReach)
        );
    }

    private static void updateBlockReach(ServerPlayerEntity player) {
        EntityAttributeInstance range = player.getAttributeInstance(EntityAttributes.BLOCK_INTERACTION_RANGE);
        if (range == null) {
            return;
        }

        int ferrumArmorPieces = ferrumArmorPieces(player);
        double additionalRange = player.getMainHandStack().getItem() instanceof BlockItem
                ? ferrumArmorPieces * BLOCK_INTERACTION_RANGE_PER_ARMOR_PIECE
                : 0.0;
        EntityAttributeModifier currentModifier = range.getModifier(HOLDING_BLOCK_REACH_MODIFIER_ID);

        if (currentModifier != null && currentModifier.value() == additionalRange) {
            return;
        }

        if (currentModifier != null) {
            range.removeModifier(HOLDING_BLOCK_REACH_MODIFIER_ID);
        }

        if (additionalRange > 0.0) {
            range.addTemporaryModifier(new EntityAttributeModifier(
                    HOLDING_BLOCK_REACH_MODIFIER_ID,
                    additionalRange,
                    EntityAttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    private static int ferrumArmorPieces(ServerPlayerEntity player) {
        int pieces = 0;
        if (player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.FERRUM_HELMET)) {
            pieces++;
        }
        if (player.getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.FERRUM_CHESTPLATE)) {
            pieces++;
        }
        if (player.getEquippedStack(EquipmentSlot.LEGS).isOf(ModItems.FERRUM_LEGGINGS)) {
            pieces++;
        }
        if (player.getEquippedStack(EquipmentSlot.FEET).isOf(ModItems.FERRUM_BOOTS)) {
            pieces++;
        }
        return pieces;
    }
}
