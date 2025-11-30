package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentMiniCardActionBinding;
import com.moneyfarm.databinding.UiComponentMiniCardInfoBinding;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.TagView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MiniCard.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\n\u000bB'\b\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/ui/MiniCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "MiniCardAction", "MiniCardInfo", "Lcom/moneyfarm/ui/MiniCard$MiniCardAction;", "Lcom/moneyfarm/ui/MiniCard$MiniCardInfo;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class MiniCard extends FrameLayout {
    public static final int $stable = 8;

    private MiniCard(Context context) {
        this(context, null, 0, 6, null);
    }

    private MiniCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ MiniCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i);
    }

    public /* synthetic */ MiniCard(Context context, AttributeSet attributeSet, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet);
    }

    public /* synthetic */ MiniCard(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private MiniCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public /* synthetic */ MiniCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, null);
    }

    /* compiled from: MiniCard.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJd\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ui/MiniCard$MiniCardAction;", "Lcom/moneyfarm/ui/MiniCard;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentMiniCardActionBinding;", "setCard", "", "illustration", "badgeLabel", "", "badgeStyle", "Lcom/moneyfarm/ui/TagView$Style;", "value", Constants.ENABLE_DISABLE, "", "cardCta", "Landroid/view/View$OnClickListener;", "ctaLabel", "ctaAction", "ctaStyle", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class MiniCardAction extends MiniCard {
        public static final int $stable = 8;
        private final UiComponentMiniCardActionBinding binding;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MiniCardAction(Context context) {
            this(context, null, 0, 6, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MiniCardAction(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0, 4, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MiniCardAction(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i, null);
            Intrinsics.checkNotNullParameter(context, "context");
            UiComponentMiniCardActionBinding inflate = UiComponentMiniCardActionBinding.inflate(LayoutInflater.from(context), this, true);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
        }

        public /* synthetic */ MiniCardAction(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        }

        public static /* synthetic */ void setCard$default(MiniCardAction miniCardAction, int i, String str, TagView.Style style, String str2, boolean z, View.OnClickListener onClickListener, String str3, View.OnClickListener onClickListener2, ButtonSimple.Style style2, int i2, Object obj) {
            if ((i2 & 32) != 0) {
                onClickListener = null;
            }
            if ((i2 & 64) != 0) {
                str3 = null;
            }
            if ((i2 & 128) != 0) {
                onClickListener2 = null;
            }
            if ((i2 & 256) != 0) {
                style2 = null;
            }
            miniCardAction.setCard(i, str, style, str2, z, onClickListener, str3, onClickListener2, style2);
        }

        public final void setCard(int illustration, String badgeLabel, TagView.Style badgeStyle, String value, boolean isEnabled, View.OnClickListener cardCta, String ctaLabel, View.OnClickListener ctaAction, ButtonSimple.Style ctaStyle) {
            int i;
            Intrinsics.checkNotNullParameter(value, "value");
            this.binding.miniCardActionImage.setImageResource(illustration);
            TagView tagView = this.binding.miniCardActionBadge;
            if (badgeLabel != null) {
                tagView.setText(badgeLabel);
                if (badgeStyle != null) {
                    tagView.setStyle(badgeStyle);
                }
                i = ((Number) 0).intValue();
            } else {
                i = 4;
            }
            tagView.setVisibility(i);
            this.binding.miniCardActionTitle.setText(value);
            if (ctaAction == null || ctaLabel == null || ctaStyle == null) {
                ButtonSimple miniCardActionCta = this.binding.miniCardActionCta;
                Intrinsics.checkNotNullExpressionValue(miniCardActionCta, "miniCardActionCta");
                miniCardActionCta.setVisibility(8);
            } else {
                if (!CollectionsKt.listOf((Object[]) new ButtonSimple.Style[]{ButtonSimple.Style.PrimarySmall.INSTANCE, ButtonSimple.Style.SecondarySmall.INSTANCE}).contains(ctaStyle)) {
                    throw new IllegalArgumentException("CTA style must be one of the 'Small' variants".toString());
                }
                ButtonSimple buttonSimple = this.binding.miniCardActionCta;
                Intrinsics.checkNotNull(buttonSimple);
                buttonSimple.setVisibility(0);
                ButtonSimple.setText$default(buttonSimple, ctaLabel, false, 2, null);
                buttonSimple.setOnClickListener(ctaAction);
                buttonSimple.setStyle(ctaStyle);
                buttonSimple.setEnabled(isEnabled);
                Intrinsics.checkNotNull(buttonSimple);
            }
            if (cardCta != null) {
                CardView root = this.binding.getRoot();
                root.setOnClickListener(cardCta);
                CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) root, isEnabled, false, 4, (Object) null);
            }
        }
    }

    /* compiled from: MiniCard.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/MiniCard$MiniCardInfo;", "Lcom/moneyfarm/ui/MiniCard;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentMiniCardInfoBinding;", "setCard", "", "title", "", "illustration", "cardCta", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class MiniCardInfo extends MiniCard {
        public static final int $stable = 8;
        private final UiComponentMiniCardInfoBinding binding;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MiniCardInfo(Context context) {
            this(context, null, 0, 6, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MiniCardInfo(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0, 4, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MiniCardInfo(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i, null);
            Intrinsics.checkNotNullParameter(context, "context");
            UiComponentMiniCardInfoBinding inflate = UiComponentMiniCardInfoBinding.inflate(LayoutInflater.from(context), this, true);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
        }

        public /* synthetic */ MiniCardInfo(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        }

        public final void setCard(String title, int illustration, View.OnClickListener cardCta) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(cardCta, "cardCta");
            this.binding.getRoot().setOnClickListener(cardCta);
            this.binding.miniCardInfoTitle.setText(title);
            this.binding.miniCardInfoImage.setImageResource(illustration);
        }
    }
}
