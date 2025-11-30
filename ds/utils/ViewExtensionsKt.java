package com.moneyfarm.ds.utils;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.PrivateTextView;
import io.sentry.protocol.SentryStackFrame;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExtensions.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u001a\u0012\u0010\u0006\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"applyToTextViewsInTree", "Landroid/view/View;", SentryStackFrame.JsonKeys.FUNCTION, "Lkotlin/Function1;", "Landroid/widget/TextView;", "", "setIsSensitive", "Lcom/moneyfarm/ds/components/PrivateTextView;", "sensitive", "", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ViewExtensionsKt {
    public static final View applyToTextViewsInTree(View view, Function1<? super TextView, Unit> function) {
        ViewGroup viewGroup;
        int childCount;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        if (view instanceof TextView) {
            function.invoke(view);
            return view;
        }
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    applyToTextViewsInTree(childAt, function);
                }
                if (i == childCount) {
                    break;
                }
                i++;
            }
        }
        return view;
    }

    public static final void setIsSensitive(PrivateTextView privateTextView, boolean z) {
        Intrinsics.checkNotNullParameter(privateTextView, "<this>");
        if (z) {
            privateTextView.clearPrivateModeOverride();
        } else {
            privateTextView.setPrivateModeOverride(false);
        }
    }
}
