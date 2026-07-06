.class public final Lio/appmetrica/analytics/impl/Fk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Uk;

.field public final b:Ljava/lang/Long;

.field public final c:Ljava/lang/Long;

.field public final d:Ljava/lang/Integer;

.field public final e:Ljava/lang/Long;

.field public final f:Ljava/lang/Boolean;

.field public final g:Ljava/lang/Long;

.field public final h:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Ek;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->a(Lio/appmetrica/analytics/impl/Ek;)Lio/appmetrica/analytics/impl/Uk;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->a:Lio/appmetrica/analytics/impl/Uk;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->b(Lio/appmetrica/analytics/impl/Ek;)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->d:Ljava/lang/Integer;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->c(Lio/appmetrica/analytics/impl/Ek;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->b:Ljava/lang/Long;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->d(Lio/appmetrica/analytics/impl/Ek;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->c:Ljava/lang/Long;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->e(Lio/appmetrica/analytics/impl/Ek;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->e:Ljava/lang/Long;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->f(Lio/appmetrica/analytics/impl/Ek;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->f:Ljava/lang/Boolean;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/Ek;->g(Lio/appmetrica/analytics/impl/Ek;)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Fk;->g:Ljava/lang/Long;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Ek;->a:Ljava/lang/Long;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Fk;->h:Ljava/lang/Long;

    return-void
.end method
