.class public final Lio/appmetrica/analytics/impl/On;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/so;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/I8;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/I8;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/I8;-><init>()V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/On;-><init>(Lio/appmetrica/analytics/impl/I8;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/I8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/On;->a:Lio/appmetrica/analytics/impl/I8;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/I8;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/On;->a:Lio/appmetrica/analytics/impl/I8;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/O8;Lio/appmetrica/analytics/impl/jh;)[B
    .locals 2

    .prologue
    const/4 p2, 0x0

    new-array v0, p2, [B

    :try_start_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/O8;->b:Ljava/lang/String;

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/io/Base64Utils;->decompressBase64GzipAsBytes(Ljava/lang/String;)[B

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/On;->a:Lio/appmetrica/analytics/impl/I8;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/O8;->o:Lio/appmetrica/analytics/impl/J8;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/I8;->a:Lio/appmetrica/analytics/impl/Ec;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/Ec;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/H8;

    invoke-interface {p1, v0}, Lio/appmetrica/analytics/impl/H8;->a([B)[B

    move-result-object p1

    if-nez p1, :cond_0

    new-array p1, p2, [B

    :cond_0
    return-object p1
.end method
