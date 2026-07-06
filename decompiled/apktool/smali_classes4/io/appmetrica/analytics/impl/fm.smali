.class public final Lio/appmetrica/analytics/impl/fm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/ye;

.field public final b:Lio/appmetrica/analytics/impl/ga;

.field public final c:Lio/appmetrica/analytics/impl/Gm;

.field public final d:Lio/appmetrica/analytics/impl/g3;

.field public final e:Lio/appmetrica/analytics/impl/o2;

.field public final f:Lio/appmetrica/analytics/impl/x6;

.field public final g:Lio/appmetrica/analytics/impl/Cm;

.field public final h:Lio/appmetrica/analytics/impl/pd;

.field public final i:Lio/appmetrica/analytics/impl/D9;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/ye;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/ye;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->a:Lio/appmetrica/analytics/impl/ye;

    new-instance v0, Lio/appmetrica/analytics/impl/ga;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/ga;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->b:Lio/appmetrica/analytics/impl/ga;

    new-instance v0, Lio/appmetrica/analytics/impl/Gm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Gm;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->c:Lio/appmetrica/analytics/impl/Gm;

    new-instance v0, Lio/appmetrica/analytics/impl/g3;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/g3;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->d:Lio/appmetrica/analytics/impl/g3;

    new-instance v0, Lio/appmetrica/analytics/impl/o2;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/o2;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->e:Lio/appmetrica/analytics/impl/o2;

    new-instance v0, Lio/appmetrica/analytics/impl/x6;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/x6;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->f:Lio/appmetrica/analytics/impl/x6;

    new-instance v0, Lio/appmetrica/analytics/impl/Cm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Cm;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->g:Lio/appmetrica/analytics/impl/Cm;

    new-instance v0, Lio/appmetrica/analytics/impl/pd;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/pd;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->h:Lio/appmetrica/analytics/impl/pd;

    new-instance v0, Lio/appmetrica/analytics/impl/D9;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/D9;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/fm;->i:Lio/appmetrica/analytics/impl/D9;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/vm;)Lio/appmetrica/analytics/impl/im;
    .locals 7

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/hm;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->b:Lio/appmetrica/analytics/impl/ga;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/vm;->i:Lio/appmetrica/analytics/impl/qm;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/ga;->a(Lio/appmetrica/analytics/impl/qm;)Lio/appmetrica/analytics/impl/m4;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/hm;-><init>(Lio/appmetrica/analytics/impl/m4;)V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->a:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->a:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->j:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->j:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->d:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->c:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->c:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->b:Ljava/util/List;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->g:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->f:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->f:Ljava/util/List;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->e:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->d:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->r:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->e:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->o:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->h:Ljava/util/List;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->k:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->k:Ljava/lang/String;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->l:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->l:Ljava/lang/String;

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/vm;->m:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/hm;->q:Z

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/vm;->b:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->o:J

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/vm;->q:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/hm;->p:Z

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/vm;->s:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->t:J

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/vm;->t:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->u:J

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->n:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->r:Ljava/lang/String;

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/vm;->u:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/hm;->v:Z

    new-instance v1, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget v2, p1, Lio/appmetrica/analytics/impl/vm;->w:I

    iget v3, p1, Lio/appmetrica/analytics/impl/vm;->x:I

    invoke-direct {v1, v2, v3}, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;-><init>(II)V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->w:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->f:Lio/appmetrica/analytics/impl/x6;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/vm;->h:[Lio/appmetrica/analytics/impl/om;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/x6;->a([Lio/appmetrica/analytics/impl/om;)Ljava/util/Map;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->i:Ljava/util/Map;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->v:Lio/appmetrica/analytics/impl/sm;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->a:Lio/appmetrica/analytics/impl/ye;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/xe;

    iget-wide v3, v1, Lio/appmetrica/analytics/impl/sm;->a:J

    iget-wide v5, v1, Lio/appmetrica/analytics/impl/sm;->b:J

    invoke-direct {v2, v3, v4, v5, v6}, Lio/appmetrica/analytics/impl/xe;-><init>(JJ)V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/hm;->n:Lio/appmetrica/analytics/impl/xe;

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->p:Lio/appmetrica/analytics/impl/um;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->c:Lio/appmetrica/analytics/impl/Gm;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/Fm;

    iget-wide v3, v1, Lio/appmetrica/analytics/impl/um;->a:J

    invoke-direct {v2, v3, v4}, Lio/appmetrica/analytics/impl/Fm;-><init>(J)V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/hm;->s:Lio/appmetrica/analytics/impl/Fm;

    :cond_1
    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->y:Lio/appmetrica/analytics/impl/nm;

    if-eqz v1, :cond_2

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->d:Lio/appmetrica/analytics/impl/g3;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/e3;

    iget-wide v3, v1, Lio/appmetrica/analytics/impl/nm;->a:J

    invoke-direct {v2, v3, v4}, Lio/appmetrica/analytics/impl/e3;-><init>(J)V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/hm;->x:Lio/appmetrica/analytics/impl/e3;

    :cond_2
    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->z:Lio/appmetrica/analytics/impl/mm;

    if-eqz v1, :cond_3

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->e:Lio/appmetrica/analytics/impl/o2;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/o2;->a(Lio/appmetrica/analytics/impl/mm;)Lio/appmetrica/analytics/impl/n2;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->y:Lio/appmetrica/analytics/impl/n2;

    :cond_3
    iget-object v1, p1, Lio/appmetrica/analytics/impl/vm;->A:Lio/appmetrica/analytics/impl/tm;

    if-eqz v1, :cond_4

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->g:Lio/appmetrica/analytics/impl/Cm;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/Bm;

    iget v1, v1, Lio/appmetrica/analytics/impl/tm;->a:I

    invoke-direct {v2, v1}, Lio/appmetrica/analytics/impl/Bm;-><init>(I)V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/hm;->z:Lio/appmetrica/analytics/impl/Bm;

    :cond_4
    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->h:Lio/appmetrica/analytics/impl/pd;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/vm;->B:[Lio/appmetrica/analytics/impl/rm;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/pd;->a([Lio/appmetrica/analytics/impl/rm;)Ljava/util/Map;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->A:Ljava/util/Map;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/vm;->C:Lio/appmetrica/analytics/impl/pm;

    if-eqz p1, :cond_5

    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->i:Lio/appmetrica/analytics/impl/D9;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/C9;

    iget-wide v2, p1, Lio/appmetrica/analytics/impl/pm;->a:J

    invoke-direct {v1, v2, v3}, Lio/appmetrica/analytics/impl/C9;-><init>(J)V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/hm;->B:Lio/appmetrica/analytics/impl/C9;

    :cond_5
    new-instance p1, Lio/appmetrica/analytics/impl/im;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/im;-><init>(Lio/appmetrica/analytics/impl/hm;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/im;)Lio/appmetrica/analytics/impl/vm;
    .locals 5

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/vm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/vm;-><init>()V

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/im;->u:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/vm;->s:J

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/im;->v:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/vm;->t:J

    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->a:Ljava/lang/String;

    if-eqz v1, :cond_0

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->a:Ljava/lang/String;

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->f:Ljava/util/List;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->f:[Ljava/lang/String;

    :cond_1
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->g:Ljava/util/List;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->g:[Ljava/lang/String;

    :cond_2
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->b:Ljava/util/List;

    if-eqz v1, :cond_3

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->c:[Ljava/lang/String;

    :cond_3
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->h:Ljava/util/List;

    if-eqz v1, :cond_4

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->o:[Ljava/lang/String;

    :cond_4
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->i:Ljava/util/Map;

    if-eqz v1, :cond_5

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->f:Lio/appmetrica/analytics/impl/x6;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/x6;->a(Ljava/util/Map;)[Lio/appmetrica/analytics/impl/om;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->h:[Lio/appmetrica/analytics/impl/om;

    :cond_5
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->s:Lio/appmetrica/analytics/impl/xe;

    if-eqz v1, :cond_6

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->a:Lio/appmetrica/analytics/impl/ye;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/ye;->a(Lio/appmetrica/analytics/impl/xe;)Lio/appmetrica/analytics/impl/sm;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->v:Lio/appmetrica/analytics/impl/sm;

    :cond_6
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->j:Ljava/lang/String;

    if-eqz v1, :cond_7

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->j:Ljava/lang/String;

    :cond_7
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->c:Ljava/lang/String;

    if-eqz v1, :cond_8

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->d:Ljava/lang/String;

    :cond_8
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->d:Ljava/lang/String;

    if-eqz v1, :cond_9

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->e:Ljava/lang/String;

    :cond_9
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->e:Ljava/lang/String;

    if-eqz v1, :cond_a

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->r:Ljava/lang/String;

    :cond_a
    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->b:Lio/appmetrica/analytics/impl/ga;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/ga;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/qm;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->i:Lio/appmetrica/analytics/impl/qm;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->k:Ljava/lang/String;

    if-eqz v1, :cond_b

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->k:Ljava/lang/String;

    :cond_b
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->l:Ljava/lang/String;

    if-eqz v1, :cond_c

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->l:Ljava/lang/String;

    :cond_c
    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/im;->p:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/vm;->m:Z

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/im;->n:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/vm;->b:J

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/im;->o:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/vm;->q:Z

    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->t:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget v2, v1, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;->maxIntervalSeconds:I

    iput v2, v0, Lio/appmetrica/analytics/impl/vm;->w:I

    iget v1, v1, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;->exponentialMultiplier:I

    iput v1, v0, Lio/appmetrica/analytics/impl/vm;->x:I

    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->q:Ljava/lang/String;

    if-eqz v1, :cond_d

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->n:Ljava/lang/String;

    :cond_d
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->r:Lio/appmetrica/analytics/impl/Fm;

    if-eqz v1, :cond_e

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->c:Lio/appmetrica/analytics/impl/Gm;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/um;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/um;-><init>()V

    iget-wide v3, v1, Lio/appmetrica/analytics/impl/Fm;->a:J

    iput-wide v3, v2, Lio/appmetrica/analytics/impl/um;->a:J

    iput-object v2, v0, Lio/appmetrica/analytics/impl/vm;->p:Lio/appmetrica/analytics/impl/um;

    :cond_e
    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/im;->w:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/vm;->u:Z

    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->x:Lio/appmetrica/analytics/impl/e3;

    if-eqz v1, :cond_f

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->d:Lio/appmetrica/analytics/impl/g3;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lio/appmetrica/analytics/impl/nm;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/nm;-><init>()V

    iget-wide v3, v1, Lio/appmetrica/analytics/impl/e3;->a:J

    iput-wide v3, v2, Lio/appmetrica/analytics/impl/nm;->a:J

    iput-object v2, v0, Lio/appmetrica/analytics/impl/vm;->y:Lio/appmetrica/analytics/impl/nm;

    :cond_f
    iget-object v1, p1, Lio/appmetrica/analytics/impl/im;->y:Lio/appmetrica/analytics/impl/n2;

    if-eqz v1, :cond_10

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fm;->e:Lio/appmetrica/analytics/impl/o2;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/o2;->a(Lio/appmetrica/analytics/impl/n2;)Lio/appmetrica/analytics/impl/mm;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->z:Lio/appmetrica/analytics/impl/mm;

    :cond_10
    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->g:Lio/appmetrica/analytics/impl/Cm;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/im;->z:Lio/appmetrica/analytics/impl/Bm;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Cm;->a(Lio/appmetrica/analytics/impl/Bm;)Lio/appmetrica/analytics/impl/tm;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->A:Lio/appmetrica/analytics/impl/tm;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->h:Lio/appmetrica/analytics/impl/pd;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/im;->A:Ljava/util/Map;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/pd;->a(Ljava/util/Map;)[Lio/appmetrica/analytics/impl/rm;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/vm;->B:[Lio/appmetrica/analytics/impl/rm;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/fm;->i:Lio/appmetrica/analytics/impl/D9;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/im;->B:Lio/appmetrica/analytics/impl/C9;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/D9;->a(Lio/appmetrica/analytics/impl/C9;)Lio/appmetrica/analytics/impl/pm;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/vm;->C:Lio/appmetrica/analytics/impl/pm;

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/im;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/fm;->a(Lio/appmetrica/analytics/impl/im;)Lio/appmetrica/analytics/impl/vm;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/vm;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/fm;->a(Lio/appmetrica/analytics/impl/vm;)Lio/appmetrica/analytics/impl/im;

    move-result-object p1

    return-object p1
.end method
