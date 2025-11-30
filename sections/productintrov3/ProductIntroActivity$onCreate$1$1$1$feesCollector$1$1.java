package com.moneyfarm.sections.productintrov3;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.fees.FeesUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroActivity$onCreate$1$1$1$feesCollector$1$1<T> implements FlowCollector {
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ ProductIntroActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductIntroActivity$onCreate$1$1$1$feesCollector$1$1(ProductIntroActivity productIntroActivity, MutableState<Boolean> mutableState) {
        this.this$0 = productIntroActivity;
        this.$loading$delegate = mutableState;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return emit((FeesUtils.FeesUI) obj, (Continuation<? super Unit>) continuation);
    }

    public final Object emit(FeesUtils.FeesUI feesUI, Continuation<? super Unit> continuation) {
        AlertDialog alertDialog;
        if (feesUI instanceof FeesUtils.FeesUI.Loading) {
            ProductIntroActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$3(this.$loading$delegate, true);
            Unit unit = Unit.INSTANCE;
        } else if (feesUI instanceof FeesUtils.FeesUI.Error) {
            ProductIntroActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$3(this.$loading$delegate, false);
            alertDialog = this.this$0.alertDialog;
            if (alertDialog == null) {
                final ProductIntroActivity productIntroActivity = this.this$0;
                AlertDialog showError = MfAlertUtils.INSTANCE.showError(productIntroActivity, ((FeesUtils.FeesUI.Error) feesUI).getError());
                if (showError != null) {
                    showError.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.moneyfarm.sections.productintrov3.ProductIntroActivity$onCreate$1$1$1$feesCollector$1$1$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ProductIntroActivity.access$setAlertDialog$p(ProductIntroActivity.this, null);
                        }
                    });
                } else {
                    showError = null;
                }
                productIntroActivity.alertDialog = showError;
                Unit unit2 = Unit.INSTANCE;
            }
        } else if (feesUI instanceof FeesUtils.FeesUI.Success) {
            ProductIntroActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$3(this.$loading$delegate, false);
            FeesUtils.INSTANCE.showFeesBottomSheet(this.this$0, ((FeesUtils.FeesUI.Success) feesUI).getData());
            Unit unit3 = Unit.INSTANCE;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
