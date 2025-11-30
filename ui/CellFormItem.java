package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentCellFormItemBinding;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellFormItem.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ;\u0010\f\u001a\u00020\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\r2\b\b\u0001\u0010\u0014\u001a\u00020\nJ\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\u001c\u0010!\u001a\u00020\"2\b\b\u0001\u0010#\u001a\u00020\n2\b\b\u0002\u0010$\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020\"2\b\b\u0001\u0010#\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"J\b\u0010'\u001a\u00020\u0016H\u0016J\u0010\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*J\u0010\u0010+\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*J\u0010\u0010,\u001a\u00020\r2\b\b\u0001\u0010#\u001a\u00020\nJ\u000e\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*J\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0018J\b\u00105\u001a\u00020\rH\u0016J\u000e\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\u0018J\"\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u0018J\u0019\u0010;\u001a\u00020\r2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0002\u0010>J\n\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010\u0000J\u000e\u0010C\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u0018J\u000e\u0010D\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u0018J;\u0010E\u001a\u00020\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/moneyfarm/ui/CellFormItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setPaddingRes", "", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setPaddingBottomRes", "dimen", "mContent", "Lcom/moneyfarm/ui/FormItemView;", "mError", "", "mCollapseTopIfEmpty", "mCollapseBottomIfEmpty", "mAlterPaddingIfBottomCollapsed", "mRemovePaddingIfBottomCollapsed", "binding", "Lcom/moneyfarm/databinding/UiComponentCellFormItemBinding;", "inflateView", "onViewInflated", "inflateContent", "Landroid/view/View;", "resId", "attachToRoot", "setContent", "view", "getContent", "setLabelText", "text", "", "setOptionalText", "setOptionalIcon", "setOptionalOnClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setAssistiveText", "getAssistiveTextView", "Landroid/widget/TextView;", "setError", "error", "clearFocus", "collapseTopIfEmpty", "collapse", "collapseBottomIfEmpty", "alterPadding", "removePadding", "showKeyboard", "delay", "", "(Ljava/lang/Long;)V", "getInput", "Landroid/widget/EditText;", "setEditorActionNext", "nextCell", "enable", "elevate", "setContentWrapperMargin", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class CellFormItem extends FrameLayout {
    public static final int $stable = 8;
    private UiComponentCellFormItemBinding binding;
    private boolean mAlterPaddingIfBottomCollapsed;
    private boolean mCollapseBottomIfEmpty;
    private boolean mCollapseTopIfEmpty;
    private FormItemView mContent;
    private boolean mError;
    private boolean mRemovePaddingIfBottomCollapsed;

    public EditText getInput() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView(context);
    }

    public static /* synthetic */ void setPaddingRes$default(CellFormItem cellFormItem, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPaddingRes");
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
        cellFormItem.setPaddingRes(num, num2, num3, num4);
    }

    public final void setPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        if (getChildCount() < 0) {
            return;
        }
        View childAt = getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        isNotAttached.setPaddingRes(childAt, left, top, right, bottom);
    }

    public final void setPaddingBottomRes(int dimen) {
        if (getChildCount() < 0) {
            return;
        }
        View childAt = getChildAt(0);
        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), getResources().getDimensionPixelSize(dimen));
    }

    private final void inflateView(Context context) {
        UiComponentCellFormItemBinding inflate = UiComponentCellFormItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        onViewInflated(context);
    }

    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setContent(new FormItemView(context, null, 0, 6, null));
    }

    private final View inflateContent(int resId, boolean attachToRoot) {
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding = this.binding;
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding2 = null;
        if (uiComponentCellFormItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellFormItemBinding = null;
        }
        LayoutInflater from = LayoutInflater.from(uiComponentCellFormItemBinding.contentWrapper.getContext());
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding3 = this.binding;
        if (uiComponentCellFormItemBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentCellFormItemBinding2 = uiComponentCellFormItemBinding3;
        }
        View inflate = from.inflate(resId, uiComponentCellFormItemBinding2.contentWrapper, attachToRoot);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    static /* synthetic */ View inflateContent$default(CellFormItem cellFormItem, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateContent");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return cellFormItem.inflateContent(i, z);
    }

    public final View setContent(int resId) {
        return setContent(inflateContent$default(this, resId, false, 2, null));
    }

    public final View setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding = this.binding;
        FormItemView formItemView = null;
        if (uiComponentCellFormItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellFormItemBinding = null;
        }
        uiComponentCellFormItemBinding.contentWrapper.removeAllViews();
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding2 = this.binding;
        if (uiComponentCellFormItemBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellFormItemBinding2 = null;
        }
        uiComponentCellFormItemBinding2.contentWrapper.addView(view);
        if (view instanceof FormItemView) {
            this.mContent = (FormItemView) view;
        }
        FormItemView formItemView2 = this.mContent;
        if (formItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView2 = null;
        }
        formItemView2.setError(this.mError);
        FormItemView formItemView3 = this.mContent;
        if (formItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
        } else {
            formItemView = formItemView3;
        }
        formItemView.setOnBottomVisibilityChanged(new Function1() { // from class: com.moneyfarm.ui.CellFormItem$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit content$lambda$0;
                content$lambda$0 = CellFormItem.setContent$lambda$0(CellFormItem.this, ((Boolean) obj).booleanValue());
                return content$lambda$0;
            }
        });
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$0(CellFormItem cellFormItem, boolean z) {
        if ((cellFormItem.mAlterPaddingIfBottomCollapsed || cellFormItem.mRemovePaddingIfBottomCollapsed) && cellFormItem.getChildCount() > 0) {
            View childAt = cellFormItem.getChildAt(0);
            if (cellFormItem.mAlterPaddingIfBottomCollapsed) {
                childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), cellFormItem.getResources().getDimensionPixelSize(z ? R.dimen.CommonMargin12 : R.dimen.CommonMargin4));
            }
            if (cellFormItem.mRemovePaddingIfBottomCollapsed) {
                childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), z ? cellFormItem.getResources().getDimensionPixelSize(R.dimen.CommonMargin12) : 0);
            }
        }
        return Unit.INSTANCE;
    }

    public FormItemView getContent() {
        FormItemView formItemView = this.mContent;
        if (formItemView != null) {
            return formItemView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setLabelText(CharSequence text) {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.setLabelText(text);
    }

    public final void setOptionalText(CharSequence text) {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.setOptionalText(text);
    }

    public final void setOptionalIcon(int resId) {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.setOptionalIcon(resId);
    }

    public final void setOptionalOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.setOptionalOnClickListener(listener);
    }

    public final void setAssistiveText(CharSequence text) {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.setAssistiveText(text);
    }

    public final TextView getAssistiveTextView() {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        return formItemView.getAssistiveTextView();
    }

    public final void setError(boolean error) {
        this.mError = error;
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.setError(error);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.clearFocus();
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.clearFocus();
    }

    public final void collapseTopIfEmpty(boolean collapse) {
        this.mCollapseTopIfEmpty = collapse;
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.collapseTopIfEmpty(collapse);
    }

    public static /* synthetic */ void collapseBottomIfEmpty$default(CellFormItem cellFormItem, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapseBottomIfEmpty");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        cellFormItem.collapseBottomIfEmpty(z, z2, z3);
    }

    public final void collapseBottomIfEmpty(boolean collapse, boolean alterPadding, boolean removePadding) {
        this.mCollapseBottomIfEmpty = collapse;
        this.mAlterPaddingIfBottomCollapsed = alterPadding;
        this.mRemovePaddingIfBottomCollapsed = removePadding;
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.collapseBottomIfEmpty(collapse);
    }

    public static /* synthetic */ void showKeyboard$default(CellFormItem cellFormItem, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showKeyboard");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        cellFormItem.showKeyboard(l);
    }

    public void showKeyboard(Long delay) {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.showKeyboard(delay);
    }

    public final void setEditorActionNext(final CellFormItem nextCell) {
        EditText input = getInput();
        if (input != null) {
            input.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.moneyfarm.ui.CellFormItem$$ExternalSyntheticLambda1
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    boolean editorActionNext$lambda$1;
                    editorActionNext$lambda$1 = CellFormItem.setEditorActionNext$lambda$1(CellFormItem.this, this, textView, i, keyEvent);
                    return editorActionNext$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setEditorActionNext$lambda$1(CellFormItem cellFormItem, CellFormItem cellFormItem2, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5) {
            return false;
        }
        if (cellFormItem != null) {
            cellFormItem.showKeyboard(0L);
            return true;
        }
        CommonUtils.INSTANCE.closeKeyboard(cellFormItem2.getInput());
        return true;
    }

    public final void enable(boolean enable) {
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, getContent().getContent(), enable, false, 4, (Object) null);
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) getInput(), enable, false, 4, (Object) null);
        View content = getContent().getContent();
        if (content != null) {
            content.setFocusable(enable);
        }
        View content2 = getContent().getContent();
        if (content2 != null) {
            content2.setFocusableInTouchMode(enable);
        }
        EditText input = getInput();
        if (input != null) {
            input.setFocusable(enable);
        }
        EditText input2 = getInput();
        if (input2 != null) {
            input2.setFocusableInTouchMode(enable);
        }
        if (!enable) {
            setError(false);
            return;
        }
        EditText input3 = getInput();
        if (input3 != null) {
            input3.requestFocus();
        }
    }

    public final void elevate(boolean elevate) {
        FormItemView formItemView = this.mContent;
        if (formItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemView = null;
        }
        formItemView.elevate(elevate);
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setPadding(0, 0, 0, 0);
        }
    }

    public static /* synthetic */ void setContentWrapperMargin$default(CellFormItem cellFormItem, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setContentWrapperMargin");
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
        cellFormItem.setContentWrapperMargin(num, num2, num3, num4);
    }

    public final void setContentWrapperMargin(Integer left, Integer top, Integer right, Integer bottom) {
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding = this.binding;
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding2 = null;
        if (uiComponentCellFormItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellFormItemBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = uiComponentCellFormItemBinding.contentWrapper.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (left != null && marginLayoutParams != null) {
            marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(left.intValue());
        }
        if (top != null && marginLayoutParams != null) {
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(top.intValue());
        }
        if (right != null && marginLayoutParams != null) {
            marginLayoutParams.rightMargin = getResources().getDimensionPixelSize(right.intValue());
        }
        if (bottom != null && marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(bottom.intValue());
        }
        UiComponentCellFormItemBinding uiComponentCellFormItemBinding3 = this.binding;
        if (uiComponentCellFormItemBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentCellFormItemBinding2 = uiComponentCellFormItemBinding3;
        }
        uiComponentCellFormItemBinding2.contentWrapper.setLayoutParams(marginLayoutParams);
    }
}
