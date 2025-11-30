package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.sections.account.pension.PensionInboxIntent;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
@DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$onIntent$2", f = "PensionInboxViewModel.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, 63}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PensionInboxViewModel$onIntent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PensionInboxIntent $intent;
    int label;
    final /* synthetic */ PensionInboxViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxViewModel$onIntent$2(PensionInboxViewModel pensionInboxViewModel, PensionInboxIntent pensionInboxIntent, Continuation<? super PensionInboxViewModel$onIntent$2> continuation) {
        super(2, continuation);
        this.this$0 = pensionInboxViewModel;
        this.$intent = pensionInboxIntent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInboxViewModel$onIntent$2(this.this$0, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInboxViewModel$onIntent$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        if (r13.emit(kotlin.TuplesKt.to(new com.moneyfarm.sections.account.pension.PensionInboxState.Messages(r5, r6, true, false, false, "", r11), com.moneyfarm.sections.account.pension.NavigationDirection.Fade), r12) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b2, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b0, code lost:
    
        if (r13.emit(kotlin.TuplesKt.to(new com.moneyfarm.sections.account.pension.PensionInboxState.Messages(r4, r5, true, false, false, "", r10), com.moneyfarm.sections.account.pension.NavigationDirection.Forward), r12) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        List list;
        String str;
        MutableStateFlow mutableStateFlow2;
        List list2;
        String str2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getState().getValue().getFirst() instanceof PensionInboxState.Messages) {
                mutableStateFlow2 = this.this$0._state;
                PensionConversationEntity conversation = ((PensionInboxIntent.LoadMessages) this.$intent).getConversation();
                list2 = this.this$0.messages;
                str2 = this.this$0.userInitials;
                this.label = 1;
            } else if (this.this$0.getState().getValue().getFirst() instanceof PensionInboxState.Conversations) {
                mutableStateFlow = this.this$0._state;
                PensionConversationEntity conversation2 = ((PensionInboxIntent.LoadMessages) this.$intent).getConversation();
                list = this.this$0.messages;
                str = this.this$0.userInitials;
                this.label = 2;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.getMessages(((PensionInboxIntent.LoadMessages) this.$intent).getConversation());
        return Unit.INSTANCE;
    }
}
