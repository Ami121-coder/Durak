.class public final Lio/appmetrica/analytics/impl/ga;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/me;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Rl;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Rl;-><init>()V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/ga;-><init>(Lio/appmetrica/analytics/impl/Rl;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Rl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ga;->a:Lio/appmetrica/analytics/impl/me;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/qm;)Lio/appmetrica/analytics/impl/m4;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/k4;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/k4;-><init>()V

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/qm;->d:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/k4;->d:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/qm;->c:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/k4;->c:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/qm;->b:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/k4;->b:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/qm;->a:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/k4;->a:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/qm;->e:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/k4;->e:Z

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ga;->a:Lio/appmetrica/analytics/impl/me;

    iget p1, p1, Lio/appmetrica/analytics/impl/qm;->f:I

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/me;->a(I)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/k4;->f:Ljava/lang/Boolean;

    new-instance p1, Lio/appmetrica/analytics/impl/m4;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/m4;-><init>(Lio/appmetrica/analytics/impl/k4;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/qm;
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/qm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/qm;-><init>()V

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/m4;->b:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/qm;->b:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/m4;->a:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/qm;->a:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/m4;->c:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/qm;->c:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/m4;->d:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/qm;->d:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/m4;->e:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/qm;->e:Z

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ga;->a:Lio/appmetrica/analytics/impl/me;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/m4;->f:Ljava/lang/Boolean;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/me;->a(Ljava/lang/Boolean;)I

    move-result p1

    iput p1, v0, Lio/appmetrica/analytics/impl/qm;->f:I

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/m4;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/ga;->a(Lio/appmetrica/analytics/impl/m4;)Lio/appmetrica/analytics/impl/qm;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/qm;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/ga;->a(Lio/appmetrica/analytics/impl/qm;)Lio/appmetrica/analytics/impl/m4;

    move-result-object p1

    return-object p1
.end method
