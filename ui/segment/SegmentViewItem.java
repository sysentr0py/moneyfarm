package com.moneyfarm.ui.segment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.databinding.UiComponentSegmentViewItemBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SegmentViewItem.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020$H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R*\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/moneyfarm/ui/segment/SegmentViewItem;", "Lcom/moneyfarm/ui/segment/AbsSegmentViewItem;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentSegmentViewItemBinding;", "value", "", "titleText", "getTitleText", "()Ljava/lang/CharSequence;", "setTitleText", "(Ljava/lang/CharSequence;)V", "titleMaxLines", "getTitleMaxLines", "()Ljava/lang/Integer;", "setTitleMaxLines", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "subtitleText", "getSubtitleText", "setSubtitleText", "subtitleMaxLines", "getSubtitleMaxLines", "setSubtitleMaxLines", "cardView", "Lcom/google/android/material/card/MaterialCardView;", "getCardView", "()Lcom/google/android/material/card/MaterialCardView;", "animateChangeColor", "", "toSelected", "", "duration", "", "setupPaddings", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SegmentViewItem extends AbsSegmentViewItem {
    public static final int $stable = 8;
    private UiComponentSegmentViewItemBinding binding;
    private Integer subtitleMaxLines;
    private CharSequence subtitleText;
    private Integer titleMaxLines;
    private CharSequence titleText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentViewItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentViewItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentViewItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSegmentViewItemBinding inflate = UiComponentSegmentViewItemBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        addView(inflate.getRoot());
    }

    public /* synthetic */ SegmentViewItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final CharSequence getTitleText() {
        return this.titleText;
    }

    public final void setTitleText(CharSequence charSequence) {
        this.titleText = charSequence;
        this.binding.title.setText(String.valueOf(charSequence));
        setupPaddings();
    }

    public final Integer getTitleMaxLines() {
        return this.titleMaxLines;
    }

    public final void setTitleMaxLines(Integer num) {
        this.titleMaxLines = num;
        this.binding.title.setMaxLines(num != null ? num.intValue() : 1);
    }

    public final CharSequence getSubtitleText() {
        return this.subtitleText;
    }

    public final void setSubtitleText(CharSequence charSequence) {
        this.subtitleText = charSequence;
        TextView subtitle = this.binding.subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(subtitle, charSequence);
        setupPaddings();
    }

    public final Integer getSubtitleMaxLines() {
        return this.subtitleMaxLines;
    }

    public final void setSubtitleMaxLines(Integer num) {
        this.subtitleMaxLines = num;
        this.binding.subtitle.setMaxLines(num != null ? num.intValue() : 1);
    }

    @Override // com.moneyfarm.ui.segment.AbsSegmentViewItem
    public MaterialCardView getCardView() {
        MaterialCardView uiComponentButtonSegment = this.binding.uiComponentButtonSegment;
        Intrinsics.checkNotNullExpressionValue(uiComponentButtonSegment, "uiComponentButtonSegment");
        return uiComponentButtonSegment;
    }

    @Override // com.moneyfarm.ui.segment.AbsSegmentViewItem
    public void animateChangeColor(boolean toSelected, long duration) {
        UiComponentSegmentViewItemBinding uiComponentSegmentViewItemBinding = this.binding;
        TextView title = uiComponentSegmentViewItemBinding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        animateColor(title, toSelected, duration, R.color.TextLabelRegular, R.color.AccentOnTokenSecondaryRegular);
        TextView subtitle = uiComponentSegmentViewItemBinding.subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        animateColor(subtitle, toSelected, duration, R.color.TextLabelLight, R.color.AccentOnTokenSecondaryRegular);
    }

    private final void setupPaddings() {
        int i;
        TextView title = this.binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        if (title.getVisibility() == 0) {
            TextView subtitle = this.binding.subtitle;
            Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
            if (subtitle.getVisibility() == 0) {
                i = com.moneyfarm.R.dimen.CommonMargin4;
                LinearLayout contentsWrapper = this.binding.contentsWrapper;
                Intrinsics.checkNotNullExpressionValue(contentsWrapper, "contentsWrapper");
                isNotAttached.setPaddingRes$default(contentsWrapper, null, Integer.valueOf(i), null, Integer.valueOf(i), 5, null);
            }
        }
        i = com.moneyfarm.R.dimen.CommonMargin8;
        LinearLayout contentsWrapper2 = this.binding.contentsWrapper;
        Intrinsics.checkNotNullExpressionValue(contentsWrapper2, "contentsWrapper");
        isNotAttached.setPaddingRes$default(contentsWrapper2, null, Integer.valueOf(i), null, Integer.valueOf(i), 5, null);
    }
}
