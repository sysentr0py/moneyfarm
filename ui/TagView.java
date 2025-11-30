package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.widget.TextViewCompat;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ui/TagView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setIcon", "", "iconLeft", "Lcom/moneyfarm/ds/IconInterface;", "iconRight", "setStyle", "style", "Lcom/moneyfarm/ui/TagView$Style;", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TagView extends AppCompatTextView {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TagView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        DSExtensionsKt.setTextStyle(this, Integer.valueOf(R.style.Label3));
        int i = com.moneyfarm.R.dimen.CommonMargin2;
        int i2 = com.moneyfarm.R.dimen.CommonMargin2;
        isNotAttached.setPaddingRes(this, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin4), Integer.valueOf(i), Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin4), Integer.valueOf(i2));
        setBackgroundResource(com.moneyfarm.R.drawable.sh_badge_background);
        setCompoundDrawablePadding(getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin4));
    }

    public /* synthetic */ TagView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static /* synthetic */ void setIcon$default(TagView tagView, IconInterface iconInterface, IconInterface iconInterface2, int i, Object obj) {
        if ((i & 1) != 0) {
            iconInterface = null;
        }
        if ((i & 2) != 0) {
            iconInterface2 = null;
        }
        tagView.setIcon(iconInterface, iconInterface2);
    }

    public final void setIcon(IconInterface iconLeft, IconInterface iconRight) {
        Drawable drawable;
        Drawable drawable2;
        if (iconLeft != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = iconLeft.drawable(context, 12, 0, R.color.white);
        } else {
            drawable = null;
        }
        if (iconRight != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable2 = iconRight.drawable(context2, 12, 0, R.color.white);
        } else {
            drawable2 = null;
        }
        setCompoundDrawables(drawable, null, drawable2, null);
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(getContext().getColor(style.getBackgroundColor()), BlendModeCompat.SRC_ATOP));
        TagView tagView = this;
        DSExtensionsKt.setTextColorRes(tagView, style.getTextColor());
        TextViewCompat.setCompoundDrawableTintList(tagView, getTextColors());
    }

    /* compiled from: TagView.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u001d\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\n\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style;", "", "textColor", "", "backgroundColor", "<init>", "(II)V", "getTextColor", "()I", "getBackgroundColor", "Info", "Positive", "Negative", "Neutral", HttpHeaders.WARNING, "Esg", "Tip", "FeaturePrimary", "FeaturePrimaryInverted", "FeatureSecondary", "Lcom/moneyfarm/ui/TagView$Style$Esg;", "Lcom/moneyfarm/ui/TagView$Style$FeaturePrimary;", "Lcom/moneyfarm/ui/TagView$Style$FeaturePrimaryInverted;", "Lcom/moneyfarm/ui/TagView$Style$FeatureSecondary;", "Lcom/moneyfarm/ui/TagView$Style$Info;", "Lcom/moneyfarm/ui/TagView$Style$Negative;", "Lcom/moneyfarm/ui/TagView$Style$Neutral;", "Lcom/moneyfarm/ui/TagView$Style$Positive;", "Lcom/moneyfarm/ui/TagView$Style$Tip;", "Lcom/moneyfarm/ui/TagView$Style$Warning;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class Style {
        public static final int $stable = 0;
        private final int backgroundColor;
        private final int textColor;

        public /* synthetic */ Style(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2);
        }

        private Style(int i, int i2) {
            this.textColor = i;
            this.backgroundColor = i2;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Info;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Info extends Style {
            public static final int $stable = 0;
            public static final Info INSTANCE = new Info();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Info)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 2000031055;
            }

            public String toString() {
                return "Info";
            }

            private Info() {
                super(R.color.InterfaceFeedbackInfoStrong, R.color.InterfaceFeedbackInfoLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Positive;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Positive extends Style {
            public static final int $stable = 0;
            public static final Positive INSTANCE = new Positive();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Positive)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -908064230;
            }

            public String toString() {
                return "Positive";
            }

            private Positive() {
                super(R.color.InterfaceFeedbackPositiveStrong, R.color.InterfaceFeedbackPositiveLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Negative;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Negative extends Style {
            public static final int $stable = 0;
            public static final Negative INSTANCE = new Negative();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Negative)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -734757802;
            }

            public String toString() {
                return "Negative";
            }

            private Negative() {
                super(R.color.InterfaceFeedbackNegativeStrong, R.color.InterfaceFeedbackNegativeLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Neutral;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Neutral extends Style {
            public static final int $stable = 0;
            public static final Neutral INSTANCE = new Neutral();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Neutral)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1257134714;
            }

            public String toString() {
                return "Neutral";
            }

            private Neutral() {
                super(R.color.InterfaceNeutralStrong, R.color.InterfaceNeutralLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Warning;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Warning extends Style {
            public static final int $stable = 0;
            public static final Warning INSTANCE = new Warning();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Warning)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1977010341;
            }

            public String toString() {
                return HttpHeaders.WARNING;
            }

            private Warning() {
                super(R.color.InterfaceFeedbackWarningStrong, R.color.InterfaceFeedbackWarningLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Esg;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Esg extends Style {
            public static final int $stable = 0;
            public static final Esg INSTANCE = new Esg();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Esg)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 895797432;
            }

            public String toString() {
                return "Esg";
            }

            private Esg() {
                super(R.color.FeatureEsgStrong, R.color.FeatureEsgLight, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$Tip;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Tip extends Style {
            public static final int $stable = 0;
            public static final Tip INSTANCE = new Tip();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Tip)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 895811546;
            }

            public String toString() {
                return "Tip";
            }

            private Tip() {
                super(R.color.InterfaceFeedbackTipStrong, R.color.InterfaceFeedbackTipLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$FeaturePrimary;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class FeaturePrimary extends Style {
            public static final int $stable = 0;
            public static final FeaturePrimary INSTANCE = new FeaturePrimary();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeaturePrimary)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1384243827;
            }

            public String toString() {
                return "FeaturePrimary";
            }

            private FeaturePrimary() {
                super(R.color.FeaturePrimaryLightest, R.color.FeaturePrimaryRegular, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$FeaturePrimaryInverted;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class FeaturePrimaryInverted extends Style {
            public static final int $stable = 0;
            public static final FeaturePrimaryInverted INSTANCE = new FeaturePrimaryInverted();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeaturePrimaryInverted)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -486132830;
            }

            public String toString() {
                return "FeaturePrimaryInverted";
            }

            private FeaturePrimaryInverted() {
                super(R.color.FeaturePrimaryRegular, R.color.FeaturePrimaryLightest, null);
            }
        }

        /* compiled from: TagView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/TagView$Style$FeatureSecondary;", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class FeatureSecondary extends Style {
            public static final int $stable = 0;
            public static final FeatureSecondary INSTANCE = new FeatureSecondary();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeatureSecondary)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -2088777153;
            }

            public String toString() {
                return "FeatureSecondary";
            }

            private FeatureSecondary() {
                super(R.color.FeatureSecondaryLightest, R.color.FeatureSecondaryRegular, null);
            }
        }
    }
}
