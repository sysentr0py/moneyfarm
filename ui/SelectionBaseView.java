package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.dashboard.shared.viewholders.DashboardViewHolderExtensionsKt;
import com.moneyfarm.ui.TagView;
import com.rudderstack.android.sdk.core.ReportManager;
import defpackage.IconSpecs;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionBaseView.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0002_`B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0007H\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0014J\u0010\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u001b\u001a\u00020\u0007J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016J\u000e\u0010\u001e\u001a\n  *\u0004\u0018\u00010\u001f0\u001fJ\u0006\u0010!\u001a\u00020\u000bJ=\u0010\"\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0001\u0010&\u001a\u00020\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010(JS\u0010)\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0001\u0010&\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00122\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010,JI\u0010-\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020\u00072\b\b\u0003\u0010&\u001a\u00020\u00072\b\b\u0003\u0010/\u001a\u00020\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0007J!\u00102\u001a\u00020\u00142\b\b\u0001\u0010\u001b\u001a\u00020\u00072\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u00103J\u0010\u00102\u001a\u00020\u00142\b\u00104\u001a\u0004\u0018\u000105J\u0006\u00106\u001a\u00020\rJ\u001e\u00107\u001a\u00020\u00142\n\b\u0002\u00108\u001a\u0004\u0018\u0001092\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;J\b\u0010<\u001a\u0004\u0018\u00010=J\u0010\u0010>\u001a\u00020\u00142\b\b\u0002\u0010?\u001a\u00020\u0012J\u0018\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00122\b\b\u0002\u0010B\u001a\u00020\u0012J\u0018\u0010C\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00122\b\b\u0002\u0010D\u001a\u00020\u0012J\u0012\u0010E\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u000109J\u0014\u0010H\u001a\u00020\u00142\f\u0010I\u001a\b\u0012\u0004\u0012\u00020K0JJ\u000e\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u0018J\b\u0010N\u001a\u0004\u0018\u00010\u0018J\u0006\u0010O\u001a\u00020\u0012J\u0006\u0010P\u001a\u00020\u0014J+\u0010Q\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u00072\n\b\u0003\u0010S\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010T\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020\u00142\b\b\u0001\u0010\u001b\u001a\u00020\u0007J\u000e\u0010V\u001a\u00020\u00142\u0006\u0010W\u001a\u00020XJ\u0006\u0010Y\u001a\u00020\rJ\u000e\u0010Z\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u0012J\u000e\u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u0010J\u000f\u0010]\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010^R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/moneyfarm/ui/SelectionBaseView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "contentWrapper", "Landroid/view/ViewGroup;", "icon", "Landroid/widget/ImageView;", "state", "currentStyle", "Lcom/moneyfarm/ui/SelectionBaseView$Style;", "elevate", "", "inflateView", "", "getLayoutRes", "onViewInflated", "mOnCheckedChangeListener", "Lcom/moneyfarm/ui/SelectionBaseView$OnCheckedChangeListener;", "setContent", "Landroid/view/View;", "resId", "view", "getContent", "getSelectionViewBG", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "getContentWrapper", "setUniconsIcon", "Lcom/moneyfarm/ds/IconInterface;", "iconSizeDp", "iconPaddingDp", "iconColorRes", "layoutGravity", "(Lcom/moneyfarm/ds/IconInterface;IIILjava/lang/Integer;)V", "setUniconsIconWithBadge", "showBadge", "badgeCount", "(Lcom/moneyfarm/ds/IconInterface;IIIZLjava/lang/Integer;Ljava/lang/Integer;)V", "setUniconsIconWithRoundBG", "bgSizeDp", "bgColorRes", "(Lcom/moneyfarm/ds/IconInterface;IIIILjava/lang/Integer;)V", "setIconLayoutGravity", "setIcon", "(ILjava/lang/Integer;)V", "urlImage", "", "getIconView", "setCTA", "cta", "", "ctaListener", "Landroid/view/View$OnClickListener;", "getCTAView", "Landroid/widget/TextView;", "showChevron", "down", "showCheckbox", "checked", "partial", "showRadioButton", "preSelected", "setBadgeText", "Lcom/moneyfarm/ui/TagView;", "badgeText", "setBadges", "badges", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "setOnCheckedChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "getOnCheckedChangeListener", "isChecked", "hideState", "setupStateIcon", "gravity", "marginTopRes", "marginBottomRes", "(ILjava/lang/Integer;Ljava/lang/Integer;)V", "setStateIcon", "drawable", "Landroid/graphics/drawable/Drawable;", "getStateView", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setStyle", "style", "updateBadgeStyle", "()Lkotlin/Unit;", "OnCheckedChangeListener", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class SelectionBaseView extends CardView {
    public static final int $stable = 8;
    private ViewGroup contentWrapper;
    private Style currentStyle;
    private ImageView icon;
    private OnCheckedChangeListener mOnCheckedChangeListener;
    private ImageView state;

    /* compiled from: SelectionBaseView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/SelectionBaseView$OnCheckedChangeListener;", "", "onCheckedChanged", "", "checked", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface OnCheckedChangeListener {
        void onCheckedChanged(boolean checked);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionBaseView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionBaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionBaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
        setRadius(getResources().getDimension(R.dimen.CardCornerRadius));
        setStyle(Style.Default);
    }

    public /* synthetic */ SelectionBaseView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: SelectionBaseView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ui/SelectionBaseView$Style;", "", "bgRes", "", "badgeStyle", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "(Ljava/lang/String;IILcom/moneyfarm/ui/TagView$Style;)V", "getBgRes", "()I", "getBadgeStyle", "()Lcom/moneyfarm/ui/TagView$Style;", Profile.DEFAULT_PROFILE_NAME, "Transparent", "Neutral", "Positive", "Esg", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style extends Enum<Style> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        private final TagView.Style badgeStyle;
        private final int bgRes;
        public static final Style Default = new Style(Profile.DEFAULT_PROFILE_NAME, 0, R.drawable.selection_view_selector, TagView.Style.Info.INSTANCE);
        public static final Style Transparent = new Style("Transparent", 1, R.drawable.selection_view_transparent, TagView.Style.Info.INSTANCE);
        public static final Style Neutral = new Style("Neutral", 2, R.drawable.selection_view_selector, TagView.Style.Neutral.INSTANCE);
        public static final Style Positive = new Style("Positive", 3, R.drawable.selection_view_selector, TagView.Style.Positive.INSTANCE);
        public static final Style Esg = new Style("Esg", 4, R.drawable.selection_view_selector, TagView.Style.Esg.INSTANCE);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Default, Transparent, Neutral, Positive, Esg};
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

        private Style(String str, int i, int i2, TagView.Style style) {
            super(str, i);
            this.bgRes = i2;
            this.badgeStyle = style;
        }

        public final TagView.Style getBadgeStyle() {
            return this.badgeStyle;
        }

        public final int getBgRes() {
            return this.bgRes;
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public SelectionBaseView elevate(boolean elevate) {
        DSExtensionsKt.elevate(this, elevate);
        return this;
    }

    private final void inflateView() {
        LayoutInflater.from(getContext()).inflate(getLayoutRes(), this);
        View findViewById = findViewById(R.id.contentWrapper);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.contentWrapper = (ViewGroup) findViewById;
        View findViewById2 = findViewById(R.id.icon);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.icon = (ImageView) findViewById2;
        View findViewById3 = findViewById(R.id.state);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.state = (ImageView) findViewById3;
        onViewInflated();
    }

    protected int getLayoutRes() {
        return R.layout.ui_component_selection_view_base;
    }

    public void onViewInflated() {
        elevate(false);
    }

    public final View setContent(int resId) {
        ViewGroup viewGroup = this.contentWrapper;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
            viewGroup = null;
        }
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        ViewGroup viewGroup3 = this.contentWrapper;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
        } else {
            viewGroup2 = viewGroup3;
        }
        View inflate = from.inflate(resId, viewGroup2, false);
        Intrinsics.checkNotNull(inflate);
        setContent(inflate);
        return inflate;
    }

    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = this.contentWrapper;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
            viewGroup = null;
        }
        viewGroup.removeAllViews();
        ViewGroup viewGroup3 = this.contentWrapper;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
        } else {
            viewGroup2 = viewGroup3;
        }
        viewGroup2.addView(view);
    }

    public View getContent() {
        ViewGroup viewGroup = this.contentWrapper;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
            viewGroup = null;
        }
        if (viewGroup.getChildCount() <= 0) {
            return null;
        }
        ViewGroup viewGroup3 = this.contentWrapper;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
        } else {
            viewGroup2 = viewGroup3;
        }
        return viewGroup2.getChildAt(0);
    }

    public final FrameLayout getSelectionViewBG() {
        return (FrameLayout) findViewById(R.id.selectionViewBG);
    }

    public final ViewGroup getContentWrapper() {
        ViewGroup viewGroup = this.contentWrapper;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentWrapper");
        return null;
    }

    public static /* synthetic */ void setUniconsIcon$default(SelectionBaseView selectionBaseView, IconInterface iconInterface, int i, int i2, int i3, Integer num, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUniconsIcon");
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            num = null;
        }
        selectionBaseView.setUniconsIcon(iconInterface, i, i5, i3, num);
    }

    public final void setUniconsIcon(IconInterface icon, int iconSizeDp, int iconPaddingDp, int iconColorRes, Integer layoutGravity) {
        ImageView imageView = this.icon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageView, icon, iconSizeDp, iconPaddingDp, iconColorRes);
        if (layoutGravity != null) {
            setIconLayoutGravity(layoutGravity.intValue());
        }
    }

    public static /* synthetic */ void setUniconsIconWithBadge$default(SelectionBaseView selectionBaseView, IconInterface iconInterface, int i, int i2, int i3, boolean z, Integer num, Integer num2, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUniconsIconWithBadge");
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            z = true;
        }
        selectionBaseView.setUniconsIconWithBadge(iconInterface, i, i5, i3, z, (i4 & 32) != 0 ? null : num, (i4 & 64) != 0 ? null : num2);
    }

    public final void setUniconsIconWithBadge(IconInterface icon, int iconSizeDp, int iconPaddingDp, int iconColorRes, boolean showBadge, Integer badgeCount, Integer layoutGravity) {
        ImageView imageView = this.icon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        isNotAttached.setUniconsIconWithBadgeAndHideIfEmpty$default(imageView, icon, iconSizeDp, iconPaddingDp, iconColorRes, showBadge, badgeCount, 0, 0, 192, null);
        if (layoutGravity != null) {
            setIconLayoutGravity(layoutGravity.intValue());
        }
    }

    public static /* synthetic */ void setUniconsIconWithRoundBG$default(SelectionBaseView selectionBaseView, IconInterface iconInterface, int i, int i2, int i3, int i4, Integer num, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUniconsIconWithRoundBG");
        }
        if ((i5 & 2) != 0) {
            i = 22;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = 40;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = IconSpecs.INSTANCE.getICON_COLOR_RES();
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = IconSpecs.INSTANCE.getBG_COLOR_RES();
        }
        int i9 = i4;
        if ((i5 & 32) != 0) {
            num = null;
        }
        selectionBaseView.setUniconsIconWithRoundBG(iconInterface, i6, i7, i8, i9, num);
    }

    public final void setUniconsIconWithRoundBG(IconInterface icon, int iconSizeDp, int bgSizeDp, int iconColorRes, int bgColorRes, Integer layoutGravity) {
        ImageView imageView = this.icon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(imageView, icon, iconSizeDp, bgSizeDp, iconColorRes, bgColorRes);
        if (layoutGravity != null) {
            setIconLayoutGravity(layoutGravity.intValue());
        }
    }

    public final void setIconLayoutGravity(int layoutGravity) {
        ImageView imageView = this.icon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        ImageView imageView2 = imageView;
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = layoutGravity;
            imageView2.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public static /* synthetic */ void setIcon$default(SelectionBaseView selectionBaseView, int i, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setIcon");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        selectionBaseView.setIcon(i, num);
    }

    public final void setIcon(int resId, Integer iconColorRes) {
        ImageView imageView = this.icon;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        isNotAttached.setImageResourceAndHideIfEmpty(imageView, resId);
        if (iconColorRes != null) {
            int intValue = iconColorRes.intValue();
            ImageView imageView3 = this.icon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("icon");
            } else {
                imageView2 = imageView3;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView2.setColorFilter(DSExtensionsKt.tokenToColor(context, intValue));
        }
    }

    public final void setIcon(String urlImage) {
        ImageView imageView = this.icon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        DSExtensionsKt.setImageFromUrlAndHideIfEmpty$default(imageView, urlImage, null, 0, null, 12, null);
    }

    public final ImageView getIconView() {
        ImageView imageView = this.icon;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("icon");
        return null;
    }

    public static /* synthetic */ void setCTA$default(SelectionBaseView selectionBaseView, CharSequence charSequence, View.OnClickListener onClickListener, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCTA");
        }
        if ((i & 1) != 0) {
            charSequence = null;
        }
        if ((i & 2) != 0) {
            onClickListener = null;
        }
        selectionBaseView.setCTA(charSequence, onClickListener);
    }

    public final void setCTA(CharSequence cta, View.OnClickListener ctaListener) {
        TextView textView = (TextView) findViewById(R.id.callToAction);
        if (textView != null) {
            textView.setText(cta);
            textView.setOnClickListener(ctaListener);
            textView.setVisibility((cta == null || ctaListener == null) ? 8 : 0);
        }
    }

    public final TextView getCTAView() {
        return (TextView) findViewById(R.id.callToAction);
    }

    public static /* synthetic */ void showChevron$default(SelectionBaseView selectionBaseView, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showChevron");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        selectionBaseView.showChevron(z);
    }

    public final void showChevron(boolean down) {
        Drawable drawable$default;
        ImageView imageView = this.state;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        if (down) {
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-down-01");
            ImageView imageView3 = this.state;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
            } else {
                imageView2 = imageView3;
            }
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable$default = IconInterface.drawable$default(icon, context, Unicons.Common.AngleDown.getSize(), 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, 4, null);
        } else {
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("arrow-right-01");
            ImageView imageView4 = this.state;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
            } else {
                imageView2 = imageView4;
            }
            Context context2 = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable$default = IconInterface.drawable$default(icon2, context2, Unicons.Common.AngleRight.getSize(), 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, 4, null);
        }
        isNotAttached.setImageDrawableAndHideIfEmpty(imageView, drawable$default);
    }

    public static /* synthetic */ void showCheckbox$default(SelectionBaseView selectionBaseView, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCheckbox");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        selectionBaseView.showCheckbox(z, z2);
    }

    public final void showCheckbox(boolean checked, boolean partial) {
        int i;
        OnCheckedChangeListener onCheckedChangeListener;
        boolean z = isSelected() != checked;
        setSelected(checked);
        ImageView imageView = this.state;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        if (checked && partial) {
            i = com.moneyfarm.designSystem.R.drawable.ic_checkbox_partial;
        } else if (checked) {
            i = com.moneyfarm.designSystem.R.drawable.ic_checkbox_filled;
        } else {
            i = com.moneyfarm.designSystem.R.drawable.ic_checkbox_empty;
        }
        isNotAttached.setImageResourceAndHideIfEmpty(imageView, i);
        if (!z || (onCheckedChangeListener = this.mOnCheckedChangeListener) == null) {
            return;
        }
        onCheckedChangeListener.onCheckedChanged(checked);
    }

    public static /* synthetic */ void showRadioButton$default(SelectionBaseView selectionBaseView, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showRadioButton");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        selectionBaseView.showRadioButton(z, z2);
    }

    public final void showRadioButton(boolean checked, boolean preSelected) {
        int i;
        OnCheckedChangeListener onCheckedChangeListener;
        boolean z = isSelected() != checked;
        setSelected(checked);
        ImageView imageView = this.state;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        if (checked && preSelected) {
            i = com.moneyfarm.designSystem.R.drawable.ic_radio_button_empty;
        } else if (checked) {
            i = com.moneyfarm.designSystem.R.drawable.ic_radio_button_filled;
        } else {
            i = com.moneyfarm.designSystem.R.drawable.ic_radio_button_empty;
        }
        isNotAttached.setImageResourceAndHideIfEmpty(imageView, i);
        if (!z || (onCheckedChangeListener = this.mOnCheckedChangeListener) == null) {
            return;
        }
        onCheckedChangeListener.onCheckedChanged(checked);
    }

    public final TagView setBadgeText(CharSequence badgeText) {
        TagView tagView = (TagView) findViewById(R.id.badge);
        if (tagView == null) {
            return null;
        }
        DSExtensionsKt.setTextAndHideIfEmpty(tagView, badgeText);
        updateBadgeStyle();
        return tagView;
    }

    public final void setBadges(List<UiModelTag> badges) {
        Intrinsics.checkNotNullParameter(badges, "badges");
        ChipGroup chipGroup = (ChipGroup) findViewById(R.id.badgesGroup);
        if (chipGroup != null) {
            chipGroup.setVisibility(!badges.isEmpty() ? 0 : 8);
            chipGroup.removeAllViews();
            List<UiModelTag> list = badges;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                DashboardViewHolderExtensionsKt.addTag(chipGroup, (UiModelTag) it.next());
                arrayList.add(Unit.INSTANCE);
            }
        }
    }

    public final void setOnCheckedChangeListener(OnCheckedChangeListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.mOnCheckedChangeListener = r2;
    }

    /* renamed from: getOnCheckedChangeListener, reason: from getter */
    public final OnCheckedChangeListener getMOnCheckedChangeListener() {
        return this.mOnCheckedChangeListener;
    }

    public final boolean isChecked() {
        return isSelected();
    }

    public final void hideState() {
        ImageView imageView = this.state;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        isNotAttached.setImageResourceAndHideIfEmpty(imageView, 0);
    }

    public static /* synthetic */ void setupStateIcon$default(SelectionBaseView selectionBaseView, int i, Integer num, Integer num2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupStateIcon");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        selectionBaseView.setupStateIcon(i, num, num2);
    }

    public final void setupStateIcon(int gravity, Integer marginTopRes, Integer marginBottomRes) {
        ImageView imageView = this.state;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.gravity = gravity;
        if (marginTopRes != null) {
            ImageView imageView3 = this.state;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
                imageView3 = null;
            }
            layoutParams2.topMargin = imageView3.getResources().getDimensionPixelSize(marginTopRes.intValue());
        }
        if (marginBottomRes != null) {
            ImageView imageView4 = this.state;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
            } else {
                imageView2 = imageView4;
            }
            layoutParams2.bottomMargin = imageView2.getResources().getDimensionPixelSize(marginBottomRes.intValue());
        }
    }

    public final void setStateIcon(int resId) {
        ImageView imageView = this.state;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        isNotAttached.setImageResourceAndHideIfEmpty(imageView, resId);
    }

    public final void setStateIcon(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageView imageView = this.state;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            imageView = null;
        }
        isNotAttached.setImageDrawableAndHideIfEmpty(imageView, drawable);
    }

    public final ImageView getStateView() {
        ImageView imageView = this.state;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("state");
        return null;
    }

    public final void enabled(boolean z) {
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) this, z, false, 4, (Object) null);
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        setBackgroundResource(style.getBgRes());
        this.currentStyle = style;
        updateBadgeStyle();
    }

    private final Unit updateBadgeStyle() {
        TagView tagView = (TagView) findViewById(R.id.badge);
        Style style = null;
        if (tagView == null) {
            return null;
        }
        Style style2 = this.currentStyle;
        if (style2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentStyle");
        } else {
            style = style2;
        }
        tagView.setStyle(style.getBadgeStyle());
        return Unit.INSTANCE;
    }
}
