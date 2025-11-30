package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionInboxViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$getConversations$1", f = "PensionInboxViewModel.kt", i = {1, 2, 2, 2, 3, 3, 3}, l = {98, 100, b.m, b.n}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-PensionInboxViewModel$getConversations$1$1", OnfidoLauncher.KEY_RESULT, "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-PensionInboxViewModel$getConversations$1$1"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PensionInboxViewModel$getConversations$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PensionInboxViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxViewModel$getConversations$1(PensionInboxViewModel pensionInboxViewModel, Continuation<? super PensionInboxViewModel$getConversations$1> continuation) {
        super(2, continuation);
        this.this$0 = pensionInboxViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInboxViewModel$getConversations$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInboxViewModel$getConversations$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        if (r1.emit(kotlin.TuplesKt.to(new com.moneyfarm.sections.account.pension.PensionInboxState.Error(null), com.moneyfarm.sections.account.pension.NavigationDirection.Fade), r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00e2, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (r1.emit(r2, r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e0, code lost:
    
        if (r1.emit(r3, r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0040, code lost:
    
        if (r9 == r0) goto L36;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionInboxRepository pensionInboxRepository;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionInboxRepository = this.this$0.pensionInboxRepository;
            this.label = 1;
            obj = pensionInboxRepository.getFindCheckAndTransferConversations(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mutableStateFlow3 = this.this$0._state;
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.label = 2;
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getOrNull();
            List items = paginateEntity != null ? paginateEntity.getItems() : null;
            PensionInboxViewModel pensionInboxViewModel = this.this$0;
            if (items == null || !(!items.isEmpty())) {
                pensionInboxViewModel.conversations = CollectionsKt.emptyList();
                mutableStateFlow = pensionInboxViewModel._state;
                Pair pair = TuplesKt.to(PensionInboxState.Empty.INSTANCE, NavigationDirection.Fade);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = SpillingKt.nullOutSpilledVariable(items);
                this.I$0 = 0;
                this.label = 4;
            } else {
                pensionInboxViewModel.conversations = items;
                mutableStateFlow2 = pensionInboxViewModel._state;
                Pair pair2 = TuplesKt.to(new PensionInboxState.Conversations(items, false), NavigationDirection.Fade);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = SpillingKt.nullOutSpilledVariable(items);
                this.I$0 = 0;
                this.label = 3;
            }
        }
    }
}
