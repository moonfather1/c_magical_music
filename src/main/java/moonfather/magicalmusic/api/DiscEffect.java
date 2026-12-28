package moonfather.magicalmusic.api;

/**
 * Something that happens around a jukebox while a song is playing.
 */
@FunctionalInterface
public interface DiscEffect
{
    /**
     * Called once per second while the song plays. Calls simply stop when the song ends or the disc is taken out,
     * so anything that should end with the music (a potion effect, for example) should be short and renewed each time.
     * <p>
     * To do something less often, return early: {@code if (context.secondsPlayed() % 5 != 0) return;}
     * <br>
     * To do something only once, check for {@code context.secondsPlayed() == 0}.
     */
    void tick(DiscContext context);
}
