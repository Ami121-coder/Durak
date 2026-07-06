.class public final Lio/appmetrica/analytics/impl/dg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/kg;

.field public final b:Lio/appmetrica/analytics/impl/Aa;

.field public final c:Lio/appmetrica/analytics/impl/vg;

.field public final d:Lz6/f;

.field public final e:Lz6/f;

.field public final f:Lz6/f;

.field public final g:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/kg;Lio/appmetrica/analytics/impl/ug;Lio/appmetrica/analytics/impl/Aa;Lio/appmetrica/analytics/impl/vg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dg;->a:Lio/appmetrica/analytics/impl/kg;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/dg;->b:Lio/appmetrica/analytics/impl/Aa;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/dg;->c:Lio/appmetrica/analytics/impl/vg;

    new-instance p1, Lio/appmetrica/analytics/impl/ag;

    invoke-direct {p1, p0}, Lio/appmetrica/analytics/impl/ag;-><init>(Lio/appmetrica/analytics/impl/dg;)V

    invoke-static {p1}, Lkotlin/d;->b(Ll7/a;)Lz6/f;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dg;->d:Lz6/f;

    new-instance p1, Lio/appmetrica/analytics/impl/Yf;

    invoke-direct {p1, p0}, Lio/appmetrica/analytics/impl/Yf;-><init>(Lio/appmetrica/analytics/impl/dg;)V

    invoke-static {p1}, Lkotlin/d;->b(Ll7/a;)Lz6/f;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dg;->e:Lz6/f;

    new-instance p1, Lio/appmetrica/analytics/impl/cg;

    invoke-direct {p1, p0}, Lio/appmetrica/analytics/impl/cg;-><init>(Lio/appmetrica/analytics/impl/dg;)V

    invoke-static {p1}, Lkotlin/d;->b(Ll7/a;)Lz6/f;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dg;->f:Lz6/f;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dg;->g:Ljava/util/ArrayList;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/dg;)Lio/appmetrica/analytics/impl/Vf;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/dg;->d:Lz6/f;

    invoke-interface {p0}, Lz6/f;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/Vf;

    return-object p0
.end method

.method public static final a(Lio/appmetrica/analytics/impl/dg;Lio/appmetrica/analytics/impl/mg;Lio/appmetrica/analytics/impl/Vf;)V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/dg;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/dg;->c:Lio/appmetrica/analytics/impl/vg;

    if-nez p1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/vg;->b:Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/vg;->a:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;->getInstallerPackageName(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p1, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_2

    const/4 v3, 0x2

    if-eq v2, v3, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, v0, Lio/appmetrica/analytics/impl/vg;->g:Ljava/lang/String;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    iget-object v0, v0, Lio/appmetrica/analytics/impl/vg;->f:Ljava/lang/String;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_3

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/dg;->a(Lio/appmetrica/analytics/impl/mg;)V

    goto :goto_2

    :cond_3
    :goto_1
    invoke-interface {p2}, Lio/appmetrica/analytics/impl/Vf;->a()V

    :goto_2
    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/mg;)V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/dg;->a:Lio/appmetrica/analytics/impl/kg;

    monitor-enter v0

    :try_start_0
    iput-object p1, v0, Lio/appmetrica/analytics/impl/kg;->b:Lio/appmetrica/analytics/impl/mg;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/kg;->c:Z

    iget-object v1, v0, Lio/appmetrica/analytics/impl/kg;->d:Lio/appmetrica/analytics/impl/vo;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/vo;->a(Lio/appmetrica/analytics/impl/mg;)V

    iget-object p1, v0, Lio/appmetrica/analytics/impl/kg;->d:Lio/appmetrica/analytics/impl/vo;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/vo;->d()V

    iget-object p1, v0, Lio/appmetrica/analytics/impl/kg;->b:Lio/appmetrica/analytics/impl/mg;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/kg;->a(Lio/appmetrica/analytics/impl/mg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
