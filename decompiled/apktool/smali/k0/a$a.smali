.class final Lk0/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk0/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Landroid/graphics/Rect;)V
    .locals 0

    check-cast p1, Le0/w;

    invoke-virtual {p0, p1, p2}, Lk0/a$a;->b(Le0/w;Landroid/graphics/Rect;)V

    return-void
.end method

.method public b(Le0/w;Landroid/graphics/Rect;)V
    .locals 0

    invoke-virtual {p1, p2}, Le0/w;->m(Landroid/graphics/Rect;)V

    return-void
.end method
