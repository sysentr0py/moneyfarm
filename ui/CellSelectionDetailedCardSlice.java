package com.moneyfarm.ui;

import android.content.Context;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.PrivateTextView;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.utils.ViewExtensionsKt;
import com.moneyfarm.ui.SelectionBaseView;
import com.rudderstack.android.sdk.core.ReportManager;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellSelectionDetailedCardSlice.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\r\u001a\u00020\u000eH\u0014J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\fJ\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018H\u0002JC\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010 \u001a\u00020\f¢\u0006\u0002\u0010!J9\u0010\"\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010#J-\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010'J\u001a\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010*\u001a\u00020+J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\fH\u0016J\u000e\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\fJ\u0006\u0010/\u001a\u00020\fJ\u0010\u00100\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\fH\u0016J\u0018\u00101\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\f2\u0006\u00102\u001a\u00020\fH\u0016J\u0006\u00103\u001a\u00020\u000eJ\u0010\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\fH\u0016J\u0012\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u000107H\u0016R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/moneyfarm/ui/CellSelectionDetailedCardSlice;", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dividerMargin", "mSwitcherChecked", "", "onViewInflated", "", "setupSlice", "first", "last", "withDivider", "getTapFeedback", "Landroid/view/ViewGroup;", "getDividerView", "Landroid/view/View;", "getSwitcherView", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "kotlin.jvm.PlatformType", "setValueLabel", "content", "", "textStyleRes", "textColorRes", "bgRes", "sensitive", "(Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "setFooterLabel", "(Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setSpannableValueLabel", "spannable", "Landroid/text/Spannable;", "(Landroid/text/Spannable;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setCta", "label", "style", "Lcom/moneyfarm/ds/components/models/LinkStyle;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setSwitcherChecked", "checked", "isSwitcherChecked", "showCheckbox", "showRadioButton", "preSelected", "showChevron", "down", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class CellSelectionDetailedCardSlice extends CellSelectionDetailed {
    public static final int $stable = 8;
    private final int dividerMargin;
    private boolean mSwitcherChecked;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailedCardSlice(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailedCardSlice(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelectionDetailedCardSlice(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dividerMargin = getResources().getDimensionPixelSize(R.dimen.dp1);
    }

    public /* synthetic */ CellSelectionDetailedCardSlice(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailed, com.moneyfarm.ui.CellSelection
    protected void onViewInflated() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            isNotAttached.setupPadding$default(childAt, null, Integer.valueOf(R.dimen.CommonMargin0), null, Integer.valueOf(R.dimen.CommonMargin0), 5, null);
        }
        final Context context = getContext();
        setContent(new SelectionDetailedView(context) { // from class: com.moneyfarm.ui.CellSelectionDetailedCardSlice$onViewInflated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, 6, null);
                Intrinsics.checkNotNull(context);
            }

            @Override // com.moneyfarm.ui.SelectionBaseView
            protected int getLayoutRes() {
                return R.layout.ui_component_selection_view_base_divider;
            }
        });
        View dividerView = getDividerView();
        if (dividerView != null) {
            dividerView.setBackgroundResource(com.moneyfarm.designSystem.R.color.InterfaceNeutralLight);
        }
    }

    public static /* synthetic */ void setupSlice$default(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupSlice");
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        cellSelectionDetailedCardSlice.setupSlice(z, z2, z3);
    }

    public final void setupSlice(boolean first, boolean last, boolean withDivider) {
        if (first && last) {
            DSExtensionsKt.setCardBackgroundColorRes(getContent(), com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular);
            getContent().setBackgroundResource(R.drawable.card_slice_single);
            getContent().setForeground(ContextCompat.getDrawable(getContext(), R.drawable.card_slice_single_foreground));
        } else if (first) {
            DSExtensionsKt.setCardBackgroundColorRes(getContent(), com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular);
            getContent().setBackgroundResource(R.drawable.card_slice_top);
            getContent().setForeground(ContextCompat.getDrawable(getContext(), R.drawable.card_slice_top_foreground));
        } else if (last) {
            DSExtensionsKt.setCardBackgroundColorRes(getContent(), com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular);
            getContent().setBackgroundResource(R.drawable.card_slice_bottom);
            getContent().setForeground(ContextCompat.getDrawable(getContext(), R.drawable.card_slice_bottom_foreground));
        } else {
            DSExtensionsKt.setCardBackgroundColorRes(getContent(), com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular);
            getContent().setBackgroundResource(R.drawable.card_slice_middle);
            getContent().setForeground(ContextCompat.getDrawable(getContext(), R.drawable.card_slice_middle_foreground));
        }
        ViewGroup tapFeedback = getTapFeedback();
        if (tapFeedback != null) {
            ViewGroup.LayoutParams layoutParams = tapFeedback.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = last ? 0 : this.dividerMargin;
                tapFeedback.setLayoutParams(marginLayoutParams);
            }
        }
        View dividerView = getDividerView();
        if (dividerView != null) {
            dividerView.setVisibility((last || !withDivider) ? 8 : 0);
        }
    }

    private final ViewGroup getTapFeedback() {
        return (ViewGroup) getContent().findViewById(R.id.tapFeedback);
    }

    public final View getDividerView() {
        return getContent().findViewById(R.id.bottomDivider);
    }

    private final SwitchMaterial getSwitcherView() {
        return (SwitchMaterial) getContent().findViewById(R.id.switcher);
    }

    public static /* synthetic */ void setValueLabel$default(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, CharSequence charSequence, Integer num, Integer num2, Integer num3, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setValueLabel");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        cellSelectionDetailedCardSlice.setValueLabel(charSequence, num, num2, num3, z);
    }

    public final void setValueLabel(CharSequence content, Integer textStyleRes, Integer textColorRes, Integer bgRes, boolean sensitive) {
        PrivateTextView privateTextView = (PrivateTextView) findViewById(R.id.valueLabel);
        Intrinsics.checkNotNull(privateTextView);
        PrivateTextView privateTextView2 = privateTextView;
        DSExtensionsKt.setTextAndHideIfEmpty(privateTextView2, content);
        if (textStyleRes != null) {
            DSExtensionsKt.setTextStyle(privateTextView2, textStyleRes);
        }
        if (textColorRes != null) {
            DSExtensionsKt.setTextColorRes(privateTextView2, textColorRes.intValue());
        }
        if (bgRes != null) {
            privateTextView.setBackgroundResource(bgRes.intValue());
        }
        ViewExtensionsKt.setIsSensitive(privateTextView, sensitive);
    }

    public static /* synthetic */ void setFooterLabel$default(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, CharSequence charSequence, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooterLabel");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        cellSelectionDetailedCardSlice.setFooterLabel(charSequence, num, num2, num3);
    }

    public final void setFooterLabel(CharSequence content, Integer textStyleRes, Integer textColorRes, Integer bgRes) {
        TextView textView = (TextView) findViewById(R.id.footerLabel);
        Intrinsics.checkNotNull(textView);
        DSExtensionsKt.setTextAndHideIfEmpty(textView, content);
        if (textStyleRes != null) {
            DSExtensionsKt.setTextStyle(textView, textStyleRes);
        }
        if (textColorRes != null) {
            DSExtensionsKt.setTextColorRes(textView, textColorRes.intValue());
        }
        if (bgRes != null) {
            textView.setBackgroundResource(bgRes.intValue());
        }
    }

    public static /* synthetic */ void setSpannableValueLabel$default(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, Spannable spannable, Integer num, Integer num2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSpannableValueLabel");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        cellSelectionDetailedCardSlice.setSpannableValueLabel(spannable, num, num2);
    }

    public final void setSpannableValueLabel(Spannable spannable, Integer textStyleRes, Integer bgRes) {
        PrivateTextView privateTextView = (PrivateTextView) findViewById(R.id.valueLabel);
        privateTextView.setText(spannable);
        if (textStyleRes != null) {
            Intrinsics.checkNotNull(privateTextView);
            DSExtensionsKt.setTextStyle(privateTextView, textStyleRes);
        }
        if (bgRes != null) {
            privateTextView.setBackgroundResource(bgRes.intValue());
        }
        privateTextView.setPrivateModeOverride(false);
    }

    public static /* synthetic */ void setCta$default(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, CharSequence charSequence, LinkStyle linkStyle, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCta");
        }
        if ((i & 2) != 0) {
            linkStyle = LinkStyle.Small;
        }
        cellSelectionDetailedCardSlice.setCta(charSequence, linkStyle);
    }

    public final void setCta(CharSequence label, LinkStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        LinkSimple linkSimple = (LinkSimple) findViewById(R.id.cta);
        Intrinsics.checkNotNull(linkSimple);
        DSExtensionsKt.setTextAndHideIfEmpty(linkSimple, label);
        linkSimple.setStyle(style);
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailed
    public void enabled(boolean enabled) {
        super.enabled(enabled);
        getSwitcherView().setEnabled(enabled);
    }

    public final void setSwitcherChecked(boolean checked) {
        SelectionBaseView.OnCheckedChangeListener onCheckedChangeListener;
        SwitchMaterial switcherView = getSwitcherView();
        boolean z = checked != this.mSwitcherChecked;
        switcherView.setVisibility(0);
        this.mSwitcherChecked = checked;
        switcherView.setChecked(checked);
        getContent().getStateView().setVisibility(8);
        if (!z || (onCheckedChangeListener = getContent().getMOnCheckedChangeListener()) == null) {
            return;
        }
        onCheckedChangeListener.onCheckedChanged(this.mSwitcherChecked);
    }

    /* renamed from: isSwitcherChecked, reason: from getter */
    public final boolean getMSwitcherChecked() {
        return this.mSwitcherChecked;
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailed
    public void showCheckbox(boolean checked) {
        super.showCheckbox(checked);
        getSwitcherView().setVisibility(8);
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailed
    public void showRadioButton(boolean checked, boolean preSelected) {
        super.showRadioButton(checked, preSelected);
        getSwitcherView().setVisibility(8);
    }

    public final void showChevron() {
        showChevron(false);
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailed
    public void showChevron(boolean down) {
        super.showChevron(down);
        getSwitcherView().setVisibility(8);
    }

    @Override // com.moneyfarm.ui.CellSelectionDetailed, android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        super.setOnClickListener(l);
        getSwitcherView().setOnClickListener(l);
    }
}
