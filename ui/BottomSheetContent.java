package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.databinding.UiComponentBottomSheetContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.utils.ViewExtensionsKt;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetContent.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00019B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0017J5\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\n2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b\"\u00020\u001c¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0017\u0010 \u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010$J\u0006\u0010%\u001a\u00020$J\u0010\u0010&\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010$J1\u0010'\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010(\u001a\u00020)2\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020,¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020/J'\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020,¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u00002\u0006\u00101\u001a\u0002052\u0006\u0010+\u001a\u00020,J\u000e\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\rJ\b\u00108\u001a\u00020\u001fH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/moneyfarm/ui/BottomSheetContent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBottomSheetStyle", "Lcom/moneyfarm/ui/BottomSheetContent$Style;", "binding", "Lcom/moneyfarm/databinding/UiComponentBottomSheetContentBinding;", "setIcon", "resId", "gravity", "(ILjava/lang/Integer;)Lcom/moneyfarm/ui/BottomSheetContent;", "setUniconsIconWithRoundBG", "icon", "Lcom/moneyfarm/ds/IconInterface;", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Integer;)Lcom/moneyfarm/ui/BottomSheetContent;", "setAnimatedIcon", "circleBgRes", "customizationParams", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "(ILjava/lang/Integer;[Lcom/moneyfarm/ds/LottieAnimationParam;)Lcom/moneyfarm/ui/BottomSheetContent;", "checkAnimatedIconTitleDivider", "", "setIconGravity", "(Ljava/lang/Integer;)V", "setHeader", "txt", "", "getHeader", "setText", "setButton", "style", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "customMarginBottom", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "(Ljava/lang/CharSequence;Lcom/moneyfarm/ui/ButtonSimple$Style;Ljava/lang/Integer;Landroid/view/View$OnClickListener;)Lcom/moneyfarm/ui/BottomSheetContent;", "getButtonContainer", "Landroid/widget/LinearLayout;", "setSelectionDetailedRadioView", "view", "Lcom/moneyfarm/ui/SelectionDetailedRadioView;", "(Lcom/moneyfarm/ui/SelectionDetailedRadioView;Ljava/lang/Integer;Landroid/view/View$OnClickListener;)Lcom/moneyfarm/ui/BottomSheetContent;", "setLinkView", "Lcom/moneyfarm/ds/components/LinkSimple;", "setStyle", "bottomSheetStyle", "checkTitleTextDivider", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BottomSheetContent extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentBottomSheetContentBinding binding;
    private Style mBottomSheetStyle;

    /* compiled from: BottomSheetContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.Info.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.Result.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetContent(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBottomSheetStyle = Style.Info;
        UiComponentBottomSheetContentBinding inflate = UiComponentBottomSheetContentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetContent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBottomSheetStyle = Style.Info;
        UiComponentBottomSheetContentBinding inflate = UiComponentBottomSheetContentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetContent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBottomSheetStyle = Style.Info;
        UiComponentBottomSheetContentBinding inflate = UiComponentBottomSheetContentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* compiled from: BottomSheetContent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/BottomSheetContent$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Info", "Result", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style extends Enum<Style> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style Info = new Style("Info", 0);
        public static final Style Result = new Style("Result", 1);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Info, Result};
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

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Style(String str, int i) {
            super(str, i);
        }
    }

    public static /* synthetic */ BottomSheetContent setIcon$default(BottomSheetContent bottomSheetContent, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return bottomSheetContent.setIcon(i, num);
    }

    public final BottomSheetContent setIcon(int resId, Integer gravity) {
        ImageView icon = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        isNotAttached.setImageResourceAndHideIfEmpty(icon, resId);
        setIconGravity(gravity);
        checkAnimatedIconTitleDivider();
        return this;
    }

    public static /* synthetic */ BottomSheetContent setUniconsIconWithRoundBG$default(BottomSheetContent bottomSheetContent, IconInterface iconInterface, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return bottomSheetContent.setUniconsIconWithRoundBG(iconInterface, num);
    }

    public final BottomSheetContent setUniconsIconWithRoundBG(IconInterface icon, Integer gravity) {
        ImageView icon2 = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon2, "icon");
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty$default(icon2, icon, 0, 0, 0, 0, 30, null);
        setIconGravity(gravity);
        checkAnimatedIconTitleDivider();
        return this;
    }

    public static /* synthetic */ BottomSheetContent setAnimatedIcon$default(BottomSheetContent bottomSheetContent, int i, Integer num, LottieAnimationParam[] lottieAnimationParamArr, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return bottomSheetContent.setAnimatedIcon(i, num, lottieAnimationParamArr);
    }

    public final BottomSheetContent setAnimatedIcon(int resId, Integer circleBgRes, LottieAnimationParam... customizationParams) {
        Intrinsics.checkNotNullParameter(customizationParams, "customizationParams");
        LottieAnimationView animatedIcon = this.binding.animatedIcon;
        Intrinsics.checkNotNullExpressionValue(animatedIcon, "animatedIcon");
        DSExtensionsKt.setAnimationResourceAndHideIfEmpty(animatedIcon, resId);
        int i = 0;
        if (!(customizationParams.length == 0)) {
            LottieAnimationView animatedIcon2 = this.binding.animatedIcon;
            Intrinsics.checkNotNullExpressionValue(animatedIcon2, "animatedIcon");
            DSExtensionsKt.setAnimationCustomization(animatedIcon2, (LottieAnimationParam[]) Arrays.copyOf(customizationParams, customizationParams.length));
        }
        ImageView imageView = this.binding.animatedIconCircle;
        if (circleBgRes != null) {
            ImageView imageView2 = this.binding.animatedIconCircle;
            Context context = this.binding.animatedIconCircle.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView2.setColorFilter(DSExtensionsKt.tokenToColor(context, circleBgRes.intValue()));
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        checkAnimatedIconTitleDivider();
        return this;
    }

    private final void checkAnimatedIconTitleDivider() {
        this.binding.dividerAnimatedIconTitle.setVisibility((this.binding.header.getVisibility() == 0 && this.binding.animatedIcon.getVisibility() == 0) ? 0 : 8);
    }

    private final void setIconGravity(Integer gravity) {
        if (gravity != null) {
            ViewGroup.LayoutParams layoutParams = this.binding.icon.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = gravity.intValue();
                this.binding.icon.setLayoutParams(layoutParams2);
            }
        }
    }

    public final BottomSheetContent setHeader(CharSequence txt) {
        TextView header = this.binding.header;
        Intrinsics.checkNotNullExpressionValue(header, "header");
        DSExtensionsKt.setTextAndHideIfEmpty(header, txt);
        checkTitleTextDivider();
        return this;
    }

    public final CharSequence getHeader() {
        CharSequence text = this.binding.header.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final BottomSheetContent setText(CharSequence txt) {
        MarkdownView markdownView = this.binding.markdownView;
        Intrinsics.checkNotNullExpressionValue(markdownView, "markdownView");
        DSExtensionsKt.setTextAndHideIfEmpty(markdownView, txt);
        checkTitleTextDivider();
        setStyle(this.mBottomSheetStyle);
        return this;
    }

    public static /* synthetic */ BottomSheetContent setButton$default(BottomSheetContent bottomSheetContent, CharSequence charSequence, ButtonSimple.Style style, Integer num, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        return bottomSheetContent.setButton(charSequence, style, num, onClickListener);
    }

    public final BottomSheetContent setButton(CharSequence txt, ButtonSimple.Style style, Integer customMarginBottom, View.OnClickListener r11) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(r11, "listener");
        Context context = this.binding.buttonsContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
        ButtonSimple.setText$default(buttonSimple, txt, false, 2, null);
        buttonSimple.setStyle(style);
        buttonSimple.setOnClickListener(r11);
        this.binding.buttonsContainer.addView(buttonSimple);
        this.binding.buttonsContainer.setVisibility(0);
        if (customMarginBottom != null) {
            customMarginBottom.intValue();
            LinearLayout buttonsContainer = this.binding.buttonsContainer;
            Intrinsics.checkNotNullExpressionValue(buttonsContainer, "buttonsContainer");
            isNotAttached.setupMargins$default(buttonsContainer, null, null, null, customMarginBottom, 7, null);
        }
        return this;
    }

    public final LinearLayout getButtonContainer() {
        LinearLayout buttonsContainer = this.binding.buttonsContainer;
        Intrinsics.checkNotNullExpressionValue(buttonsContainer, "buttonsContainer");
        return buttonsContainer;
    }

    public static /* synthetic */ BottomSheetContent setSelectionDetailedRadioView$default(BottomSheetContent bottomSheetContent, SelectionDetailedRadioView selectionDetailedRadioView, Integer num, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return bottomSheetContent.setSelectionDetailedRadioView(selectionDetailedRadioView, num, onClickListener);
    }

    public final BottomSheetContent setSelectionDetailedRadioView(SelectionDetailedRadioView view, Integer customMarginBottom, View.OnClickListener r10) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(r10, "listener");
        view.setOnClickListener(r10);
        this.binding.buttonsContainer.addView(view);
        this.binding.buttonsContainer.setVisibility(0);
        if (customMarginBottom != null) {
            customMarginBottom.intValue();
            LinearLayout buttonsContainer = this.binding.buttonsContainer;
            Intrinsics.checkNotNullExpressionValue(buttonsContainer, "buttonsContainer");
            isNotAttached.setupMargins$default(buttonsContainer, null, null, null, customMarginBottom, 7, null);
        }
        return this;
    }

    public final BottomSheetContent setLinkView(LinkSimple view, View.OnClickListener r3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(r3, "listener");
        view.setOnClickListener(r3);
        this.binding.buttonsContainer.addView(view);
        this.binding.buttonsContainer.setVisibility(0);
        return this;
    }

    public final BottomSheetContent setStyle(Style bottomSheetStyle) {
        final int i;
        Intrinsics.checkNotNullParameter(bottomSheetStyle, "bottomSheetStyle");
        this.mBottomSheetStyle = bottomSheetStyle;
        int i2 = WhenMappings.$EnumSwitchMapping$0[bottomSheetStyle.ordinal()];
        final int i3 = 1;
        if (i2 == 1) {
            i = R.color.TextLabelRegular;
            i3 = GravityCompat.START;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.color.TextLabelLight;
        }
        setIconGravity(Integer.valueOf(i3));
        this.binding.header.setGravity(i3);
        MarkdownView markdownView = this.binding.markdownView;
        Intrinsics.checkNotNullExpressionValue(markdownView, "markdownView");
        ViewExtensionsKt.applyToTextViewsInTree(markdownView, new Function1() { // from class: com.moneyfarm.ui.BottomSheetContent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit style$lambda$3;
                style$lambda$3 = BottomSheetContent.setStyle$lambda$3(i3, i, (TextView) obj);
                return style$lambda$3;
            }
        });
        return this;
    }

    public static final Unit setStyle$lambda$3(int i, int i2, TextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setGravity(i);
        DSExtensionsKt.setTextColorRes(it, i2);
        return Unit.INSTANCE;
    }

    private final void checkTitleTextDivider() {
        this.binding.dividerTitleText.setVisibility((this.binding.header.getVisibility() == 0 && this.binding.markdownView.getVisibility() == 0) ? 0 : 8);
    }
}
