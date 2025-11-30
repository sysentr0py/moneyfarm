package com.moneyfarm.sections.contacts;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.contacts.UiState;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ContactUsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.ContactUsViewModel$setLoading$1", f = "ContactUsViewModel.kt", i = {0, 0, 1, 1}, l = {279, 283}, m = "invokeSuspend", n = {g.h, "$i$a$-let-ContactUsViewModel$setLoading$1$2", g.h, "$i$a$-let-ContactUsViewModel$setLoading$1$4"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes10.dex */
public final class ContactUsViewModel$setLoading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $loading;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ ContactUsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUsViewModel$setLoading$1(boolean z, ContactUsViewModel contactUsViewModel, Continuation<? super ContactUsViewModel$setLoading$1> continuation) {
        super(2, continuation);
        this.$loading = z;
        this.this$0 = contactUsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactUsViewModel$setLoading$1(this.$loading, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContactUsViewModel$setLoading$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        if (r2.emit(r3, r19) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e6, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        if (r2.emit(r4, r19) == r1) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = null;
            if (this.$loading) {
                mutableStateFlow3 = this.this$0._uiStateFlow;
                List<T> replayCache = mutableStateFlow3.getReplayCache();
                ListIterator listIterator = replayCache.listIterator(replayCache.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    Object previous = listIterator.previous();
                    if (Intrinsics.areEqual(((UiState) previous).getState(), UiState.State.Success.INSTANCE)) {
                        obj2 = previous;
                        break;
                    }
                }
                UiState uiState = (UiState) obj2;
                if (uiState != null) {
                    mutableStateFlow4 = this.this$0._uiStateFlow;
                    UiState copy$default = UiState.copy$default(uiState, null, null, null, null, null, UiState.State.Loading.INSTANCE, false, null, null, 479, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(uiState);
                    this.I$0 = 0;
                    this.label = 1;
                }
            } else {
                mutableStateFlow = this.this$0._uiStateFlow;
                List<T> replayCache2 = mutableStateFlow.getReplayCache();
                ListIterator listIterator2 = replayCache2.listIterator(replayCache2.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        break;
                    }
                    Object previous2 = listIterator2.previous();
                    if (Intrinsics.areEqual(((UiState) previous2).getState(), UiState.State.Loading.INSTANCE)) {
                        obj2 = previous2;
                        break;
                    }
                }
                UiState uiState2 = (UiState) obj2;
                if (uiState2 != null) {
                    mutableStateFlow2 = this.this$0._uiStateFlow;
                    UiState copy$default2 = UiState.copy$default(uiState2, null, null, null, null, null, UiState.State.Success.INSTANCE, false, null, null, 479, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(uiState2);
                    this.I$0 = 0;
                    this.label = 2;
                }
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
