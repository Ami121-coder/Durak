.class public Lio/appmetrica/analytics/impl/og;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Oa;

.field public final b:Lio/appmetrica/analytics/impl/jg;

.field public final c:Lio/appmetrica/analytics/impl/Ma;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Oa;Lio/appmetrica/analytics/impl/jg;Lio/appmetrica/analytics/impl/Ma;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/og;->a:Lio/appmetrica/analytics/impl/Oa;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/og;->b:Lio/appmetrica/analytics/impl/jg;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/og;->c:Lio/appmetrica/analytics/impl/Ma;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/Oa;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/og;->a:Lio/appmetrica/analytics/impl/Oa;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/mg;)V
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/og;->a:Lio/appmetrica/analytics/impl/Oa;

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Oa;->a(Lio/appmetrica/analytics/impl/mg;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/og;->b:Lio/appmetrica/analytics/impl/jg;

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/jg;->a(Lio/appmetrica/analytics/impl/mg;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/og;->c:Lio/appmetrica/analytics/impl/Ma;

    invoke-interface {p1}, Lio/appmetrica/analytics/impl/Ma;->a()V

    :cond_0
    return-void
.end method

.method public final b()Lio/appmetrica/analytics/impl/jg;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/og;->b:Lio/appmetrica/analytics/impl/jg;

    return-object v0
.end method

.method public final c()Lio/appmetrica/analytics/impl/Ma;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/og;->c:Lio/appmetrica/analytics/impl/Ma;

    return-object v0
.end method
