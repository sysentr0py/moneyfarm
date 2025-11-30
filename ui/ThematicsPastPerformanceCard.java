package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.UiComponentThematicsPastPerformanceCardBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsPastPerformanceCard.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/ThematicsPastPerformanceCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentThematicsPastPerformanceCardBinding;", "setupComponent", "", "cardTitle", "", "returnPercentage", "", "msciReturnLabel", "riskPercentage", "msciRiskLabel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsPastPerformanceCard extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentThematicsPastPerformanceCardBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThematicsPastPerformanceCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThematicsPastPerformanceCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsPastPerformanceCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentThematicsPastPerformanceCardBinding inflate = UiComponentThematicsPastPerformanceCardBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.textViewLabel1.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17456getThematicsPastPerformancesPerformanceJxLJQgU(), new MfSParam[0]));
        inflate.textViewLabel2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17463getThematicsPastPerformancesRiskJxLJQgU(), new MfSParam[0]));
    }

    public /* synthetic */ ThematicsPastPerformanceCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setupComponent(String cardTitle, double returnPercentage, String msciReturnLabel, double riskPercentage, String msciRiskLabel) {
        Intrinsics.checkNotNullParameter(cardTitle, "cardTitle");
        Intrinsics.checkNotNullParameter(msciReturnLabel, "msciReturnLabel");
        Intrinsics.checkNotNullParameter(msciRiskLabel, "msciRiskLabel");
        this.binding.textViewTitle.setText(cardTitle);
        ViewUtils.Companion companion = ViewUtils.INSTANCE;
        Double valueOf = Double.valueOf(returnPercentage);
        TextView textViewValue1 = this.binding.textViewValue1;
        Intrinsics.checkNotNullExpressionValue(textViewValue1, "textViewValue1");
        companion.setPerformance(valueOf, textViewValue1, true);
        this.binding.textViewHint1.setText(msciReturnLabel);
        this.binding.textViewValue2.setText(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(riskPercentage), false, 2, null));
        this.binding.textViewHint2.setText(msciRiskLabel);
    }
}
