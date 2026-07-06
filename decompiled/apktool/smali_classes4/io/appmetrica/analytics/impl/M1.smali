.class public final Lio/appmetrica/analytics/impl/M1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static d:Lio/appmetrica/analytics/impl/B1;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/A1;

.field public c:Lio/appmetrica/analytics/impl/z1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/A1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/M1;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/M1;->b:Lio/appmetrica/analytics/impl/A1;

    return-void
.end method

.method public static final synthetic a()Lio/appmetrica/analytics/impl/B1;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    return-object v0
.end method

.method public static final synthetic a(Lio/appmetrica/analytics/impl/B1;)V
    .locals 0

    sput-object p0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Intent;II)I
    .locals 0

    .prologue
    sget-object p1, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz p1, :cond_0

    check-cast p1, Lio/appmetrica/analytics/impl/C1;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/C1;->c:Lio/appmetrica/analytics/impl/A1;

    check-cast p1, Lio/appmetrica/analytics/impl/u0;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/u0;->a:Landroid/app/Service;

    invoke-virtual {p1, p3}, Landroid/app/Service;->stopSelf(I)V

    :cond_0
    const/4 p1, 0x2

    return p1
.end method

.method public final a(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 4

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz v0, :cond_0

    check-cast v0, Lio/appmetrica/analytics/impl/C1;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/C1;->a(Landroid/content/Intent;)V

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    const/4 v1, 0x0

    const/4 v2, 0x2

    const-string v3, "\uf850"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v3, v1, v2, v0}, Lkotlin/text/g;->N(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_1

    new-instance v0, Lio/appmetrica/analytics/impl/Bo;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Bo;-><init>()V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/M1;->c:Lio/appmetrica/analytics/impl/z1;

    if-nez p1, :cond_2

    const-string p1, "\uf851"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v0, p1

    :goto_0
    return-object v0
.end method

.method public final a(Landroid/content/Intent;I)V
    .locals 0

    .prologue
    sget-object p1, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz p1, :cond_0

    check-cast p1, Lio/appmetrica/analytics/impl/C1;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/C1;->c:Lio/appmetrica/analytics/impl/A1;

    check-cast p1, Lio/appmetrica/analytics/impl/u0;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/u0;->a:Landroid/app/Service;

    invoke-virtual {p1, p2}, Landroid/app/Service;->stopSelf(I)V

    :cond_0
    return-void
.end method

.method public final a(Landroid/content/res/Configuration;)V
    .locals 1

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz v0, :cond_0

    sget-object v0, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->v()Lio/appmetrica/analytics/impl/dj;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/dj;->a(Landroid/content/res/Configuration;)V

    :cond_0
    return-void
.end method

.method public final b()V
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/M1;->a:Landroid/content/Context;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/oa;->a(Landroid/content/Context;)V

    sget-object v0, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->Companion:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/M1;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;->init(Landroid/content/Context;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/M1;->a:Landroid/content/Context;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/M1;->b:Lio/appmetrica/analytics/impl/A1;

    sget-object v2, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-nez v2, :cond_1

    new-instance v2, Lio/appmetrica/analytics/impl/C1;

    new-instance v3, Lio/appmetrica/analytics/impl/e5;

    invoke-direct {v3, v0}, Lio/appmetrica/analytics/impl/e5;-><init>(Landroid/content/Context;)V

    invoke-direct {v2, v0, v1, v3}, Lio/appmetrica/analytics/impl/C1;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/A1;Lio/appmetrica/analytics/impl/e5;)V

    sget-object v0, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/oa;->v:Lio/appmetrica/analytics/impl/dk;

    new-instance v1, Lio/appmetrica/analytics/impl/F1;

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/F1;-><init>(Lio/appmetrica/analytics/impl/s0;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/dk;->a:Ljava/util/LinkedHashMap;

    const/4 v3, 0x1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_0

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v4, Ljava/util/List;

    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sput-object v2, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    :cond_1
    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz v0, :cond_2

    new-instance v1, Lio/appmetrica/analytics/impl/z1;

    invoke-direct {v1, v0}, Lio/appmetrica/analytics/impl/z1;-><init>(Lio/appmetrica/analytics/impl/B1;)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/M1;->c:Lio/appmetrica/analytics/impl/z1;

    sget-object v1, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    new-instance v2, Lio/appmetrica/analytics/impl/mj;

    invoke-direct {v2, v0}, Lio/appmetrica/analytics/impl/mj;-><init>(Lio/appmetrica/analytics/impl/B1;)V

    new-instance v3, Lio/appmetrica/analytics/impl/lj;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/oa;->a:Landroid/content/Context;

    invoke-direct {v3, v4, v2}, Lio/appmetrica/analytics/impl/lj;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/mj;)V

    iput-object v3, v1, Lio/appmetrica/analytics/impl/oa;->f:Lio/appmetrica/analytics/impl/lj;

    check-cast v0, Lio/appmetrica/analytics/impl/C1;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/C1;->onCreate()V

    :cond_2
    return-void
.end method

.method public final b(Landroid/content/Intent;)V
    .locals 1

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz v0, :cond_0

    check-cast v0, Lio/appmetrica/analytics/impl/C1;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/C1;->c(Landroid/content/Intent;)V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz v0, :cond_0

    check-cast v0, Lio/appmetrica/analytics/impl/C1;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/C1;->onDestroy()V

    :cond_0
    return-void
.end method

.method public final c(Landroid/content/Intent;)Z
    .locals 6

    .prologue
    sget-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    if-eqz v0, :cond_0

    check-cast v0, Lio/appmetrica/analytics/impl/C1;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/C1;->b(Landroid/content/Intent;)V

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    const/4 v3, 0x2

    const/4 v4, 0x0

    const-string v5, "\uf850"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5, v2, v3, v4}, Lkotlin/text/g;->N(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v0

    if-ne v0, v1, :cond_1

    return v2

    :cond_1
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    if-nez p1, :cond_2

    return v1

    :cond_2
    return v2
.end method

.method public final d()V
    .locals 1

    const/4 v0, 0x0

    sput-object v0, Lio/appmetrica/analytics/impl/M1;->d:Lio/appmetrica/analytics/impl/B1;

    return-void
.end method
