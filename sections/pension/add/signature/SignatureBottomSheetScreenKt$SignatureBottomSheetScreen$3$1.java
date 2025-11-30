package com.moneyfarm.sections.pension.add.signature;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.ds.composables.ErrorState;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.signature.SignatureEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SignatureBottomSheetScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1", f = "SignatureBottomSheetScreen.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $canCloseBottomSheet;
    final /* synthetic */ Function1<UserSignatureEntity, Unit> $saveSignatureCallback;
    final /* synthetic */ MutableState<ErrorState> $signatureError$delegate;
    final /* synthetic */ SmithersContext $sm;
    final /* synthetic */ SignatureViewModel $viewModel;
    final /* synthetic */ MutableState<Boolean> $working$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1(SignatureViewModel signatureViewModel, SmithersContext smithersContext, Function1<? super Boolean, Unit> function1, Function1<? super UserSignatureEntity, Unit> function12, MutableState<Boolean> mutableState, MutableState<ErrorState> mutableState2, Continuation<? super SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1> continuation) {
        super(2, continuation);
        this.$viewModel = signatureViewModel;
        this.$sm = smithersContext;
        this.$canCloseBottomSheet = function1;
        this.$saveSignatureCallback = function12;
        this.$working$delegate = mutableState;
        this.$signatureError$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1(this.$viewModel, this.$sm, this.$canCloseBottomSheet, this.$saveSignatureCallback, this.$working$delegate, this.$signatureError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<SignatureEvent> event = this.$viewModel.getEvent();
            final SmithersContext smithersContext = this.$sm;
            final Function1<Boolean, Unit> function1 = this.$canCloseBottomSheet;
            final Function1<UserSignatureEntity, Unit> function12 = this.$saveSignatureCallback;
            final MutableState<Boolean> mutableState = this.$working$delegate;
            final MutableState<ErrorState> mutableState2 = this.$signatureError$delegate;
            this.label = 1;
            if (event.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.add.signature.SignatureBottomSheetScreenKt$SignatureBottomSheetScreen$3$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((SignatureEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(SignatureEvent signatureEvent, Continuation<? super Unit> continuation) {
                    if (Intrinsics.areEqual(signatureEvent, SignatureEvent.SignatureError.INSTANCE)) {
                        SignatureBottomSheetScreenKt.SignatureBottomSheetScreen$lambda$14(mutableState, false);
                        mutableState2.setValue(new ErrorState.Error(SmithersContext.this.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14684xf4adae4d(), new MfSParam[0]), false));
                        function1.invoke(Boxing.boxBoolean(true));
                    } else if (signatureEvent instanceof SignatureEvent.SignatureSaveSuccess) {
                        SignatureBottomSheetScreenKt.SignatureBottomSheetScreen$lambda$14(mutableState, false);
                        function1.invoke(Boxing.boxBoolean(true));
                        function12.invoke(((SignatureEvent.SignatureSaveSuccess) signatureEvent).getSignatureEntity());
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
