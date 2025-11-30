package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentStickyCtasBinding;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickyCTAs.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\u00020\u0001:\u0003#$%B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015J \u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0010H\u0002J\b\u0010!\u001a\u00020\u0007H\u0002J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0015H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/StickyCTAs;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentStickyCtasBinding;", "counter", "buttonGlobalListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "setupComponent", "", "primaryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCta", "backgroundStyle", "Lcom/moneyfarm/ui/StickyCTAs$BackgroundStyle;", "setupSingle", "ctaModel", "button", "Lcom/moneyfarm/ui/ButtonSimple;", "style", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "setupDouble", "enableComponent", Constants.ENABLE_DISABLE, "", "removeGlobalLayoutListener", "getHalfSpace", "setBackgroundStyle", "BackgroundStyle", "StickyCtaModel", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StickyCTAs extends FrameLayout {
    public static final float DEFAULT_HORIZONTAL_WEIGHT = 1.0f;
    public static final int MARGIN_BETWEEN = 8;
    public static final int MARGIN_HORIZONTAL = 16;
    private final UiComponentStickyCtasBinding binding;
    private final ViewTreeObserver.OnGlobalLayoutListener buttonGlobalListener;
    private int counter;
    public static final int $stable = 8;

    /* compiled from: StickyCTAs.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BackgroundStyle.values().length];
            try {
                iArr[BackgroundStyle.WHITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BackgroundStyle.TRANSPARENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickyCTAs(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickyCTAs(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickyCTAs(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentStickyCtasBinding inflate = UiComponentStickyCtasBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.buttonGlobalListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.moneyfarm.ui.StickyCTAs$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                StickyCTAs.buttonGlobalListener$lambda$6(StickyCTAs.this);
            }
        };
    }

    public /* synthetic */ StickyCTAs(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StickyCTAs.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/StickyCTAs$BackgroundStyle;", "", "<init>", "(Ljava/lang/String;I)V", "WHITE", "TRANSPARENT", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class BackgroundStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BackgroundStyle[] $VALUES;
        public static final BackgroundStyle WHITE = new BackgroundStyle("WHITE", 0);
        public static final BackgroundStyle TRANSPARENT = new BackgroundStyle("TRANSPARENT", 1);

        private static final /* synthetic */ BackgroundStyle[] $values() {
            return new BackgroundStyle[]{WHITE, TRANSPARENT};
        }

        public static EnumEntries<BackgroundStyle> getEntries() {
            return $ENTRIES;
        }

        public static BackgroundStyle valueOf(String str) {
            return (BackgroundStyle) Enum.valueOf(BackgroundStyle.class, str);
        }

        public static BackgroundStyle[] values() {
            return (BackgroundStyle[]) $VALUES.clone();
        }

        private BackgroundStyle(String str, int i) {
        }

        static {
            BackgroundStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: StickyCTAs.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "", "label", "", "onTap", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getOnTap", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class StickyCtaModel {
        public static final int $stable = 8;
        private final String label;
        private final View.OnClickListener onTap;

        public static /* synthetic */ StickyCtaModel copy$default(StickyCtaModel stickyCtaModel, String str, View.OnClickListener onClickListener, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stickyCtaModel.label;
            }
            if ((i & 2) != 0) {
                onClickListener = stickyCtaModel.onTap;
            }
            return stickyCtaModel.copy(str, onClickListener);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final View.OnClickListener getOnTap() {
            return this.onTap;
        }

        public final StickyCtaModel copy(String label, View.OnClickListener onTap) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onTap, "onTap");
            return new StickyCtaModel(label, onTap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StickyCtaModel)) {
                return false;
            }
            StickyCtaModel stickyCtaModel = (StickyCtaModel) other;
            return Intrinsics.areEqual(this.label, stickyCtaModel.label) && Intrinsics.areEqual(this.onTap, stickyCtaModel.onTap);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.onTap.hashCode();
        }

        public String toString() {
            return "StickyCtaModel(label=" + this.label + ", onTap=" + this.onTap + ")";
        }

        public StickyCtaModel(String label, View.OnClickListener onTap) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(onTap, "onTap");
            this.label = label;
            this.onTap = onTap;
        }

        public final String getLabel() {
            return this.label;
        }

        public final View.OnClickListener getOnTap() {
            return this.onTap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buttonGlobalListener$lambda$6(StickyCTAs stickyCTAs) {
        if (stickyCTAs.binding.btnSecondary.isEllipsized()) {
            stickyCTAs.removeGlobalLayoutListener();
            ButtonSimple buttonSimple = stickyCTAs.binding.btnPrimary;
            Intrinsics.checkNotNull(buttonSimple);
            ButtonSimple buttonSimple2 = buttonSimple;
            ViewGroup.LayoutParams layoutParams = buttonSimple2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.topToBottom = stickyCTAs.binding.btnSecondary.getId();
            layoutParams3.topToTop = -1;
            layoutParams3.startToEnd = -1;
            layoutParams3.endToEnd = -1;
            layoutParams3.width = -1;
            buttonSimple2.setLayoutParams(layoutParams2);
            isNotAttached.setupMargins$default(buttonSimple2, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin8), null, null, 12, null);
            ButtonSimple btnSecondary = stickyCTAs.binding.btnSecondary;
            Intrinsics.checkNotNullExpressionValue(btnSecondary, "btnSecondary");
            ButtonSimple buttonSimple3 = btnSecondary;
            ViewGroup.LayoutParams layoutParams4 = buttonSimple3.getLayoutParams();
            if (layoutParams4 != null) {
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
                layoutParams5.width = -1;
                buttonSimple3.setLayoutParams(layoutParams5);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        int i = stickyCTAs.counter;
        if (i > 0) {
            stickyCTAs.removeGlobalLayoutListener();
        } else {
            stickyCTAs.counter = i + 1;
        }
        ButtonSimple buttonSimple4 = stickyCTAs.binding.btnPrimary;
        Intrinsics.checkNotNull(buttonSimple4);
        ButtonSimple buttonSimple5 = buttonSimple4;
        ViewGroup.LayoutParams layoutParams6 = buttonSimple5.getLayoutParams();
        if (layoutParams6 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
        ConstraintLayout.LayoutParams layoutParams8 = layoutParams7;
        layoutParams8.topToTop = stickyCTAs.binding.stickyCTAsRoot.getId();
        layoutParams8.startToEnd = stickyCTAs.binding.btnSecondary.getId();
        layoutParams8.endToEnd = stickyCTAs.binding.stickyCTAsRoot.getId();
        layoutParams8.topToBottom = -1;
        layoutParams8.width = Math.max(stickyCTAs.getHalfSpace(), stickyCTAs.binding.btnPrimary.getMeasuredWidth());
        layoutParams8.horizontalWeight = 1.0f;
        buttonSimple5.setLayoutParams(layoutParams7);
        isNotAttached.setupMargins$default(buttonSimple5, Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin0), null, null, 12, null);
        ButtonSimple btnSecondary2 = stickyCTAs.binding.btnSecondary;
        Intrinsics.checkNotNullExpressionValue(btnSecondary2, "btnSecondary");
        ButtonSimple buttonSimple6 = btnSecondary2;
        ViewGroup.LayoutParams layoutParams9 = buttonSimple6.getLayoutParams();
        if (layoutParams9 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
        ConstraintLayout.LayoutParams layoutParams11 = layoutParams10;
        layoutParams11.width = 0;
        layoutParams11.horizontalWeight = 1.0f;
        buttonSimple6.setLayoutParams(layoutParams10);
    }

    public static /* synthetic */ void setupComponent$default(StickyCTAs stickyCTAs, StickyCtaModel stickyCtaModel, StickyCtaModel stickyCtaModel2, BackgroundStyle backgroundStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            stickyCtaModel = null;
        }
        if ((i & 2) != 0) {
            stickyCtaModel2 = null;
        }
        if ((i & 4) != 0) {
            backgroundStyle = BackgroundStyle.WHITE;
        }
        stickyCTAs.setupComponent(stickyCtaModel, stickyCtaModel2, backgroundStyle);
    }

    public final void setupComponent(StickyCtaModel primaryCta, StickyCtaModel secondaryCta, BackgroundStyle backgroundStyle) {
        Intrinsics.checkNotNullParameter(backgroundStyle, "backgroundStyle");
        setBackgroundStyle(backgroundStyle);
        if (primaryCta != null && secondaryCta != null) {
            setupDouble(primaryCta, secondaryCta);
            return;
        }
        if (primaryCta != null) {
            ButtonSimple btnPrimary = this.binding.btnPrimary;
            Intrinsics.checkNotNullExpressionValue(btnPrimary, "btnPrimary");
            setupSingle(primaryCta, btnPrimary, ButtonSimple.Style.Primary.INSTANCE);
        } else {
            if (secondaryCta != null) {
                ButtonSimple btnSecondary = this.binding.btnSecondary;
                Intrinsics.checkNotNullExpressionValue(btnSecondary, "btnSecondary");
                setupSingle(secondaryCta, btnSecondary, ButtonSimple.Style.Secondary.INSTANCE);
                return;
            }
            setVisibility(8);
        }
    }

    private final void setupSingle(StickyCtaModel ctaModel, ButtonSimple button, ButtonSimple.Style style) {
        setVisibility(0);
        ButtonSimple.setText$default(button, ctaModel.getLabel(), false, 2, null);
        button.setOnClickListener(ctaModel.getOnTap());
        button.setStyle(style);
        button.setSingleLine(true);
        button.getLayoutParams().width = -1;
        isNotAttached.setupMargins$default(button, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin4), null, null, 12, null);
    }

    private final void setupDouble(StickyCtaModel primaryCta, StickyCtaModel secondaryCta) {
        setVisibility(0);
        this.binding.stickyCTAsRoot.measure(0, 0);
        ButtonSimple buttonSimple = this.binding.btnPrimary;
        ButtonSimple.setText$default(buttonSimple, primaryCta.getLabel(), false, 2, null);
        buttonSimple.setOnClickListener(primaryCta.getOnTap());
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        buttonSimple.setSingleLine(true);
        buttonSimple.measure(0, 0);
        ButtonSimple buttonSimple2 = this.binding.btnPrimary;
        ViewGroup.LayoutParams layoutParams = this.binding.btnPrimary.getLayoutParams();
        layoutParams.width = Math.max(getHalfSpace(), this.binding.btnPrimary.getMeasuredWidth());
        buttonSimple2.setLayoutParams(layoutParams);
        ButtonSimple buttonSimple3 = this.binding.btnSecondary;
        ButtonSimple.setText$default(buttonSimple3, secondaryCta.getLabel(), false, 2, null);
        buttonSimple3.setOnClickListener(secondaryCta.getOnTap());
        buttonSimple3.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple3.setSingleLine(true);
        ViewTreeObserver viewTreeObserver = buttonSimple3.getViewTreeObserver();
        this.counter = 0;
        viewTreeObserver.removeOnGlobalLayoutListener(this.buttonGlobalListener);
        viewTreeObserver.addOnGlobalLayoutListener(this.buttonGlobalListener);
    }

    public final void enableComponent(boolean isEnabled) {
        this.binding.btnPrimary.setEnabled(isEnabled);
        this.binding.btnSecondary.setEnabled(isEnabled);
    }

    private final void removeGlobalLayoutListener() {
        this.binding.btnSecondary.getViewTreeObserver().removeOnGlobalLayoutListener(this.buttonGlobalListener);
    }

    private final int getHalfSpace() {
        float measuredWidth = this.binding.stickyCTAsRoot.getMeasuredWidth();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return ((int) (measuredWidth - isNotAttached.dpToPx(40, context))) / 2;
    }

    private final void setBackgroundStyle(BackgroundStyle style) {
        int i = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            this.binding.getRoot().setBackgroundResource(R.drawable.border_neutral_light_background_secondary_regular);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.getRoot().setBackgroundResource(R.drawable.border_neutral_light_background_transparent);
        }
    }
}
