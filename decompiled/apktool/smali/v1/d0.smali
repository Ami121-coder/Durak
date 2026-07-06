.class public abstract Lv1/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/m0;


# instance fields
.field private final a:Lv1/m0;


# direct methods
.method public constructor <init>(Lv1/m0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv1/d0;->a:Lv1/m0;

    return-void
.end method


# virtual methods
.method public d(J)Lv1/m0$a;
    .locals 1

    iget-object v0, p0, Lv1/d0;->a:Lv1/m0;

    invoke-interface {v0, p1, p2}, Lv1/m0;->d(J)Lv1/m0$a;

    move-result-object p1

    return-object p1
.end method

.method public h()Z
    .locals 1

    iget-object v0, p0, Lv1/d0;->a:Lv1/m0;

    invoke-interface {v0}, Lv1/m0;->h()Z

    move-result v0

    return v0
.end method

.method public k()J
    .locals 2

    iget-object v0, p0, Lv1/d0;->a:Lv1/m0;

    invoke-interface {v0}, Lv1/m0;->k()J

    move-result-wide v0

    return-wide v0
.end method
