.class public final Lio/appmetrica/analytics/impl/Ok;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Uk;

.field public final b:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Nk;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Nk;->a(Lio/appmetrica/analytics/impl/Nk;)Lio/appmetrica/analytics/impl/Uk;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Ok;->a:Lio/appmetrica/analytics/impl/Uk;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Nk;->b(Lio/appmetrica/analytics/impl/Nk;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ok;->b:Ljava/lang/Integer;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/Uk;)Lio/appmetrica/analytics/impl/Nk;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Nk;

    invoke-direct {v0, p0}, Lio/appmetrica/analytics/impl/Nk;-><init>(Lio/appmetrica/analytics/impl/Uk;)V

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ok;->b:Ljava/lang/Integer;

    return-object v0
.end method

.method public final b()Lio/appmetrica/analytics/impl/Uk;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ok;->a:Lio/appmetrica/analytics/impl/Uk;

    return-object v0
.end method
