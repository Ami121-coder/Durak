.class public final Lio/appmetrica/analytics/impl/Id;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll7/l;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Nd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Id;->a:Ll7/l;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/G0;)Lio/appmetrica/analytics/impl/Zk;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Gd;

    iget-object p0, p0, Lio/appmetrica/analytics/impl/G0;->f:Lio/appmetrica/analytics/impl/H0;

    iget p0, p0, Lio/appmetrica/analytics/impl/H0;->d:I

    invoke-direct {v0, p0}, Lio/appmetrica/analytics/impl/Gd;-><init>(I)V

    return-object v0
.end method

.method public static final b(Lio/appmetrica/analytics/impl/G0;)Lio/appmetrica/analytics/impl/Zk;
    .locals 0

    new-instance p0, Lio/appmetrica/analytics/impl/X;

    invoke-direct {p0}, Lio/appmetrica/analytics/impl/X;-><init>()V

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;)Lio/appmetrica/analytics/impl/Jd;
    .locals 8

    new-instance v7, Lio/appmetrica/analytics/impl/Jd;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Id;->a:Ll7/l;

    new-instance v4, Lio/appmetrica/analytics/impl/ep;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/ep;-><init>()V

    sget-object v5, Lio/appmetrica/analytics/impl/cb;->w:Lio/appmetrica/analytics/impl/cb;

    const-string v6, "\uf7c5"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-object v0, v7

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/Jd;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;Ll7/l;Lio/appmetrica/analytics/impl/Rd;Lio/appmetrica/analytics/impl/cb;Ljava/lang/String;)V

    return-object v7
.end method

.method public final b(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;)Lio/appmetrica/analytics/impl/Jd;
    .locals 8

    new-instance v7, Lio/appmetrica/analytics/impl/Jd;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Id;->a:Ll7/l;

    new-instance v4, Lio/appmetrica/analytics/impl/dp;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/dp;-><init>()V

    sget-object v5, Lio/appmetrica/analytics/impl/cb;->x:Lio/appmetrica/analytics/impl/cb;

    const-string v6, "\uf7c6"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-object v0, v7

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/Jd;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;Ll7/l;Lio/appmetrica/analytics/impl/Rd;Lio/appmetrica/analytics/impl/cb;Ljava/lang/String;)V

    return-object v7
.end method
