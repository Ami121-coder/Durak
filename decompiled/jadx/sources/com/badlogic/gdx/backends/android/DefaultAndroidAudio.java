package com.badlogic.gdx.backends.android;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.audio.AudioDevice;
import com.badlogic.gdx.audio.AudioRecorder;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class DefaultAndroidAudio implements AndroidAudio {
    private final AudioManager manager;
    private final List<AndroidMusic> musics = new ArrayList();
    private final SoundPool soundPool;

    public DefaultAndroidAudio(Context context, AndroidApplicationConfiguration androidApplicationConfiguration) {
        this.soundPool = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).setMaxStreams(androidApplicationConfiguration.maxSimultaneousSounds).build();
        this.manager = (AudioManager) context.getSystemService(Application.s("Ӹ"));
        if (context instanceof Activity) {
            ((Activity) context).setVolumeControlStream(3);
        }
    }

    protected MediaPlayer createMediaPlayer() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(14).build());
        return mediaPlayer;
    }

    public void dispose() {
        synchronized (this.musics) {
            try {
                Iterator it = new ArrayList(this.musics).iterator();
                while (it.hasNext()) {
                    ((AndroidMusic) it.next()).dispose();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.soundPool.release();
    }

    @Override // com.badlogic.gdx.Audio
    public String[] getAvailableOutputDevices() {
        return new String[0];
    }

    @Override // com.badlogic.gdx.Audio
    public AudioDevice newAudioDevice(int i4, boolean z4) {
        return new AndroidAudioDevice(i4, z4);
    }

    @Override // com.badlogic.gdx.Audio
    public AudioRecorder newAudioRecorder(int i4, boolean z4) {
        return new AndroidAudioRecorder(i4, z4);
    }

    @Override // com.badlogic.gdx.Audio
    public Music newMusic(FileHandle fileHandle) {
        AndroidFileHandle androidFileHandle = (AndroidFileHandle) fileHandle;
        MediaPlayer createMediaPlayer = createMediaPlayer();
        if (androidFileHandle.type() != Files.FileType.Internal) {
            try {
                createMediaPlayer.setDataSource(androidFileHandle.file().getPath());
                createMediaPlayer.prepare();
                AndroidMusic androidMusic = new AndroidMusic(this, createMediaPlayer);
                synchronized (this.musics) {
                    this.musics.add(androidMusic);
                }
                return androidMusic;
            } catch (Exception e4) {
                throw new GdxRuntimeException(Application.s("ӹ") + fileHandle, e4);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptor = androidFileHandle.getAssetFileDescriptor();
            createMediaPlayer.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
            assetFileDescriptor.close();
            createMediaPlayer.prepare();
            AndroidMusic androidMusic2 = new AndroidMusic(this, createMediaPlayer);
            synchronized (this.musics) {
                this.musics.add(androidMusic2);
            }
            return androidMusic2;
        } catch (Exception e5) {
            throw new GdxRuntimeException(Application.s("ӹ") + fileHandle + Application.s("Ӻ"), e5);
        }
    }

    public Music newMusic(FileDescriptor fileDescriptor) {
        MediaPlayer createMediaPlayer = createMediaPlayer();
        try {
            createMediaPlayer.setDataSource(fileDescriptor);
            createMediaPlayer.prepare();
            AndroidMusic androidMusic = new AndroidMusic(this, createMediaPlayer);
            synchronized (this.musics) {
                this.musics.add(androidMusic);
            }
            return androidMusic;
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("ӻ"), e4);
        }
    }

    @Override // com.badlogic.gdx.Audio
    public Sound newSound(FileHandle fileHandle) {
        AndroidFileHandle androidFileHandle = (AndroidFileHandle) fileHandle;
        Files.FileType type = androidFileHandle.type();
        Files.FileType fileType = Files.FileType.Internal;
        String s4 = Application.s("ӹ");
        if (type != fileType) {
            try {
                SoundPool soundPool = this.soundPool;
                return new AndroidSound(soundPool, this.manager, soundPool.load(androidFileHandle.file().getPath(), 1));
            } catch (Exception e4) {
                throw new GdxRuntimeException(s4 + fileHandle, e4);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptor = androidFileHandle.getAssetFileDescriptor();
            SoundPool soundPool2 = this.soundPool;
            AndroidSound androidSound = new AndroidSound(soundPool2, this.manager, soundPool2.load(assetFileDescriptor, 1));
            assetFileDescriptor.close();
            return androidSound;
        } catch (IOException e5) {
            throw new GdxRuntimeException(s4 + fileHandle + Application.s("Ӻ"), e5);
        }
    }

    @Override // com.badlogic.gdx.backends.android.AndroidAudio
    public void notifyMusicDisposed(AndroidMusic androidMusic) {
        synchronized (this.musics) {
            this.musics.remove(this);
        }
    }

    @Override // com.badlogic.gdx.backends.android.AndroidAudio
    public void pause() {
        synchronized (this.musics) {
            try {
                for (AndroidMusic androidMusic : this.musics) {
                    if (androidMusic.isPlaying()) {
                        androidMusic.pause();
                        androidMusic.wasPlaying = true;
                    } else {
                        androidMusic.wasPlaying = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.soundPool.autoPause();
    }

    @Override // com.badlogic.gdx.backends.android.AndroidAudio
    public void resume() {
        synchronized (this.musics) {
            for (int i4 = 0; i4 < this.musics.size(); i4++) {
                try {
                    if (this.musics.get(i4).wasPlaying) {
                        this.musics.get(i4).play();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.soundPool.autoResume();
    }

    @Override // com.badlogic.gdx.Audio
    public boolean switchOutputDevice(String str) {
        return true;
    }
}
