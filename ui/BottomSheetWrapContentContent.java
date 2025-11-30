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
import com.moneyfarm.databinding.UiComponentBottomSheetWrapContentContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.LottieAnimationParam;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetWrapContentContent.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0015J5\u0010\u0016\u001a\u00020\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u00072\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019\"\u00020\u001a¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0017\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020\"J\u0010\u0010$\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\"J \u0010%\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010,J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u000bJ\b\u0010/\u001a\u00020\u001dH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/moneyfarm/ui/BottomSheetWrapContentContent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBottomSheetStyle", "Lcom/moneyfarm/ui/BottomSheetWrapContentContent$Style;", "binding", "Lcom/moneyfarm/databinding/UiComponentBottomSheetWrapContentContentBinding;", "setIcon", "resId", "gravity", "(ILjava/lang/Integer;)Lcom/moneyfarm/ui/BottomSheetWrapContentContent;", "setUniconsIconWithRoundBG", "icon", "Lcom/moneyfarm/ds/IconInterface;", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/Integer;)Lcom/moneyfarm/ui/BottomSheetWrapContentContent;", "setAnimatedIcon", "circleBgRes", "customizationParams", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "(ILjava/lang/Integer;[Lcom/moneyfarm/ds/LottieAnimationParam;)Lcom/moneyfarm/ui/BottomSheetWrapContentContent;", "checkAnimatedIconTitleDivider", "", "setIconGravity", "(Ljava/lang/Integer;)V", "setHeader", "txt", "", "getHeader", "setText", "setButton", "style", "Lcom/moneyfarm/ui/ButtonSimple$Style;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setCustomContent", "view", "Landroid/view/View;", "setStyle", "bottomSheetStyle", "checkTitleTextDivider", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BottomSheetWrapContentContent extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentBottomSheetWrapContentContentBinding binding;
    private Style mBottomSheetStyle;

    /* compiled from: BottomSheetWrapContentContent.kt */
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetWrapContentContent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetWrapContentContent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetWrapContentContent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mBottomSheetStyle = Style.Info;
        UiComponentBottomSheetWrapContentContentBinding inflate = UiComponentBottomSheetWrapContentContentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ BottomSheetWrapContentContent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: BottomSheetWrapContentContent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/BottomSheetWrapContentContent$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Info", "Result", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

    public static /* synthetic */ BottomSheetWrapContentContent setIcon$default(BottomSheetWrapContentContent bottomSheetWrapContentContent, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return bottomSheetWrapContentContent.setIcon(i, num);
    }

    public final BottomSheetWrapContentContent setIcon(int resId, Integer gravity) {
        ImageView icon = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        isNotAttached.setImageResourceAndHideIfEmpty(icon, resId);
        setIconGravity(gravity);
        checkAnimatedIconTitleDivider();
        return this;
    }

    public static /* synthetic */ BottomSheetWrapContentContent setUniconsIconWithRoundBG$default(BottomSheetWrapContentContent bottomSheetWrapContentContent, IconInterface iconInterface, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return bottomSheetWrapContentContent.setUniconsIconWithRoundBG(iconInterface, num);
    }

    public final BottomSheetWrapContentContent setUniconsIconWithRoundBG(IconInterface icon, Integer gravity) {
        ImageView icon2 = this.binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon2, "icon");
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty$default(icon2, icon, 0, 0, 0, 0, 30, null);
        setIconGravity(gravity);
        checkAnimatedIconTitleDivider();
        return this;
    }

    public static /* synthetic */ BottomSheetWrapContentContent setAnimatedIcon$default(BottomSheetWrapContentContent bottomSheetWrapContentContent, int i, Integer num, LottieAnimationParam[] lottieAnimationParamArr, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return bottomSheetWrapContentContent.setAnimatedIcon(i, num, lottieAnimationParamArr);
    }

    public final BottomSheetWrapContentContent setAnimatedIcon(int resId, Integer circleBgRes, LottieAnimationParam... customizationParams) {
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

    public final BottomSheetWrapContentContent setHeader(CharSequence txt) {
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

    public final BottomSheetWrapContentContent setText(CharSequence txt) {
        MarkdownView markdownView = this.binding.markdownView;
        Intrinsics.checkNotNullExpressionValue(markdownView, "markdownView");
        DSExtensionsKt.setTextAndHideIfEmpty(markdownView, txt);
        checkTitleTextDivider();
        setStyle(this.mBottomSheetStyle);
        return this;
    }

    public final BottomSheetWrapContentContent setButton(CharSequence txt, ButtonSimple.Style style, View.OnClickListener r10) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(r10, "listener");
        Context context = this.binding.buttonsContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
        ButtonSimple.setText$default(buttonSimple, txt, false, 2, null);
        buttonSimple.setStyle(style);
        buttonSimple.setOnClickListener(r10);
        this.binding.buttonsContainer.addView(buttonSimple);
        this.binding.buttonsContainer.setVisibility(0);
        return this;
    }

    public final BottomSheetWrapContentContent setCustomContent(View view) {
        FrameLayout frameLayout = this.binding.customContentContainer;
        frameLayout.removeAllViews();
        if (view != null) {
            frameLayout.addView(view);
        }
        return this;
    }

    public final BottomSheetWrapContentContent setStyle(Style bottomSheetStyle) {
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
        ViewExtensionsKt.applyToTextViewsInTree(markdownView, new Function1() { // from class: com.moneyfarm.ui.BottomSheetWrapContentContent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit style$lambda$3;
                style$lambda$3 = BottomSheetWrapContentContent.setStyle$lambda$3(i3, i, (TextView) obj);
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
