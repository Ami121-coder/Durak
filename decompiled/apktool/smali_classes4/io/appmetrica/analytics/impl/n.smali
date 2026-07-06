.class public final enum Lio/appmetrica/analytics/impl/n;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lio/appmetrica/analytics/impl/n;

.field public static final enum c:Lio/appmetrica/analytics/impl/n;

.field public static final enum d:Lio/appmetrica/analytics/impl/n;

.field public static final synthetic e:[Lio/appmetrica/analytics/impl/n;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lio/appmetrica/analytics/impl/n;

    const-string v1, "\ufc95"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Lio/appmetrica/analytics/impl/n;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/n;->b:Lio/appmetrica/analytics/impl/n;

    new-instance v1, Lio/appmetrica/analytics/impl/n;

    const-string v2, "\ufc96"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "\ufc97"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-direct {v1, v5, v2, v4}, Lio/appmetrica/analytics/impl/n;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v1, Lio/appmetrica/analytics/impl/n;->c:Lio/appmetrica/analytics/impl/n;

    new-instance v2, Lio/appmetrica/analytics/impl/n;

    const-string v4, "\ufc98"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "\ufc99"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x2

    invoke-direct {v2, v7, v4, v6}, Lio/appmetrica/analytics/impl/n;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v2, Lio/appmetrica/analytics/impl/n;->d:Lio/appmetrica/analytics/impl/n;

    const/4 v4, 0x3

    new-array v4, v4, [Lio/appmetrica/analytics/impl/n;

    aput-object v0, v4, v3

    aput-object v1, v4, v5

    aput-object v2, v4, v7

    sput-object v4, Lio/appmetrica/analytics/impl/n;->e:[Lio/appmetrica/analytics/impl/n;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/n;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/n;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/n;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/n;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/n;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/n;->e:[Lio/appmetrica/analytics/impl/n;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/impl/n;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/n;

    return-object v0
.end method
