package com.moneyfarm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.compose.DialogNavigator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetFullscreenDialog.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0014J\u001a\u0010\u0016\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0017\u001a\u00020\tJ\u001c\u0010\u0018\u001a\u00020\u00002\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001aJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetFullscreenDialog;", "Lcom/moneyfarm/dialogs/AbsBottomSheetFullScreenDialogFragment;", "<init>", "()V", "mCustomViewContainer", "Landroid/view/ViewGroup;", "mNestedScrollViewRoot", "mUnscrollableRoot", "mDragIndicatorVisible", "", "mCustomScrollableContent", "onCreateBottomSheet", "", DialogNavigator.NAME, "Landroid/app/Dialog;", "view", "Landroid/view/View;", "onInflateView", "context", "Landroid/content/Context;", "parent", "getCustomViewContainer", "setCustomView", "customScrollableContent", "setOnDismissListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "setIndicatorVisible", "visible", "showEmpty", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public class BottomSheetFullscreenDialog extends AbsBottomSheetFullScreenDialogFragment {
    private static final String FRAGMENT_TAG = "BottomSheetFullscreenDialog";
    private boolean mCustomScrollableContent;
    private ViewGroup mCustomViewContainer;
    private boolean mDragIndicatorVisible = true;
    private ViewGroup mNestedScrollViewRoot;
    private ViewGroup mUnscrollableRoot;
    public static final int $stable = 8;

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    public void onCreateBottomSheet(Dialog r2, View view) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        this.mCustomViewContainer = (ViewGroup) view.findViewById(R.id.customViewContainer);
        this.mNestedScrollViewRoot = (ViewGroup) view.findViewById(R.id.nestedScrollViewRoot);
        this.mUnscrollableRoot = (ViewGroup) view.findViewById(R.id.unscrollableRoot);
        View findViewById = view.findViewById(R.id.bottomSheetHandler);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        findViewById.setVisibility(this.mDragIndicatorVisible ? 0 : 8);
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    protected View onInflateView(Context context, ViewGroup parent) {
        View inflate = View.inflate(context, R.layout.ui_component_bottom_sheet_fullscreen, parent);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    /* renamed from: getCustomViewContainer */
    protected ViewGroup getMCustomViewContainer() {
        if (this.mCustomScrollableContent) {
            ViewGroup viewGroup = this.mNestedScrollViewRoot;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.mUnscrollableRoot;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            return this.mUnscrollableRoot;
        }
        return this.mCustomViewContainer;
    }

    public static /* synthetic */ BottomSheetFullscreenDialog setCustomView$default(BottomSheetFullscreenDialog bottomSheetFullscreenDialog, View view, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCustomView");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return bottomSheetFullscreenDialog.setCustomView(view, z);
    }

    public final BottomSheetFullscreenDialog setCustomView(View view, boolean customScrollableContent) {
        this.mCustomScrollableContent = customScrollableContent;
        setCustomViewInternal(view);
        return this;
    }

    public final BottomSheetFullscreenDialog setOnDismissListener(Function1<? super BottomSheetDialogFragment, Unit> r1) {
        setOnDismissListenerInternal(r1);
        return this;
    }

    public final BottomSheetFullscreenDialog setIndicatorVisible(boolean visible) {
        this.mDragIndicatorVisible = visible;
        return this;
    }

    public final BottomSheetFullscreenDialog showEmpty(Fragment r3) {
        Intrinsics.checkNotNullParameter(r3, "fragment");
        CommonUtils.INSTANCE.closeKeyboard(r3.getView());
        show(r3.getChildFragmentManager(), FRAGMENT_TAG);
        return this;
    }

    public final BottomSheetFullscreenDialog show(FragmentManager fragmentManager, View view) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        CommonUtils.INSTANCE.closeKeyboard(view);
        show(fragmentManager, FRAGMENT_TAG);
        return this;
    }
}
