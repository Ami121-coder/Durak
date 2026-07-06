.class public final enum Lio/appmetrica/analytics/impl/Uk;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lio/appmetrica/analytics/impl/Uk;

.field public static final enum c:Lio/appmetrica/analytics/impl/Uk;

.field public static final synthetic d:[Lio/appmetrica/analytics/impl/Uk;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lio/appmetrica/analytics/impl/Uk;

    const-string v1, "\uf9e3"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/appmetrica/analytics/impl/Uk;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/appmetrica/analytics/impl/Uk;->b:Lio/appmetrica/analytics/impl/Uk;

    new-instance v1, Lio/appmetrica/analytics/impl/Uk;

    const-string v3, "\uf9e4"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lio/appmetrica/analytics/impl/Uk;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lio/appmetrica/analytics/impl/Uk;->c:Lio/appmetrica/analytics/impl/Uk;

    const/4 v3, 0x2

    new-array v3, v3, [Lio/appmetrica/analytics/impl/Uk;

    aput-object v0, v3, v2

    aput-object v1, v3, v4

    sput-object v3, Lio/appmetrica/analytics/impl/Uk;->d:[Lio/appmetrica/analytics/impl/Uk;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lio/appmetrica/analytics/impl/Uk;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Uk;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/Uk;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/Uk;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/Uk;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Uk;->d:[Lio/appmetrica/analytics/impl/Uk;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/impl/Uk;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/Uk;

    return-object v0
.end method
