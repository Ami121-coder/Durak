.class public final Lio/appmetrica/analytics/impl/m9;
.super Lio/appmetrica/analytics/impl/Ef;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/lh;

.field public final b:Lio/appmetrica/analytics/impl/nh;

.field public final c:Lio/appmetrica/analytics/impl/Zg;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;)V
    .locals 1

    invoke-direct {p0}, Lio/appmetrica/analytics/impl/Ef;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/lh;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/lh;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/m9;->a:Lio/appmetrica/analytics/impl/lh;

    new-instance v0, Lio/appmetrica/analytics/impl/nh;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/nh;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/m9;->b:Lio/appmetrica/analytics/impl/nh;

    new-instance v0, Lio/appmetrica/analytics/impl/Zg;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/Zg;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/m9;->c:Lio/appmetrica/analytics/impl/Zg;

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

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_2

    const/4 v1, 0x3

    if-eq p1, v1, :cond_1

    const/16 v1, 0x1b

    if-eq p1, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/m9;->b:Lio/appmetrica/analytics/impl/nh;

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lio/appmetrica/analytics/impl/m9;->a:Lio/appmetrica/analytics/impl/lh;

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/m9;->c:Lio/appmetrica/analytics/impl/Zg;

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lio/appmetrica/analytics/impl/m9;->a:Lio/appmetrica/analytics/impl/lh;

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    new-instance p1, Lio/appmetrica/analytics/impl/W8;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/W8;-><init>(Ljava/util/List;)V

    return-object p1
.end method
