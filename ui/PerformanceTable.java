package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentPerformanceTableEntryBinding;
import com.moneyfarm.databinding.UiComponentPerformanceTableHeaderBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceTable.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\r\u001a\u00020\u0001H\u0002J\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0014\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/PerformanceTable;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "inflateHeader", "inflateView", "entry", "Lcom/moneyfarm/ui/PerformanceTable$Entry;", "setItems", "", "items", "", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceTable extends LinearLayout {
    public static final int $stable = 8;
    private final LayoutInflater inflater;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceTable(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceTable(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceTable(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.inflater = LayoutInflater.from(context);
        setOrientation(1);
        setClipToOutline(true);
        setDividerDrawable(AppCompatResources.getDrawable(context, R.drawable.divider_light_1dp));
        setShowDividers(2);
        setBackground(AppCompatResources.getDrawable(context, R.drawable.card_slice_single));
        setForeground(AppCompatResources.getDrawable(context, R.drawable.card_foreground_border));
        addView(inflateHeader());
    }

    public /* synthetic */ PerformanceTable(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final LinearLayout inflateHeader() {
        UiComponentPerformanceTableHeaderBinding inflate = UiComponentPerformanceTableHeaderBinding.inflate(this.inflater, this, false);
        inflate.label.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16335x7ae89eb5(), new MfSParam[0]));
        inflate.value.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16334xa475272d(), new MfSParam[0]));
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    private final LinearLayout inflateView(Entry entry) {
        UiComponentPerformanceTableEntryBinding inflate = UiComponentPerformanceTableEntryBinding.inflate(this.inflater, this, false);
        inflate.label.setText(entry.getLabel());
        inflate.difference.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16333x1cd4d48(), new MfSParam(MfSParam.Key.Performance.INSTANCE, MfStringUtils.INSTANCE.formatPerformance(entry.getPerformanceDifference()))));
        inflate.performance.setText(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(entry.getPerformance()), false, 2, null));
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void setItems(List<Entry> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        removeViews(1, getChildCount() - 1);
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            addView(inflateView((Entry) it.next()));
        }
    }

    /* compiled from: PerformanceTable.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ui/PerformanceTable$Entry;", "", "label", "", "performanceDifference", "", "performance", "<init>", "(Ljava/lang/String;DD)V", "getLabel", "()Ljava/lang/String;", "getPerformanceDifference", "()D", "getPerformance", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final String label;
        private final double performance;
        private final double performanceDifference;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.label;
            }
            if ((i & 2) != 0) {
                d = entry.performanceDifference;
            }
            if ((i & 4) != 0) {
                d2 = entry.performance;
            }
            return entry.copy(str, d, d2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final double getPerformanceDifference() {
            return this.performanceDifference;
        }

        /* renamed from: component3, reason: from getter */
        public final double getPerformance() {
            return this.performance;
        }

        public final Entry copy(String label, double performanceDifference, double performance) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Entry(label, performanceDifference, performance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.label, entry.label) && Double.compare(this.performanceDifference, entry.performanceDifference) == 0 && Double.compare(this.performance, entry.performance) == 0;
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + Double.hashCode(this.performanceDifference)) * 31) + Double.hashCode(this.performance);
        }

        public String toString() {
            return "Entry(label=" + this.label + ", performanceDifference=" + this.performanceDifference + ", performance=" + this.performance + ")";
        }

        public Entry(String label, double d, double d2) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.performanceDifference = d;
            this.performance = d2;
        }

        public final String getLabel() {
            return this.label;
        }

        public final double getPerformance() {
            return this.performance;
        }

        public final double getPerformanceDifference() {
            return this.performanceDifference;
        }
    }
}
