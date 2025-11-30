package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentButtonSimpleBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonSimple.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002)*B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ;\u0010\u0010\u001a\u00020\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u000fJ2\u0010\u001b\u001a\u00020\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u000fJ\u0006\u0010&\u001a\u00020\u000fJ\u000e\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBackground", "Landroid/graphics/drawable/Drawable;", "binding", "Lcom/moneyfarm/databinding/UiComponentButtonSimpleBinding;", "elevate", "", "setMarginRes", "", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setText", "txt", "", "hideIfEmpty", "setIcon", "iconLeft", "Lcom/moneyfarm/ds/IconInterface;", "iconRight", "iconSizeDp", "iconPaddingDp", "setStyle", "style", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "setSingleLine", "singleLine", "isEllipsized", "setMinWidthDp", "minWidthDp", "Style", "ButtonSize", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ButtonSimple extends CardView {
    public static final int $stable = 8;
    private final UiComponentButtonSimpleBinding binding;
    private final Drawable mBackground;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ButtonSimple(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ButtonSimple(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonSimple(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable background = getBackground();
        Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
        this.mBackground = background;
        UiComponentButtonSimpleBinding inflate = UiComponentButtonSimpleBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setRadius(getResources().getDimension(R.dimen.CardCornerRadius));
        elevate(false);
        setStyle(Style.Primary.INSTANCE);
    }

    public /* synthetic */ ButtonSimple(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: ButtonSimple.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$Style;", "Ljava/io/Serializable;", "buttonSize", "Lcom/moneyfarm/ui/ButtonSimple$ButtonSize;", "<init>", "(Lcom/moneyfarm/ui/ButtonSimple$ButtonSize;)V", "getButtonSize", "()Lcom/moneyfarm/ui/ButtonSimple$ButtonSize;", "Primary", "PrimarySmall", "Secondary", "SecondarySmall", HttpHeaders.LINK, "Lcom/moneyfarm/ui/ButtonSimple$Style$Link;", "Lcom/moneyfarm/ui/ButtonSimple$Style$Primary;", "Lcom/moneyfarm/ui/ButtonSimple$Style$PrimarySmall;", "Lcom/moneyfarm/ui/ButtonSimple$Style$Secondary;", "Lcom/moneyfarm/ui/ButtonSimple$Style$SecondarySmall;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class Style implements Serializable {
        public static final int $stable = 0;
        private final ButtonSize buttonSize;

        public /* synthetic */ Style(ButtonSize buttonSize, DefaultConstructorMarker defaultConstructorMarker) {
            this(buttonSize);
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$Style$Primary;", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Primary extends Style {
            public static final int $stable = 0;
            public static final Primary INSTANCE = new Primary();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Primary)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1878228240;
            }

            public String toString() {
                return "Primary";
            }

            private Primary() {
                super(ButtonSize.Normal.INSTANCE, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }

        private Style(ButtonSize buttonSize) {
            this.buttonSize = buttonSize;
        }

        public final ButtonSize getButtonSize() {
            return this.buttonSize;
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$Style$PrimarySmall;", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PrimarySmall extends Style {
            public static final int $stable = 0;
            public static final PrimarySmall INSTANCE = new PrimarySmall();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PrimarySmall)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 197425143;
            }

            public String toString() {
                return "PrimarySmall";
            }

            private PrimarySmall() {
                super(ButtonSize.Small.INSTANCE, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$Style$Secondary;", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Secondary extends Style {
            public static final int $stable = 0;
            public static final Secondary INSTANCE = new Secondary();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Secondary)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -66428190;
            }

            public String toString() {
                return "Secondary";
            }

            private Secondary() {
                super(ButtonSize.Normal.INSTANCE, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$Style$SecondarySmall;", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class SecondarySmall extends Style {
            public static final int $stable = 0;
            public static final SecondarySmall INSTANCE = new SecondarySmall();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SecondarySmall)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1148272827;
            }

            public String toString() {
                return "SecondarySmall";
            }

            private SecondarySmall() {
                super(ButtonSize.Small.INSTANCE, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$Style$Link;", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Link extends Style {
            public static final int $stable = 0;
            public static final Link INSTANCE = new Link();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Link)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -388296244;
            }

            public String toString() {
                return HttpHeaders.LINK;
            }

            private Link() {
                super(ButtonSize.Normal.INSTANCE, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }
    }

    /* compiled from: ButtonSimple.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB'\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$ButtonSize;", "Ljava/io/Serializable;", "verticalPadding", "", "horizontalPadding", "textStyle", "<init>", "(III)V", "getVerticalPadding", "()I", "getHorizontalPadding", "getTextStyle", "Normal", "Small", "Lcom/moneyfarm/ui/ButtonSimple$ButtonSize$Normal;", "Lcom/moneyfarm/ui/ButtonSimple$ButtonSize$Small;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class ButtonSize implements Serializable {
        public static final int $stable = 0;
        private final int horizontalPadding;
        private final int textStyle;
        private final int verticalPadding;

        public /* synthetic */ ButtonSize(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3);
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$ButtonSize$Normal;", "Lcom/moneyfarm/ui/ButtonSimple$ButtonSize;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Normal extends ButtonSize {
            public static final int $stable = 0;
            public static final Normal INSTANCE = new Normal();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Normal)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -358622259;
            }

            public String toString() {
                return "Normal";
            }

            private Normal() {
                super(R.dimen.CommonMargin12, R.dimen.CommonMargin16, com.moneyfarm.designSystem.R.style.Button, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }

        private ButtonSize(int i, int i2, int i3) {
            this.verticalPadding = i;
            this.horizontalPadding = i2;
            this.textStyle = i3;
        }

        public final int getHorizontalPadding() {
            return this.horizontalPadding;
        }

        public final int getTextStyle() {
            return this.textStyle;
        }

        public final int getVerticalPadding() {
            return this.verticalPadding;
        }

        /* compiled from: ButtonSimple.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/ButtonSimple$ButtonSize$Small;", "Lcom/moneyfarm/ui/ButtonSimple$ButtonSize;", "<init>", "()V", "readResolve", "", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Small extends ButtonSize {
            public static final int $stable = 0;
            public static final Small INSTANCE = new Small();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Small)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1669594783;
            }

            public String toString() {
                return "Small";
            }

            private Small() {
                super(R.dimen.CommonMargin8, R.dimen.CommonMargin8, com.moneyfarm.designSystem.R.style.ButtonSmall, null);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }
    }

    public final ButtonSimple elevate(boolean elevate) {
        DSExtensionsKt.elevate(this, elevate);
        return this;
    }

    public static /* synthetic */ void setMarginRes$default(ButtonSimple buttonSimple, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        buttonSimple.setMarginRes(num, num2, num3, num4);
    }

    public final void setMarginRes(Integer left, Integer top, Integer right, Integer bottom) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        if (left != null) {
            marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(left.intValue());
        }
        if (top != null) {
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(top.intValue());
        }
        if (right != null) {
            marginLayoutParams.rightMargin = getResources().getDimensionPixelSize(right.intValue());
        }
        if (bottom != null) {
            marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(bottom.intValue());
        }
        setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void setText$default(ButtonSimple buttonSimple, CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        buttonSimple.setText(charSequence, z);
    }

    public final void setText(CharSequence txt, boolean hideIfEmpty) {
        int i;
        this.binding.text.setText(txt);
        if (hideIfEmpty) {
            CharSequence text = this.binding.text.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                i = 8;
                setVisibility(i);
            }
        }
        i = 0;
        setVisibility(i);
    }

    public static /* synthetic */ void setIcon$default(ButtonSimple buttonSimple, IconInterface iconInterface, IconInterface iconInterface2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            iconInterface = null;
        }
        if ((i3 & 2) != 0) {
            iconInterface2 = null;
        }
        if ((i3 & 4) != 0) {
            i = 24;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        buttonSimple.setIcon(iconInterface, iconInterface2, i, i2);
    }

    public final void setIcon(IconInterface iconLeft, IconInterface iconRight, int iconSizeDp, int iconPaddingDp) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = this.binding.text;
        if (iconLeft != null) {
            Context context = this.binding.text.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = iconLeft.drawable(context, iconSizeDp, iconPaddingDp, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular);
        } else {
            drawable = null;
        }
        if (iconRight != null) {
            Context context2 = this.binding.text.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable2 = iconRight.drawable(context2, iconSizeDp, iconPaddingDp, com.moneyfarm.designSystem.R.color.InterfaceNeutralRegular);
        } else {
            drawable2 = null;
        }
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        LinearLayout uiComponentButtonSimple = this.binding.uiComponentButtonSimple;
        Intrinsics.checkNotNullExpressionValue(uiComponentButtonSimple, "uiComponentButtonSimple");
        isNotAttached.setupPadding(uiComponentButtonSimple, Integer.valueOf(style.getButtonSize().getHorizontalPadding()), Integer.valueOf(style.getButtonSize().getVerticalPadding()), Integer.valueOf(style.getButtonSize().getHorizontalPadding()), Integer.valueOf(style.getButtonSize().getVerticalPadding()));
        TextViewCompat.setTextAppearance(this.binding.text, style.getButtonSize().getTextStyle());
        if (Intrinsics.areEqual(style, Style.Primary.INSTANCE) || Intrinsics.areEqual(style, Style.PrimarySmall.INSTANCE)) {
            this.binding.text.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.button_primary_selector));
            TextViewCompat.setCompoundDrawableTintList(this.binding.text, this.binding.text.getTextColors());
            this.binding.text.getPaint().setUnderlineText(false);
            setBackgroundResource(R.drawable.button_primary_selector);
            setCardBackgroundColor(0);
            return;
        }
        if (Intrinsics.areEqual(style, Style.Secondary.INSTANCE) || Intrinsics.areEqual(style, Style.SecondarySmall.INSTANCE)) {
            this.binding.text.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.button_secondary_selector));
            TextViewCompat.setCompoundDrawableTintList(this.binding.text, this.binding.text.getTextColors());
            this.binding.text.getPaint().setUnderlineText(false);
            setBackgroundResource(R.drawable.button_secondary_selector);
            setCardBackgroundColor(0);
            return;
        }
        if (!Intrinsics.areEqual(style, Style.Link.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        this.binding.text.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.button_link_selector));
        TextViewCompat.setCompoundDrawableTintList(this.binding.text, this.binding.text.getTextColors());
        this.binding.text.getPaint().setUnderlineText(true);
        setBackground(this.mBackground);
        setCardBackgroundColor(0);
    }

    public final void setSingleLine(boolean singleLine) {
        TextView textView = this.binding.text;
        textView.setSingleLine(singleLine);
        textView.setEllipsize(singleLine ? TextUtils.TruncateAt.END : null);
    }

    public final boolean isEllipsized() {
        Layout layout = this.binding.text.getLayout();
        Intrinsics.checkNotNullExpressionValue(String.valueOf(layout != null ? layout.getText() : null).toLowerCase(Locale.ROOT), "toLowerCase(...)");
        Intrinsics.checkNotNullExpressionValue(this.binding.text.getText().toString().toLowerCase(Locale.ROOT), "toLowerCase(...)");
        return !Intrinsics.areEqual(r0, r2);
    }

    public final void setMinWidthDp(int minWidthDp) {
        LinearLayout root = this.binding.getRoot();
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        root.setMinimumWidth((int) isNotAttached.dpToPx(minWidthDp, context));
    }
}
