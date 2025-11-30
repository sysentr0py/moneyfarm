package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailNavigationEvent;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FormDetailScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$FormDetailScreen$1$1", f = "FormDetailScreen.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FormDetailScreenKt$FormDetailScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onFinish;
    final /* synthetic */ FormDetailViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FormDetailScreenKt$FormDetailScreen$1$1(FormDetailViewModel formDetailViewModel, Function1<? super Boolean, Unit> function1, Continuation<? super FormDetailScreenKt$FormDetailScreen$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = formDetailViewModel;
        this.$onFinish = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormDetailScreenKt$FormDetailScreen$1$1(this.$viewModel, this.$onFinish, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FormDetailScreenKt$FormDetailScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<FormDetailNavigationEvent> event = this.$viewModel.getEvent();
            final Function1<Boolean, Unit> function1 = this.$onFinish;
            this.label = 1;
            if (event.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt$FormDetailScreen$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((FormDetailNavigationEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(FormDetailNavigationEvent formDetailNavigationEvent, Continuation<? super Unit> continuation) {
                    if (!(formDetailNavigationEvent instanceof FormDetailNavigationEvent.FormSubmitCompleted)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    function1.invoke(Boxing.boxBoolean(((FormDetailNavigationEvent.FormSubmitCompleted) formDetailNavigationEvent).isSuccess()));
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
