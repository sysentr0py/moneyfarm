package com.moneyfarm.sections.packages;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PackagesFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.packages.PackagesFragment$onViewCreated$1$1$2$1", f = "PackagesFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PackagesFragment$onViewCreated$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $error$delegate;
    int label;
    final /* synthetic */ PackagesFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesFragment$onViewCreated$1$1$2$1(PackagesFragment packagesFragment, State<Boolean> state, Continuation<? super PackagesFragment$onViewCreated$1$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = packagesFragment;
        this.$error$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesFragment$onViewCreated$1$1$2$1(this.this$0, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PackagesFragment$onViewCreated$1$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean onViewCreated$lambda$19$lambda$18$lambda$7;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            onViewCreated$lambda$19$lambda$18$lambda$7 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$7(this.$error$delegate);
            if (onViewCreated$lambda$19$lambda$18$lambda$7) {
                MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                FragmentActivity activity = this.this$0.getActivity();
                MfError mfError = MfError.INSTANCE.get();
                final PackagesFragment packagesFragment = this.this$0;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.packages.PackagesFragment$onViewCreated$1$1$2$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        PackagesFragment$onViewCreated$1$1$2$1.invokeSuspend$lambda$0(PackagesFragment.this, dialogInterface, i);
                    }
                };
                final PackagesFragment packagesFragment2 = this.this$0;
                AlertDialog showErrorWithRetry = companion.showErrorWithRetry(activity, mfError, onClickListener, new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.packages.PackagesFragment$onViewCreated$1$1$2$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        PackagesFragment$onViewCreated$1$1$2$1.invokeSuspend$lambda$1(PackagesFragment.this, dialogInterface, i);
                    }
                });
                if (showErrorWithRetry != null) {
                    showErrorWithRetry.setCancelable(false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(PackagesFragment packagesFragment, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = packagesFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(PackagesFragment packagesFragment, DialogInterface dialogInterface, int i) {
        PackagesViewModel viewModel;
        viewModel = packagesFragment.getViewModel();
        viewModel.fetchPackages();
    }
}
