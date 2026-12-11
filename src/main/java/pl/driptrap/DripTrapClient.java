package pl.driptrap;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class DripTrapClient implements ClientModInitializer {

    /** Co ile ticków (20 ticków = 1 s) wykonywany jest kolejny krok. 1 = najszybciej. */
    private static final int STEP_DELAY_TICKS = 2;

    private static int tickCounter = 0;
    private static int phase = 0;

    public static boolean isActive(MinecraftClient client) {
        return client.player != null
                && client.world != null
                && client.currentScreen == null
                && client.options.useKey.isPressed()
                && client.player.getMainHandStack().isOf(Items.POINTED_DRIPSTONE);
    }

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!isActive(client)) {
                tickCounter = 0;
                phase = 0;
                return;
            }
            if (++tickCounter < STEP_DELAY_TICKS) return;
            tickCounter = 0;

            if (!(client.crosshairTarget instanceof BlockHitResult hit)
                    || hit.getType() != HitResult.Type.BLOCK) return;

            if (phase == 0) {
                // 1) postaw dripstone na bloku, na ktory patrzysz
                // (jesli patrzysz bezposrednio na klape, ten krok ja przelaczy)
                click(client, hit);
            } else {
                // 2) i 3) otworz / zamknij klape stojaca obok
                BlockHitResult trapdoor = findTrapdoor(client, hit.getBlockPos());
                if (trapdoor != null) click(client, trapdoor);
            }
            phase = (phase + 1) % 3;
        });
    }

    private static void click(MinecraftClient client, BlockHitResult hit) {
        client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
        client.player.swingHand(Hand.MAIN_HAND);
    }

    /** Szuka klapy w tym samym bloku lub w 6 sasiednich blokach od celu. */
    private static BlockHitResult findTrapdoor(MinecraftClient client, BlockPos center) {
        if (client.world.getBlockState(center).getBlock() instanceof TrapdoorBlock) {
            return new BlockHitResult(center.toCenterPos(), Direction.UP, center, false);
        }
        for (Direction d : Direction.values()) {
            BlockPos p = center.offset(d);
            if (client.world.getBlockState(p).getBlock() instanceof TrapdoorBlock) {
                return new BlockHitResult(p.toCenterPos(), d.getOpposite(), p, false);
            }
        }
        return null;
    }
}
