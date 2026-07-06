.class public final Lio/appmetrica/analytics/screenshot/impl/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityLifecycleListener;


# instance fields
.field public final synthetic a:Lio/appmetrica/analytics/screenshot/impl/g0;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/screenshot/impl/g0;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/f0;->a:Lio/appmetrica/analytics/screenshot/impl/g0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onEvent(Landroid/app/Activity;Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;)V
    .locals 2

    .prologue
    sget-object p1, Lio/appmetrica/analytics/screenshot/impl/e0;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/4 p2, 0x1

    if-eq p1, p2, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    iget-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/f0;->a:Lio/appmetrica/analytics/screenshot/impl/g0;

    iput-boolean p2, p1, Lio/appmetrica/analytics/screenshot/impl/g0;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/f0;->a:Lio/appmetrica/analytics/screenshot/impl/g0;

    iget-object p1, p1, Lio/appmetrica/analytics/screenshot/impl/g0;->e:Lio/appmetrica/analytics/screenshot/impl/n;

    if-eqz p1, :cond_2

    iget-boolean p1, p1, Lio/appmetrica/analytics/screenshot/impl/n;->a:Z

    if-ne p1, p2, :cond_2

    :try_start_1
    iget-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/f0;->a:Lio/appmetrica/analytics/screenshot/impl/g0;

    const/4 p2, 0x0

    iput-boolean p2, p1, Lio/appmetrica/analytics/screenshot/impl/g0;->d:Z

    iget-object p1, p0, Lio/appmetrica/analytics/screenshot/impl/f0;->a:Lio/appmetrica/analytics/screenshot/impl/g0;

    iget-object p2, p1, Lio/appmetrica/analytics/screenshot/impl/g0;->c:Landroid/os/Handler;

    iget-object p1, p1, Lio/appmetrica/analytics/screenshot/impl/g0;->f:Lio/appmetrica/analytics/screenshot/impl/d0;

    const-wide/16 v0, 0x0

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_2
    :goto_0
    return-void
.end method
