package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionInboxViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$onIntent$3", f = "PensionInboxViewModel.kt", i = {}, l = {83, 85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PensionInboxViewModel$onIntent$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PensionInboxViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxViewModel$onIntent$3(PensionInboxViewModel pensionInboxViewModel, Continuation<? super PensionInboxViewModel$onIntent$3> continuation) {
        super(2, continuation);
        this.this$0 = pensionInboxViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInboxViewModel$onIntent$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInboxViewModel$onIntent$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
    
        if (r6.emit(kotlin.TuplesKt.to(new com.moneyfarm.sections.account.pension.PensionInboxState.Conversations(r2, false), com.moneyfarm.sections.account.pension.NavigationDirection.Backward), r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        if (r6.emit(kotlin.TuplesKt.to(com.moneyfarm.sections.account.pension.PensionInboxState.FinishActivity.INSTANCE, com.moneyfarm.sections.account.pension.NavigationDirection.Fade), r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(this.this$0.getState().getValue().getFirst() instanceof PensionInboxState.Messages)) {
                mutableStateFlow = this.this$0._state;
                this.label = 2;
            } else {
                this.this$0.messages = CollectionsKt.emptyList();
                mutableStateFlow2 = this.this$0._state;
                list = this.this$0.conversations;
                this.label = 1;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
