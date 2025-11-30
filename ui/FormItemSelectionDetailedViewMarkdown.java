package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.SelectionBaseView;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormItemSelectionDetailedViewMarkdown.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u001c\u001a\u00020\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u000f2\b\b\u0001\u0010 \u001a\u00020\nJ5\u0010!\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0003\u0010$\u001a\u00020\n2\b\b\u0003\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010)\u001a\u00020*J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020*J\u0010\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010\u0016J\u0014\u00100\u001a\u00020\u000f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020302J\u000e\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020*J\u000e\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020:J\u0006\u0010;\u001a\u00020*J\u0010\u0010<\u001a\u00020\u000f2\b\b\u0001\u0010 \u001a\u00020\nJ\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020\u000fJ\u000e\u0010@\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020*J\u0012\u0010A\u001a\u00020\u000f2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/moneyfarm/ui/FormItemSelectionDetailedViewMarkdown;", "Lcom/moneyfarm/ui/FormItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedViewMarkdown;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "setHeader", "txt", "", "getHeader", "setMarkdown", "getMarkdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "setFooter", "getFooter", "getFooterView", "Landroid/widget/TextView;", "setIcon", "resId", "setUniconsIconWithRoundBG", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconColorRes", "bgColorRes", "layoutGravity", "(Lcom/moneyfarm/ds/IconInterface;IILjava/lang/Integer;)V", "showChevron", "down", "", "showCheckbox", "checked", "partial", "setBadgeText", "badgeText", "setBadges", "badges", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "setStyle", "style", "Lcom/moneyfarm/ui/SelectionBaseView$Style;", "showRadioButton", "setOnCheckedChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/moneyfarm/ui/SelectionBaseView$OnCheckedChangeListener;", "isChecked", "setStateIcon", "getStateView", "Landroid/widget/ImageView;", "hideState", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FormItemSelectionDetailedViewMarkdown extends FormItemView {
    public static final int $stable = 8;
    private SelectionDetailedViewMarkdown mContent;

    @Override // com.moneyfarm.ui.FormItemView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemSelectionDetailedViewMarkdown(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemSelectionDetailedViewMarkdown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemSelectionDetailedViewMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.FormItemView
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = new SelectionDetailedViewMarkdown(context);
        this.mContent = selectionDetailedViewMarkdown;
        selectionDetailedViewMarkdown.setId(R.id.selection_detailed_view);
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown2 = this.mContent;
        if (selectionDetailedViewMarkdown2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown2 = null;
        }
        super.setContent(selectionDetailedViewMarkdown2);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public SelectionDetailedViewMarkdown getContent() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown != null) {
            return selectionDetailedViewMarkdown;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setHeader(CharSequence txt) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setHeader(txt);
    }

    public final CharSequence getHeader() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        return selectionDetailedViewMarkdown.getHeader();
    }

    public final void setMarkdown(CharSequence txt) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setMarkdown(txt);
    }

    public final MarkdownView getMarkdownView() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        return selectionDetailedViewMarkdown.getMarkdownView();
    }

    public final void setFooter(CharSequence txt) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setFooter(txt);
    }

    public final CharSequence getFooter() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        return selectionDetailedViewMarkdown.getFooter();
    }

    public final TextView getFooterView() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        return selectionDetailedViewMarkdown.getFooterView();
    }

    public final void setIcon(int resId) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        SelectionBaseView.setIcon$default(selectionDetailedViewMarkdown, resId, null, 2, null);
    }

    public static /* synthetic */ void setUniconsIconWithRoundBG$default(FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown, IconInterface iconInterface, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoStrong;
        }
        if ((i3 & 4) != 0) {
            i2 = com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoLightest;
        }
        if ((i3 & 8) != 0) {
            num = null;
        }
        formItemSelectionDetailedViewMarkdown.setUniconsIconWithRoundBG(iconInterface, i, i2, num);
    }

    public final void setUniconsIconWithRoundBG(IconInterface icon, int iconColorRes, int bgColorRes, Integer layoutGravity) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        SelectionBaseView.setUniconsIconWithRoundBG$default(selectionDetailedViewMarkdown, icon, 0, 0, iconColorRes, bgColorRes, layoutGravity, 6, null);
    }

    public static /* synthetic */ void showChevron$default(FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        formItemSelectionDetailedViewMarkdown.showChevron(z);
    }

    public final void showChevron(boolean down) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.showChevron(down);
    }

    public static /* synthetic */ void showCheckbox$default(FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        formItemSelectionDetailedViewMarkdown.showCheckbox(z, z2);
    }

    public final void showCheckbox(boolean checked, boolean partial) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.showCheckbox(checked, partial);
    }

    public final void setBadgeText(CharSequence badgeText) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setBadgeText(badgeText);
    }

    public final void setBadges(List<UiModelTag> badges) {
        Intrinsics.checkNotNullParameter(badges, "badges");
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setBadges(badges);
    }

    public final void setStyle(SelectionBaseView.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setStyle(style);
    }

    public final void showRadioButton(boolean checked) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        SelectionBaseView.showRadioButton$default(selectionDetailedViewMarkdown, checked, false, 2, null);
    }

    public final void setOnCheckedChangeListener(SelectionBaseView.OnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setOnCheckedChangeListener(listener);
    }

    public final boolean isChecked() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        return selectionDetailedViewMarkdown.isChecked();
    }

    public final void setStateIcon(int resId) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setStateIcon(resId);
    }

    public final ImageView getStateView() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        return selectionDetailedViewMarkdown.getStateView();
    }

    public final void hideState() {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.hideState();
    }

    public final void enabled(boolean enabled) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.enabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = this.mContent;
        if (selectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewMarkdown = null;
        }
        selectionDetailedViewMarkdown.setOnClickListener(l);
    }
}
