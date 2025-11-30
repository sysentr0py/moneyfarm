package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.sections.pension.add.AddPensionEvent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ReviewScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$5$1", f = "ReviewScreen.kt", i = {}, l = {528}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ReviewScreenKt$ReviewScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $showAlert$delegate;
    final /* synthetic */ MutableState<UserSignatureEntity> $signature$delegate;
    final /* synthetic */ AddPensionViewModel $viewModel;
    final /* synthetic */ MutableState<Boolean> $working$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewScreenKt$ReviewScreen$5$1(AddPensionViewModel addPensionViewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<UserSignatureEntity> mutableState3, Continuation<? super ReviewScreenKt$ReviewScreen$5$1> continuation) {
        super(2, continuation);
        this.$viewModel = addPensionViewModel;
        this.$working$delegate = mutableState;
        this.$showAlert$delegate = mutableState2;
        this.$signature$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewScreenKt$ReviewScreen$5$1(this.$viewModel, this.$working$delegate, this.$showAlert$delegate, this.$signature$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReviewScreenKt$ReviewScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<AddPensionEvent> event = this.$viewModel.getEvent();
            final MutableState<Boolean> mutableState = this.$working$delegate;
            final MutableState<Boolean> mutableState2 = this.$showAlert$delegate;
            final MutableState<UserSignatureEntity> mutableState3 = this.$signature$delegate;
            this.label = 1;
            if (event.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.add.screens.ReviewScreenKt$ReviewScreen$5$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AddPensionEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AddPensionEvent addPensionEvent, Continuation<? super Unit> continuation) {
                    if (Intrinsics.areEqual(addPensionEvent, AddPensionEvent.Error.INSTANCE)) {
                        ReviewScreenKt.ReviewScreen$lambda$3(mutableState, false);
                        ReviewScreenKt.ReviewScreen$lambda$11(mutableState2, true);
                    } else if (addPensionEvent instanceof AddPensionEvent.UpdatedRequestList) {
                        ReviewScreenKt.ReviewScreen$lambda$3(mutableState, false);
                        ReviewScreenKt.ReviewScreen$lambda$11(mutableState2, false);
                    } else if (addPensionEvent instanceof AddPensionEvent.SignatureLoaded) {
                        mutableState3.setValue(((AddPensionEvent.SignatureLoaded) addPensionEvent).getUserSignatureEntity());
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
        throw new KotlinNothingValueException();
    }
}
