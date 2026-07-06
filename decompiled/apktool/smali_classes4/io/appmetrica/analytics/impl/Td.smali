.class public final enum Lio/appmetrica/analytics/impl/Td;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lio/appmetrica/analytics/impl/Td;

.field public static final enum b:Lio/appmetrica/analytics/impl/Td;

.field public static final synthetic c:[Lio/appmetrica/analytics/impl/Td;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lio/appmetrica/analytics/impl/Td;

    const-string v1, "\uf9a9"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/Td;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lio/appmetrica/analytics/impl/Td;->a:Lio/appmetrica/analytics/impl/Td;

    new-instance v1, Lio/appmetrica/analytics/impl/Td;

    const-string v3, "\uf9aa"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lio/appmetrica/analytics/impl/Td;-><init>(Ljava/lang/String;I)V

    new-instance v3, Lio/appmetrica/analytics/impl/Td;

    const-string v5, "\uf9ab"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lio/appmetrica/analytics/impl/Td;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lio/appmetrica/analytics/impl/Td;->b:Lio/appmetrica/analytics/impl/Td;

    new-instance v5, Lio/appmetrica/analytics/impl/Td;

    const-string v7, "\uf9ac"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lio/appmetrica/analytics/impl/Td;-><init>(Ljava/lang/String;I)V

    const/4 v7, 0x4

    new-array v7, v7, [Lio/appmetrica/analytics/impl/Td;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lio/appmetrica/analytics/impl/Td;->c:[Lio/appmetrica/analytics/impl/Td;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Td;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/Td;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/Td;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/Td;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Td;->c:[Lio/appmetrica/analytics/impl/Td;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/Td;

    return-object v0
.end method
