package com.moneyfarm.ui.scrollableBanner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentScrollableBannerBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollableBannerUI.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J(\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ui/scrollableBanner/ScrollableBannerUI;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;", "inflateView", "", "onViewInflated", "setBanner", "title", "", "resId", "onClick", "Landroid/view/View$OnClickListener;", "onDismiss", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScrollableBannerUI extends ConstraintLayout {
    public static final int $stable = 8;
    private UiComponentScrollableBannerBinding binding;

    private final void onViewInflated() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableBannerUI(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableBannerUI(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableBannerUI(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    private final void inflateView() {
        UiComponentScrollableBannerBinding inflate = UiComponentScrollableBannerBinding.inflate(LayoutInflater.from(getContext()), this, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        onViewInflated();
    }

    public final void setBanner(String title, int resId, View.OnClickListener onClick, View.OnClickListener onDismiss) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding = this.binding;
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding2 = null;
        if (uiComponentScrollableBannerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentScrollableBannerBinding = null;
        }
        uiComponentScrollableBannerBinding.bannerText.setText(title);
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding3 = this.binding;
        if (uiComponentScrollableBannerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentScrollableBannerBinding3 = null;
        }
        uiComponentScrollableBannerBinding3.bannerIcon.setImageResource(resId);
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding4 = this.binding;
        if (uiComponentScrollableBannerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentScrollableBannerBinding4 = null;
        }
        uiComponentScrollableBannerBinding4.getRoot().setOnClickListener(onClick);
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding5 = this.binding;
        if (uiComponentScrollableBannerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentScrollableBannerBinding5 = null;
        }
        uiComponentScrollableBannerBinding5.bannerClose.setOnClickListener(onDismiss);
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding6 = this.binding;
        if (uiComponentScrollableBannerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentScrollableBannerBinding2 = uiComponentScrollableBannerBinding6;
        }
        uiComponentScrollableBannerBinding2.getRoot().invalidate();
    }
}
