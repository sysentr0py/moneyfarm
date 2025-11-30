package com.moneyfarm.ui.progress;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.databinding.UiComponentCustomProgressBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ui.progress.uimodel.UIProgressRangeItem;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomProgressView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/progress/CustomProgressView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentCustomProgressBinding;", "mProgressValue", "value", "Lcom/moneyfarm/ui/progress/uimodel/UIProgressRangeItem;", "progressRangeItem", "getProgressRangeItem", "()Lcom/moneyfarm/ui/progress/uimodel/UIProgressRangeItem;", "setProgressRangeItem", "(Lcom/moneyfarm/ui/progress/uimodel/UIProgressRangeItem;)V", "progressValue", "getProgressValue", "()I", "setProgressValue", "(I)V", "updateUI", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CustomProgressView extends FrameLayout {
    public static final int $stable = 8;
    private UiComponentCustomProgressBinding binding;
    private int mProgressValue;
    private UIProgressRangeItem progressRangeItem;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomProgressView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentCustomProgressBinding inflate = UiComponentCustomProgressBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        addView(inflate.getRoot());
    }

    public /* synthetic */ CustomProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final UIProgressRangeItem getProgressRangeItem() {
        return this.progressRangeItem;
    }

    public final void setProgressRangeItem(UIProgressRangeItem uIProgressRangeItem) {
        this.progressRangeItem = uIProgressRangeItem;
        updateUI();
    }

    public final void setProgressValue(int i) {
        this.mProgressValue = i;
        updateUI();
    }

    /* renamed from: getProgressValue, reason: from getter */
    public final int getMProgressValue() {
        return this.mProgressValue;
    }

    private final void updateUI() {
        UiComponentCustomProgressBinding uiComponentCustomProgressBinding = this.binding;
        uiComponentCustomProgressBinding.rangeHeader.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        LinearLayout rangeHeader = uiComponentCustomProgressBinding.rangeHeader;
        Intrinsics.checkNotNullExpressionValue(rangeHeader, "rangeHeader");
        LinearLayout linearLayout = rangeHeader;
        UIProgressRangeItem uIProgressRangeItem = this.progressRangeItem;
        linearLayout.setVisibility(uIProgressRangeItem != null ? uIProgressRangeItem.getRangeVisibility() : false ? 0 : 8);
        UIProgressRangeItem uIProgressRangeItem2 = this.progressRangeItem;
        if (uIProgressRangeItem2 != null) {
            int minRange = uIProgressRangeItem2.getMinRange();
            int maxRange = uIProgressRangeItem2.getMaxRange();
            int scala = uIProgressRangeItem2.getScala();
            if (scala <= 0) {
                throw new IllegalArgumentException("Step must be positive, was: " + scala + FileUtils.HIDDEN_PREFIX);
            }
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(minRange, maxRange, scala);
            if (minRange <= progressionLastElement) {
                while (true) {
                    TextView textView = new TextView(uiComponentCustomProgressBinding.rangeHeader.getContext());
                    DSExtensionsKt.setTextStyle(textView, Integer.valueOf(R.style.H6));
                    if (getMProgressValue() >= minRange && getMProgressValue() < minRange + 1) {
                        DSExtensionsKt.setTextColorRes(textView, R.color.TextLabelRegular);
                    } else {
                        DSExtensionsKt.setTextColorRes(textView, R.color.TextLabelLighter);
                    }
                    textView.setLayoutParams(layoutParams);
                    textView.setGravity(17);
                    textView.setText(String.valueOf(minRange));
                    uiComponentCustomProgressBinding.rangeHeader.addView(textView);
                    if (minRange == progressionLastElement) {
                        break;
                    } else {
                        minRange += scala;
                    }
                }
            }
            uiComponentCustomProgressBinding.progressView.setColor(uIProgressRangeItem2.getColorBgDefault(), uIProgressRangeItem2.getColorProgress());
            uiComponentCustomProgressBinding.progressView.animateProgress(getMProgressValue(), uIProgressRangeItem2.getMaxRange());
            uiComponentCustomProgressBinding.leftText.setText(uIProgressRangeItem2.getLeftText());
            uiComponentCustomProgressBinding.rightText.setText(uIProgressRangeItem2.getRightText());
        }
    }
}
