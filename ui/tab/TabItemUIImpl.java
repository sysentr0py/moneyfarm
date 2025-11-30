package com.moneyfarm.ui.tab;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TabItemUi.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/tab/TabItemUIImpl;", "Lcom/moneyfarm/ui/tab/TabItemUi;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
final /* data */ class TabItemUIImpl implements TabItemUi {
    private final String label;

    /* renamed from: component1, reason: from getter */
    private final String getLabel() {
        return this.label;
    }

    public static /* synthetic */ TabItemUIImpl copy$default(TabItemUIImpl tabItemUIImpl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tabItemUIImpl.label;
        }
        return tabItemUIImpl.copy(str);
    }

    public final TabItemUIImpl copy(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new TabItemUIImpl(label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TabItemUIImpl) && Intrinsics.areEqual(this.label, ((TabItemUIImpl) other).label);
    }

    public int hashCode() {
        return this.label.hashCode();
    }

    public String toString() {
        return "TabItemUIImpl(label=" + this.label + ")";
    }

    public TabItemUIImpl(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
    }

    @Override // com.moneyfarm.ui.tab.TabItemUi
    public String getLabel() {
        return this.label;
    }
}
