.class public final enum Lio/appmetrica/analytics/impl/Rm;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lio/appmetrica/analytics/impl/Rm;

.field public static final synthetic b:[Lio/appmetrica/analytics/impl/Rm;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lio/appmetrica/analytics/impl/Rm;

    const-string v1, "\uf961"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Rm;-><init>(Ljava/lang/String;I)V

    new-instance v1, Lio/appmetrica/analytics/impl/Rm;

    const-string v3, "\uf962"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lio/appmetrica/analytics/impl/Rm;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lio/appmetrica/analytics/impl/Rm;->a:Lio/appmetrica/analytics/impl/Rm;

    new-instance v3, Lio/appmetrica/analytics/impl/Rm;

    const-string v5, "\uf963"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lio/appmetrica/analytics/impl/Rm;-><init>(Ljava/lang/String;I)V

    const/4 v5, 0x3

    new-array v5, v5, [Lio/appmetrica/analytics/impl/Rm;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lio/appmetrica/analytics/impl/Rm;->b:[Lio/appmetrica/analytics/impl/Rm;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Rm;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/Rm;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/Rm;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/Rm;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Rm;->b:[Lio/appmetrica/analytics/impl/Rm;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/impl/Rm;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/Rm;

    return-object v0
.end method
