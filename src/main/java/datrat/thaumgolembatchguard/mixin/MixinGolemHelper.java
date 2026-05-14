package datrat.thaumgolembatchguard.mixin;

import datrat.thaumgolembatchguard.hooks.GolemBatchInsertHooks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thaumcraft.common.entities.golems.GolemHelper;

@Mixin(value = GolemHelper.class, remap = false)
public abstract class MixinGolemHelper {
    @Redirect(
        method = {
            "getContainersWithRoom(Lnet/minecraft/world/World;Lthaumcraft/common/entities/golems/EntityGolemBase;B)Ljava/util/ArrayList;",
            "getContainersWithRoom(Lnet/minecraft/world/World;Lthaumcraft/common/entities/golems/EntityGolemBase;BLnet/minecraft/item/ItemStack;)Ljava/util/ArrayList;"
        },
        at = @At(
            value = "INVOKE",
            target = "Lthaumcraft/common/lib/utils/InventoryUtils;placeItemStackIntoInventory(Lnet/minecraft/item/ItemStack;Lnet/minecraft/inventory/IInventory;IZ)Lnet/minecraft/item/ItemStack;",
            remap = false
        ),
        remap = false
    )
    private static ItemStack thaumgolembatchguard$placeItemStackIntoInventory(ItemStack carried, IInventory target, int side, boolean doInsert) {
        return GolemBatchInsertHooks.placeItemStackIntoInventory(carried, target, side, doInsert);
    }
}
