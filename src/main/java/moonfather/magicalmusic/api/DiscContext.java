package moonfather.magicalmusic.api;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

/**
 * What an effect gets to know each time it runs.
 *
 * @param level         where the jukebox is. always server side
 * @param pos           position of the jukebox
 * @param disc          the disc in the jukebox
 * @param secondsPlayed 0 on the first call, then grows by one with each call. continues where it was after the world is reloaded
 * @param secondsTotal  length of the song
 */
public record DiscContext(ServerLevel level, BlockPos pos, ItemStack disc, int secondsPlayed, int secondsTotal)
{
}
