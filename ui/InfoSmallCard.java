package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentInfoSmallCardBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoSmallCard.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017J\b\u0010\u001a\u001a\u00020\rH\u0002J4\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!J\u001c\u0010\"\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/ui/InfoSmallCard;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentInfoSmallCardBinding;", "setStyle", "", "style", "Lcom/moneyfarm/ui/InfoSmallCard$Style;", "setIllustration", "illustration", "setRemoteImageUrl", "imageUrl", "", "setTitle", "title", "", "setText", "text", "checkTextContentsVisibility", "setLinkCTA", "label", "iconLeft", "Lcom/moneyfarm/ds/IconInterface;", "iconRight", "onClick", "Landroid/view/View$OnClickListener;", "setButtonCTA", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InfoSmallCard extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentInfoSmallCardBinding binding;

    /* compiled from: InfoSmallCard.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.Primary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.Surface.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.Tertiary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoSmallCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoSmallCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoSmallCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentInfoSmallCardBinding inflate = UiComponentInfoSmallCardBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.infoSmallCardLinkCTA.setStyle(LinkStyle.Normal);
        inflate.infoSmallCardButtonCTA.setStyle(ButtonSimple.Style.PrimarySmall.INSTANCE);
        setStyle(Style.Surface);
        setIllustration(0);
        setTitle(null);
        setText(null);
        setLinkCTA$default(this, null, null, null, null, 14, null);
        setButtonCTA$default(this, null, null, 2, null);
    }

    public /* synthetic */ InfoSmallCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InfoSmallCard.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/InfoSmallCard$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Primary", "Surface", "Tertiary", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style Primary = new Style("Primary", 0);
        public static final Style Surface = new Style("Surface", 1);
        public static final Style Tertiary = new Style("Tertiary", 2);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Primary, Surface, Tertiary};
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

        private Style(String str, int i) {
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            CardView root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            DSExtensionsKt.setCardBackgroundColorRes(root, R.color.SpacePrimaryRegular);
        } else if (i == 2) {
            CardView root2 = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            DSExtensionsKt.setCardBackgroundColorRes(root2, R.color.SpaceSurfaceRegular);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CardView root3 = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            DSExtensionsKt.setCardBackgroundColorRes(root3, R.color.SpaceTertiaryRegular);
        }
    }

    public final void setIllustration(int illustration) {
        ImageView infoSmallCardIllustration = this.binding.infoSmallCardIllustration;
        Intrinsics.checkNotNullExpressionValue(infoSmallCardIllustration, "infoSmallCardIllustration");
        isNotAttached.setImageResourceAndHideIfEmpty(infoSmallCardIllustration, illustration);
    }

    public final void setRemoteImageUrl(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        ImageView infoSmallCardIllustration = this.binding.infoSmallCardIllustration;
        Intrinsics.checkNotNullExpressionValue(infoSmallCardIllustration, "infoSmallCardIllustration");
        DSExtensionsKt.setImageFromUrlAndHideIfEmpty$default(infoSmallCardIllustration, imageUrl, null, 0, null, 12, null);
    }

    public final void setTitle(CharSequence title) {
        TextView infoSmallCardTitle = this.binding.infoSmallCardTitle;
        Intrinsics.checkNotNullExpressionValue(infoSmallCardTitle, "infoSmallCardTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(infoSmallCardTitle, title);
        checkTextContentsVisibility();
    }

    public final void setText(CharSequence text) {
        TextView infoSmallCardText = this.binding.infoSmallCardText;
        Intrinsics.checkNotNullExpressionValue(infoSmallCardText, "infoSmallCardText");
        DSExtensionsKt.setTextAndHideIfEmpty(infoSmallCardText, text);
        checkTextContentsVisibility();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void checkTextContentsVisibility() {
        boolean z;
        LinearLayout infoSmallCardTextContents = this.binding.infoSmallCardTextContents;
        Intrinsics.checkNotNullExpressionValue(infoSmallCardTextContents, "infoSmallCardTextContents");
        LinearLayout linearLayout = infoSmallCardTextContents;
        TextView infoSmallCardTitle = this.binding.infoSmallCardTitle;
        Intrinsics.checkNotNullExpressionValue(infoSmallCardTitle, "infoSmallCardTitle");
        if (infoSmallCardTitle.getVisibility() != 0) {
            TextView infoSmallCardText = this.binding.infoSmallCardText;
            Intrinsics.checkNotNullExpressionValue(infoSmallCardText, "infoSmallCardText");
            if (infoSmallCardText.getVisibility() != 0) {
                z = false;
                linearLayout.setVisibility(z ? 0 : 8);
            }
        }
        z = true;
        linearLayout.setVisibility(z ? 0 : 8);
    }

    public static /* synthetic */ void setLinkCTA$default(InfoSmallCard infoSmallCard, CharSequence charSequence, IconInterface iconInterface, IconInterface iconInterface2, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 2) != 0) {
            iconInterface = null;
        }
        if ((i & 4) != 0) {
            iconInterface2 = null;
        }
        if ((i & 8) != 0) {
            onClickListener = null;
        }
        infoSmallCard.setLinkCTA(charSequence, iconInterface, iconInterface2, onClickListener);
    }

    public final void setLinkCTA(CharSequence label, IconInterface iconLeft, IconInterface iconRight, View.OnClickListener onClick) {
        LinkSimple linkSimple = this.binding.infoSmallCardLinkCTA;
        linkSimple.setOnClickListener(onClick);
        Intrinsics.checkNotNull(linkSimple);
        DSExtensionsKt.setTextAndHideIfEmpty(linkSimple, label);
        LinkSimple.setIcon$default(linkSimple, iconLeft, iconRight, Unicons.Common.AngleDown.getSize(), 0, 8, null);
    }

    public static /* synthetic */ void setButtonCTA$default(InfoSmallCard infoSmallCard, CharSequence charSequence, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 2) != 0) {
            onClickListener = null;
        }
        infoSmallCard.setButtonCTA(charSequence, onClickListener);
    }

    public final void setButtonCTA(CharSequence label, View.OnClickListener onClick) {
        ButtonSimple buttonSimple = this.binding.infoSmallCardButtonCTA;
        buttonSimple.setOnClickListener(onClick);
        buttonSimple.setText(label, true);
    }
}
