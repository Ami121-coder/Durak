.class public final enum Lio/appmetrica/analytics/impl/T7;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lio/appmetrica/analytics/impl/T7;

.field public static final enum c:Lio/appmetrica/analytics/impl/T7;

.field public static final enum d:Lio/appmetrica/analytics/impl/T7;

.field public static final enum e:Lio/appmetrica/analytics/impl/T7;

.field public static final synthetic f:[Lio/appmetrica/analytics/impl/T7;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lio/appmetrica/analytics/impl/T7;

    const/4 v1, 0x0

    const-string v2, "\uf9a4"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2, v2}, Lio/appmetrica/analytics/impl/T7;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lio/appmetrica/analytics/impl/T7;->b:Lio/appmetrica/analytics/impl/T7;

    new-instance v2, Lio/appmetrica/analytics/impl/T7;

    const/4 v3, 0x1

    const-string v4, "\uf9a5"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4, v4}, Lio/appmetrica/analytics/impl/T7;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v2, Lio/appmetrica/analytics/impl/T7;->c:Lio/appmetrica/analytics/impl/T7;

    new-instance v4, Lio/appmetrica/analytics/impl/T7;

    const/4 v5, 0x2

    const-string v6, "\uf9a6"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v6, v6}, Lio/appmetrica/analytics/impl/T7;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v4, Lio/appmetrica/analytics/impl/T7;->d:Lio/appmetrica/analytics/impl/T7;

    new-instance v6, Lio/appmetrica/analytics/impl/T7;

    const/4 v7, 0x3

    const-string v8, "\uf9a7"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v6, v7, v8, v8}, Lio/appmetrica/analytics/impl/T7;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    sput-object v6, Lio/appmetrica/analytics/impl/T7;->e:Lio/appmetrica/analytics/impl/T7;

    const/4 v8, 0x4

    new-array v8, v8, [Lio/appmetrica/analytics/impl/T7;

    aput-object v0, v8, v1

    aput-object v2, v8, v3

    aput-object v4, v8, v5

    aput-object v6, v8, v7

    sput-object v8, Lio/appmetrica/analytics/impl/T7;->f:[Lio/appmetrica/analytics/impl/T7;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/T7;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/T7;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/T7;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/T7;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/T7;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/T7;->f:[Lio/appmetrica/analytics/impl/T7;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/T7;

    return-object v0
.end method
