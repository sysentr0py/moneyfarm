package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.SelectionBaseView;
import com.rudderstack.android.sdk.core.ReportManager;
import defpackage.IconSpecs;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellSelectionDetailed.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J;\u0010\u0010\u001a\u00020\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0015J;\u0010\u0016\u001a\u00020\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016J\u001a\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001dJ\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010$\u001a\u00020\u001dJ\u0006\u0010%\u001a\u00020\"J\u001a\u0010&\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010'\u001a\u00020\u001dJ\u0006\u0010(\u001a\u00020\"J,\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\n2\b\b\u0002\u0010-\u001a\u00020\n2\b\b\u0001\u0010.\u001a\u00020\nJG\u0010/\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\n2\b\b\u0002\u0010-\u001a\u00020\n2\b\b\u0001\u0010.\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\u001f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u00102JI\u00103\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010,\u001a\u00020\n2\b\b\u0002\u00104\u001a\u00020\n2\b\b\u0003\u0010.\u001a\u00020\n2\b\b\u0003\u00105\u001a\u00020\n2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u00107J!\u00108\u001a\u00020\u000f2\b\b\u0001\u00109\u001a\u00020\n2\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010:J\u0006\u0010;\u001a\u00020<J\u0012\u0010=\u001a\u00020\u000f2\b\b\u0002\u0010>\u001a\u00020\u001fH\u0016J\u0010\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u001fH\u0016J\u001a\u0010A\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u001f2\b\b\u0002\u0010B\u001a\u00020\u001fH\u0016J\u000e\u0010C\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020EJ\b\u0010F\u001a\u00020\u001fH\u0016J+\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\n2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010IJ\u000e\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020LJ\u0010\u0010J\u001a\u00020\u000f2\b\b\u0001\u00109\u001a\u00020\nJ\u0006\u0010M\u001a\u00020<J\u0006\u0010N\u001a\u00020\u000fJ\u0010\u0010O\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u001fH\u0016J\u0012\u0010P\u001a\u00020\u000f2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0010\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u001fH\u0016J\b\u0010U\u001a\u00020\u001fH\u0016J\u000e\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020XJ\u0010\u0010Y\u001a\u00020\u000f2\b\u0010Z\u001a\u0004\u0018\u00010[J\u0014\u0010\\\u001a\u00020\u000f2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020_0^J\u000e\u0010`\u001a\u00020\u000f2\u0006\u0010a\u001a\u00020\nR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/moneyfarm/ui/CellSelectionDetailed;", "Lcom/moneyfarm/ui/CellSelection;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedView;", "onViewInflated", "", "setupInnerMargins", "marginLeftRes", "marginTopRes", "marginRightRes", "marginBottomRes", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setupMargins", "setContent", "view", "Landroid/view/View;", "getContent", "setHeader", "txt", "", "sensitive", "", "getHeader", "getHeaderView", "Landroid/widget/TextView;", "setText", "getText", "getTextView", "setFooter", "getFooter", "getFooterView", "setUniconsIcon", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconSizeDp", "iconPaddingDp", "iconColorRes", "setUniconsIconWithBadge", "showBadge", "badgeCount", "(Lcom/moneyfarm/ds/IconInterface;IIIZLjava/lang/Integer;)V", "setUniconsIconWithRoundBG", "bgSizeDp", "bgColorRes", "layoutGravity", "(Lcom/moneyfarm/ds/IconInterface;IIIILjava/lang/Integer;)V", "setIcon", "resId", "(ILjava/lang/Integer;)V", "getIconView", "Landroid/widget/ImageView;", "showChevron", "down", "showCheckbox", "checked", "showRadioButton", "preSelected", "setOnCheckedChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/moneyfarm/ui/SelectionBaseView$OnCheckedChangeListener;", "isChecked", "setupStateIcon", "gravity", "(ILjava/lang/Integer;Ljava/lang/Integer;)V", "setStateIcon", "drawable", "Landroid/graphics/drawable/Drawable;", "getStateView", "hideState", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "setClickable", "clickable", "isClickable", "setStyle", "style", "Lcom/moneyfarm/ui/SelectionBaseView$Style;", "setBadgeText", "badgeText", "", "setBadges", "badges", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "setTextMaxLines", "value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class CellSelectionDetailed extends CellSelection {
    public static final int $stable = 8;
    private SelectionDetailedView mContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailed(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailed(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailed(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellSelection
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setContent(new SelectionDetailedView(context, null, 0, 6, null));
    }

    public static /* synthetic */ void setupInnerMargins$default(CellSelectionDetailed cellSelectionDetailed, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupInnerMargins");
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
        cellSelectionDetailed.setupInnerMargins(num, num2, num3, num4);
    }

    public final void setupInnerMargins(Integer marginLeftRes, Integer marginTopRes, Integer marginRightRes, Integer marginBottomRes) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        isNotAttached.setupMargins(selectionDetailedView.getContent(), marginLeftRes, marginTopRes, marginRightRes, marginBottomRes);
    }

    public static /* synthetic */ void setupMargins$default(CellSelectionDetailed cellSelectionDetailed, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupMargins");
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
        cellSelectionDetailed.setupMargins(num, num2, num3, num4);
    }

    public final void setupMargins(Integer marginLeftRes, Integer marginTopRes, Integer marginRightRes, Integer marginBottomRes) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        isNotAttached.setupMargins(selectionDetailedView, marginLeftRes, marginTopRes, marginRightRes, marginBottomRes);
    }

    @Override // com.moneyfarm.ui.CellSelection
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SelectionDetailedView selectionDetailedView = null;
        SelectionDetailedView selectionDetailedView2 = view instanceof SelectionDetailedView ? (SelectionDetailedView) view : null;
        if (selectionDetailedView2 == null) {
            throw new IllegalArgumentException("Argument view: View must be a SelectionDetailedView");
        }
        this.mContent = selectionDetailedView2;
        if (selectionDetailedView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView2 = null;
        }
        selectionDetailedView2.setId(R.id.selection_detailed_view);
        SelectionDetailedView selectionDetailedView3 = this.mContent;
        if (selectionDetailedView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
        } else {
            selectionDetailedView = selectionDetailedView3;
        }
        super.setContent(selectionDetailedView);
    }

    @Override // com.moneyfarm.ui.CellSelection
    public SelectionDetailedView getContent() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView != null) {
            return selectionDetailedView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public static /* synthetic */ void setHeader$default(CellSelectionDetailed cellSelectionDetailed, CharSequence charSequence, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeader");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        cellSelectionDetailed.setHeader(charSequence, z);
    }

    public final void setHeader(CharSequence txt, boolean sensitive) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionDetailedView.setHeader$default(selectionDetailedView, txt, null, sensitive, 2, null);
    }

    public final CharSequence getHeader() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.m21243getHeader();
    }

    public final TextView getHeaderView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getHeaderView();
    }

    public final void setText(CharSequence txt) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionDetailedView.setText$default(selectionDetailedView, txt, null, null, 6, null);
    }

    public final CharSequence getText() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.m21244getText();
    }

    public final TextView getTextView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getTextView();
    }

    public static /* synthetic */ void setFooter$default(CellSelectionDetailed cellSelectionDetailed, CharSequence charSequence, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooter");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        cellSelectionDetailed.setFooter(charSequence, z);
    }

    public final void setFooter(CharSequence txt, boolean sensitive) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionDetailedView.setFooter$default(selectionDetailedView, txt, null, sensitive, 2, null);
    }

    public final CharSequence getFooter() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.m21242getFooter();
    }

    public final TextView getFooterView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getFooterView();
    }

    public static /* synthetic */ void setUniconsIcon$default(CellSelectionDetailed cellSelectionDetailed, IconInterface iconInterface, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUniconsIcon");
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        cellSelectionDetailed.setUniconsIcon(iconInterface, i, i2, i3);
    }

    public final void setUniconsIcon(IconInterface icon, int iconSizeDp, int iconPaddingDp, int iconColorRes) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionBaseView.setUniconsIcon$default(selectionDetailedView, icon, iconSizeDp, iconPaddingDp, iconColorRes, null, 16, null);
    }

    public static /* synthetic */ void setUniconsIconWithBadge$default(CellSelectionDetailed cellSelectionDetailed, IconInterface iconInterface, int i, int i2, int i3, boolean z, Integer num, int i4, Object obj) {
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
        boolean z2 = z;
        if ((i4 & 32) != 0) {
            num = null;
        }
        cellSelectionDetailed.setUniconsIconWithBadge(iconInterface, i, i5, i3, z2, num);
    }

    public final void setUniconsIconWithBadge(IconInterface icon, int iconSizeDp, int iconPaddingDp, int iconColorRes, boolean showBadge, Integer badgeCount) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionBaseView.setUniconsIconWithBadge$default(selectionDetailedView, icon, iconSizeDp, iconPaddingDp, iconColorRes, showBadge, badgeCount, null, 64, null);
    }

    public static /* synthetic */ void setUniconsIconWithRoundBG$default(CellSelectionDetailed cellSelectionDetailed, IconInterface iconInterface, int i, int i2, int i3, int i4, Integer num, int i5, Object obj) {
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
        cellSelectionDetailed.setUniconsIconWithRoundBG(iconInterface, i6, i7, i8, i9, num);
    }

    public final void setUniconsIconWithRoundBG(IconInterface icon, int iconSizeDp, int bgSizeDp, int iconColorRes, int bgColorRes, Integer layoutGravity) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setUniconsIconWithRoundBG(icon, iconSizeDp, bgSizeDp, iconColorRes, bgColorRes, layoutGravity);
    }

    public static /* synthetic */ void setIcon$default(CellSelectionDetailed cellSelectionDetailed, int i, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setIcon");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        cellSelectionDetailed.setIcon(i, num);
    }

    public final void setIcon(int resId, Integer iconColorRes) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setIcon(resId, iconColorRes);
    }

    public final ImageView getIconView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getIconView();
    }

    public static /* synthetic */ void showChevron$default(CellSelectionDetailed cellSelectionDetailed, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showChevron");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        cellSelectionDetailed.showChevron(z);
    }

    public void showChevron(boolean down) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.showChevron(down);
    }

    public void showCheckbox(boolean checked) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionBaseView.showCheckbox$default(selectionDetailedView, checked, false, 2, null);
    }

    public static /* synthetic */ void showRadioButton$default(CellSelectionDetailed cellSelectionDetailed, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showRadioButton");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        cellSelectionDetailed.showRadioButton(z, z2);
    }

    public void showRadioButton(boolean checked, boolean preSelected) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.showRadioButton(checked, preSelected);
    }

    public final void setOnCheckedChangeListener(SelectionBaseView.OnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setOnCheckedChangeListener(listener);
    }

    public boolean isChecked() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.isChecked();
    }

    public static /* synthetic */ void setupStateIcon$default(CellSelectionDetailed cellSelectionDetailed, int i, Integer num, Integer num2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupStateIcon");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        cellSelectionDetailed.setupStateIcon(i, num, num2);
    }

    public final void setupStateIcon(int gravity, Integer marginTopRes, Integer marginBottomRes) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setupStateIcon(gravity, marginTopRes, marginBottomRes);
    }

    public final void setStateIcon(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setStateIcon(drawable);
    }

    public final void setStateIcon(int resId) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setStateIcon(resId);
    }

    public final ImageView getStateView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getStateView();
    }

    public final void hideState() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.hideState();
    }

    public void enabled(boolean enabled) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.enabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setOnClickListener(l);
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setClickable(clickable);
    }

    @Override // android.view.View
    public boolean isClickable() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.isClickable();
    }

    public final void setStyle(SelectionBaseView.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setStyle(style);
    }

    public final void setBadgeText(String badgeText) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setBadgeText(badgeText);
    }

    public final void setBadges(List<UiModelTag> badges) {
        Intrinsics.checkNotNullParameter(badges, "badges");
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setBadges(badges);
    }

    public final void setTextMaxLines(int value) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        TextView textView = selectionDetailedView.getTextView();
        textView.setMaxLines(value);
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }
}
