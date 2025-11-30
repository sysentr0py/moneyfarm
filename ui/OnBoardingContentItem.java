package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentOnboardingContentItemBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnBoardingContentItem.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\f\u001a\u00020\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0003J<\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/OnBoardingContentItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentOnboardingContentItemBinding;", "getBullet", "Landroid/view/View;", "getForegroundColor", "Landroid/graphics/drawable/Drawable;", "setContent", "", "style", "Lcom/moneyfarm/ui/OnBoardingContentItem$Style;", "bulletTxt", "", "titleTxt", "subtitleTxt", "onClick", "Lkotlin/Function0;", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class OnBoardingContentItem extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentOnboardingContentItemBinding binding;

    /* compiled from: OnBoardingContentItem.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnBoardingContentItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnBoardingContentItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBoardingContentItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentOnboardingContentItemBinding inflate = UiComponentOnboardingContentItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ OnBoardingContentItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: OnBoardingContentItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0089\u0001\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0003\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/moneyfarm/ui/OnBoardingContentItem$Style;", "", "bulletTextStyle", "", "bulletTextColorRes", "bulletBGRes", "contentBGRes", "titleTextStyle", "titleTextColorRes", "subtitleTextStyle", "subtitleTextColorRes", "paddingHorizontalRes", "paddingVerticalRes", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconColorRes", "iconSizeDp", "<init>", "(Ljava/lang/String;IIIIIIIIIIILcom/moneyfarm/ds/IconInterface;II)V", "getBulletTextStyle", "()I", "getBulletTextColorRes", "getBulletBGRes", "getContentBGRes", "getTitleTextStyle", "getTitleTextColorRes", "getSubtitleTextStyle", "getSubtitleTextColorRes", "getPaddingHorizontalRes", "getPaddingVerticalRes", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getIconColorRes", "getIconSizeDp", "Done", "Active", "Inactive", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        private final int bulletBGRes;
        private final int bulletTextColorRes;
        private final int bulletTextStyle;
        private final int contentBGRes;
        private final IconInterface icon;
        private final int iconColorRes;
        private final int iconSizeDp;
        private final int paddingHorizontalRes;
        private final int paddingVerticalRes;
        private final int subtitleTextColorRes;
        private final int subtitleTextStyle;
        private final int titleTextColorRes;
        private final int titleTextStyle;
        public static final Style Done = new Style("Done", 0, R.style.Label2, R.color.AccentOnTokenSecondaryRegular, com.moneyfarm.R.drawable.onboarding_bullet_done, 0, R.style.Label2, R.color.TextLabelRegular, R.style.Label3, 0, com.moneyfarm.R.dimen.CommonMargin0, com.moneyfarm.R.dimen.CommonMargin0, null, R.color.AccentTokenSecondaryRegular, Unicons.Common.Check.getSize(), 128, null);
        public static final Style Active = new Style("Active", 1, R.style.Label2, R.color.AccentOnTokenSecondaryRegular, com.moneyfarm.R.drawable.onboarding_bullet_active, 0, R.style.Label2, R.color.TextLabelRegular, R.style.Label3, 0, com.moneyfarm.R.dimen.CommonMargin0, com.moneyfarm.R.dimen.CommonMargin0, null, R.color.AccentTokenSecondaryRegular, Unicons.Common.AngleRight.getSize(), 128, null);
        public static final Style Inactive = new Style("Inactive", 2, R.style.Label2, R.color.AccentOnTokenSecondaryRegular, com.moneyfarm.R.drawable.onboarding_bullet_inactive, 0, R.style.Label2, R.color.TextLabelLighter, R.style.Label3, 0, com.moneyfarm.R.dimen.CommonMargin0, com.moneyfarm.R.dimen.CommonMargin0, null, R.color.InterfaceNeutralStrong, Unicons.Common.InfoCircle.getSize(), 128, null);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Done, Active, Inactive};
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        private Style(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, IconInterface iconInterface, int i12, int i13) {
            this.bulletTextStyle = i2;
            this.bulletTextColorRes = i3;
            this.bulletBGRes = i4;
            this.contentBGRes = i5;
            this.titleTextStyle = i6;
            this.titleTextColorRes = i7;
            this.subtitleTextStyle = i8;
            this.subtitleTextColorRes = i9;
            this.paddingHorizontalRes = i10;
            this.paddingVerticalRes = i11;
            this.icon = iconInterface;
            this.iconColorRes = i12;
            this.iconSizeDp = i13;
        }

        /* synthetic */ Style(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, IconInterface iconInterface, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, i4, i5, i6, i7, i8, (i14 & 128) != 0 ? i7 : i9, i10, i11, iconInterface, i12, i13);
        }

        public final int getBulletTextStyle() {
            return this.bulletTextStyle;
        }

        public final int getBulletTextColorRes() {
            return this.bulletTextColorRes;
        }

        public final int getBulletBGRes() {
            return this.bulletBGRes;
        }

        public final int getContentBGRes() {
            return this.contentBGRes;
        }

        public final int getTitleTextStyle() {
            return this.titleTextStyle;
        }

        public final int getTitleTextColorRes() {
            return this.titleTextColorRes;
        }

        public final int getSubtitleTextStyle() {
            return this.subtitleTextStyle;
        }

        public final int getSubtitleTextColorRes() {
            return this.subtitleTextColorRes;
        }

        public final int getPaddingHorizontalRes() {
            return this.paddingHorizontalRes;
        }

        public final int getPaddingVerticalRes() {
            return this.paddingVerticalRes;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final int getIconColorRes() {
            return this.iconColorRes;
        }

        public final int getIconSizeDp() {
            return this.iconSizeDp;
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final View getBullet() {
        TextView onboardingItemBullet = this.binding.onboardingItemBullet;
        Intrinsics.checkNotNullExpressionValue(onboardingItemBullet, "onboardingItemBullet");
        return onboardingItemBullet;
    }

    private final Drawable getForegroundColor() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        return getContext().getDrawable(typedValue.resourceId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setContent$default(OnBoardingContentItem onBoardingContentItem, Style style, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            charSequence3 = null;
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        onBoardingContentItem.setContent(style, charSequence, charSequence2, charSequence3, function0);
    }

    public final void setContent(Style style, CharSequence bulletTxt, CharSequence titleTxt, CharSequence subtitleTxt, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(bulletTxt, "bulletTxt");
        Intrinsics.checkNotNullParameter(titleTxt, "titleTxt");
        TextView textView = this.binding.onboardingItemBullet;
        Intrinsics.checkNotNull(textView);
        DSExtensionsKt.setTextStyle(textView, Integer.valueOf(style.getBulletTextStyle()));
        DSExtensionsKt.setTextColorRes(textView, style.getBulletTextColorRes());
        textView.setBackgroundResource(style.getBulletBGRes());
        if (WhenMappings.$EnumSwitchMapping$0[style.ordinal()] != 1) {
            textView.setText(bulletTxt);
        } else {
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("tick-02");
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setForeground(icon.withRoundBG(context, 12, 32, style.getBulletTextColorRes(), android.R.color.transparent));
        }
        CardView cardView = this.binding.onboardingItemContentCard;
        if (onClick != null) {
            cardView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.OnBoardingContentItem$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
            cardView.setClickable(true);
            cardView.setForeground(getForegroundColor());
        } else {
            cardView.setOnClickListener(null);
            cardView.setClickable(false);
            cardView.setForeground(null);
            cardView.setCardBackgroundColor(0);
        }
        ConstraintLayout constraintLayout = this.binding.onboardingItemContent;
        constraintLayout.setBackgroundResource(style.getContentBGRes());
        Intrinsics.checkNotNull(constraintLayout);
        isNotAttached.setPaddingRes(constraintLayout, Integer.valueOf(style.getPaddingHorizontalRes()), Integer.valueOf(style.getPaddingVerticalRes()), Integer.valueOf(style.getPaddingHorizontalRes()), Integer.valueOf(style.getPaddingVerticalRes()));
        TextView textView2 = this.binding.onboardingItemTitle;
        Intrinsics.checkNotNull(textView2);
        DSExtensionsKt.setTextStyle(textView2, Integer.valueOf(style.getTitleTextStyle()));
        DSExtensionsKt.setTextColorRes(textView2, style.getTitleTextColorRes());
        textView2.setText(titleTxt);
        TextView textView3 = this.binding.onboardingItemSubtitle;
        Intrinsics.checkNotNull(textView3);
        DSExtensionsKt.setTextAndHideIfEmpty(textView3, subtitleTxt);
        DSExtensionsKt.setTextStyle(textView3, Integer.valueOf(style.getSubtitleTextStyle()));
        DSExtensionsKt.setTextColorRes(textView3, style.getSubtitleTextColorRes());
        ImageView onboardingItemIcon = this.binding.onboardingItemIcon;
        Intrinsics.checkNotNullExpressionValue(onboardingItemIcon, "onboardingItemIcon");
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(onboardingItemIcon, style.getIcon(), style.getIconSizeDp(), 0, style.getIconColorRes());
    }
}
