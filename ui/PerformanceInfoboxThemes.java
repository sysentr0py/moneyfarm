package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.PieChart;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.databinding.UiComponentPerformanceInfoboxThemesBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceInfobox.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/PerformanceInfoboxThemes;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPerformanceInfoboxThemesBinding;", "setupComponent", "", "themesPercentage", "", "futureValueWithInterests", "difference", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceInfoboxThemes extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentPerformanceInfoboxThemesBinding binding;

    /* compiled from: PerformanceInfobox.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceInfoboxThemes(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceInfoboxThemes(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceInfoboxThemes(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPerformanceInfoboxThemesBinding inflate = UiComponentPerformanceInfoboxThemesBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ PerformanceInfoboxThemes(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setupComponent(double themesPercentage, double futureValueWithInterests, double difference) {
        String formatAmount$default;
        this.binding.label.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17428x3fdd3bb0(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(themesPercentage))));
        this.binding.futureValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, futureValueWithInterests, false, false, (String) null, false, 28, (Object) null));
        if (difference > 0.0d) {
            int i = WhenMappings.$EnumSwitchMapping$0[Datamanager.INSTANCE.getPlatform().ordinal()];
            if (i == 1) {
                formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, difference, false, false, (String) null, false, 28, (Object) null);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                formatAmount$default = MfStringUtils.formatAmountBig$default(MfStringUtils.INSTANCE, difference, true, null, null, 12, null);
            }
            CardView cardView = this.binding.containerSurplus;
            Intrinsics.checkNotNull(cardView);
            cardView.setVisibility(0);
            MarkdownView markdownView = this.binding.markdownSurplus;
            markdownView.setTextStyle(Integer.valueOf(R.style.Footer1));
            MarkdownView.setTextColorRes$default(markdownView, Integer.valueOf(R.color.InterfaceOnFeedbackLightest), null, 2, null);
            MarkdownView.setText$default(markdownView, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17429xd413869c(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default)), null, null, 6, null);
            Intrinsics.checkNotNull(cardView);
        } else {
            CardView containerSurplus = this.binding.containerSurplus;
            Intrinsics.checkNotNullExpressionValue(containerSurplus, "containerSurplus");
            containerSurplus.setVisibility(8);
        }
        PieChart chart = this.binding.chart;
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        PerformanceInfoboxKt.setupThemePercentage(chart, themesPercentage);
    }
}
