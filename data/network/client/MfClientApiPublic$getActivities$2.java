package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.service.MfApiPublic;
import com.moneyfarm.data.publicApi.Activities;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClientApiPublic.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/publicApi/Activities;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientApiPublic$getActivities$2", f = "MfClientApiPublic.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfClientApiPublic$getActivities$2 extends SuspendLambda implements Function1<Continuation<? super Activities>, Object> {
    final /* synthetic */ Set<Activities.Entry.Metadata.Type> $cashFlowMetadataType;
    final /* synthetic */ String $fromDate;
    final /* synthetic */ int $page;
    final /* synthetic */ int $pageSize;
    int label;
    final /* synthetic */ MfClientApiPublic this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MfClientApiPublic$getActivities$2(MfClientApiPublic mfClientApiPublic, int i, int i2, String str, Set<? extends Activities.Entry.Metadata.Type> set, Continuation<? super MfClientApiPublic$getActivities$2> continuation) {
        super(1, continuation);
        this.this$0 = mfClientApiPublic;
        this.$page = i;
        this.$pageSize = i2;
        this.$fromDate = str;
        this.$cashFlowMetadataType = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfClientApiPublic$getActivities$2(this.this$0, this.$page, this.$pageSize, this.$fromDate, this.$cashFlowMetadataType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Activities> continuation) {
        return ((MfClientApiPublic$getActivities$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfApiPublic mfApiPublic;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        mfApiPublic = this.this$0.api;
        int i2 = this.$page;
        int i3 = this.$pageSize;
        String str = this.$fromDate;
        String key = this.$cashFlowMetadataType.isEmpty() ? null : Activities.Entry.Type.CashFlow.getKey();
        Set<Activities.Entry.Metadata.Type> set = this.$cashFlowMetadataType;
        if (set.isEmpty()) {
            set = null;
        }
        String joinToString$default = set != null ? CollectionsKt.joinToString$default(set, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.network.client.MfClientApiPublic$getActivities$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                CharSequence invokeSuspend$lambda$2;
                invokeSuspend$lambda$2 = MfClientApiPublic$getActivities$2.invokeSuspend$lambda$2((Activities.Entry.Metadata.Type) obj2);
                return invokeSuspend$lambda$2;
            }
        }, 30, null) : null;
        this.label = 1;
        Object activities = mfApiPublic.getActivities(i2, i3, str, key, joinToString$default, this);
        return activities == coroutine_suspended ? coroutine_suspended : activities;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$2(Activities.Entry.Metadata.Type type) {
        return type.getKey();
    }
}
