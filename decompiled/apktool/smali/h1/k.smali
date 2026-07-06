.class public abstract Lh1/k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/k$d;,
        Lh1/k$c;,
        Lh1/k$b;,
        Lh1/k$a;,
        Lh1/k$e;
    }
.end annotation


# instance fields
.field final a:Lh1/i;

.field final b:J

.field final c:J


# direct methods
.method public constructor <init>(Lh1/i;JJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/k;->a:Lh1/i;

    iput-wide p2, p0, Lh1/k;->b:J

    iput-wide p4, p0, Lh1/k;->c:J

    return-void
.end method


# virtual methods
.method public a(Lh1/j;)Lh1/i;
    .locals 0

    iget-object p1, p0, Lh1/k;->a:Lh1/i;

    return-object p1
.end method

.method public b()J
    .locals 6

    iget-wide v0, p0, Lh1/k;->c:J

    const-wide/32 v2, 0xf4240

    iget-wide v4, p0, Lh1/k;->b:J

    invoke-static/range {v0 .. v5}, Ly0/n0;->S0(JJJ)J

    move-result-wide v0

    return-wide v0
.end method
