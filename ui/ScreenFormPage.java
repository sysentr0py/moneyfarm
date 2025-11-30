package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.databinding.UiComponentScreenFormPageBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ui.common.CellFormItemType;
import defpackage.TYPE_HEADER;
import io.sentry.Session;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScreenFormPage.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0016\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0017\u001a\u00020\u0018JR\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00142\b\b\u0003\u0010\"\u001a\u00020\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$J\u0006\u0010%\u001a\u00020\u0012J\u0018\u0010&\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/ui/ScreenFormPage;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "binding", "Lcom/moneyfarm/databinding/UiComponentScreenFormPageBinding;", "getHeader", "setTitle", "", "txt", "", "setSubtitle", "setMarkdown", "addSelection", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "addCell", "Lcom/moneyfarm/ui/CellFormItem;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "type", "Lcom/moneyfarm/ui/common/CellFormItemType;", "labelText", "assistiveText", "optionalText", "optionalIcon", "optionalOnClickListener", "Landroid/view/View$OnClickListener;", "removeAllCells", "selectWithRadioButton", "view", "Landroid/view/View;", "checked", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScreenFormPage extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentScreenFormPageBinding binding;
    private final HeaderSimpleMarkdown mHeader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenFormPage(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mHeader = new HeaderSimpleMarkdown(context2, null, 0, 6, null);
        UiComponentScreenFormPageBinding inflate = UiComponentScreenFormPageBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        removeAllCells();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenFormPage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mHeader = new HeaderSimpleMarkdown(context2, null, 0, 6, null);
        UiComponentScreenFormPageBinding inflate = UiComponentScreenFormPageBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        removeAllCells();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenFormPage(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mHeader = new HeaderSimpleMarkdown(context2, null, 0, 6, null);
        UiComponentScreenFormPageBinding inflate = UiComponentScreenFormPageBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        removeAllCells();
    }

    /* renamed from: getHeader, reason: from getter */
    public final HeaderSimpleMarkdown getMHeader() {
        return this.mHeader;
    }

    public final void setTitle(CharSequence txt) {
        HeaderBaseMarkdown.setTitle$default(this.mHeader, txt, 0, 2, null);
    }

    public final void setSubtitle(CharSequence txt) {
        HeaderBaseMarkdown.setSubtitle$default(this.mHeader, txt, 0, 2, null);
    }

    public final void setMarkdown(CharSequence txt) {
        HeaderBaseMarkdown.setMarkdown$default(this.mHeader, txt, 0, null, 6, null);
    }

    public final CellSelectionDetailed addSelection() {
        LinearLayout contentWrapper = this.binding.contentWrapper;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        return TYPE_HEADER.addSelection(contentWrapper);
    }

    public static /* synthetic */ CellFormItem addCell$default(ScreenFormPage screenFormPage, Fragment fragment, CellFormItemType cellFormItemType, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, View.OnClickListener onClickListener, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            charSequence = null;
        }
        if ((i2 & 8) != 0) {
            charSequence2 = null;
        }
        if ((i2 & 16) != 0) {
            charSequence3 = null;
        }
        if ((i2 & 32) != 0) {
            i = 0;
        }
        if ((i2 & 64) != 0) {
            onClickListener = null;
        }
        return screenFormPage.addCell(fragment, cellFormItemType, charSequence, charSequence2, charSequence3, i, onClickListener);
    }

    public final CellFormItem addCell(Fragment fragment, CellFormItemType type, CharSequence labelText, CharSequence assistiveText, CharSequence optionalText, int optionalIcon, View.OnClickListener optionalOnClickListener) {
        Intrinsics.checkNotNullParameter(type, "type");
        LinearLayout contentWrapper = this.binding.contentWrapper;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        return TYPE_HEADER.addCell(fragment, contentWrapper, type, labelText, assistiveText, optionalText, optionalIcon, optionalOnClickListener);
    }

    public final void removeAllCells() {
        this.binding.contentWrapper.removeAllViews();
        this.binding.contentWrapper.addView(this.mHeader);
    }

    public final void selectWithRadioButton(View view, boolean checked) {
        int childCount = this.binding.contentWrapper.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.binding.contentWrapper.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            int i2 = (Intrinsics.areEqual(childAt, view) && checked) ? R.drawable.ic_radio_button_filled : R.drawable.ic_radio_button_empty;
            if (childAt instanceof SelectionDetailedView) {
                ((SelectionDetailedView) childAt).setStateIcon(i2);
            } else if (childAt instanceof CellSelectionDetailed) {
                ((CellSelectionDetailed) childAt).getContent().setStateIcon(i2);
            }
        }
    }
}
