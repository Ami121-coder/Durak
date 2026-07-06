.class public final Lio/appmetrica/analytics/impl/gg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/installreferrer/api/InstallReferrerStateListener;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/impl/hg;

.field public final synthetic b:Lio/appmetrica/analytics/impl/rg;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/hg;Lio/appmetrica/analytics/impl/rg;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/gg;->a:Lio/appmetrica/analytics/impl/hg;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/gg;->b:Lio/appmetrica/analytics/impl/rg;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/hg;Lio/appmetrica/analytics/impl/rg;)V
    .locals 9

    .prologue
    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/hg;->b:Lcom/android/installreferrer/api/InstallReferrerClient;

    invoke-virtual {v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->getInstallReferrer()Lcom/android/installreferrer/api/ReferrerDetails;

    move-result-object v0

    new-instance v8, Lio/appmetrica/analytics/impl/mg;

    invoke-virtual {v0}, Lcom/android/installreferrer/api/ReferrerDetails;->getInstallReferrer()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lcom/android/installreferrer/api/ReferrerDetails;->getReferrerClickTimestampSeconds()J

    move-result-wide v3

    invoke-virtual {v0}, Lcom/android/installreferrer/api/ReferrerDetails;->getInstallBeginTimestampSeconds()J

    move-result-wide v5

    sget-object v7, Lio/appmetrica/analytics/impl/lg;->c:Lio/appmetrica/analytics/impl/lg;

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Lio/appmetrica/analytics/impl/mg;-><init>(Ljava/lang/String;JJLio/appmetrica/analytics/impl/lg;)V

    invoke-interface {p1, v8}, Lio/appmetrica/analytics/impl/rg;->a(Lio/appmetrica/analytics/impl/mg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object p0, p0, Lio/appmetrica/analytics/impl/hg;->b:Lcom/android/installreferrer/api/InstallReferrerClient;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_2
    invoke-interface {p1, v0}, Lio/appmetrica/analytics/impl/rg;->a(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    iget-object p0, p0, Lio/appmetrica/analytics/impl/hg;->b:Lcom/android/installreferrer/api/InstallReferrerClient;

    :goto_0
    invoke-virtual {p0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    return-void

    :catchall_2
    move-exception p1

    :try_start_4
    iget-object p0, p0, Lio/appmetrica/analytics/impl/hg;->b:Lcom/android/installreferrer/api/InstallReferrerClient;

    invoke-virtual {p0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :catchall_3
    throw p1
.end method


# virtual methods
.method public final onInstallReferrerServiceDisconnected()V
    .locals 0

    return-void
.end method

.method public final onInstallReferrerSetupFinished(I)V
    .locals 5

    .prologue
    if-nez p1, :cond_0

    iget-object p1, p0, Lio/appmetrica/analytics/impl/gg;->a:Lio/appmetrica/analytics/impl/hg;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hg;->a:Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/gg;->b:Lio/appmetrica/analytics/impl/rg;

    new-instance v2, Lio/appmetrica/analytics/impl/jq;

    invoke-direct {v2, p1, v1}, Lio/appmetrica/analytics/impl/jq;-><init>(Lio/appmetrica/analytics/impl/hg;Lio/appmetrica/analytics/impl/rg;)V

    invoke-interface {v0, v2}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/gg;->a:Lio/appmetrica/analytics/impl/hg;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/gg;->b:Lio/appmetrica/analytics/impl/rg;

    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "\ufbb2"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Lio/appmetrica/analytics/impl/hg;->a(Lio/appmetrica/analytics/impl/rg;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
