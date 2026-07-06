.class public final enum Lio/appmetrica/analytics/impl/Il;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lio/appmetrica/analytics/impl/Il;

.field public static final enum c:Lio/appmetrica/analytics/impl/Il;

.field public static final enum d:Lio/appmetrica/analytics/impl/Il;

.field public static final synthetic e:[Lio/appmetrica/analytics/impl/Il;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lio/appmetrica/analytics/impl/Il;

    const-string v1, "\uf7c7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/appmetrica/analytics/impl/Il;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/appmetrica/analytics/impl/Il;->b:Lio/appmetrica/analytics/impl/Il;

    new-instance v1, Lio/appmetrica/analytics/impl/Il;

    const-string v3, "\uf7c8"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lio/appmetrica/analytics/impl/Il;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lio/appmetrica/analytics/impl/Il;->c:Lio/appmetrica/analytics/impl/Il;

    new-instance v3, Lio/appmetrica/analytics/impl/Il;

    const-string v5, "\uf7c9"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lio/appmetrica/analytics/impl/Il;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lio/appmetrica/analytics/impl/Il;->d:Lio/appmetrica/analytics/impl/Il;

    const/4 v5, 0x3

    new-array v5, v5, [Lio/appmetrica/analytics/impl/Il;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lio/appmetrica/analytics/impl/Il;->e:[Lio/appmetrica/analytics/impl/Il;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lio/appmetrica/analytics/impl/Il;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Il;
    .locals 1

    const-class v0, Lio/appmetrica/analytics/impl/Il;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/appmetrica/analytics/impl/Il;

    return-object p0
.end method

.method public static values()[Lio/appmetrica/analytics/impl/Il;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Il;->e:[Lio/appmetrica/analytics/impl/Il;

    invoke-virtual {v0}, [Lio/appmetrica/analytics/impl/Il;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/appmetrica/analytics/impl/Il;

    return-object v0
.end method
