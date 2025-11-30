package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.utils.ViewExtensionsKt;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderBaseMarkdown.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J;\u0010\u0016\u001a\u00020\u00152\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\u0007J\u001a\u0010!\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0007J\b\u0010\"\u001a\u00020\u001eH\u0004J+\u0010#\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010%R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/HeaderBaseMarkdown;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleView", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "subtitleView", "getSubtitleView", "markdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "getMarkdownView", "()Lcom/moneyfarm/ds/components/MarkdownView;", "checkDividersVisibility", "", "setPaddingRes", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setTitle", "txt", "", "textGravity", "getTitleVisibility", "setSubtitle", "getSubtitle", "setMarkdown", "textColorRes", "(Ljava/lang/CharSequence;ILjava/lang/Integer;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class HeaderBaseMarkdown extends FrameLayout {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderBaseMarkdown(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderBaseMarkdown(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void checkDividersVisibility() {
    }

    public abstract MarkdownView getMarkdownView();

    public abstract TextView getSubtitleView();

    public abstract TextView getTitleView();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderBaseMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeaderBaseMarkdown(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void setPaddingRes$default(HeaderBaseMarkdown headerBaseMarkdown, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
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
        headerBaseMarkdown.setPaddingRes(num, num2, num3, num4);
    }

    public final void setPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        if (getChildCount() < 0) {
            return;
        }
        View childAt = getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        isNotAttached.setPaddingRes(childAt, left, top, right, bottom);
    }

    public static /* synthetic */ void setTitle$default(HeaderBaseMarkdown headerBaseMarkdown, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitle");
        }
        if ((i2 & 2) != 0) {
            i = 3;
        }
        headerBaseMarkdown.setTitle(charSequence, i);
    }

    public final void setTitle(CharSequence txt, int textGravity) {
        getTitleView().setGravity(textGravity);
        DSExtensionsKt.setTextAndHideIfEmpty(getTitleView(), txt);
        checkDividersVisibility();
    }

    public final int getTitleVisibility() {
        return getTitleView().getVisibility();
    }

    public static /* synthetic */ void setSubtitle$default(HeaderBaseMarkdown headerBaseMarkdown, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSubtitle");
        }
        if ((i2 & 2) != 0) {
            i = 3;
        }
        headerBaseMarkdown.setSubtitle(charSequence, i);
    }

    public final void setSubtitle(CharSequence txt, int textGravity) {
        getSubtitleView().setGravity(textGravity);
        DSExtensionsKt.setTextAndHideIfEmpty(getSubtitleView(), txt);
        checkDividersVisibility();
    }

    protected final CharSequence getSubtitle() {
        CharSequence text = getSubtitleView().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public static /* synthetic */ void setMarkdown$default(HeaderBaseMarkdown headerBaseMarkdown, CharSequence charSequence, int i, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMarkdown");
        }
        if ((i2 & 2) != 0) {
            i = 3;
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        headerBaseMarkdown.setMarkdown(charSequence, i, num);
    }

    public final void setMarkdown(CharSequence txt, final int textGravity, final Integer textColorRes) {
        DSExtensionsKt.setTextAndHideIfEmpty(getMarkdownView(), txt);
        if (textColorRes != null) {
            textColorRes.intValue();
            ViewExtensionsKt.applyToTextViewsInTree(getMarkdownView(), new Function1() { // from class: com.moneyfarm.ui.HeaderBaseMarkdown$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit markdown$lambda$1$lambda$0;
                    markdown$lambda$1$lambda$0 = HeaderBaseMarkdown.setMarkdown$lambda$1$lambda$0(textColorRes, (TextView) obj);
                    return markdown$lambda$1$lambda$0;
                }
            });
        }
        checkDividersVisibility();
        ViewExtensionsKt.applyToTextViewsInTree(getMarkdownView(), new Function1() { // from class: com.moneyfarm.ui.HeaderBaseMarkdown$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit markdown$lambda$2;
                markdown$lambda$2 = HeaderBaseMarkdown.setMarkdown$lambda$2(textGravity, (TextView) obj);
                return markdown$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setMarkdown$lambda$1$lambda$0(Integer num, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        DSExtensionsKt.setTextColorRes(textView, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setMarkdown$lambda$2(int i, TextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setGravity(i);
        return Unit.INSTANCE;
    }
}
