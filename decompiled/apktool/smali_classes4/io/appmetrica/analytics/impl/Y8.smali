.class public final Lio/appmetrica/analytics/impl/Y8;
.super Lio/appmetrica/analytics/impl/Ef;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/qi;

.field public final b:Ljava/util/HashMap;

.field public final c:Lio/appmetrica/analytics/impl/r4;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;)V
    .locals 1

    invoke-direct {p0}, Lio/appmetrica/analytics/impl/Ef;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/qi;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    new-instance p1, Lio/appmetrica/analytics/impl/r4;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/r4;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Y8;->c:Lio/appmetrica/analytics/impl/r4;

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/Y8;->a()Ljava/util/HashMap;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Y8;->b:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final a(I)Lio/appmetrica/analytics/impl/X8;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/appmetrica/analytics/impl/X8;"
        }
    .end annotation

    .prologue
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/cb;->a(I)Lio/appmetrica/analytics/impl/cb;

    move-result-object p1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Y8;->c:Lio/appmetrica/analytics/impl/r4;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1, v0}, Lio/appmetrica/analytics/impl/r4;->a(Lio/appmetrica/analytics/impl/cb;Ljava/util/List;)V

    :cond_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/Y8;->b:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/pa;

    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/impl/pa;->a(Ljava/util/List;)V

    :cond_1
    new-instance p1, Lio/appmetrica/analytics/impl/W8;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/W8;-><init>(Ljava/util/List;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/cb;)Lio/appmetrica/analytics/impl/pa;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Y8;->b:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/pa;

    return-object p1
.end method

.method public final a()Ljava/util/HashMap;
    .locals 6

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->z:Lio/appmetrica/analytics/impl/cb;

    new-instance v2, Lio/appmetrica/analytics/impl/h;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/h;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->B:Lio/appmetrica/analytics/impl/cb;

    new-instance v2, Lio/appmetrica/analytics/impl/Dl;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/Dl;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->e:Lio/appmetrica/analytics/impl/cb;

    new-instance v2, Lio/appmetrica/analytics/impl/Fg;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/Fg;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lio/appmetrica/analytics/impl/jb;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/jb;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->u:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->v:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->o:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->C:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->D:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/yl;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v5, v4, Lio/appmetrica/analytics/impl/qi;->t:Lio/appmetrica/analytics/impl/Wi;

    invoke-direct {v3, v4, v5}, Lio/appmetrica/analytics/impl/yl;-><init>(Lio/appmetrica/analytics/impl/qi;Lio/appmetrica/analytics/impl/Qg;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->E:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/Mg;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/Mg;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->n:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/Qf;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/Qf;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->w:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/t6;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/t6;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->x:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/uf;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/uf;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->r:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/Un;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/Un;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->s:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/vf;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v3, v4}, Lio/appmetrica/analytics/impl/vf;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lio/appmetrica/analytics/impl/Tn;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/Tn;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->t:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->y:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->p:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/yl;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v5, v4, Lio/appmetrica/analytics/impl/qi;->e:Lio/appmetrica/analytics/impl/Lg;

    invoke-direct {v3, v4, v5}, Lio/appmetrica/analytics/impl/yl;-><init>(Lio/appmetrica/analytics/impl/qi;Lio/appmetrica/analytics/impl/Qg;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->q:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/yl;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v5, v4, Lio/appmetrica/analytics/impl/qi;->f:Lio/appmetrica/analytics/impl/Kg;

    invoke-direct {v3, v4, v5}, Lio/appmetrica/analytics/impl/yl;-><init>(Lio/appmetrica/analytics/impl/qi;Lio/appmetrica/analytics/impl/Qg;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->i:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->j:Lio/appmetrica/analytics/impl/cb;

    new-instance v3, Lio/appmetrica/analytics/impl/yl;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    iget-object v5, v4, Lio/appmetrica/analytics/impl/qi;->k:Lio/appmetrica/analytics/impl/Zn;

    invoke-direct {v3, v4, v5}, Lio/appmetrica/analytics/impl/yl;-><init>(Lio/appmetrica/analytics/impl/qi;Lio/appmetrica/analytics/impl/Qg;)V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->k:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->l:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->I:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->m:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lio/appmetrica/analytics/impl/cb;->J:Lio/appmetrica/analytics/impl/cb;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->h:Lio/appmetrica/analytics/impl/cb;

    new-instance v2, Lio/appmetrica/analytics/impl/F9;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/F9;-><init>(Lio/appmetrica/analytics/impl/qi;)V

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/cb;Lio/appmetrica/analytics/impl/pa;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/cb;",
            "Lio/appmetrica/analytics/impl/pa;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Y8;->b:Ljava/util/HashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final b()Lio/appmetrica/analytics/impl/qi;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Y8;->a:Lio/appmetrica/analytics/impl/qi;

    return-object v0
.end method
