.class public final Le1/s3;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le1/s3$a;
    }
.end annotation


# static fields
.field public static final d:Le1/s3;


# instance fields
.field public final a:Ljava/lang/String;

.field private final b:Le1/s3$a;

.field private final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    sget v0, Ly0/n0;->a:I

    const/16 v1, 0x1f

    const-string v2, ""

    if-ge v0, v1, :cond_0

    new-instance v0, Le1/s3;

    invoke-direct {v0, v2}, Le1/s3;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance v0, Le1/s3;

    sget-object v1, Le1/s3$a;->b:Le1/s3$a;

    invoke-direct {v0, v1, v2}, Le1/s3;-><init>(Le1/s3$a;Ljava/lang/String;)V

    :goto_0
    sput-object v0, Le1/s3;->d:Le1/s3;

    return-void
.end method

.method public constructor <init>(Landroid/media/metrics/LogSessionId;Ljava/lang/String;)V
    .locals 1

    new-instance v0, Le1/s3$a;

    invoke-direct {v0, p1}, Le1/s3$a;-><init>(Landroid/media/metrics/LogSessionId;)V

    invoke-direct {p0, v0, p2}, Le1/s3;-><init>(Le1/s3$a;Ljava/lang/String;)V

    return-void
.end method

.method private constructor <init>(Le1/s3$a;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le1/s3;->b:Le1/s3$a;

    iput-object p2, p0, Le1/s3;->a:Ljava/lang/String;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le1/s3;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Ly0/n0;->a:I

    const/16 v1, 0x1f

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iput-object p1, p0, Le1/s3;->a:Ljava/lang/String;

    const/4 p1, 0x0

    iput-object p1, p0, Le1/s3;->b:Le1/s3$a;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le1/s3;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Landroid/media/metrics/LogSessionId;
    .locals 1

    iget-object v0, p0, Le1/s3;->b:Le1/s3$a;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le1/s3$a;

    iget-object v0, v0, Le1/s3$a;->a:Landroid/media/metrics/LogSessionId;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Le1/s3;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Le1/s3;

    iget-object v1, p0, Le1/s3;->a:Ljava/lang/String;

    iget-object v3, p1, Le1/s3;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Le1/s3;->b:Le1/s3$a;

    iget-object v3, p1, Le1/s3;->b:Le1/s3$a;

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Le1/s3;->c:Ljava/lang/Object;

    iget-object p1, p1, Le1/s3;->c:Ljava/lang/Object;

    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 5

    iget-object v0, p0, Le1/s3;->a:Ljava/lang/String;

    iget-object v1, p0, Le1/s3;->b:Le1/s3$a;

    iget-object v2, p0, Le1/s3;->c:Ljava/lang/Object;

    const/4 v3, 0x3

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const/4 v0, 0x1

    aput-object v1, v3, v0

    const/4 v0, 0x2

    aput-object v2, v3, v0

    invoke-static {v3}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method
