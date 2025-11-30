package com.moneyfarm.sections.transferisa.composables;

import android.content.DialogInterface;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.NavOptionsBuilderKt;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.sections.transferisa.TransferIsaRoute;
import com.moneyfarm.sections.transferisa.TransferIsaViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferIsaScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1", f = "TransferIsaScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ State<Boolean> $error$delegate;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TransferIsaViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1(ComponentActivity componentActivity, State<Boolean> state, NavHostController navHostController, TransferIsaViewModel transferIsaViewModel, Continuation<? super TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1> continuation) {
        super(2, continuation);
        this.$activity = componentActivity;
        this.$error$delegate = state;
        this.$navController = navHostController;
        this.$viewModel = transferIsaViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1(this.$activity, this.$error$delegate, this.$navController, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$106;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$106 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$106(this.$error$delegate);
            if (TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$106) {
                MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                ComponentActivity componentActivity = this.$activity;
                MfError mfError = MfError.INSTANCE.get();
                final NavHostController navHostController = this.$navController;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1.invokeSuspend$lambda$2(NavHostController.this, dialogInterface, i);
                    }
                };
                final TransferIsaViewModel transferIsaViewModel = this.$viewModel;
                final ComponentActivity componentActivity2 = this.$activity;
                AlertDialog showErrorWithRetry = companion.showErrorWithRetry(componentActivity, mfError, onClickListener, new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1$$ExternalSyntheticLambda3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1.invokeSuspend$lambda$3(TransferIsaViewModel.this, componentActivity2, dialogInterface, i);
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
    public static final void invokeSuspend$lambda$2(NavHostController navHostController, DialogInterface dialogInterface, int i) {
        NavController.navigate$default(navHostController, TransferIsaRoute.Confirmation.INSTANCE, NavOptionsBuilderKt.navOptions(new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invokeSuspend$lambda$2$lambda$1;
                invokeSuspend$lambda$2$lambda$1 = TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1.invokeSuspend$lambda$2$lambda$1((NavOptionsBuilder) obj);
                return invokeSuspend$lambda$2$lambda$1;
            }
        }), (Navigator.Extras) null, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1(NavOptionsBuilder navOptionsBuilder) {
        navOptionsBuilder.popUpTo((NavOptionsBuilder) TransferIsaRoute.SignedDocument.INSTANCE, new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invokeSuspend$lambda$2$lambda$1$lambda$0;
                invokeSuspend$lambda$2$lambda$1$lambda$0 = TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1.invokeSuspend$lambda$2$lambda$1$lambda$0((PopUpToBuilder) obj);
                return invokeSuspend$lambda$2$lambda$1$lambda$0;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1$lambda$0(PopUpToBuilder popUpToBuilder) {
        popUpToBuilder.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3(TransferIsaViewModel transferIsaViewModel, ComponentActivity componentActivity, DialogInterface dialogInterface, int i) {
        transferIsaViewModel.fetchDocument(componentActivity);
    }
}
