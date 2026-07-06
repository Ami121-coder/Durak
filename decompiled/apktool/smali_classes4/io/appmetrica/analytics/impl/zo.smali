.class public final Lio/appmetrica/analytics/impl/zo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/LinkedHashMap;

.field public final c:Lio/appmetrica/analytics/impl/vo;

.field public final d:Lio/appmetrica/analytics/impl/vo;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/zo;->a:Landroid/content/Context;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/zo;->b:Ljava/util/LinkedHashMap;

    new-instance v0, Lio/appmetrica/analytics/impl/ca;

    const-string v1, "\ufe0e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lio/appmetrica/analytics/impl/ca;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v1, Lio/appmetrica/analytics/impl/vo;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v2

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/oa;->y()Lio/appmetrica/analytics/impl/Ye;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lio/appmetrica/analytics/impl/vo;-><init>(Lio/appmetrica/analytics/impl/Ye;Lio/appmetrica/analytics/impl/ca;)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/zo;->c:Lio/appmetrica/analytics/impl/vo;

    new-instance v1, Lio/appmetrica/analytics/impl/vo;

    new-instance v2, Lio/appmetrica/analytics/impl/Ye;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v3

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/oa;->B()Lio/appmetrica/analytics/impl/xk;

    move-result-object v3

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/impl/xk;->e(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ia;

    move-result-object p1

    invoke-direct {v2, p1}, Lio/appmetrica/analytics/impl/Ye;-><init>(Lio/appmetrica/analytics/impl/Ia;)V

    invoke-direct {v1, v2, v0}, Lio/appmetrica/analytics/impl/vo;-><init>(Lio/appmetrica/analytics/impl/Ye;Lio/appmetrica/analytics/impl/ca;)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/zo;->d:Lio/appmetrica/analytics/impl/vo;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/vo;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zo;->c:Lio/appmetrica/analytics/impl/vo;

    return-object v0
.end method

.method public final b()Lio/appmetrica/analytics/impl/vo;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zo;->d:Lio/appmetrica/analytics/impl/vo;

    return-object v0
.end method
