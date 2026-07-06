.class public final enum Lio/appmetrica/analytics/impl/lg;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lio/appmetrica/analytics/impl/lg;

.field public static final enum c:Lio/appmetrica/analytics/impl/lg;

.field public static final enum d:Lio/appmetrica/analytics/impl/lg;

.field public static final synthetic e:[Lio/appmetrica/analytics/impl/lg;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lio/appmetrica/analytics/impl/lg;

    const-string v1, "\ufc54"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\ufc55"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Lio/appmetrica/analytics/impl/lg;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/lg;->b:Lio/appmetrica/analytics/impl/lg;

    new-instance v1, Lio/appmetrica/analytics/impl/lg;

    const-string v2, "\ufc56"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "\ufc57"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-direct {v1, v5, v2, v4}, Lio/appmetrica/analytics/impl/lg;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v1, Lio/appmetrica/analytics/impl/lg;->c:Lio/appmetrica/analytics/impl/lg;

    new-instance v2, Lio/appmetrica/analytics/impl/lg;

    const-string v4, "\ufc58"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "\ufc59"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x2

    invoke-direct {v2, v7, v4, v6}, Lio/appmetrica/analytics/impl/lg;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v2, Lio/appmetrica/analytics/impl/lg;->d:Lio/appmetrica/analytics/impl/lg;

    const/4 v4, 0x3

    new-array v4, v4, [Lio/appmetrica/analytics/impl/lg;

    aput-object v0, v4, v3

    aput-object v1, v4, v5

    aput-object v2, v4, v7

    sput-object v4, Lio/appmetrica/analytics/impl/lg;->e:[Lio/appmetrica/analytics/impl/lg;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/lg;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/lg;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/lg;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/lg;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/lg;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/lg;->e:[Lio/appmetrica/analytics/impl/lg;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/impl/lg;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/lg;

    return-object v0
.end method
