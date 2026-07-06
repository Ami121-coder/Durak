.class public final Lio/appmetrica/analytics/impl/fn;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/z0;

.field public final b:Lio/appmetrica/analytics/impl/Go;

.field public final c:Lio/appmetrica/analytics/impl/o;

.field public final d:Lio/appmetrica/analytics/impl/Vk;

.field public final e:Lio/appmetrica/analytics/impl/F5;

.field public final f:Lio/appmetrica/analytics/impl/da;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/z0;Lio/appmetrica/analytics/impl/Go;)V
    .locals 8

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->a()Lio/appmetrica/analytics/impl/o;

    move-result-object v4

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->o()Lio/appmetrica/analytics/impl/Vk;

    move-result-object v5

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->h()Lio/appmetrica/analytics/impl/F5;

    move-result-object v6

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->k()Lio/appmetrica/analytics/impl/da;

    move-result-object v7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lio/appmetrica/analytics/impl/fn;-><init>(Lio/appmetrica/analytics/impl/z0;Lio/appmetrica/analytics/impl/Go;Lio/appmetrica/analytics/impl/o;Lio/appmetrica/analytics/impl/Vk;Lio/appmetrica/analytics/impl/F5;Lio/appmetrica/analytics/impl/da;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/z0;Lio/appmetrica/analytics/impl/Go;Lio/appmetrica/analytics/impl/o;Lio/appmetrica/analytics/impl/Vk;Lio/appmetrica/analytics/impl/F5;Lio/appmetrica/analytics/impl/da;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/fn;->a:Lio/appmetrica/analytics/impl/z0;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/fn;->b:Lio/appmetrica/analytics/impl/Go;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/fn;->c:Lio/appmetrica/analytics/impl/o;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/fn;->d:Lio/appmetrica/analytics/impl/Vk;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/fn;->e:Lio/appmetrica/analytics/impl/F5;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/fn;->f:Lio/appmetrica/analytics/impl/da;

    return-void
.end method

.method public static a(Landroid/app/Activity;)Landroid/content/Intent;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/hq;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/hq;-><init>()V

    const-string v1, "\ufb8f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\ufb90"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p0, v1, v2, v0}, Lio/appmetrica/analytics/coreutils/internal/system/SystemServiceUtils;->accessSystemServiceSafely(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/coreapi/internal/backport/FunctionWithThrowable;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/Intent;

    return-object p0
.end method

.method public static final b(Landroid/app/Activity;)Landroid/content/Intent;
    .locals 0

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p0

    return-object p0
.end method
