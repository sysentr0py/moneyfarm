package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.databinding.UiComponentThemeSelectorComponentBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.MiniCard;
import com.moneyfarm.ui.TagView;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeSelector.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0019\u001a\u001b\u001cB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0016H\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentThemeSelectorComponentBinding;", "themesCard", "", "Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem;", "themesCardsAdapter", "Lcom/moneyfarm/ui/ThemeSelector$ThemesSelectorAdapter;", "setComponent", "", "title", "", "themes", "", "alerts", "Lcom/moneyfarm/ui/ThemeSelector$AlertUI;", "ThemeCarouselItem", "ThemeCard", "AlertUI", "ThemesSelectorAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeSelector extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentThemeSelectorComponentBinding binding;
    private final List<ThemeCarouselItem> themesCard;
    private final ThemesSelectorAdapter themesCardsAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeSelector(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeSelector(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeSelector(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentThemeSelectorComponentBinding inflate = UiComponentThemeSelectorComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ArrayList arrayList = new ArrayList();
        this.themesCard = arrayList;
        ThemesSelectorAdapter themesSelectorAdapter = new ThemesSelectorAdapter(arrayList);
        this.themesCardsAdapter = themesSelectorAdapter;
        inflate.rvThemes.setAdapter(themesSelectorAdapter);
    }

    public /* synthetic */ ThemeSelector(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: ThemeSelector.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem;", "", "CtaButton", "Lcom/moneyfarm/ui/ThemeSelector$ThemeCard;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface ThemeCarouselItem {

        /* compiled from: ThemeSelector.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem$CtaButton;", "", "ctaLabel", "", "ctaAction", "Landroid/view/View$OnClickListener;", "ctaStyle", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;Lcom/moneyfarm/ui/ButtonSimple$Style;)V", "getCtaLabel", "()Ljava/lang/String;", "getCtaAction", "()Landroid/view/View$OnClickListener;", "getCtaStyle", "()Lcom/moneyfarm/ui/ButtonSimple$Style;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class CtaButton {
            public static final int $stable = 8;
            private final View.OnClickListener ctaAction;
            private final String ctaLabel;
            private final ButtonSimple.Style ctaStyle;

            public CtaButton(String ctaLabel, View.OnClickListener ctaAction, ButtonSimple.Style ctaStyle) {
                Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
                Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
                this.ctaLabel = ctaLabel;
                this.ctaAction = ctaAction;
                this.ctaStyle = ctaStyle;
            }

            public final View.OnClickListener getCtaAction() {
                return this.ctaAction;
            }

            public final String getCtaLabel() {
                return this.ctaLabel;
            }

            public final ButtonSimple.Style getCtaStyle() {
                return this.ctaStyle;
            }
        }
    }

    /* compiled from: ThemeSelector.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003Ji\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector$ThemeCard;", "Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem;", "id", "", "illustration", "", "badgeLabel", "badgeStyle", "Lcom/moneyfarm/ui/TagView$Style;", "value", Constants.ENABLE_DISABLE, "", "isSelected", "cardCta", "Landroid/view/View$OnClickListener;", "ctaButton", "Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem$CtaButton;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/ui/TagView$Style;Ljava/lang/String;ZZLandroid/view/View$OnClickListener;Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem$CtaButton;)V", "getId", "()Ljava/lang/String;", "getIllustration", "()I", "getBadgeLabel", "getBadgeStyle", "()Lcom/moneyfarm/ui/TagView$Style;", "getValue", "()Z", "getCardCta", "()Landroid/view/View$OnClickListener;", "getCtaButton", "()Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem$CtaButton;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ThemeCard implements ThemeCarouselItem {
        public static final int $stable = 8;
        private final String badgeLabel;
        private final TagView.Style badgeStyle;
        private final View.OnClickListener cardCta;
        private final ThemeCarouselItem.CtaButton ctaButton;
        private final String id;
        private final int illustration;
        private final boolean isEnabled;
        private final boolean isSelected;
        private final String value;

        public static /* synthetic */ ThemeCard copy$default(ThemeCard themeCard, String str, int i, String str2, TagView.Style style, String str3, boolean z, boolean z2, View.OnClickListener onClickListener, ThemeCarouselItem.CtaButton ctaButton, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = themeCard.id;
            }
            if ((i2 & 2) != 0) {
                i = themeCard.illustration;
            }
            if ((i2 & 4) != 0) {
                str2 = themeCard.badgeLabel;
            }
            if ((i2 & 8) != 0) {
                style = themeCard.badgeStyle;
            }
            if ((i2 & 16) != 0) {
                str3 = themeCard.value;
            }
            if ((i2 & 32) != 0) {
                z = themeCard.isEnabled;
            }
            if ((i2 & 64) != 0) {
                z2 = themeCard.isSelected;
            }
            if ((i2 & 128) != 0) {
                onClickListener = themeCard.cardCta;
            }
            if ((i2 & 256) != 0) {
                ctaButton = themeCard.ctaButton;
            }
            View.OnClickListener onClickListener2 = onClickListener;
            ThemeCarouselItem.CtaButton ctaButton2 = ctaButton;
            boolean z3 = z;
            boolean z4 = z2;
            String str4 = str3;
            String str5 = str2;
            return themeCard.copy(str, i, str5, style, str4, z3, z4, onClickListener2, ctaButton2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final int getIllustration() {
            return this.illustration;
        }

        /* renamed from: component3, reason: from getter */
        public final String getBadgeLabel() {
            return this.badgeLabel;
        }

        /* renamed from: component4, reason: from getter */
        public final TagView.Style getBadgeStyle() {
            return this.badgeStyle;
        }

        /* renamed from: component5, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        /* renamed from: component8, reason: from getter */
        public final View.OnClickListener getCardCta() {
            return this.cardCta;
        }

        /* renamed from: component9, reason: from getter */
        public final ThemeCarouselItem.CtaButton getCtaButton() {
            return this.ctaButton;
        }

        public final ThemeCard copy(String id, int illustration, String badgeLabel, TagView.Style badgeStyle, String value, boolean isEnabled, boolean isSelected, View.OnClickListener cardCta, ThemeCarouselItem.CtaButton ctaButton) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(badgeStyle, "badgeStyle");
            Intrinsics.checkNotNullParameter(value, "value");
            return new ThemeCard(id, illustration, badgeLabel, badgeStyle, value, isEnabled, isSelected, cardCta, ctaButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThemeCard)) {
                return false;
            }
            ThemeCard themeCard = (ThemeCard) other;
            return Intrinsics.areEqual(this.id, themeCard.id) && this.illustration == themeCard.illustration && Intrinsics.areEqual(this.badgeLabel, themeCard.badgeLabel) && Intrinsics.areEqual(this.badgeStyle, themeCard.badgeStyle) && Intrinsics.areEqual(this.value, themeCard.value) && this.isEnabled == themeCard.isEnabled && this.isSelected == themeCard.isSelected && Intrinsics.areEqual(this.cardCta, themeCard.cardCta) && Intrinsics.areEqual(this.ctaButton, themeCard.ctaButton);
        }

        public int hashCode() {
            int hashCode = ((this.id.hashCode() * 31) + Integer.hashCode(this.illustration)) * 31;
            String str = this.badgeLabel;
            int hashCode2 = (((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.badgeStyle.hashCode()) * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isSelected)) * 31;
            View.OnClickListener onClickListener = this.cardCta;
            int hashCode3 = (hashCode2 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
            ThemeCarouselItem.CtaButton ctaButton = this.ctaButton;
            return hashCode3 + (ctaButton != null ? ctaButton.hashCode() : 0);
        }

        public String toString() {
            return "ThemeCard(id=" + this.id + ", illustration=" + this.illustration + ", badgeLabel=" + this.badgeLabel + ", badgeStyle=" + this.badgeStyle + ", value=" + this.value + ", isEnabled=" + this.isEnabled + ", isSelected=" + this.isSelected + ", cardCta=" + this.cardCta + ", ctaButton=" + this.ctaButton + ")";
        }

        public ThemeCard(String id, int i, String str, TagView.Style badgeStyle, String value, boolean z, boolean z2, View.OnClickListener onClickListener, ThemeCarouselItem.CtaButton ctaButton) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(badgeStyle, "badgeStyle");
            Intrinsics.checkNotNullParameter(value, "value");
            this.id = id;
            this.illustration = i;
            this.badgeLabel = str;
            this.badgeStyle = badgeStyle;
            this.value = value;
            this.isEnabled = z;
            this.isSelected = z2;
            this.cardCta = onClickListener;
            this.ctaButton = ctaButton;
        }

        public /* synthetic */ ThemeCard(String str, int i, String str2, TagView.Style style, String str3, boolean z, boolean z2, View.OnClickListener onClickListener, ThemeCarouselItem.CtaButton ctaButton, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, style, str3, z, z2, (i2 & 128) != 0 ? null : onClickListener, (i2 & 256) != 0 ? null : ctaButton);
        }

        public final String getId() {
            return this.id;
        }

        public final int getIllustration() {
            return this.illustration;
        }

        public final String getBadgeLabel() {
            return this.badgeLabel;
        }

        public final TagView.Style getBadgeStyle() {
            return this.badgeStyle;
        }

        public final String getValue() {
            return this.value;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final View.OnClickListener getCardCta() {
            return this.cardCta;
        }

        public final ThemeCarouselItem.CtaButton getCtaButton() {
            return this.ctaButton;
        }
    }

    /* compiled from: ThemeSelector.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector$AlertUI;", "", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "label", "", "<init>", "(Lcom/moneyfarm/ds/components/models/NotificationType;Ljava/lang/String;)V", "getType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class AlertUI {
        public static final int $stable = NotificationType.$stable;
        private final String label;
        private final NotificationType type;

        public static /* synthetic */ AlertUI copy$default(AlertUI alertUI, NotificationType notificationType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                notificationType = alertUI.type;
            }
            if ((i & 2) != 0) {
                str = alertUI.label;
            }
            return alertUI.copy(notificationType, str);
        }

        /* renamed from: component1, reason: from getter */
        public final NotificationType getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final AlertUI copy(NotificationType type, String label) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(label, "label");
            return new AlertUI(type, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlertUI)) {
                return false;
            }
            AlertUI alertUI = (AlertUI) other;
            return Intrinsics.areEqual(this.type, alertUI.type) && Intrinsics.areEqual(this.label, alertUI.label);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.label.hashCode();
        }

        public String toString() {
            return "AlertUI(type=" + this.type + ", label=" + this.label + ")";
        }

        public AlertUI(NotificationType type, String label) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(label, "label");
            this.type = type;
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }

        public final NotificationType getType() {
            return this.type;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setComponent$default(ThemeSelector themeSelector, String str, List list, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        themeSelector.setComponent(str, list, list2);
    }

    public final void setComponent(String title, List<? extends ThemeCarouselItem> themes, List<AlertUI> alerts) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        TextView textViewTitle = this.binding.textViewTitle;
        Intrinsics.checkNotNullExpressionValue(textViewTitle, "textViewTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(textViewTitle, title);
        List<ThemeCarouselItem> list = this.themesCard;
        list.clear();
        list.addAll(themes);
        this.themesCardsAdapter.notifyDataSetChanged();
        LinearLayout linearLayout = this.binding.alerts;
        linearLayout.removeAllViews();
        for (AlertUI alertUI : alerts) {
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            NotificationView notificationView = new NotificationView(context, null, 0, 6, null);
            NotificationView.setStyle$default(notificationView, alertUI.getType(), false, false, 6, null);
            notificationView.setText(alertUI.getLabel());
            linearLayout.addView(notificationView);
        }
    }

    /* compiled from: ThemeSelector.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector$ThemesSelectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "cards", "", "Lcom/moneyfarm/ui/ThemeSelector$ThemeCarouselItem;", "<init>", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "ThemeSelectorViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ThemesSelectorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public static final int $stable = 8;
        private final List<ThemeCarouselItem> cards;

        /* JADX WARN: Multi-variable type inference failed */
        public ThemesSelectorAdapter(List<? extends ThemeCarouselItem> cards) {
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.cards = cards;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ThemeSelectorViewHolder(new MiniCard.MiniCardAction(context, null, 0, 6, null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ThemeSelectorViewHolder) {
                ThemeCarouselItem themeCarouselItem = this.cards.get(position);
                Intrinsics.checkNotNull(themeCarouselItem, "null cannot be cast to non-null type com.moneyfarm.ui.ThemeSelector.ThemeCard");
                ((ThemeSelectorViewHolder) holder).bind((ThemeCard) themeCarouselItem);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.cards.size();
        }

        /* compiled from: ThemeSelector.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/ThemeSelector$ThemesSelectorAdapter$ThemeSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "bind", "", "themeCard", "Lcom/moneyfarm/ui/ThemeSelector$ThemeCard;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class ThemeSelectorViewHolder extends RecyclerView.ViewHolder {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ThemeSelectorViewHolder(ViewGroup parent) {
                super(parent.getRootView());
                Intrinsics.checkNotNullParameter(parent, "parent");
            }

            public final void bind(ThemeCard themeCard) {
                Intrinsics.checkNotNullParameter(themeCard, "themeCard");
                View view = this.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.MiniCard.MiniCardAction");
                MiniCard.MiniCardAction miniCardAction = (MiniCard.MiniCardAction) view;
                int illustration = themeCard.getIllustration();
                String badgeLabel = themeCard.getBadgeLabel();
                TagView.Style badgeStyle = themeCard.getBadgeStyle();
                String value = themeCard.getValue();
                boolean isEnabled = themeCard.isEnabled();
                View.OnClickListener cardCta = themeCard.getCardCta();
                ThemeCarouselItem.CtaButton ctaButton = themeCard.getCtaButton();
                String ctaLabel = ctaButton != null ? ctaButton.getCtaLabel() : null;
                ThemeCarouselItem.CtaButton ctaButton2 = themeCard.getCtaButton();
                View.OnClickListener ctaAction = ctaButton2 != null ? ctaButton2.getCtaAction() : null;
                ThemeCarouselItem.CtaButton ctaButton3 = themeCard.getCtaButton();
                miniCardAction.setCard(illustration, badgeLabel, badgeStyle, value, isEnabled, cardCta, ctaLabel, ctaAction, ctaButton3 != null ? ctaButton3.getCtaStyle() : null);
            }
        }
    }
}
