.class public final Lio/appmetrica/analytics/impl/wn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Al;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Al;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Al;-><init>()V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/wn;-><init>(Lio/appmetrica/analytics/impl/Al;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Al;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/wn;->a:Lio/appmetrica/analytics/impl/Al;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/vn;)Lio/appmetrica/analytics/impl/b6;
    .locals 5

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/b6;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/b6;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vn;->e:Ljava/lang/Integer;

    if-nez v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :goto_0
    iput v1, v0, Lio/appmetrica/analytics/impl/b6;->e:I

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vn;->d:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/b6;->d:Ljava/lang/String;

    iget v1, p1, Lio/appmetrica/analytics/impl/vn;->b:I

    iput v1, v0, Lio/appmetrica/analytics/impl/b6;->b:I

    iget-object v1, p1, Lio/appmetrica/analytics/impl/vn;->a:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/b6;->a:Ljava/lang/String;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/vn;->c:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/b6;->c:J

    iget-object v1, p0, Lio/appmetrica/analytics/impl/wn;->a:Lio/appmetrica/analytics/impl/Al;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/vn;->f:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/StackTraceElement;

    new-instance v4, Lio/appmetrica/analytics/impl/Cl;

    invoke-direct {v4, v3}, Lio/appmetrica/analytics/impl/Cl;-><init>(Ljava/lang/StackTraceElement;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Al;->a(Ljava/util/List;)[Lio/appmetrica/analytics/impl/a6;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/b6;->f:[Lio/appmetrica/analytics/impl/a6;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/b6;)Lio/appmetrica/analytics/impl/vn;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/vn;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/wn;->a(Lio/appmetrica/analytics/impl/vn;)Lio/appmetrica/analytics/impl/b6;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/b6;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
