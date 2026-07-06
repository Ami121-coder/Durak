.class public final Lz3/p;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz3/p$b;
    }
.end annotation


# static fields
.field private static final s:Ljava/lang/String;

.field public static final t:Lo/a;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Landroidx/work/WorkInfo$State;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Landroidx/work/d;

.field public f:Landroidx/work/d;

.field public g:J

.field public h:J

.field public i:J

.field public j:Landroidx/work/b;

.field public k:I

.field public l:Landroidx/work/BackoffPolicy;

.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:Z

.field public r:Landroidx/work/OutOfQuotaPolicy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkSpec"

    invoke-static {v0}, Landroidx/work/k;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lz3/p;->s:Ljava/lang/String;

    new-instance v0, Lz3/p$a;

    invoke-direct {v0}, Lz3/p$a;-><init>()V

    sput-object v0, Lz3/p;->t:Lo/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Landroidx/work/WorkInfo$State;->b:Landroidx/work/WorkInfo$State;

    iput-object v0, p0, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    sget-object v0, Landroidx/work/d;->c:Landroidx/work/d;

    iput-object v0, p0, Lz3/p;->e:Landroidx/work/d;

    iput-object v0, p0, Lz3/p;->f:Landroidx/work/d;

    sget-object v0, Landroidx/work/b;->i:Landroidx/work/b;

    iput-object v0, p0, Lz3/p;->j:Landroidx/work/b;

    sget-object v0, Landroidx/work/BackoffPolicy;->b:Landroidx/work/BackoffPolicy;

    iput-object v0, p0, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    const-wide/16 v0, 0x7530

    iput-wide v0, p0, Lz3/p;->m:J

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lz3/p;->p:J

    sget-object v0, Landroidx/work/OutOfQuotaPolicy;->b:Landroidx/work/OutOfQuotaPolicy;

    iput-object v0, p0, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    iput-object p1, p0, Lz3/p;->a:Ljava/lang/String;

    iput-object p2, p0, Lz3/p;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lz3/p;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Landroidx/work/WorkInfo$State;->b:Landroidx/work/WorkInfo$State;

    iput-object v0, p0, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    sget-object v0, Landroidx/work/d;->c:Landroidx/work/d;

    iput-object v0, p0, Lz3/p;->e:Landroidx/work/d;

    iput-object v0, p0, Lz3/p;->f:Landroidx/work/d;

    sget-object v0, Landroidx/work/b;->i:Landroidx/work/b;

    iput-object v0, p0, Lz3/p;->j:Landroidx/work/b;

    sget-object v0, Landroidx/work/BackoffPolicy;->b:Landroidx/work/BackoffPolicy;

    iput-object v0, p0, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    const-wide/16 v0, 0x7530

    iput-wide v0, p0, Lz3/p;->m:J

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lz3/p;->p:J

    sget-object v0, Landroidx/work/OutOfQuotaPolicy;->b:Landroidx/work/OutOfQuotaPolicy;

    iput-object v0, p0, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    iget-object v0, p1, Lz3/p;->a:Ljava/lang/String;

    iput-object v0, p0, Lz3/p;->a:Ljava/lang/String;

    iget-object v0, p1, Lz3/p;->c:Ljava/lang/String;

    iput-object v0, p0, Lz3/p;->c:Ljava/lang/String;

    iget-object v0, p1, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    iput-object v0, p0, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    iget-object v0, p1, Lz3/p;->d:Ljava/lang/String;

    iput-object v0, p0, Lz3/p;->d:Ljava/lang/String;

    new-instance v0, Landroidx/work/d;

    iget-object v1, p1, Lz3/p;->e:Landroidx/work/d;

    invoke-direct {v0, v1}, Landroidx/work/d;-><init>(Landroidx/work/d;)V

    iput-object v0, p0, Lz3/p;->e:Landroidx/work/d;

    new-instance v0, Landroidx/work/d;

    iget-object v1, p1, Lz3/p;->f:Landroidx/work/d;

    invoke-direct {v0, v1}, Landroidx/work/d;-><init>(Landroidx/work/d;)V

    iput-object v0, p0, Lz3/p;->f:Landroidx/work/d;

    iget-wide v0, p1, Lz3/p;->g:J

    iput-wide v0, p0, Lz3/p;->g:J

    iget-wide v0, p1, Lz3/p;->h:J

    iput-wide v0, p0, Lz3/p;->h:J

    iget-wide v0, p1, Lz3/p;->i:J

    iput-wide v0, p0, Lz3/p;->i:J

    new-instance v0, Landroidx/work/b;

    iget-object v1, p1, Lz3/p;->j:Landroidx/work/b;

    invoke-direct {v0, v1}, Landroidx/work/b;-><init>(Landroidx/work/b;)V

    iput-object v0, p0, Lz3/p;->j:Landroidx/work/b;

    iget v0, p1, Lz3/p;->k:I

    iput v0, p0, Lz3/p;->k:I

    iget-object v0, p1, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    iput-object v0, p0, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    iget-wide v0, p1, Lz3/p;->m:J

    iput-wide v0, p0, Lz3/p;->m:J

    iget-wide v0, p1, Lz3/p;->n:J

    iput-wide v0, p0, Lz3/p;->n:J

    iget-wide v0, p1, Lz3/p;->o:J

    iput-wide v0, p0, Lz3/p;->o:J

    iget-wide v0, p1, Lz3/p;->p:J

    iput-wide v0, p0, Lz3/p;->p:J

    iget-boolean v0, p1, Lz3/p;->q:Z

    iput-boolean v0, p0, Lz3/p;->q:Z

    iget-object p1, p1, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    iput-object p1, p0, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    return-void
.end method


# virtual methods
.method public a()J
    .locals 11

    .prologue
    invoke-virtual {p0}, Lz3/p;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    sget-object v1, Landroidx/work/BackoffPolicy;->c:Landroidx/work/BackoffPolicy;

    if-ne v0, v1, :cond_0

    iget-wide v0, p0, Lz3/p;->m:J

    iget v2, p0, Lz3/p;->k:I

    int-to-long v2, v2

    mul-long/2addr v0, v2

    goto :goto_0

    :cond_0
    iget-wide v0, p0, Lz3/p;->m:J

    long-to-float v0, v0

    iget v1, p0, Lz3/p;->k:I

    add-int/lit8 v1, v1, -0x1

    invoke-static {v0, v1}, Ljava/lang/Math;->scalb(FI)F

    move-result v0

    float-to-long v0, v0

    :goto_0
    iget-wide v2, p0, Lz3/p;->n:J

    const-wide/32 v4, 0x112a880

    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    add-long/2addr v2, v0

    return-wide v2

    :cond_1
    invoke-virtual {p0}, Lz3/p;->d()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-wide v5, p0, Lz3/p;->n:J

    cmp-long v0, v5, v1

    if-nez v0, :cond_2

    iget-wide v7, p0, Lz3/p;->g:J

    add-long/2addr v3, v7

    goto :goto_1

    :cond_2
    move-wide v3, v5

    :goto_1
    iget-wide v7, p0, Lz3/p;->i:J

    iget-wide v9, p0, Lz3/p;->h:J

    cmp-long v0, v7, v9

    if-eqz v0, :cond_4

    cmp-long v0, v5, v1

    if-nez v0, :cond_3

    const-wide/16 v0, -0x1

    mul-long v1, v7, v0

    :cond_3
    add-long/2addr v3, v9

    add-long/2addr v3, v1

    return-wide v3

    :cond_4
    cmp-long v0, v5, v1

    if-nez v0, :cond_5

    goto :goto_2

    :cond_5
    move-wide v1, v9

    :goto_2
    add-long/2addr v3, v1

    return-wide v3

    :cond_6
    iget-wide v3, p0, Lz3/p;->n:J

    cmp-long v0, v3, v1

    if-nez v0, :cond_7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    :cond_7
    iget-wide v0, p0, Lz3/p;->g:J

    add-long/2addr v3, v0

    return-wide v3
.end method

.method public b()Z
    .locals 2

    sget-object v0, Landroidx/work/b;->i:Landroidx/work/b;

    iget-object v1, p0, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {v0, v1}, Landroidx/work/b;->equals(Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public c()Z
    .locals 2

    .prologue
    iget-object v0, p0, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    sget-object v1, Landroidx/work/WorkInfo$State;->b:Landroidx/work/WorkInfo$State;

    if-ne v0, v1, :cond_0

    iget v0, p0, Lz3/p;->k:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public d()Z
    .locals 4

    .prologue
    iget-wide v0, p0, Lz3/p;->h:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_15

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Lz3/p;

    if-eq v3, v2, :cond_1

    goto/16 :goto_2

    :cond_1
    check-cast p1, Lz3/p;

    iget-wide v2, p0, Lz3/p;->g:J

    iget-wide v4, p1, Lz3/p;->g:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_2

    return v1

    :cond_2
    iget-wide v2, p0, Lz3/p;->h:J

    iget-wide v4, p1, Lz3/p;->h:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_3

    return v1

    :cond_3
    iget-wide v2, p0, Lz3/p;->i:J

    iget-wide v4, p1, Lz3/p;->i:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_4

    return v1

    :cond_4
    iget v2, p0, Lz3/p;->k:I

    iget v3, p1, Lz3/p;->k:I

    if-eq v2, v3, :cond_5

    return v1

    :cond_5
    iget-wide v2, p0, Lz3/p;->m:J

    iget-wide v4, p1, Lz3/p;->m:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_6

    return v1

    :cond_6
    iget-wide v2, p0, Lz3/p;->n:J

    iget-wide v4, p1, Lz3/p;->n:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_7

    return v1

    :cond_7
    iget-wide v2, p0, Lz3/p;->o:J

    iget-wide v4, p1, Lz3/p;->o:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_8

    return v1

    :cond_8
    iget-wide v2, p0, Lz3/p;->p:J

    iget-wide v4, p1, Lz3/p;->p:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_9

    return v1

    :cond_9
    iget-boolean v2, p0, Lz3/p;->q:Z

    iget-boolean v3, p1, Lz3/p;->q:Z

    if-eq v2, v3, :cond_a

    return v1

    :cond_a
    iget-object v2, p0, Lz3/p;->a:Ljava/lang/String;

    iget-object v3, p1, Lz3/p;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    return v1

    :cond_b
    iget-object v2, p0, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    iget-object v3, p1, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    if-eq v2, v3, :cond_c

    return v1

    :cond_c
    iget-object v2, p0, Lz3/p;->c:Ljava/lang/String;

    iget-object v3, p1, Lz3/p;->c:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    return v1

    :cond_d
    iget-object v2, p0, Lz3/p;->d:Ljava/lang/String;

    if-eqz v2, :cond_e

    iget-object v3, p1, Lz3/p;->d:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto :goto_0

    :cond_e
    iget-object v2, p1, Lz3/p;->d:Ljava/lang/String;

    if-eqz v2, :cond_f

    :goto_0
    return v1

    :cond_f
    iget-object v2, p0, Lz3/p;->e:Landroidx/work/d;

    iget-object v3, p1, Lz3/p;->e:Landroidx/work/d;

    invoke-virtual {v2, v3}, Landroidx/work/d;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    return v1

    :cond_10
    iget-object v2, p0, Lz3/p;->f:Landroidx/work/d;

    iget-object v3, p1, Lz3/p;->f:Landroidx/work/d;

    invoke-virtual {v2, v3}, Landroidx/work/d;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    return v1

    :cond_11
    iget-object v2, p0, Lz3/p;->j:Landroidx/work/b;

    iget-object v3, p1, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {v2, v3}, Landroidx/work/b;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_12

    return v1

    :cond_12
    iget-object v2, p0, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    iget-object v3, p1, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    if-eq v2, v3, :cond_13

    return v1

    :cond_13
    iget-object v2, p0, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    iget-object p1, p1, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    if-ne v2, p1, :cond_14

    goto :goto_1

    :cond_14
    move v0, v1

    :goto_1
    return v0

    :cond_15
    :goto_2
    return v1
.end method

.method public hashCode()I
    .locals 6

    .prologue
    iget-object v0, p0, Lz3/p;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->b:Landroidx/work/WorkInfo$State;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->c:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->d:Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->e:Landroidx/work/d;

    invoke-virtual {v1}, Landroidx/work/d;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->f:Landroidx/work/d;

    invoke-virtual {v1}, Landroidx/work/d;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->g:J

    const/16 v3, 0x20

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->h:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->i:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {v1}, Landroidx/work/b;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lz3/p;->k:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->l:Landroidx/work/BackoffPolicy;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->m:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->n:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->o:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lz3/p;->p:J

    ushr-long v3, v1, v3

    xor-long/2addr v1, v3

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lz3/p;->q:Z

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lz3/p;->r:Landroidx/work/OutOfQuotaPolicy;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{WorkSpec: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lz3/p;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
