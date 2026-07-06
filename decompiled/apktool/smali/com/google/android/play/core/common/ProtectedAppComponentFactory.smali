.class public Lcom/google/android/play/core/common/ProtectedAppComponentFactory;
.super Landroid/app/AppComponentFactory;


# instance fields
.field private factory:Landroid/app/AppComponentFactory;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/AppComponentFactory;-><init>()V

    return-void
.end method

.method private getAppComponentFactory()Landroid/app/AppComponentFactory;
    .locals 3

    .prologue
    iget-object v0, p0, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->factory:Landroid/app/AppComponentFactory;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v1, "LoadedApk"

    invoke-static {}, Lcom/google/android/play/core/common/Application$A;->Gfb()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "Fast path. Internal process"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Landroid/app/AppComponentFactory;

    invoke-direct {v0}, Landroid/app/AppComponentFactory;-><init>()V

    iput-object v0, p0, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->factory:Landroid/app/AppComponentFactory;

    return-object v0

    :cond_1
    :try_start_0
    const-string v0, "androidx.core.app.CoreComponentFactory"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AppComponentFactory;

    iput-object v0, p0, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->factory:Landroid/app/AppComponentFactory;
    :try_end_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {}, Landroid/os/Process;->isIsolated()Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "Unable to instantiate appComponentFactory"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_2
    new-instance v0, Landroid/app/AppComponentFactory;

    invoke-direct {v0}, Landroid/app/AppComponentFactory;-><init>()V

    iput-object v0, p0, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->factory:Landroid/app/AppComponentFactory;

    :goto_0
    iget-object v0, p0, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->factory:Landroid/app/AppComponentFactory;

    return-object v0
.end method


# virtual methods
.method public instantiateActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity;
    .locals 1

    invoke-direct {p0}, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->getAppComponentFactory()Landroid/app/AppComponentFactory;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Landroid/app/AppComponentFactory;->instantiateActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method

.method public instantiateApplication(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/app/Application;
    .locals 1

    invoke-virtual {p1, p2}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    return-object v0
.end method

.method public instantiateProvider(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/content/ContentProvider;
    .locals 1

    invoke-direct {p0}, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->getAppComponentFactory()Landroid/app/AppComponentFactory;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroid/app/AppComponentFactory;->instantiateProvider(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/content/ContentProvider;

    move-result-object v0

    return-object v0
.end method

.method public instantiateReceiver(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/BroadcastReceiver;
    .locals 1

    invoke-direct {p0}, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->getAppComponentFactory()Landroid/app/AppComponentFactory;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Landroid/app/AppComponentFactory;->instantiateReceiver(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/BroadcastReceiver;

    move-result-object v0

    return-object v0
.end method

.method public instantiateService(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Service;
    .locals 1

    invoke-direct {p0}, Lcom/google/android/play/core/common/ProtectedAppComponentFactory;->getAppComponentFactory()Landroid/app/AppComponentFactory;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Landroid/app/AppComponentFactory;->instantiateService(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Service;

    move-result-object v0

    return-object v0
.end method
