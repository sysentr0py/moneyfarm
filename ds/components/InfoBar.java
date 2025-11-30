package com.moneyfarm.ds.components;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.designSystem.databinding.UiComponentInfoBarBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoBar.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J&\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0002J\u0012\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ds/components/InfoBar;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/designSystem/databinding/UiComponentInfoBarBinding;", "setStyle", "", "style", "Lcom/moneyfarm/ds/components/InfoBar$Style;", "setMode", "mode", "Lcom/moneyfarm/ds/components/InfoBar$Mode;", "setText", "text", "", "setIcon", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconSizeDp", "iconPaddingDp", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "Style", "Mode", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoBar extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentInfoBarBinding binding;

    /* compiled from: InfoBar.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.FEATURE_PRIMARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.FEATURE_SECONDARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Style.FEEDBACK_TIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentInfoBarBinding inflate = UiComponentInfoBarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setStyle(Style.DEFAULT);
        setMode(Mode.Default.INSTANCE);
        setText(null);
        setIcon$default(this, null, 0, 0, 6, null);
    }

    public /* synthetic */ InfoBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InfoBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ds/components/InfoBar$Style;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "FEATURE_PRIMARY", "FEATURE_SECONDARY", "FEEDBACK_TIP", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style DEFAULT = new Style("DEFAULT", 0);
        public static final Style FEATURE_PRIMARY = new Style("FEATURE_PRIMARY", 1);
        public static final Style FEATURE_SECONDARY = new Style("FEATURE_SECONDARY", 2);
        public static final Style FEEDBACK_TIP = new Style("FEEDBACK_TIP", 3);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{DEFAULT, FEATURE_PRIMARY, FEATURE_SECONDARY, FEEDBACK_TIP};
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
        }
    }

    /* compiled from: InfoBar.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/components/InfoBar$Mode;", "", Profile.DEFAULT_PROFILE_NAME, "Icon", "Clickable", "Lcom/moneyfarm/ds/components/InfoBar$Mode$Clickable;", "Lcom/moneyfarm/ds/components/InfoBar$Mode$Default;", "Lcom/moneyfarm/ds/components/InfoBar$Mode$Icon;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Mode {

        /* compiled from: InfoBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/ds/components/InfoBar$Mode$Default;", "Lcom/moneyfarm/ds/components/InfoBar$Mode;", "<init>", "()V", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Default implements Mode {
            public static final int $stable = 0;
            public static final Default INSTANCE = new Default();

            private Default() {
            }
        }

        /* compiled from: InfoBar.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ds/components/InfoBar$Mode$Icon;", "Lcom/moneyfarm/ds/components/InfoBar$Mode;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Icon implements Mode {
            public static final int $stable = 8;
            private final IconInterface icon;

            public static /* synthetic */ Icon copy$default(Icon icon, IconInterface iconInterface, int i, Object obj) {
                if ((i & 1) != 0) {
                    iconInterface = icon.icon;
                }
                return icon.copy(iconInterface);
            }

            /* renamed from: component1, reason: from getter */
            public final IconInterface getIcon() {
                return this.icon;
            }

            public final Icon copy(IconInterface icon) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new Icon(icon);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Icon) && Intrinsics.areEqual(this.icon, ((Icon) other).icon);
            }

            public int hashCode() {
                return this.icon.hashCode();
            }

            public String toString() {
                return "Icon(icon=" + this.icon + ")";
            }

            public Icon(IconInterface icon) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                this.icon = icon;
            }

            public final IconInterface getIcon() {
                return this.icon;
            }
        }

        /* compiled from: InfoBar.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/ds/components/InfoBar$Mode$Clickable;", "Lcom/moneyfarm/ds/components/InfoBar$Mode;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Landroid/view/View$OnClickListener;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Clickable implements Mode {
            public static final int $stable = 8;
            private final IconInterface icon;
            private final View.OnClickListener onClickListener;

            public static /* synthetic */ Clickable copy$default(Clickable clickable, IconInterface iconInterface, View.OnClickListener onClickListener, int i, Object obj) {
                if ((i & 1) != 0) {
                    iconInterface = clickable.icon;
                }
                if ((i & 2) != 0) {
                    onClickListener = clickable.onClickListener;
                }
                return clickable.copy(iconInterface, onClickListener);
            }

            /* renamed from: component1, reason: from getter */
            public final IconInterface getIcon() {
                return this.icon;
            }

            /* renamed from: component2, reason: from getter */
            public final View.OnClickListener getOnClickListener() {
                return this.onClickListener;
            }

            public final Clickable copy(IconInterface icon, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                return new Clickable(icon, onClickListener);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Clickable)) {
                    return false;
                }
                Clickable clickable = (Clickable) other;
                return Intrinsics.areEqual(this.icon, clickable.icon) && Intrinsics.areEqual(this.onClickListener, clickable.onClickListener);
            }

            public int hashCode() {
                return (this.icon.hashCode() * 31) + this.onClickListener.hashCode();
            }

            public String toString() {
                return "Clickable(icon=" + this.icon + ", onClickListener=" + this.onClickListener + ")";
            }

            public Clickable(IconInterface icon, View.OnClickListener onClickListener) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                this.icon = icon;
                this.onClickListener = onClickListener;
            }

            public final IconInterface getIcon() {
                return this.icon;
            }

            public final View.OnClickListener getOnClickListener() {
                return this.onClickListener;
            }
        }
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            this.binding.uiComponentInfoBarRoot.setBackgroundResource(R.color.InterfaceFeedbackTipLightest);
            TextView uiComponentInfoBarText = this.binding.uiComponentInfoBarText;
            Intrinsics.checkNotNullExpressionValue(uiComponentInfoBarText, "uiComponentInfoBarText");
            DSExtensionsKt.setTextColorRes(uiComponentInfoBarText, R.color.InterfaceFeedbackTipStrong);
            AppCompatImageView appCompatImageView = this.binding.uiComponentInfoBarIcon;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appCompatImageView.setColorFilter(DSExtensionsKt.tokenToColor(context, R.color.InterfaceFeedbackTipStrong), PorterDuff.Mode.SRC_IN);
            this.binding.uiComponentInfoBarBorderBottom.setBackgroundResource(R.color.InterfaceNeutralLight);
            return;
        }
        if (i == 2) {
            this.binding.uiComponentInfoBarRoot.setBackgroundResource(R.color.FeaturePrimaryRegular);
            TextView uiComponentInfoBarText2 = this.binding.uiComponentInfoBarText;
            Intrinsics.checkNotNullExpressionValue(uiComponentInfoBarText2, "uiComponentInfoBarText");
            DSExtensionsKt.setTextColorRes(uiComponentInfoBarText2, R.color.FeaturePrimaryLightest);
            AppCompatImageView appCompatImageView2 = this.binding.uiComponentInfoBarIcon;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            appCompatImageView2.setColorFilter(DSExtensionsKt.tokenToColor(context2, R.color.FeaturePrimaryLightest), PorterDuff.Mode.SRC_IN);
            this.binding.uiComponentInfoBarBorderBottom.setBackgroundResource(R.color.InterfaceNeutralLight);
            return;
        }
        if (i == 3) {
            this.binding.uiComponentInfoBarRoot.setBackgroundResource(R.color.FeatureSecondaryRegular);
            TextView uiComponentInfoBarText3 = this.binding.uiComponentInfoBarText;
            Intrinsics.checkNotNullExpressionValue(uiComponentInfoBarText3, "uiComponentInfoBarText");
            DSExtensionsKt.setTextColorRes(uiComponentInfoBarText3, R.color.FeatureSecondaryLightest);
            AppCompatImageView appCompatImageView3 = this.binding.uiComponentInfoBarIcon;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            appCompatImageView3.setColorFilter(DSExtensionsKt.tokenToColor(context3, R.color.FeatureSecondaryLightest), PorterDuff.Mode.SRC_IN);
            this.binding.uiComponentInfoBarBorderBottom.setBackgroundResource(R.color.InterfaceNeutralLight);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        this.binding.uiComponentInfoBarRoot.setBackgroundResource(R.color.InterfaceFeedbackTipLightest);
        TextView uiComponentInfoBarText4 = this.binding.uiComponentInfoBarText;
        Intrinsics.checkNotNullExpressionValue(uiComponentInfoBarText4, "uiComponentInfoBarText");
        DSExtensionsKt.setTextColorRes(uiComponentInfoBarText4, R.color.InterfaceFeedbackTipStrong);
        AppCompatImageView appCompatImageView4 = this.binding.uiComponentInfoBarIcon;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        appCompatImageView4.setColorFilter(DSExtensionsKt.tokenToColor(context4, R.color.InterfaceFeedbackTipStrong), PorterDuff.Mode.SRC_IN);
        this.binding.uiComponentInfoBarBorderBottom.setBackgroundResource(R.color.InterfaceNeutralLight);
    }

    public final void setMode(Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode instanceof Mode.Default) {
            setIcon$default(this, null, 0, 0, 6, null);
            LinearLayout linearLayout = this.binding.uiComponentInfoBarContainer;
            linearLayout.setOnClickListener(null);
            linearLayout.setClickable(false);
            return;
        }
        if (mode instanceof Mode.Clickable) {
            Mode.Clickable clickable = (Mode.Clickable) mode;
            setIcon$default(this, clickable.getIcon(), 0, 0, 6, null);
            LinearLayout linearLayout2 = this.binding.uiComponentInfoBarContainer;
            linearLayout2.setOnClickListener(clickable.getOnClickListener());
            linearLayout2.setClickable(true);
            return;
        }
        if (!(mode instanceof Mode.Icon)) {
            throw new NoWhenBranchMatchedException();
        }
        setIcon$default(this, ((Mode.Icon) mode).getIcon(), 0, 0, 6, null);
        LinearLayout linearLayout3 = this.binding.uiComponentInfoBarContainer;
        linearLayout3.setOnClickListener(null);
        linearLayout3.setClickable(false);
    }

    public final void setText(CharSequence text) {
        this.binding.uiComponentInfoBarText.setText(text);
    }

    static /* synthetic */ void setIcon$default(InfoBar infoBar, IconInterface iconInterface, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 20;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        infoBar.setIcon(iconInterface, i, i2);
    }

    private final void setIcon(IconInterface icon, int iconSizeDp, int iconPaddingDp) {
        AppCompatImageView appCompatImageView = this.binding.uiComponentInfoBarIcon;
        if (icon == null) {
            Intrinsics.checkNotNull(appCompatImageView);
            appCompatImageView.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNull(appCompatImageView);
        appCompatImageView.setVisibility(0);
        Context context = appCompatImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatImageView.setImageDrawable(icon.drawable(context, iconSizeDp, iconPaddingDp, android.R.color.white));
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        throw new UnsupportedOperationException("Use the setMode(Mode.Clickable) to make this component clickable.");
    }
}
