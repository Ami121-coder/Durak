.class public final Lio/appmetrica/analytics/impl/x1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lio/appmetrica/analytics/impl/x1;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/nj;->a:Lio/appmetrica/analytics/impl/Pj;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/x1;->a:Landroid/content/Context;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lio/appmetrica/analytics/impl/Pj;->b:Lio/appmetrica/analytics/impl/fi;

    if-nez v2, :cond_1

    sget-object v2, Lio/appmetrica/analytics/impl/mi;->a:Lio/appmetrica/analytics/impl/ni;

    const-string v3, "\ufdc7"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lio/appmetrica/analytics/impl/ni;->a(Landroid/content/Context;Ljava/lang/String;)Lio/appmetrica/analytics/impl/fi;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Pj;->b:Lio/appmetrica/analytics/impl/fi;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Pj;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/impl/Ra;

    iget-object v3, v0, Lio/appmetrica/analytics/impl/Pj;->b:Lio/appmetrica/analytics/impl/fi;

    invoke-interface {v2, v3}, Lio/appmetrica/analytics/impl/Ra;->a(Lio/appmetrica/analytics/impl/Sa;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/Pj;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method
