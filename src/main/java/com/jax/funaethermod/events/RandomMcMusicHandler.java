
package com.jax.funaethermod.events;

import com.jax.funaethermod.FunAetherMod;
import com.jax.funaethermod.registry.ModSounds;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.resources.ResourceLocation;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(
        modid = FunAetherMod.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT
)
public class RandomMcMusicHandler {

    private static List<SoundEvent> MUSIC_TRACKS;

private static List<SoundEvent> getMusicTracks() {

    if (MUSIC_TRACKS == null) {

        MUSIC_TRACKS = List.of(
                ModSounds.MINECRAFT.get(),
                ModSounds.CLARK.get(),
                ModSounds.SWEDEN.get(),
                ModSounds.SUBWOOFER_LULLABY.get(),
                ModSounds.LIVING_MICE.get(),
                ModSounds.HAGGSTROM.get(),
                ModSounds.DANNY.get(),
                ModSounds.KEY.get(),
                ModSounds.OXYGENE.get(),
                ModSounds.DRY_HANDS.get(),
                ModSounds.WET_HANDS.get(),
                ModSounds.MICE_ON_VENUS.get()
        );
    }

    return MUSIC_TRACKS;
}

private static SoundEvent getDimensionAmbientTrack(ResourceLocation dimension) {
    if (dimension.equals(new ResourceLocation("funaethermod:sd1-ca"))) {
        return ModSounds.SD1_CA_AMBIENT.get();
    } else if (dimension.equals(new ResourceLocation("funaethermod:purgatory"))) {
        return ModSounds.PURGATORY_AMBIENT.get();
    } else if (dimension.equals(new ResourceLocation("funaethermod:chapel"))) {
        return ModSounds.CHAPEL_AMBIENT.get();
    }
    else if (dimension.equals(new ResourceLocation("funaethermod:aether"))) {
        return ModSounds.AETHER_AMBIENT.get();
    }
        else if(dimension.equals(new ResourceLocation("funaethermod:subsequence"))) {
        return ModSounds.SUBSEQUENCE_AMBIENT.get();
    }

    else if (dimension.equals(new ResourceLocation("funaethermod:space_ocean"))) {
        return ModSounds.SPACE_OCEAN_AMBIENT.get();
    }

    else if (dimension.equals(new ResourceLocation("funaethermod:haven"))) {
        return ModSounds.HAVEN_AMBIENT.get();
    }
    else if (dimension.equals(new ResourceLocation("funaethermod:sd3-hell"))) {
        return ModSounds.SD3_HELL_AMBIENT.get();
    }
    return null;
}

    private static final float MUSIC_VOLUME = 0.6F;
    private static final float MUSIC_PITCH = 0.5F;

    // Random delay: 5–15 Minecraft minutes.
    // default is 6000 and 18000 for max delay. test is 100 and 200 for quick testing.
    private static final int MIN_DELAY = 6000;
    private static final int MAX_DELAY = 18000;

    private static final RandomSource RANDOM = RandomSource.create();

    private static SoundInstance currentMusic;

    private static long nextMusicTime = -1;

    private static boolean wasInWorld = false;
    private static ResourceLocation lastDimension= null;

    private RandomMcMusicHandler() {
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null || minecraft.player == null) {

            if (currentMusic != null) {
                minecraft.getSoundManager().stop(currentMusic);
                currentMusic = null;
            }

            nextMusicTime = -1;
            wasInWorld = false;
            return;
        }

        long gameTime = minecraft.level.getGameTime();

        ResourceLocation dimension = minecraft.level.dimension().location();

        if (!dimension.equals(lastDimension)) {
            if (currentMusic != null) {
                minecraft.getSoundManager().stop(currentMusic);
                currentMusic = null;
            }

            minecraft.getMusicManager().stopPlaying();

            lastDimension = dimension;
            nextMusicTime = -1;
        }
    

        long day = minecraft.level.getDayTime() / 24000L;

        if (day < 2) {
            if (currentMusic != null) {
        minecraft.getSoundManager().stop(currentMusic);
        currentMusic = null;
    }

    nextMusicTime = -1;
    return;
}

        if (!wasInWorld) {
    wasInWorld = true;
    nextMusicTime = gameTime + getRandomDelay();
}

// Custom dimension ambient music
if (!dimension.equals(new ResourceLocation("minecraft", "overworld"))) {

    SoundEvent ambientTrack = getDimensionAmbientTrack(dimension);

    if (ambientTrack == null) {
        if (currentMusic != null) {
            minecraft.getSoundManager().stop(currentMusic);
            currentMusic = null;
        }
        return;
    }

    if (currentMusic != null &&
            minecraft.getSoundManager().isActive(currentMusic)) {
        return;
    }

    currentMusic = new SimpleSoundInstance(
            ambientTrack.getLocation(),
            SoundSource.MUSIC,
            MUSIC_VOLUME,
            1.0F,
            RANDOM,
            true,
            0,
            SoundInstance.Attenuation.NONE,
            0.0D,
            0.0D,
            0.0D,
            true
    );

    minecraft.getMusicManager().stopPlaying();
    minecraft.getSoundManager().play(currentMusic);

    return;
}
        
        // Check whether the previous track has finished.
        if (currentMusic != null) {

            if (minecraft.getSoundManager().isActive(currentMusic)) {
                return;
            }

            currentMusic = null;
            nextMusicTime = gameTime + getRandomDelay();
            return;
        }

        // Initialize the timer if needed.
if (nextMusicTime == -1) {
    nextMusicTime = gameTime + getRandomDelay();
}

// Wait until the next random music event.
if (gameTime < nextMusicTime) {
    return;
}
       playRandomMusic(minecraft);
    }

    private static void playRandomMusic(Minecraft minecraft) {

        SoundEvent selectedTrack = getMusicTracks().get(
                RANDOM.nextInt(getMusicTracks().size())
        );

        currentMusic = new SimpleSoundInstance(
                selectedTrack.getLocation(),
                SoundSource.MUSIC,
                MUSIC_VOLUME,
                MUSIC_PITCH,
                RANDOM,
                false,
                0,
                SoundInstance.Attenuation.NONE,
                0.0D,
                0.0D,
                0.0D,
                true
        );

        // Stop currently playing vanilla background music.
        minecraft.getMusicManager().stopPlaying();

        minecraft.getSoundManager().play(currentMusic);
    }

    private static int getRandomDelay() {

        return MIN_DELAY + RANDOM.nextInt(
                MAX_DELAY - MIN_DELAY + 1
        );
    }

    @SubscribeEvent
    public static void onPlaySound(PlaySoundEvent event) {

        Minecraft minecraft = Minecraft.getInstance();

if (minecraft.level == null) {
    return;
}

boolean isOverworld = minecraft.level.dimension().location()
        .equals(new ResourceLocation("minecraft", "overworld"));

if (!isOverworld) {
    if (event.getSound() != currentMusic
            && event.getSound() != null
            && event.getSound().getSource() == SoundSource.MUSIC) {
        event.setSound(null);
    }
    return;
}

if (currentMusic != null
        && event.getSound() != currentMusic
        && event.getSound() != null
        && event.getSound().getSource() == SoundSource.MUSIC) {
    event.setSound(null);
}
    }
}
