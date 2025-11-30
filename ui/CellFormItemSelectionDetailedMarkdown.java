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

/* compiled from: CellFormItemSelectionDetailedMarkdown.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\nJ5\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0003\u0010!\u001a\u00020\n2\b\b\u0003\u0010\"\u001a\u00020\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u000f2\b\b\u0002\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010\u0013J\u0014\u0010*\u001a\u00020\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,J\u000e\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u000200J\u0018\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020'2\b\b\u0002\u00103\u001a\u00020'J\u000e\u00104\u001a\u00020\u000f2\u0006\u00102\u001a\u00020'J\u000e\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u00020'J\u0010\u00109\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\nJ\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020\u000fJ\u000e\u0010=\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020'J\u0012\u0010>\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/moneyfarm/ui/CellFormItemSelectionDetailedMarkdown;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/FormItemSelectionDetailedViewMarkdown;", "onViewInflated", "", "getContent", "setHeader", "txt", "", "getHeader", "setMarkdown", "getMarkdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "setFooter", "getFooter", "getFooterView", "Landroid/widget/TextView;", "setIcon", "resId", "setUniconsIconWithRoundBG", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconColorRes", "bgColorRes", "layoutGravity", "(Lcom/moneyfarm/ds/IconInterface;IILjava/lang/Integer;)V", "showChevron", "down", "", "setBadgeText", "badgeText", "setBadges", "badges", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "setStyle", "style", "Lcom/moneyfarm/ui/SelectionBaseView$Style;", "showCheckbox", "checked", "partial", "showRadioButton", "setOnCheckedChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/moneyfarm/ui/SelectionBaseView$OnCheckedChangeListener;", "isChecked", "setStateIcon", "getStateView", "Landroid/widget/ImageView;", "hideState", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormItemSelectionDetailedMarkdown extends CellFormItem {
    public static final int $stable = 8;
    private FormItemSelectionDetailedViewMarkdown mContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionDetailedMarkdown(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionDetailedMarkdown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionDetailedMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = new FormItemSelectionDetailedViewMarkdown(context);
        this.mContent = formItemSelectionDetailedViewMarkdown;
        formItemSelectionDetailedViewMarkdown.setId(R.id.form_item_selection_detailed_view);
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown2 = this.mContent;
        if (formItemSelectionDetailedViewMarkdown2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown2 = null;
        }
        setContent(formItemSelectionDetailedViewMarkdown2);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemSelectionDetailedViewMarkdown getContent() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown != null) {
            return formItemSelectionDetailedViewMarkdown;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setHeader(CharSequence txt) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setHeader(txt);
    }

    public final CharSequence getHeader() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        return formItemSelectionDetailedViewMarkdown.getHeader();
    }

    public final void setMarkdown(CharSequence txt) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setMarkdown(txt);
    }

    public final MarkdownView getMarkdownView() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        return formItemSelectionDetailedViewMarkdown.getMarkdownView();
    }

    public final void setFooter(CharSequence txt) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setFooter(txt);
    }

    public final CharSequence getFooter() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        return formItemSelectionDetailedViewMarkdown.getFooter();
    }

    public final TextView getFooterView() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        return formItemSelectionDetailedViewMarkdown.getFooterView();
    }

    public final void setIcon(int resId) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setIcon(resId);
    }

    public static /* synthetic */ void setUniconsIconWithRoundBG$default(CellFormItemSelectionDetailedMarkdown cellFormItemSelectionDetailedMarkdown, IconInterface iconInterface, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoStrong;
        }
        if ((i3 & 4) != 0) {
            i2 = com.moneyfarm.designSystem.R.color.InterfaceFeedbackInfoLightest;
        }
        if ((i3 & 8) != 0) {
            num = null;
        }
        cellFormItemSelectionDetailedMarkdown.setUniconsIconWithRoundBG(iconInterface, i, i2, num);
    }

    public final void setUniconsIconWithRoundBG(IconInterface icon, int iconColorRes, int bgColorRes, Integer layoutGravity) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setUniconsIconWithRoundBG(icon, iconColorRes, bgColorRes, layoutGravity);
    }

    public static /* synthetic */ void showChevron$default(CellFormItemSelectionDetailedMarkdown cellFormItemSelectionDetailedMarkdown, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cellFormItemSelectionDetailedMarkdown.showChevron(z);
    }

    public final void showChevron(boolean down) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.showChevron(down);
    }

    public final void setBadgeText(CharSequence badgeText) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setBadgeText(badgeText);
    }

    public final void setBadges(List<UiModelTag> badges) {
        Intrinsics.checkNotNullParameter(badges, "badges");
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setBadges(badges);
    }

    public final void setStyle(SelectionBaseView.Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setStyle(style);
    }

    public static /* synthetic */ void showCheckbox$default(CellFormItemSelectionDetailedMarkdown cellFormItemSelectionDetailedMarkdown, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        cellFormItemSelectionDetailedMarkdown.showCheckbox(z, z2);
    }

    public final void showCheckbox(boolean checked, boolean partial) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.showCheckbox(checked, partial);
    }

    public final void showRadioButton(boolean checked) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.showRadioButton(checked);
    }

    public final void setOnCheckedChangeListener(SelectionBaseView.OnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setOnCheckedChangeListener(listener);
    }

    public final boolean isChecked() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        return formItemSelectionDetailedViewMarkdown.isChecked();
    }

    public final void setStateIcon(int resId) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setStateIcon(resId);
    }

    public final ImageView getStateView() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        return formItemSelectionDetailedViewMarkdown.getStateView();
    }

    public final void hideState() {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.hideState();
    }

    public final void enabled(boolean enabled) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.enabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        FormItemSelectionDetailedViewMarkdown formItemSelectionDetailedViewMarkdown = this.mContent;
        if (formItemSelectionDetailedViewMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedViewMarkdown = null;
        }
        formItemSelectionDetailedViewMarkdown.setOnClickListener(l);
    }
}
