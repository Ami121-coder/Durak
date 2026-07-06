.class public final Lio/appmetrica/analytics/impl/s6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Bf;


# static fields
.field public static final b:Lio/appmetrica/analytics/impl/r6;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Bf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/r6;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/r6;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/s6;->b:Lio/appmetrica/analytics/impl/r6;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lio/appmetrica/analytics/impl/s6;-><init>(Lio/appmetrica/analytics/impl/Bf;ILkotlin/jvm/internal/i;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Bf;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/s6;->a:Lio/appmetrica/analytics/impl/Bf;

    return-void
.end method

.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/Bf;ILkotlin/jvm/internal/i;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p1, Lio/appmetrica/analytics/impl/s6;->b:Lio/appmetrica/analytics/impl/r6;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/appmetrica/analytics/impl/r6;->a()Lio/appmetrica/analytics/impl/Bf;

    move-result-object p1

    :cond_0
    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/s6;-><init>(Lio/appmetrica/analytics/impl/Bf;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/s6;->a:Lio/appmetrica/analytics/impl/Bf;

    invoke-interface {v0}, Lio/appmetrica/analytics/impl/Bf;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final a(Ljava/lang/String;)Z
    .locals 4

    .prologue
    const-string v0, "\ufd0a"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, Lio/appmetrica/analytics/impl/s6;->a:Lio/appmetrica/analytics/impl/Bf;

    invoke-interface {v2}, Lio/appmetrica/analytics/impl/Bf;->a()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_0

    return v1

    :cond_0
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-lez v3, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x2

    const/4 v3, 0x0

    invoke-static {v2, p1, v1, v0, v3}, Lkotlin/text/g;->A(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :catchall_0
    :cond_1
    return v1
.end method

.method public final b()Z
    .locals 5

    .prologue
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/s6;->a:Lio/appmetrica/analytics/impl/Bf;

    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Bf;->a()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    return v0

    :cond_0
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    const-string v2, "\ufd0a"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {v1, v2, v0, v3, v4}, Lkotlin/text/g;->T(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_1

    const/4 v0, 0x1

    :catchall_0
    :cond_1
    return v0
.end method
