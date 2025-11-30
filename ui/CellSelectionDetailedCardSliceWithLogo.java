package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.ImageLoader;
import com.moneyfarm.R;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.instrument.composable.InstrumentLogoWrapper;
import com.moneyfarm.ui.TagView;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellSelectionDetailedCardSliceWithLogo.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0014J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0007J\u001e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u000bJ;\u0010\u001d\u001a\u00020\u000b2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\"¨\u0006#"}, d2 = {"Lcom/moneyfarm/ui/CellSelectionDetailedCardSliceWithLogo;", "Lcom/moneyfarm/ui/CellSelectionDetailedCardSlice;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onViewInflated", "", "getLogoView", "Lcom/moneyfarm/ui/CustomLogoImageView;", "getView", "Landroid/widget/RelativeLayout;", "setImageUrl", "imageLoader", "Lcoil3/ImageLoader;", "iconUrl", "", "iconPlaceholderRes", "setTag", "text", "style", "Lcom/moneyfarm/ui/TagView$Style;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "hideTag", "setupMarginsView", "marginLeftRes", "marginTopRes", "marginRightRes", "marginBottomRes", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class CellSelectionDetailedCardSliceWithLogo extends CellSelectionDetailedCardSlice {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailedCardSliceWithLogo(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailedCardSliceWithLogo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CellSelectionDetailedCardSliceWithLogo(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailedCardSliceWithLogo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailedCardSlice, com.moneyfarm.ui.CellSelectionDetailed, com.moneyfarm.ui.CellSelection
    protected void onViewInflated() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            isNotAttached.setupPadding$default(childAt, null, Integer.valueOf(R.dimen.CommonMargin0), null, Integer.valueOf(R.dimen.CommonMargin0), 5, null);
        }
        final Context context = getContext();
        setContent(new SelectionDetailedView(context) { // from class: com.moneyfarm.ui.CellSelectionDetailedCardSliceWithLogo$onViewInflated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, 6, null);
                Intrinsics.checkNotNull(context);
            }

            @Override // com.moneyfarm.ui.SelectionBaseView
            protected int getLayoutRes() {
                return R.layout.ui_component_selection_view_base_divider_with_logo;
            }
        });
        View dividerView = getDividerView();
        if (dividerView != null) {
            dividerView.setBackgroundResource(com.moneyfarm.designSystem.R.color.InterfaceNeutralLight);
        }
    }

    public final CustomLogoImageView getLogoView() {
        View findViewById = findViewById(R.id.logoView);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        return (CustomLogoImageView) findViewById;
    }

    private final RelativeLayout getView() {
        View findViewById = findViewById(R.id.selectionViewBG);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        return (RelativeLayout) findViewById;
    }

    public final void setImageUrl(ImageLoader imageLoader, String iconUrl, int iconPlaceholderRes) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        getLogoView().setVisibility(0);
        InstrumentLogoWrapper.load$default(InstrumentLogoWrapper.INSTANCE.into(getLogoView(), imageLoader), iconUrl, iconPlaceholderRes, 0, 4, null);
    }

    public final void setTag(String text, TagView.Style style, IconInterface icon) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(icon, "icon");
        TagView tagView = (TagView) findViewById(R.id.badge);
        tagView.setText(text);
        tagView.setStyle(style);
        TagView.setIcon$default(tagView, icon, null, 2, null);
        Intrinsics.checkNotNull(tagView);
        tagView.setVisibility(0);
    }

    public final void hideTag() {
        View findViewById = findViewById(R.id.badge);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        findViewById.setVisibility(8);
    }

    public static /* synthetic */ void setupMarginsView$default(CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupMarginsView");
        }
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
        cellSelectionDetailedCardSliceWithLogo.setupMarginsView(num, num2, num3, num4);
    }

    public final void setupMarginsView(Integer marginLeftRes, Integer marginTopRes, Integer marginRightRes, Integer marginBottomRes) {
        isNotAttached.setupMargins(getView(), marginLeftRes, marginTopRes, marginRightRes, marginBottomRes);
    }
}
