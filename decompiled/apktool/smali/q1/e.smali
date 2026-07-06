.class public final synthetic Lq1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq1/n$i$a;


# instance fields
.field public final synthetic a:Lq1/n$e;


# direct methods
.method public synthetic constructor <init>(Lq1/n$e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq1/e;->a:Lq1/n$e;

    return-void
.end method


# virtual methods
.method public final a(ILv0/c0;[I)Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lq1/e;->a:Lq1/n$e;

    invoke-static {v0, p1, p2, p3}, Lq1/n;->p(Lq1/n$e;ILv0/c0;[I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
