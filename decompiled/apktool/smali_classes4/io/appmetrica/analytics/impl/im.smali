.class public final Lio/appmetrica/analytics/impl/im;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final A:Ljava/util/Map;

.field public final B:Lio/appmetrica/analytics/impl/C9;

.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/List;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/util/List;

.field public final g:Ljava/util/List;

.field public final h:Ljava/util/List;

.field public final i:Ljava/util/Map;

.field public final j:Ljava/lang/String;

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:Lio/appmetrica/analytics/impl/m4;

.field public final n:J

.field public final o:Z

.field public final p:Z

.field public final q:Ljava/lang/String;

.field public final r:Lio/appmetrica/analytics/impl/Fm;

.field public final s:Lio/appmetrica/analytics/impl/xe;

.field public final t:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

.field public final u:J

.field public final v:J

.field public final w:Z

.field public final x:Lio/appmetrica/analytics/impl/e3;

.field public final y:Lio/appmetrica/analytics/impl/n2;

.field public final z:Lio/appmetrica/analytics/impl/Bm;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/hm;)V
    .locals 3

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->a:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->a:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->b:Ljava/util/List;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->unmodifiableListCopy(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    :goto_0
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->b:Ljava/util/List;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->c:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->c:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->d:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->d:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->e:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->e:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->f:Ljava/util/List;

    if-nez v0, :cond_1

    move-object v0, v1

    goto :goto_1

    :cond_1
    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->unmodifiableListCopy(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    :goto_1
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->f:Ljava/util/List;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    if-nez v0, :cond_2

    move-object v0, v1

    goto :goto_2

    :cond_2
    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->unmodifiableListCopy(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    :goto_2
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->g:Ljava/util/List;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->h:Ljava/util/List;

    if-nez v0, :cond_3

    move-object v0, v1

    goto :goto_3

    :cond_3
    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->unmodifiableListCopy(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    :goto_3
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->h:Ljava/util/List;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->i:Ljava/util/Map;

    if-nez v0, :cond_4

    goto :goto_4

    :cond_4
    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->unmodifiableMapCopy(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    :goto_4
    iput-object v1, p0, Lio/appmetrica/analytics/impl/im;->i:Ljava/util/Map;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->j:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->j:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->k:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->k:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->m:Lio/appmetrica/analytics/impl/m4;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->n:Lio/appmetrica/analytics/impl/xe;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->s:Lio/appmetrica/analytics/impl/xe;

    iget-wide v0, p1, Lio/appmetrica/analytics/impl/hm;->o:J

    iput-wide v0, p0, Lio/appmetrica/analytics/impl/im;->n:J

    iget-boolean v0, p1, Lio/appmetrica/analytics/impl/hm;->p:Z

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/im;->o:Z

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->l:Ljava/lang/String;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->l:Ljava/lang/String;

    iget-boolean v0, p1, Lio/appmetrica/analytics/impl/hm;->q:Z

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/im;->p:Z

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->a(Lio/appmetrica/analytics/impl/hm;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->q:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->s:Lio/appmetrica/analytics/impl/Fm;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->r:Lio/appmetrica/analytics/impl/Fm;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->b(Lio/appmetrica/analytics/impl/hm;)J

    move-result-wide v0

    iput-wide v0, p0, Lio/appmetrica/analytics/impl/im;->u:J

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->c(Lio/appmetrica/analytics/impl/hm;)J

    move-result-wide v0

    iput-wide v0, p0, Lio/appmetrica/analytics/impl/im;->v:J

    iget-boolean v0, p1, Lio/appmetrica/analytics/impl/hm;->v:Z

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/im;->w:Z

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->w:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    if-nez v0, :cond_5

    new-instance v0, Lio/appmetrica/analytics/impl/vm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/vm;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget v2, v0, Lio/appmetrica/analytics/impl/vm;->w:I

    iget v0, v0, Lio/appmetrica/analytics/impl/vm;->x:I

    invoke-direct {v1, v2, v0}, Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;-><init>(II)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/im;->t:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    goto :goto_5

    :cond_5
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->t:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    :goto_5
    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->x:Lio/appmetrica/analytics/impl/e3;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->x:Lio/appmetrica/analytics/impl/e3;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/hm;->y:Lio/appmetrica/analytics/impl/n2;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->y:Lio/appmetrica/analytics/impl/n2;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->d(Lio/appmetrica/analytics/impl/hm;)Lio/appmetrica/analytics/impl/Bm;

    move-result-object v0

    if-nez v0, :cond_6

    new-instance v0, Lio/appmetrica/analytics/impl/Bm;

    sget-object v1, Lio/appmetrica/analytics/impl/J7;->b:Lio/appmetrica/analytics/impl/tm;

    iget v1, v1, Lio/appmetrica/analytics/impl/tm;->a:I

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/Bm;-><init>(I)V

    goto :goto_6

    :cond_6
    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->d(Lio/appmetrica/analytics/impl/hm;)Lio/appmetrica/analytics/impl/Bm;

    move-result-object v0

    :goto_6
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->z:Lio/appmetrica/analytics/impl/Bm;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->e(Lio/appmetrica/analytics/impl/hm;)Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_7

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v0

    goto :goto_7

    :cond_7
    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->e(Lio/appmetrica/analytics/impl/hm;)Ljava/util/Map;

    move-result-object v0

    :goto_7
    iput-object v0, p0, Lio/appmetrica/analytics/impl/im;->A:Ljava/util/Map;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/hm;->f(Lio/appmetrica/analytics/impl/hm;)Lio/appmetrica/analytics/impl/C9;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/im;->B:Lio/appmetrica/analytics/impl/C9;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/hm;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/hm;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/hm;-><init>(Lio/appmetrica/analytics/impl/m4;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->a:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->a:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->f:Ljava/util/List;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->f:Ljava/util/List;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->g:Ljava/util/List;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->g:Ljava/util/List;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->j:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->j:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->b:Ljava/util/List;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->b:Ljava/util/List;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->c:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->c:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->d:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->d:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->e:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->e:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->h:Ljava/util/List;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->h:Ljava/util/List;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->i:Ljava/util/Map;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->i:Ljava/util/Map;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->k:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->k:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->l:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->l:Ljava/lang/String;

    iget-boolean p1, p0, Lio/appmetrica/analytics/impl/im;->p:Z

    iput-boolean p1, v0, Lio/appmetrica/analytics/impl/hm;->q:Z

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/im;->n:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->o:J

    iget-boolean p1, p0, Lio/appmetrica/analytics/impl/im;->o:Z

    iput-boolean p1, v0, Lio/appmetrica/analytics/impl/hm;->p:Z

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->q:Ljava/lang/String;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->r:Ljava/lang/String;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->s:Lio/appmetrica/analytics/impl/xe;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->n:Lio/appmetrica/analytics/impl/xe;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/im;->u:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->t:J

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/im;->v:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/hm;->u:J

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->r:Lio/appmetrica/analytics/impl/Fm;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->s:Lio/appmetrica/analytics/impl/Fm;

    iget-boolean p1, p0, Lio/appmetrica/analytics/impl/im;->w:Z

    iput-boolean p1, v0, Lio/appmetrica/analytics/impl/hm;->v:Z

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->t:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->w:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->x:Lio/appmetrica/analytics/impl/e3;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->x:Lio/appmetrica/analytics/impl/e3;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->y:Lio/appmetrica/analytics/impl/n2;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->y:Lio/appmetrica/analytics/impl/n2;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->z:Lio/appmetrica/analytics/impl/Bm;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->z:Lio/appmetrica/analytics/impl/Bm;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->A:Ljava/util/Map;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->A:Ljava/util/Map;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/im;->B:Lio/appmetrica/analytics/impl/C9;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/hm;->B:Lio/appmetrica/analytics/impl/C9;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\ufbf4"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbf5"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->b:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbf6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbf7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbf8"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->e:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbf9"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbfa"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->g:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbfb"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->h:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbfc"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->i:Ljava/util/Map;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbfd"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbfe"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->k:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufbff"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc00"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->m:Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc01"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/im;->n:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "\ufc02"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lio/appmetrica/analytics/impl/im;->o:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, "\ufc03"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lio/appmetrica/analytics/impl/im;->p:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, "\ufc04"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->q:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc05"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->r:Lio/appmetrica/analytics/impl/Fm;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc06"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->s:Lio/appmetrica/analytics/impl/xe;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc07"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->t:Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc08"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/im;->u:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "\ufc09"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lio/appmetrica/analytics/impl/im;->v:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "\ufc0a"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lio/appmetrica/analytics/impl/im;->w:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, "\ufc0b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->x:Lio/appmetrica/analytics/impl/e3;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc0c"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->y:Lio/appmetrica/analytics/impl/n2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc0d"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->z:Lio/appmetrica/analytics/impl/Bm;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc0e"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->A:Ljava/util/Map;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufc0f"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/im;->B:Lio/appmetrica/analytics/impl/C9;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
