.class public final Ld2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/t;


# instance fields
.field private final b:J

.field private final c:Lv1/t;


# direct methods
.method public constructor <init>(JLv1/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Ld2/e;->b:J

    iput-object p3, p0, Ld2/e;->c:Lv1/t;

    return-void
.end method

.method static synthetic a(Ld2/e;)J
    .locals 2

    iget-wide v0, p0, Ld2/e;->b:J

    return-wide v0
.end method


# virtual methods
.method public d(II)Lv1/s0;
    .locals 1

    iget-object v0, p0, Ld2/e;->c:Lv1/t;

    invoke-interface {v0, p1, p2}, Lv1/t;->d(II)Lv1/s0;

    move-result-object p1

    return-object p1
.end method

.method public e(Lv1/m0;)V
    .locals 2

    iget-object v0, p0, Ld2/e;->c:Lv1/t;

    new-instance v1, Ld2/e$a;

    invoke-direct {v1, p0, p1, p1}, Ld2/e$a;-><init>(Ld2/e;Lv1/m0;Lv1/m0;)V

    invoke-interface {v0, v1}, Lv1/t;->e(Lv1/m0;)V

    return-void
.end method

.method public i()V
    .locals 1

    iget-object v0, p0, Ld2/e;->c:Lv1/t;

    invoke-interface {v0}, Lv1/t;->i()V

    return-void
.end method
