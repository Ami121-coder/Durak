.class public Lv0/r$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/r$d$a;
    }
.end annotation


# static fields
.field public static final h:Lv0/r$d;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field static final n:Ljava/lang/String;

.field static final o:Ljava/lang/String;


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:Z

.field public final f:Z

.field public final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/r$d$a;

    invoke-direct {v0}, Lv0/r$d$a;-><init>()V

    invoke-virtual {v0}, Lv0/r$d$a;->f()Lv0/r$d;

    move-result-object v0

    sput-object v0, Lv0/r$d;->h:Lv0/r$d;

    const/4 v0, 0x0

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->i:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->j:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->k:Ljava/lang/String;

    const/4 v0, 0x3

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->l:Ljava/lang/String;

    const/4 v0, 0x4

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->m:Ljava/lang/String;

    const/4 v0, 0x5

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->n:Ljava/lang/String;

    const/4 v0, 0x6

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r$d;->o:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Lv0/r$d$a;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lv0/r$d$a;->a(Lv0/r$d$a;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    iput-wide v0, p0, Lv0/r$d;->a:J

    invoke-static {p1}, Lv0/r$d$a;->b(Lv0/r$d$a;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    iput-wide v0, p0, Lv0/r$d;->c:J

    invoke-static {p1}, Lv0/r$d$a;->a(Lv0/r$d$a;)J

    move-result-wide v0

    iput-wide v0, p0, Lv0/r$d;->b:J

    invoke-static {p1}, Lv0/r$d$a;->b(Lv0/r$d$a;)J

    move-result-wide v0

    iput-wide v0, p0, Lv0/r$d;->d:J

    invoke-static {p1}, Lv0/r$d$a;->c(Lv0/r$d$a;)Z

    move-result v0

    iput-boolean v0, p0, Lv0/r$d;->e:Z

    invoke-static {p1}, Lv0/r$d$a;->d(Lv0/r$d$a;)Z

    move-result v0

    iput-boolean v0, p0, Lv0/r$d;->f:Z

    invoke-static {p1}, Lv0/r$d$a;->e(Lv0/r$d$a;)Z

    move-result p1

    iput-boolean p1, p0, Lv0/r$d;->g:Z

    return-void
.end method

.method synthetic constructor <init>(Lv0/r$d$a;Lv0/r$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/r$d;-><init>(Lv0/r$d$a;)V

    return-void
.end method


# virtual methods
.method public a()Lv0/r$d$a;
    .locals 2

    new-instance v0, Lv0/r$d$a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/r$d$a;-><init>(Lv0/r$d;Lv0/r$a;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lv0/r$d;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lv0/r$d;

    iget-wide v3, p0, Lv0/r$d;->b:J

    iget-wide v5, p1, Lv0/r$d;->b:J

    cmp-long v1, v3, v5

    if-nez v1, :cond_2

    iget-wide v3, p0, Lv0/r$d;->d:J

    iget-wide v5, p1, Lv0/r$d;->d:J

    cmp-long v1, v3, v5

    if-nez v1, :cond_2

    iget-boolean v1, p0, Lv0/r$d;->e:Z

    iget-boolean v3, p1, Lv0/r$d;->e:Z

    if-ne v1, v3, :cond_2

    iget-boolean v1, p0, Lv0/r$d;->f:Z

    iget-boolean v3, p1, Lv0/r$d;->f:Z

    if-ne v1, v3, :cond_2

    iget-boolean v1, p0, Lv0/r$d;->g:Z

    iget-boolean p1, p1, Lv0/r$d;->g:Z

    if-ne v1, p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 5

    iget-wide v0, p0, Lv0/r$d;->b:J

    const/16 v2, 0x20

    ushr-long v3, v0, v2

    xor-long/2addr v0, v3

    long-to-int v0, v0

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v3, p0, Lv0/r$d;->d:J

    ushr-long v1, v3, v2

    xor-long/2addr v1, v3

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lv0/r$d;->e:Z

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lv0/r$d;->f:Z

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lv0/r$d;->g:Z

    add-int/2addr v0, v1

    return v0
.end method
