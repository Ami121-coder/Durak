package com.google.android.play.core.common;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ProtectedAppComponentFactory extends AppComponentFactory {
    private AppComponentFactory factory;

    private AppComponentFactory getAppComponentFactory() {
        AppComponentFactory appComponentFactory = this.factory;
        if (appComponentFactory != null) {
            return appComponentFactory;
        }
        if (Application.A.Gfb()) {
            Log.i("LoadedApk", "Fast path. Internal process");
            AppComponentFactory appComponentFactory2 = new AppComponentFactory();
            this.factory = appComponentFactory2;
            return appComponentFactory2;
        }
        try {
            this.factory = (AppComponentFactory) Class.forName("androidx.core.app.CoreComponentFactory").newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e4) {
            if (!Process.isIsolated()) {
                Log.e("LoadedApk", "Unable to instantiate appComponentFactory", e4);
            }
            this.factory = new AppComponentFactory();
        }
        return this.factory;
    }

    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        return getAppComponentFactory().instantiateActivity(classLoader, str, intent);
    }

    public android.app.Application instantiateApplication(ClassLoader classLoader, String str) {
        return (android.app.Application) classLoader.loadClass(str).newInstance();
    }

    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        return getAppComponentFactory().instantiateProvider(classLoader, str);
    }

    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        return getAppComponentFactory().instantiateReceiver(classLoader, str, intent);
    }

    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        return getAppComponentFactory().instantiateService(classLoader, str, intent);
    }
}
