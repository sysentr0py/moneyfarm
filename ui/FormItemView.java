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
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentFormItemViewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormItemView.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0014J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010%\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010&\u001a\u00020\r2\b\b\u0001\u0010'\u001a\u00020\u0007J\u000e\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$J\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0010J\b\u00100\u001a\u00020\rH\u0016J\b\u00101\u001a\u00020\rH\u0002J\b\u00102\u001a\u00020\rH\u0002J\u000e\u00103\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0010J\u000e\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0010J\u0017\u00106\u001a\u00020\r2\n\b\u0002\u00107\u001a\u0004\u0018\u000108¢\u0006\u0002\u00109J;\u0010:\u001a\u00020\r2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010?J;\u0010@\u001a\u00020\r2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010?J;\u0010A\u001a\u00020\r2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010?J\u0010\u0010B\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u0010H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006C"}, d2 = {"Lcom/moneyfarm/ui/FormItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentFormItemViewBinding;", "inflateView", "", "onViewInflated", "mCollapseTopIfEmpty", "", "mCollapseBottomIfEmpty", "onTopVisibilityChanged", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "visible", "onBottomVisibilityChanged", "getOnBottomVisibilityChanged", "()Lkotlin/jvm/functions/Function1;", "setOnBottomVisibilityChanged", "(Lkotlin/jvm/functions/Function1;)V", "setContent", "view", "Landroid/view/View;", "getContent", "getContentWrapper", "Landroid/view/ViewGroup;", "setLabelText", "text", "", "setOptionalText", "setOptionalIcon", "resId", "setOptionalOnClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setAssistiveText", "getAssistiveTextView", "Landroid/widget/TextView;", "setError", "error", "clearFocus", "checkTopVisibility", "checkBottomVisibility", "collapseTopIfEmpty", "collapse", "collapseBottomIfEmpty", "showKeyboard", "delay", "", "(Ljava/lang/Long;)V", "setContentWrapperMargin", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setTopContentWrapperMargin", "setAssistiveTextMargin", "elevate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class FormItemView extends FrameLayout {
    public static final int $stable = 8;
    private UiComponentFormItemViewBinding binding;
    private boolean mCollapseBottomIfEmpty;
    private boolean mCollapseTopIfEmpty;
    private Function1<? super Boolean, Unit> onBottomVisibilityChanged;
    private Function1<? super Boolean, Unit> onTopVisibilityChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    protected void onViewInflated() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    public /* synthetic */ FormItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void inflateView() {
        UiComponentFormItemViewBinding inflate = UiComponentFormItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        onViewInflated();
    }

    public final Function1<Boolean, Unit> getOnBottomVisibilityChanged() {
        return this.onBottomVisibilityChanged;
    }

    public final void setOnBottomVisibilityChanged(Function1<? super Boolean, Unit> function1) {
        this.onBottomVisibilityChanged = function1;
    }

    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        uiComponentFormItemViewBinding.contentWrapper.removeAllViews();
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        uiComponentFormItemViewBinding2.contentWrapper.addView(view);
    }

    public View getContent() {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        if (uiComponentFormItemViewBinding.contentWrapper.getChildCount() <= 0) {
            return null;
        }
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        return uiComponentFormItemViewBinding2.contentWrapper.getChildAt(0);
    }

    public final ViewGroup getContentWrapper() {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        FrameLayout contentWrapper = uiComponentFormItemViewBinding.contentWrapper;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        return contentWrapper;
    }

    public final void setLabelText(CharSequence text) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        uiComponentFormItemViewBinding.label.setText(text);
        checkTopVisibility();
    }

    public final void setOptionalText(CharSequence text) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        uiComponentFormItemViewBinding.optionalLabel.setText(text);
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        uiComponentFormItemViewBinding2.optionalLabel.setVisibility((text == null || text.length() == 0) ? 8 : 0);
        checkTopVisibility();
    }

    public final void setOptionalIcon(int resId) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        uiComponentFormItemViewBinding.optionalIcon.setImageResource(resId);
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        uiComponentFormItemViewBinding2.optionalIcon.setVisibility(resId != 0 ? 0 : 8);
        checkTopVisibility();
    }

    public final void setOptionalOnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        uiComponentFormItemViewBinding.optional.setOnClickListener(listener);
        CustomizationUtils.Companion companion = CustomizationUtils.INSTANCE;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        companion.setAlphaSelector(uiComponentFormItemViewBinding2.optional);
    }

    public final void setAssistiveText(CharSequence text) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        uiComponentFormItemViewBinding.assistiveText.setText(text);
        checkBottomVisibility();
    }

    public final TextView getAssistiveTextView() {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        TextView assistiveText = uiComponentFormItemViewBinding.assistiveText;
        Intrinsics.checkNotNullExpressionValue(assistiveText, "assistiveText");
        return assistiveText;
    }

    public final void setError(boolean error) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        TextView assistiveText = uiComponentFormItemViewBinding.assistiveText;
        Intrinsics.checkNotNullExpressionValue(assistiveText, "assistiveText");
        DSExtensionsKt.setTextColorRes(assistiveText, error ? R.color.TextLabelNegative : R.color.TextLabelLight);
        View content = getContent();
        InputBaseField inputBaseField = content instanceof InputBaseField ? (InputBaseField) content : null;
        if (inputBaseField != null) {
            inputBaseField.setError(error);
        }
        View content2 = getContent();
        InputPhone inputPhone = content2 instanceof InputPhone ? (InputPhone) content2 : null;
        if (inputPhone != null) {
            inputPhone.setError(error);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.clearFocus();
        View content = getContent();
        if (content != null) {
            content.clearFocus();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r3.optionalIcon.getVisibility() == 8) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void checkTopVisibility() {
        int i;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        LinearLayout linearLayout = uiComponentFormItemViewBinding.topContentWrapper;
        if (this.mCollapseTopIfEmpty) {
            UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
            if (uiComponentFormItemViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentFormItemViewBinding3 = null;
            }
            CharSequence text = uiComponentFormItemViewBinding3.label.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                UiComponentFormItemViewBinding uiComponentFormItemViewBinding4 = this.binding;
                if (uiComponentFormItemViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    uiComponentFormItemViewBinding4 = null;
                }
                i = 8;
                if (uiComponentFormItemViewBinding4.optionalLabel.getVisibility() == 8) {
                    UiComponentFormItemViewBinding uiComponentFormItemViewBinding5 = this.binding;
                    if (uiComponentFormItemViewBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        uiComponentFormItemViewBinding5 = null;
                    }
                }
            }
        }
        i = 0;
        linearLayout.setVisibility(i);
        Function1<? super Boolean, Unit> function1 = this.onTopVisibilityChanged;
        if (function1 != null) {
            UiComponentFormItemViewBinding uiComponentFormItemViewBinding6 = this.binding;
            if (uiComponentFormItemViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding6;
            }
            function1.invoke(Boolean.valueOf(uiComponentFormItemViewBinding2.topContentWrapper.getVisibility() == 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void checkBottomVisibility() {
        int i;
        Function1<? super Boolean, Unit> function1;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        TextView textView = uiComponentFormItemViewBinding.assistiveText;
        if (this.mCollapseBottomIfEmpty) {
            UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
            if (uiComponentFormItemViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                uiComponentFormItemViewBinding3 = null;
            }
            CharSequence text = uiComponentFormItemViewBinding3.assistiveText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                i = 8;
                textView.setVisibility(i);
                function1 = this.onBottomVisibilityChanged;
                if (function1 == null) {
                    UiComponentFormItemViewBinding uiComponentFormItemViewBinding4 = this.binding;
                    if (uiComponentFormItemViewBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding4;
                    }
                    function1.invoke(Boolean.valueOf(uiComponentFormItemViewBinding2.assistiveText.getVisibility() == 0));
                    return;
                }
                return;
            }
        }
        i = 0;
        textView.setVisibility(i);
        function1 = this.onBottomVisibilityChanged;
        if (function1 == null) {
        }
    }

    public final void collapseTopIfEmpty(boolean collapse) {
        this.mCollapseTopIfEmpty = collapse;
        checkTopVisibility();
    }

    public final void collapseBottomIfEmpty(boolean collapse) {
        this.mCollapseBottomIfEmpty = collapse;
        checkBottomVisibility();
    }

    public static /* synthetic */ void showKeyboard$default(FormItemView formItemView, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showKeyboard");
        }
        if ((i & 1) != 0) {
            l = null;
        }
        formItemView.showKeyboard(l);
    }

    public final void showKeyboard(Long delay) {
        View content = getContent();
        InputBaseField inputBaseField = content instanceof InputBaseField ? (InputBaseField) content : null;
        if (inputBaseField != null) {
            inputBaseField.showKeyboard(delay);
        }
    }

    public static /* synthetic */ void setContentWrapperMargin$default(FormItemView formItemView, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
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
        formItemView.setContentWrapperMargin(num, num2, num3, num4);
    }

    public final void setContentWrapperMargin(Integer left, Integer top, Integer right, Integer bottom) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = uiComponentFormItemViewBinding.contentWrapper.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (left != null && marginLayoutParams != null) {
            marginLayoutParams.leftMargin = left.intValue();
        }
        if (top != null && marginLayoutParams != null) {
            marginLayoutParams.topMargin = top.intValue();
        }
        if (right != null && marginLayoutParams != null) {
            marginLayoutParams.rightMargin = right.intValue();
        }
        if (bottom != null && marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = bottom.intValue();
        }
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        uiComponentFormItemViewBinding2.contentWrapper.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void setTopContentWrapperMargin$default(FormItemView formItemView, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTopContentWrapperMargin");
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
        formItemView.setTopContentWrapperMargin(num, num2, num3, num4);
    }

    public final void setTopContentWrapperMargin(Integer left, Integer top, Integer right, Integer bottom) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = uiComponentFormItemViewBinding.topContentWrapper.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (left != null && marginLayoutParams != null) {
            marginLayoutParams.leftMargin = left.intValue();
        }
        if (top != null && marginLayoutParams != null) {
            marginLayoutParams.topMargin = top.intValue();
        }
        if (right != null && marginLayoutParams != null) {
            marginLayoutParams.rightMargin = right.intValue();
        }
        if (bottom != null && marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = bottom.intValue();
        }
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        uiComponentFormItemViewBinding2.topContentWrapper.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void setAssistiveTextMargin$default(FormItemView formItemView, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAssistiveTextMargin");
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
        formItemView.setAssistiveTextMargin(num, num2, num3, num4);
    }

    public final void setAssistiveTextMargin(Integer left, Integer top, Integer right, Integer bottom) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = null;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = uiComponentFormItemViewBinding.assistiveText.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (left != null && marginLayoutParams != null) {
            marginLayoutParams.leftMargin = left.intValue();
        }
        if (top != null && marginLayoutParams != null) {
            marginLayoutParams.topMargin = top.intValue();
        }
        if (right != null && marginLayoutParams != null) {
            marginLayoutParams.rightMargin = right.intValue();
        }
        if (bottom != null && marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = bottom.intValue();
        }
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentFormItemViewBinding2 = uiComponentFormItemViewBinding3;
        }
        uiComponentFormItemViewBinding2.assistiveText.setLayoutParams(marginLayoutParams);
    }

    public void elevate(boolean elevate) {
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding = this.binding;
        if (uiComponentFormItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding = null;
        }
        TextView textView = uiComponentFormItemViewBinding.label;
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin16);
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding2 = this.binding;
        if (uiComponentFormItemViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding2 = null;
        }
        int paddingTop = uiComponentFormItemViewBinding2.label.getPaddingTop();
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding3 = this.binding;
        if (uiComponentFormItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding3 = null;
        }
        int paddingRight = uiComponentFormItemViewBinding3.label.getPaddingRight();
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding4 = this.binding;
        if (uiComponentFormItemViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding4 = null;
        }
        textView.setPadding(dimensionPixelSize, paddingTop, paddingRight, uiComponentFormItemViewBinding4.label.getPaddingBottom());
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding5 = this.binding;
        if (uiComponentFormItemViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding5 = null;
        }
        TextView textView2 = uiComponentFormItemViewBinding5.optionalLabel;
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding6 = this.binding;
        if (uiComponentFormItemViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding6 = null;
        }
        int paddingLeft = uiComponentFormItemViewBinding6.optionalLabel.getPaddingLeft();
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding7 = this.binding;
        if (uiComponentFormItemViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding7 = null;
        }
        int paddingTop2 = uiComponentFormItemViewBinding7.optionalLabel.getPaddingTop();
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin16);
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding8 = this.binding;
        if (uiComponentFormItemViewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding8 = null;
        }
        textView2.setPadding(paddingLeft, paddingTop2, dimensionPixelSize2, uiComponentFormItemViewBinding8.optionalLabel.getPaddingBottom());
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding9 = this.binding;
        if (uiComponentFormItemViewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding9 = null;
        }
        TextView textView3 = uiComponentFormItemViewBinding9.assistiveText;
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin16);
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding10 = this.binding;
        if (uiComponentFormItemViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding10 = null;
        }
        int paddingTop3 = uiComponentFormItemViewBinding10.assistiveText.getPaddingTop();
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin16);
        UiComponentFormItemViewBinding uiComponentFormItemViewBinding11 = this.binding;
        if (uiComponentFormItemViewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentFormItemViewBinding11 = null;
        }
        textView3.setPadding(dimensionPixelSize3, paddingTop3, dimensionPixelSize4, uiComponentFormItemViewBinding11.assistiveText.getPaddingBottom());
        View content = getContent();
        if (content == null) {
            return;
        }
        if (content instanceof InputPhone) {
            ((InputPhone) content).elevate(elevate);
            return;
        }
        if (content instanceof InputBaseField) {
            ((InputBaseField) content).elevate(elevate);
        } else if (content instanceof SelectionBaseView) {
            ((SelectionBaseView) content).elevate(elevate);
        }
        ViewGroup.LayoutParams layoutParams = content.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = content.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin4);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = marginLayoutParams.topMargin;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = content.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin16);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = marginLayoutParams.leftMargin;
        }
        content.setLayoutParams(marginLayoutParams);
    }
}
