package datrat.thaumgolembatchguard.hooks;

import datrat.thaumgolembatchguard.GolemBatchGuardConfig;
import datrat.thaumgolembatchguard.GolemBatchGuardMod;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import thaumcraft.common.lib.utils.InventoryUtils;

public final class GolemBatchInsertHooks {
    private GolemBatchInsertHooks() {
    }

    public static ItemStack placeItemStackIntoInventory(ItemStack carried, IInventory target, int side, boolean doInsert) {
        if (!GolemBatchGuardConfig.enableBatchGuard || carried == null || carried.stackSize <= 1 || target == null) {
            return InventoryUtils.placeItemStackIntoInventory(carried, target, side, doInsert);
        }

        // The mixins redirect only Thaumcraft golem AI call sites, so these internal calls
        // still invoke Thaumcraft's original inventory helper instead of recursing here.
        ItemStack original = carried.copy();
        ItemStack fullResult = InventoryUtils.placeItemStackIntoInventory(original, target, side, doInsert);
        if (!isRejectedUnchanged(original, fullResult)) {
            return fullResult;
        }

        int batchSize = findLargestFullyAcceptedBatch(original, target, side);
        if (batchSize <= 0) {
            batchSize = getInsertedAmount(original, target, side, 1, false);
        }

        if (batchSize <= 0) {
            debug("No batch accepted for {}x{}", carried.stackSize, carried.getDisplayName());
            return fullResult;
        }

        int inserted = batchSize;
        if (doInsert) {
            inserted = getInsertedAmount(original, target, side, batchSize, true);
        }

        if (inserted <= 0) {
            return fullResult;
        }

        ItemStack remainder = original.copy();
        remainder.stackSize = original.stackSize - inserted;
        if (remainder.stackSize <= 0) {
            debug("Inserted full carried stack via guarded batch for {}", carried.getDisplayName());
            return null;
        }

        debug("Inserted guarded batch of {} from carried stack of {}; remainder {}", inserted, original.stackSize, remainder.stackSize);
        return remainder;
    }

    private static int findLargestFullyAcceptedBatch(ItemStack original, IInventory target, int side) {
        int low = Math.max(1, GolemBatchGuardConfig.minBatchSize);
        int high = original.stackSize - 1;
        int best = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int inserted = getInsertedAmount(original, target, side, mid, false);
            if (inserted == mid) {
                best = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return best;
    }

    private static int getInsertedAmount(ItemStack original, IInventory target, int side, int amount, boolean doInsert) {
        if (amount <= 0) {
            return 0;
        }

        ItemStack offered = original.copy();
        offered.stackSize = amount;
        ItemStack result = InventoryUtils.placeItemStackIntoInventory(offered, target, side, doInsert);
        if (result == null || result.stackSize <= 0) {
            return amount;
        }

        int leftover = Math.min(amount, result.stackSize);
        return Math.max(0, amount - leftover);
    }

    private static boolean isRejectedUnchanged(ItemStack original, ItemStack result) {
        return result != null
            && result.stackSize == original.stackSize
            && ItemStack.areItemStacksEqual(original, result);
    }

    private static void debug(String message, Object... args) {
        if (GolemBatchGuardConfig.debugLogging && GolemBatchGuardMod.logger != null) {
            GolemBatchGuardMod.logger.info(message, args);
        }
    }
}
