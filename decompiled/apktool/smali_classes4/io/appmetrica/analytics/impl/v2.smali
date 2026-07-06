.class public final Lio/appmetrica/analytics/impl/v2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x1c
.end annotation

.annotation build Lio/appmetrica/analytics/coreapi/internal/annotations/DoNotInline;
.end annotation


# static fields
.field public static final a:Lio/appmetrica/analytics/impl/v2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/v2;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/v2;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/v2;->a:Lio/appmetrica/analytics/impl/v2;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lio/appmetrica/analytics/impl/d2;Landroid/app/usage/UsageStatsManager;)Lio/appmetrica/analytics/impl/x2;
    .locals 1

    .prologue
    invoke-static {p1}, Lio/appmetrica/analytics/impl/vq;->a(Landroid/app/usage/UsageStatsManager;)I

    move-result p1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p0, 0x1c

    invoke-static {p0}, Lio/appmetrica/analytics/coreutils/internal/AndroidUtils;->isApiAchieved(I)Z

    move-result p0

    if-eqz p0, :cond_5

    const/16 p0, 0x1e

    invoke-static {p0}, Lio/appmetrica/analytics/coreutils/internal/AndroidUtils;->isApiAchieved(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x2d

    if-ne p1, v0, :cond_0

    sget-object p0, Lio/appmetrica/analytics/impl/x2;->f:Lio/appmetrica/analytics/impl/x2;

    goto :goto_0

    :cond_0
    const/4 v0, 0x5

    if-ne p1, v0, :cond_1

    sget-object p0, Lio/appmetrica/analytics/impl/x2;->a:Lio/appmetrica/analytics/impl/x2;

    goto :goto_0

    :cond_1
    const/16 v0, 0xa

    if-ne p1, v0, :cond_2

    sget-object p0, Lio/appmetrica/analytics/impl/x2;->b:Lio/appmetrica/analytics/impl/x2;

    goto :goto_0

    :cond_2
    if-ne p1, p0, :cond_3

    sget-object p0, Lio/appmetrica/analytics/impl/x2;->d:Lio/appmetrica/analytics/impl/x2;

    goto :goto_0

    :cond_3
    const/16 p0, 0x14

    if-ne p1, p0, :cond_4

    sget-object p0, Lio/appmetrica/analytics/impl/x2;->c:Lio/appmetrica/analytics/impl/x2;

    goto :goto_0

    :cond_4
    const/16 p0, 0x28

    if-ne p1, p0, :cond_5

    sget-object p0, Lio/appmetrica/analytics/impl/x2;->e:Lio/appmetrica/analytics/impl/x2;

    goto :goto_0

    :cond_5
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static final a(Landroid/content/Context;Lio/appmetrica/analytics/impl/d2;)Lio/appmetrica/analytics/impl/y2;
    .locals 5

    new-instance v0, Lio/appmetrica/analytics/impl/y2;

    new-instance v1, Lio/appmetrica/analytics/impl/xq;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/xq;-><init>(Lio/appmetrica/analytics/impl/d2;)V

    const-string p1, "\ufd62"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "\ufd63"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "\ufd64"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p0, v3, p1, v2, v1}, Lio/appmetrica/analytics/coreutils/internal/system/SystemServiceUtils;->accessSystemServiceByNameSafely(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/coreapi/internal/backport/FunctionWithThrowable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/x2;

    new-instance v1, Lio/appmetrica/analytics/impl/yq;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/yq;-><init>()V

    const-string v2, "\ufd65"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "\ufd66"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "\ufd67"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {p0, v4, v2, v3, v1}, Lio/appmetrica/analytics/coreutils/internal/system/SystemServiceUtils;->accessSystemServiceByNameSafely(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/appmetrica/analytics/coreapi/internal/backport/FunctionWithThrowable;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-direct {v0, p1, p0}, Lio/appmetrica/analytics/impl/y2;-><init>(Lio/appmetrica/analytics/impl/x2;Ljava/lang/Boolean;)V

    return-object v0
.end method

.method private static final a(Landroid/app/ActivityManager;)Ljava/lang/Boolean;
    .locals 0

    invoke-static {p0}, Lio/appmetrica/analytics/impl/wq;->a(Landroid/app/ActivityManager;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Landroid/app/ActivityManager;)Ljava/lang/Boolean;
    .locals 0

    invoke-static {p0}, Lio/appmetrica/analytics/impl/v2;->a(Landroid/app/ActivityManager;)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lio/appmetrica/analytics/impl/d2;Landroid/app/usage/UsageStatsManager;)Lio/appmetrica/analytics/impl/x2;
    .locals 0

    invoke-static {p0, p1}, Lio/appmetrica/analytics/impl/v2;->a(Lio/appmetrica/analytics/impl/d2;Landroid/app/usage/UsageStatsManager;)Lio/appmetrica/analytics/impl/x2;

    move-result-object p0

    return-object p0
.end method
