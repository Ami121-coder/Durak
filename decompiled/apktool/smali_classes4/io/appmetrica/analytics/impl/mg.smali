.class public final Lio/appmetrica/analytics/impl/mg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:J

.field public final c:J

.field public final d:Lio/appmetrica/analytics/impl/lg;


# direct methods
.method public constructor <init>(Ljava/lang/String;JJLio/appmetrica/analytics/impl/lg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    iput-wide p2, p0, Lio/appmetrica/analytics/impl/mg;->b:J

    iput-wide p4, p0, Lio/appmetrica/analytics/impl/mg;->c:J

    iput-object p6, p0, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    return-void
.end method

.method public constructor <init>([B)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/ng;->a([B)Lio/appmetrica/analytics/impl/ng;

    move-result-object p1

    iget-object v0, p1, Lio/appmetrica/analytics/impl/ng;->a:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    iget-wide v0, p1, Lio/appmetrica/analytics/impl/ng;->c:J

    iput-wide v0, p0, Lio/appmetrica/analytics/impl/mg;->b:J

    iget-wide v0, p1, Lio/appmetrica/analytics/impl/ng;->b:J

    iput-wide v0, p0, Lio/appmetrica/analytics/impl/mg;->c:J

    iget p1, p1, Lio/appmetrica/analytics/impl/ng;->d:I

    invoke-static {p1}, Lio/appmetrica/analytics/impl/mg;->a(I)Lio/appmetrica/analytics/impl/lg;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    return-void
.end method

.method public static a(I)Lio/appmetrica/analytics/impl/lg;
    .locals 1

    .prologue
    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    sget-object p0, Lio/appmetrica/analytics/impl/lg;->b:Lio/appmetrica/analytics/impl/lg;

    return-object p0

    :cond_0
    sget-object p0, Lio/appmetrica/analytics/impl/lg;->d:Lio/appmetrica/analytics/impl/lg;

    return-object p0

    :cond_1
    sget-object p0, Lio/appmetrica/analytics/impl/lg;->c:Lio/appmetrica/analytics/impl/lg;

    return-object p0
.end method


# virtual methods
.method public final a()[B
    .locals 3

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/ng;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/ng;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/ng;->a:Ljava/lang/String;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/mg;->b:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/ng;->c:J

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/mg;->c:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/ng;->b:J

    iget-object v1, p0, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_0

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    const/4 v2, 0x0

    :cond_0
    iput v2, v0, Lio/appmetrica/analytics/impl/ng;->d:I

    invoke-static {v0}, Lio/appmetrica/analytics/protobuf/nano/MessageNano;->toByteArray(Lio/appmetrica/analytics/protobuf/nano/MessageNano;)[B

    move-result-object v0

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Lio/appmetrica/analytics/impl/mg;

    if-eq v3, v2, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Lio/appmetrica/analytics/impl/mg;

    iget-wide v2, p0, Lio/appmetrica/analytics/impl/mg;->b:J

    iget-wide v4, p1, Lio/appmetrica/analytics/impl/mg;->b:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_2

    return v1

    :cond_2
    iget-wide v2, p0, Lio/appmetrica/analytics/impl/mg;->c:J

    iget-wide v4, p1, Lio/appmetrica/analytics/impl/mg;->c:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_3

    return v1

    :cond_3
    iget-object v2, p0, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    return v1

    :cond_4
    iget-object v2, p0, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    if-ne v2, p1, :cond_5

    goto :goto_0

    :cond_5
    move v0, v1

    :goto_0
    return v0

    :cond_6
    :goto_1
    return v1
.end method

.method public final hashCode()I
    .locals 6

    iget-object v0, p0, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/mg;->b:J

    const/16 v3, 0x20

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/mg;->c:J

    ushr-long v3, v1, v3

    xor-long/2addr v1, v3

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\ufc83"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc84"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/mg;->b:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "\ufc85"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/mg;->c:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "\ufc86"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
