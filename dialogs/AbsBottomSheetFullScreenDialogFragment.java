package com.moneyfarm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.compose.DialogNavigator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsBottomSheetFullScreenDialogFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H$J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0014H$J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0005H&J\u001e\u0010\u001d\u001a\u00020\t2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0004J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\tH\u0016J\u000e\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\rJ\u000e\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\rJ\u0012\u0010&\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0004R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006'"}, d2 = {"Lcom/moneyfarm/dialogs/AbsBottomSheetFullScreenDialogFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "mCustomView", "Landroid/view/View;", "mOnDismissListener", "Lkotlin/Function1;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "mBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "mIsDraggable", "", "Ljava/lang/Boolean;", "mSkipCollapsed", "onInflateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "getCustomViewContainer", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateBottomSheet", DialogNavigator.NAME, "view", "setOnDismissListenerInternal", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onDismiss", "Landroid/content/DialogInterface;", "onStart", "setIsDraggable", "isHideable", "setSkipCollapsed", "skipCollapsed", "setCustomViewInternal", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsBottomSheetFullScreenDialogFragment extends MfBottomSheetFragment {
    public static final int $stable = 8;
    private BottomSheetBehavior<?> mBehavior;
    private View mCustomView;
    private Boolean mIsDraggable;
    private Function1<? super BottomSheetDialogFragment, Unit> mOnDismissListener;
    private Boolean mSkipCollapsed;

    /* renamed from: getCustomViewContainer */
    protected abstract ViewGroup getMCustomViewContainer();

    public abstract void onCreateBottomSheet(Dialog dialog, View view);

    protected abstract View onInflateView(Context context, ViewGroup parent);

    public static /* synthetic */ View onInflateView$default(AbsBottomSheetFullScreenDialogFragment absBottomSheetFullScreenDialogFragment, Context context, ViewGroup viewGroup, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onInflateView");
        }
        if ((i & 2) != 0) {
            viewGroup = null;
        }
        return absBottomSheetFullScreenDialogFragment.onInflateView(context, viewGroup);
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        View onInflateView$default = onInflateView$default(this, getContext(), null, 2, null);
        onCreateBottomSheet(onCreateDialog, onInflateView$default);
        onCreateDialog.setContentView(onInflateView$default);
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof com.google.android.material.bottomsheet.BottomSheetDialog ? (com.google.android.material.bottomsheet.BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setDismissWithAnimation(true);
        }
        Object parent = onInflateView$default.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        this.mBehavior = BottomSheetBehavior.from((View) parent);
        View findViewById = onCreateDialog.findViewById(R.id.design_bottom_sheet);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
            findViewById.setLayoutParams(layoutParams);
            Boolean bool = this.mIsDraggable;
            if (bool != null) {
                setIsDraggable(bool.booleanValue());
            }
            Boolean bool2 = this.mSkipCollapsed;
            if (bool2 != null) {
                setSkipCollapsed(bool2.booleanValue());
            }
            setCustomViewInternal(this.mCustomView);
            return onCreateDialog;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setOnDismissListenerInternal(Function1<? super BottomSheetDialogFragment, Unit> listener) {
        this.mOnDismissListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super BottomSheetDialogFragment, Unit> function1 = this.mOnDismissListener;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<?> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    public final void setIsDraggable(boolean isHideable) {
        BottomSheetBehavior<?> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setDraggable(isHideable);
        }
        this.mIsDraggable = Boolean.valueOf(isHideable);
    }

    public final void setSkipCollapsed(boolean skipCollapsed) {
        BottomSheetBehavior<?> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setSkipCollapsed(skipCollapsed);
        }
        this.mSkipCollapsed = Boolean.valueOf(skipCollapsed);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setCustomViewInternal(View view) {
        ViewGroup mCustomViewContainer;
        this.mCustomView = view;
        ViewGroup mCustomViewContainer2 = getMCustomViewContainer();
        if (mCustomViewContainer2 != null) {
            mCustomViewContainer2.removeAllViews();
        }
        View view2 = this.mCustomView;
        if (view2 == null || (mCustomViewContainer = getMCustomViewContainer()) == null) {
            return;
        }
        mCustomViewContainer.addView(view2);
    }
}
