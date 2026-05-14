package datrat.thaumgolembatchguard.mixin;

import datrat.thaumgolembatchguard.hooks.GolemBatchInsertHooks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thaumcraft.common.entities.ai.inventory.AISortingPlace;

@Mixin(value = AISortingPlace.class, remap = false)
public abstract class MixinAISortingPlace {
    @Redirect(
        method = {"func_75250_a", "func_75249_e"},
        at = @At(
            value = "INVOKE",
            target = "Lthaumcraft/common/lib/utils/InventoryUtils;placeItemStackIntoInventory(Lnet/minecraft/item/ItemStack;Lnet/minecraft/inventory/IInventory;IZ)Lnet/minecraft/item/ItemStack;",
            remap = false
        ),
        remap = false
    )
    private ItemStack thaumgolembatchguard$placeItemStackIntoInventory(ItemStack carried, IInventory target, int side, boolean doInsert) {
        return GolemBatchInsertHooks.placeItemStackIntoInventory(carried, target, side, doInsert);
    }
}
