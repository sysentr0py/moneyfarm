package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentHeaderBinding;
import com.moneyfarm.databinding.UiComponentHeaderCommonTextBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderSimple.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015J;\u0010\u0016\u001a\u00020\u00112\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0007J\u001c\u0010 \u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0007H\u0016J\u0006\u0010!\u001a\u00020\u001eJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0007J\u0010\u0010#\u001a\u00020\u00112\b\b\u0001\u0010$\u001a\u00020\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006%"}, d2 = {"Lcom/moneyfarm/ui/HeaderSimple;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bindingHeaderSimple", "Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextBinding;", "getBindingHeaderSimple", "()Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextBinding;", "setBindingHeaderSimple", "(Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextBinding;)V", "inflateView", "", "checkDividersVisibility", "removePaddingTop", "remove", "", "setPaddingRes", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setTitle", "txt", "", "textGravity", "setSubtitle", "getSubtitle", "setCaption", "setCaptionColorRes", "colorRes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class HeaderSimple extends FrameLayout {
    public static final int $stable = 8;
    protected UiComponentHeaderCommonTextBinding bindingHeaderSimple;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderSimple(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderSimple(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderSimple(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    public /* synthetic */ HeaderSimple(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final UiComponentHeaderCommonTextBinding getBindingHeaderSimple() {
        UiComponentHeaderCommonTextBinding uiComponentHeaderCommonTextBinding = this.bindingHeaderSimple;
        if (uiComponentHeaderCommonTextBinding != null) {
            return uiComponentHeaderCommonTextBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderSimple");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setBindingHeaderSimple(UiComponentHeaderCommonTextBinding uiComponentHeaderCommonTextBinding) {
        Intrinsics.checkNotNullParameter(uiComponentHeaderCommonTextBinding, "<set-?>");
        this.bindingHeaderSimple = uiComponentHeaderCommonTextBinding;
    }

    protected void inflateView() {
        UiComponentHeaderCommonTextBinding bind = UiComponentHeaderCommonTextBinding.bind(UiComponentHeaderBinding.inflate(LayoutInflater.from(getContext()), this, true).getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        setBindingHeaderSimple(bind);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkDividersVisibility() {
        getBindingHeaderSimple().titleDivider.setVisibility((getBindingHeaderSimple().title.getVisibility() == 0 && (getBindingHeaderSimple().subtitle.getVisibility() == 0 || getBindingHeaderSimple().caption.getVisibility() == 0)) ? 0 : 8);
        getBindingHeaderSimple().captionDivider.setVisibility((getBindingHeaderSimple().subtitle.getVisibility() == 0 && getBindingHeaderSimple().caption.getVisibility() == 0) ? 0 : 8);
    }

    public final void removePaddingTop(boolean remove) {
        if (getChildCount() < 0) {
            return;
        }
        View childAt = getChildAt(0);
        childAt.setPadding(childAt.getPaddingLeft(), getResources().getDimensionPixelSize(remove ? R.dimen.CommonMargin0 : R.dimen.CommonMargin36), childAt.getPaddingRight(), childAt.getPaddingBottom());
    }

    public static /* synthetic */ void setPaddingRes$default(HeaderSimple headerSimple, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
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
        headerSimple.setPaddingRes(num, num2, num3, num4);
    }

    public final void setPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        if (getChildCount() < 0) {
            return;
        }
        View childAt = getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        isNotAttached.setPaddingRes(childAt, left, top, right, bottom);
    }

    public static /* synthetic */ void setTitle$default(HeaderSimple headerSimple, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitle");
        }
        if ((i2 & 2) != 0) {
            i = 3;
        }
        headerSimple.setTitle(charSequence, i);
    }

    public final void setTitle(CharSequence txt, int textGravity) {
        getBindingHeaderSimple().title.setGravity(textGravity);
        TextView title = getBindingHeaderSimple().title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextAndHideIfEmpty(title, txt);
        checkDividersVisibility();
    }

    public static /* synthetic */ void setSubtitle$default(HeaderSimple headerSimple, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSubtitle");
        }
        if ((i2 & 2) != 0) {
            i = 3;
        }
        headerSimple.setSubtitle(charSequence, i);
    }

    public void setSubtitle(CharSequence txt, int textGravity) {
        getBindingHeaderSimple().subtitle.setGravity(textGravity);
        TextView subtitle = getBindingHeaderSimple().subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(subtitle, txt);
        checkDividersVisibility();
    }

    public final CharSequence getSubtitle() {
        CharSequence text = getBindingHeaderSimple().subtitle.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public static /* synthetic */ void setCaption$default(HeaderSimple headerSimple, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCaption");
        }
        if ((i2 & 2) != 0) {
            i = 3;
        }
        headerSimple.setCaption(charSequence, i);
    }

    public final void setCaption(CharSequence txt, int textGravity) {
        getBindingHeaderSimple().caption.setGravity(textGravity);
        TextView caption = getBindingHeaderSimple().caption;
        Intrinsics.checkNotNullExpressionValue(caption, "caption");
        DSExtensionsKt.setTextAndHideIfEmpty(caption, txt);
        checkDividersVisibility();
    }

    public final void setCaptionColorRes(int colorRes) {
        TextView caption = getBindingHeaderSimple().caption;
        Intrinsics.checkNotNullExpressionValue(caption, "caption");
        DSExtensionsKt.setTextColorRes(caption, colorRes);
    }
}
