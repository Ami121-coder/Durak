package e0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class x {
    private final Object a;

    /* loaded from: classes.dex */
    static class a extends AccessibilityNodeProvider {
        final x a;

        a(x xVar) {
            this.a = xVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
            w b2 = this.a.b(i4);
            if (b2 == null) {
                return null;
            }
            return b2.J0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i4) {
            List c2 = this.a.c(str, i4);
            if (c2 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c2.size();
            for (int i5 = 0; i5 < size; i5++) {
                arrayList.add(((w) c2.get(i5)).J0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i4) {
            w d3 = this.a.d(i4);
            if (d3 == null) {
                return null;
            }
            return d3.J0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i4, int i5, Bundle bundle) {
            return this.a.f(i4, i5, bundle);
        }
    }

    /* loaded from: classes.dex */
    static class b extends a {
        b(x xVar) {
            super(xVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.a.a(i4, w.K0(accessibilityNodeInfo), str, bundle);
        }
    }

    public x() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.a = new b(this);
        } else {
            this.a = new a(this);
        }
    }

    public x(Object obj) {
        this.a = obj;
    }

    public void a(int i4, w wVar, String str, Bundle bundle) {
    }

    public w b(int i4) {
        return null;
    }

    public List c(String str, int i4) {
        return null;
    }

    public w d(int i4) {
        return null;
    }

    public Object e() {
        return this.a;
    }

    public boolean f(int i4, int i5, Bundle bundle) {
        return false;
    }
}
