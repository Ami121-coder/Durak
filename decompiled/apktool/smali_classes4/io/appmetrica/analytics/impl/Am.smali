.class public final Lio/appmetrica/analytics/impl/Am;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lio/appmetrica/analytics/impl/Yl;

.field public final d:Lio/appmetrica/analytics/impl/El;

.field public final e:Lio/appmetrica/analytics/impl/gm;

.field public final f:Lio/appmetrica/analytics/impl/w4;

.field public final g:Lio/appmetrica/analytics/impl/dm;

.field public final h:Lio/appmetrica/analytics/impl/N7;

.field public final i:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

.field public final j:Lio/appmetrica/analytics/impl/A3;

.field public final k:Lio/appmetrica/analytics/impl/D3;

.field public final l:Lio/appmetrica/analytics/impl/Hl;

.field public final m:Lio/appmetrica/analytics/impl/vd;

.field public final n:Lio/appmetrica/analytics/impl/oo;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lio/appmetrica/analytics/impl/Yl;Lio/appmetrica/analytics/impl/El;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Am;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Am;->b:Ljava/lang/String;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Am;->c:Lio/appmetrica/analytics/impl/Yl;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Am;->d:Lio/appmetrica/analytics/impl/El;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object p4

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/oa;->A()Lio/appmetrica/analytics/impl/gm;

    move-result-object p4

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Am;->e:Lio/appmetrica/analytics/impl/gm;

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/gm;->b()Lio/appmetrica/analytics/impl/em;

    move-result-object p4

    new-instance v0, Lio/appmetrica/analytics/impl/w4;

    invoke-direct {v0, p2}, Lio/appmetrica/analytics/impl/w4;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->f:Lio/appmetrica/analytics/impl/w4;

    new-instance v0, Lio/appmetrica/analytics/impl/dm;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/dm;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->g:Lio/appmetrica/analytics/impl/dm;

    new-instance v0, Lio/appmetrica/analytics/impl/N7;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/N7;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->h:Lio/appmetrica/analytics/impl/N7;

    new-instance v0, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-direct {v0}, Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->i:Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->f()Lio/appmetrica/analytics/impl/A3;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->j:Lio/appmetrica/analytics/impl/A3;

    new-instance v0, Lio/appmetrica/analytics/impl/D3;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/D3;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->k:Lio/appmetrica/analytics/impl/D3;

    new-instance v0, Lio/appmetrica/analytics/impl/Hl;

    new-instance v1, Lio/appmetrica/analytics/impl/Zl;

    invoke-direct {v1, p1, p2}, Lio/appmetrica/analytics/impl/Zl;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-direct {v0, v1, p4, p3}, Lio/appmetrica/analytics/impl/Hl;-><init>(Lio/appmetrica/analytics/impl/Zl;Lio/appmetrica/analytics/impl/em;Lio/appmetrica/analytics/impl/Yl;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Am;->l:Lio/appmetrica/analytics/impl/Hl;

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/oa;->q()Lio/appmetrica/analytics/impl/vd;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Am;->m:Lio/appmetrica/analytics/impl/vd;

    new-instance p1, Lio/appmetrica/analytics/impl/oo;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/oo;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Am;->n:Lio/appmetrica/analytics/impl/oo;

    return-void
.end method
