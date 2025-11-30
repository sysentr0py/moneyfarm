package com.moneyfarm.core.utils;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Marker;

/* compiled from: ViewUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/utils/ViewUtils;", "", "<init>", "()V", "SimpleCallback", "Companion", "SpaceItemDecoration", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ViewUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ViewUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/utils/ViewUtils$SimpleCallback;", "", "onCallback", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface SimpleCallback {
        void onCallback();
    }

    /* compiled from: ViewUtils.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J%\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0002\u0010\u0017J.\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011J\u001d\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"Lcom/moneyfarm/core/utils/ViewUtils$Companion;", "", "<init>", "()V", "setOnEditorEnterListener", "", "view", "Landroid/widget/TextView;", "callback", "Lcom/moneyfarm/core/utils/ViewUtils$SimpleCallback;", "getDividerItemDecoration", "Landroidx/recyclerview/widget/DividerItemDecoration;", "context", "Landroid/content/Context;", "resId", "", "vertical", "", "setPerformance", "performance", "", "performanceTextView", "useColors", "(Ljava/lang/Double;Landroid/widget/TextView;Z)V", "setPerformanceAndPrice", "priceFormatted", "", "priceTextView", "setTextColor", "textView", "positive", "(Landroid/widget/TextView;Ljava/lang/Boolean;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setOnEditorEnterListener(TextView view, final SimpleCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (view == null) {
                return;
            }
            view.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.core.utils.ViewUtils$Companion$$ExternalSyntheticLambda0
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    boolean onEditorEnterListener$lambda$1;
                    onEditorEnterListener$lambda$1 = ViewUtils.Companion.setOnEditorEnterListener$lambda$1(ViewUtils.SimpleCallback.this, textView, i, keyEvent);
                    return onEditorEnterListener$lambda$1;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setOnEditorEnterListener$lambda$1(SimpleCallback simpleCallback, TextView textView, int i, KeyEvent keyEvent) {
            if (keyEvent != null && keyEvent.getAction() != 0) {
                Companion companion = ViewUtils.INSTANCE;
            }
            if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                return false;
            }
            simpleCallback.onCallback();
            return true;
        }

        public final DividerItemDecoration getDividerItemDecoration(Context context, int resId, boolean vertical) {
            Intrinsics.checkNotNullParameter(context, "context");
            DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(context, vertical ? 1 : 0);
            Drawable drawable = ContextCompat.getDrawable(context, resId);
            if (drawable != null) {
                dividerItemDecoration.setDrawable(drawable);
            }
            return dividerItemDecoration;
        }

        public final void setPerformance(Double performance, TextView performanceTextView, boolean useColors) {
            String str;
            Intrinsics.checkNotNullParameter(performanceTextView, "performanceTextView");
            Boolean bool = null;
            if (performance == null) {
                str = " - ";
            } else {
                String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(performance.doubleValue());
                if (Intrinsics.areEqual(performance, 0.0d)) {
                    str = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
                } else if (StringsKt.startsWith$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 2, (Object) null)) {
                    bool = false;
                    str = StringsKt.replace$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "↓ ", false, 4, (Object) null);
                } else if (StringsKt.startsWith$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
                    bool = true;
                    str = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "↑ ", false, 4, (Object) null);
                } else {
                    bool = true;
                    str = "↑ " + formatPerformance;
                }
            }
            if (useColors) {
                setTextColor(performanceTextView, bool);
            }
            performanceTextView.setText(str);
        }

        public final void setPerformanceAndPrice(double performance, String priceFormatted, TextView performanceTextView, TextView priceTextView, boolean useColors) {
            String str;
            Intrinsics.checkNotNullParameter(priceFormatted, "priceFormatted");
            Intrinsics.checkNotNullParameter(performanceTextView, "performanceTextView");
            Intrinsics.checkNotNullParameter(priceTextView, "priceTextView");
            String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(performance);
            if (performance == 0.0d) {
                if (useColors) {
                    setTextColor(performanceTextView, null);
                }
                if (useColors) {
                    setTextColor(priceTextView, null);
                }
                str = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
            } else if (StringsKt.startsWith$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 2, (Object) null)) {
                if (useColors) {
                    setTextColor(performanceTextView, false);
                }
                if (useColors) {
                    setTextColor(priceTextView, false);
                }
                str = StringsKt.replace$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "↓ ", false, 4, (Object) null);
            } else if (StringsKt.startsWith$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
                if (useColors) {
                    setTextColor(performanceTextView, true);
                }
                if (useColors) {
                    setTextColor(priceTextView, true);
                }
                str = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "↑ ", false, 4, (Object) null);
            } else {
                if (useColors) {
                    setTextColor(performanceTextView, true);
                }
                if (useColors) {
                    setTextColor(priceTextView, true);
                }
                str = "↑ " + formatPerformance;
            }
            performanceTextView.setText(String.valueOf(str));
            priceTextView.setText("(" + priceFormatted + ")");
        }

        public final void setTextColor(TextView textView, Boolean positive) {
            int i;
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (Intrinsics.areEqual((Object) positive, (Object) true)) {
                i = R.color.TextLabelPositive;
            } else {
                i = Intrinsics.areEqual((Object) positive, (Object) false) ? R.color.TextLabelNegative : R.color.TextLabelLight;
            }
            DSExtensionsKt.setTextColorRes(textView, i);
        }
    }

    /* compiled from: ViewUtils.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/core/utils/ViewUtils$SpaceItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "spaceInDP", "", Device.JsonKeys.ORIENTATION, "<init>", "(II)V", "getOrientation$annotations", "()V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", ExifInterface.TAG_ORIENTATION, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SpaceItemDecoration extends RecyclerView.ItemDecoration {
        public static final int $stable = 8;
        private final int orientation;
        private final int spaceInDP;

        private static /* synthetic */ void getOrientation$annotations() {
        }

        public SpaceItemDecoration(int i, int i2) {
            this.spaceInDP = i;
            this.orientation = i2;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ViewUtils.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/core/utils/ViewUtils$SpaceItemDecoration$Orientation;", "", "<init>", "(Ljava/lang/String;I)V", "VERTICAL", "HORIZONTAL", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Orientation {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Orientation[] $VALUES;
            public static final Orientation VERTICAL = new Orientation("VERTICAL", 0);
            public static final Orientation HORIZONTAL = new Orientation("HORIZONTAL", 1);

            private static final /* synthetic */ Orientation[] $values() {
                return new Orientation[]{VERTICAL, HORIZONTAL};
            }

            public static EnumEntries<Orientation> getEntries() {
                return $ENTRIES;
            }

            public static Orientation valueOf(String str) {
                return (Orientation) Enum.valueOf(Orientation.class, str);
            }

            public static Orientation[] values() {
                return (Orientation[]) $VALUES.clone();
            }

            private Orientation(String str, int i) {
            }

            static {
                Orientation[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = parent.getAdapter();
            if (childAdapterPosition != (adapter != null ? adapter.getGlobalSize() - 1 : -1)) {
                if (this.orientation == 1) {
                    int i = this.spaceInDP;
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    outRect.bottom = (int) isNotAttached.dpToPx(i, context);
                    return;
                }
                int i2 = this.spaceInDP;
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                outRect.right = (int) isNotAttached.dpToPx(i2, context2);
            }
        }
    }
}
