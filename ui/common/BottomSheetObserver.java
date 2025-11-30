package com.moneyfarm.ui.common;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.common.BottomSheetObserver;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetObserver.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/common/BottomSheetObserver;", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/MfViewModel$BottomSheetUI;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "showBottomSheet", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "type", "Lcom/moneyfarm/MfViewModel$BottomSheetUI$Type;", "customView", "Landroid/view/View;", "createBottomSheetContent", "Lcom/moneyfarm/ui/BottomSheetContent;", "bottomSheet", "onChanged", "", "value", "WrapContentBottomSheetDialog", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BottomSheetObserver implements Observer<MfViewModel.BottomSheetUI> {
    public static final int $stable = 8;
    private final Fragment fragment;

    /* compiled from: BottomSheetObserver.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfViewModel.BottomSheetUI.Type.values().length];
            try {
                iArr[MfViewModel.BottomSheetUI.Type.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MfViewModel.BottomSheetUI.Type.FullScreen.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MfViewModel.BottomSheetUI.Type.WrapContent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BottomSheetObserver(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    /* compiled from: BottomSheetObserver.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ui/common/BottomSheetObserver$WrapContentBottomSheetDialog;", "Lcom/moneyfarm/dialogs/BottomSheetDialog;", "<init>", "()V", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class WrapContentBottomSheetDialog extends BottomSheetDialog {
        public static final int $stable = 8;

        @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            final Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
            onCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.moneyfarm.ui.common.BottomSheetObserver$WrapContentBottomSheetDialog$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    BottomSheetObserver.WrapContentBottomSheetDialog.onCreateDialog$lambda$2$lambda$1(onCreateDialog, dialogInterface);
                }
            });
            return onCreateDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateDialog$lambda$2$lambda$1(Dialog dialog, DialogInterface dialogInterface) {
            BottomSheetBehavior from = BottomSheetBehavior.from(dialog.findViewById(R.id.design_bottom_sheet));
            from.setFitToContents(true);
            from.setSkipCollapsed(true);
            from.setState(3);
        }
    }

    private final BottomSheetDialogFragment showBottomSheet(MfViewModel.BottomSheetUI.Type type, View customView) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(this.fragment), customView, null, 2, null);
        }
        if (i == 2) {
            return BottomSheetFullscreenDialog.setCustomView$default(new BottomSheetFullscreenDialog().showEmpty(this.fragment), customView, false, 2, null);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return BottomSheetDialog.setCustomView$default(new WrapContentBottomSheetDialog().showEmpty(this.fragment), customView, null, 2, null);
    }

    private final BottomSheetContent createBottomSheetContent(MfViewModel.BottomSheetUI bottomSheet) {
        Context requireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        BottomSheetContent bottomSheetContent = new BottomSheetContent(requireContext);
        IconInterface uniconsIcon = bottomSheet.getUniconsIcon();
        if (uniconsIcon == null || BottomSheetContent.setUniconsIconWithRoundBG$default(bottomSheetContent, uniconsIcon, null, 2, null) == null) {
            BottomSheetContent.setIcon$default(bottomSheetContent, bottomSheet.getIcon(), null, 2, null);
        }
        bottomSheetContent.setHeader(bottomSheet.getTitle());
        bottomSheetContent.setText(bottomSheet.getMarkdown());
        BottomSheetContent.Style style = bottomSheet.getStyle();
        if (style == null) {
            style = BottomSheetContent.Style.Info;
        }
        bottomSheetContent.setStyle(style);
        if (bottomSheet.getType() == MfViewModel.BottomSheetUI.Type.FullScreen) {
            isNotAttached.setPaddingRes$default(bottomSheetContent, null, null, null, Integer.valueOf(com.moneyfarm.R.dimen.CommonMargin24), 7, null);
        }
        return bottomSheetContent;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(final MfViewModel.BottomSheetUI value) {
        if (value == null) {
            return;
        }
        BottomSheetContent createBottomSheetContent = createBottomSheetContent(value);
        final BottomSheetDialogFragment showBottomSheet = showBottomSheet(value.getType(), createBottomSheetContent);
        BottomSheetContent.setButton$default(createBottomSheetContent, value.getPositiveCta().getLabel(), value.getPositiveCta().getButtonStyle(), null, new View.OnClickListener() { // from class: com.moneyfarm.ui.common.BottomSheetObserver$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetObserver.onChanged$lambda$2(BottomSheetDialogFragment.this, value, view);
            }
        }, 4, null);
        final MfViewModel.BottomSheetCtaUI negativeCta = value.getNegativeCta();
        if (negativeCta != null) {
            BottomSheetContent.setButton$default(createBottomSheetContent, negativeCta.getLabel(), negativeCta.getButtonStyle(), null, new View.OnClickListener() { // from class: com.moneyfarm.ui.common.BottomSheetObserver$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetObserver.onChanged$lambda$4$lambda$3(BottomSheetDialogFragment.this, negativeCta, view);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onChanged$lambda$2(BottomSheetDialogFragment bottomSheetDialogFragment, MfViewModel.BottomSheetUI bottomSheetUI, View view) {
        bottomSheetDialogFragment.dismiss();
        bottomSheetUI.getPositiveCta().getCallback().onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onChanged$lambda$4$lambda$3(BottomSheetDialogFragment bottomSheetDialogFragment, MfViewModel.BottomSheetCtaUI bottomSheetCtaUI, View view) {
        bottomSheetDialogFragment.dismiss();
        bottomSheetCtaUI.getCallback().onClick(view);
    }
}
