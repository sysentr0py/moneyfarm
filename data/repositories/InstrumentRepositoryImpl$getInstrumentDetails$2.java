package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getInstrumentDetails$2", f = "InstrumentRepositoryImpl.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentRepositoryImpl$getInstrumentDetails$2 extends SuspendLambda implements Function1<Continuation<? super DetailedInstrumentEntity>, Object> {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ InstrumentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentRepositoryImpl$getInstrumentDetails$2(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, Continuation<? super InstrumentRepositoryImpl$getInstrumentDetails$2> continuation) {
        super(1, continuation);
        this.this$0 = instrumentRepositoryImpl;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InstrumentRepositoryImpl$getInstrumentDetails$2(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super DetailedInstrumentEntity> continuation) {
        return ((InstrumentRepositoryImpl$getInstrumentDetails$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InstrumentRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getInstrumentDetails$2$1", f = "InstrumentRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {63, 64}, m = "invokeSuspend", n = {"$this$coroutineScope", "instrumentDeferred", "tickSizeDeferred", "$this$coroutineScope", "instrumentDeferred", "tickSizeDeferred", "instrument"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getInstrumentDetails$2$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetailedInstrumentEntity>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ InstrumentRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = instrumentRepositoryImpl;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$id, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetailedInstrumentEntity> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0081, code lost:
        
            if (r4 == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Deferred async$default;
            Deferred async$default2;
            Object await;
            Object await2;
            DetailedInstrumentEntity detailedInstrumentEntity;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstrumentRepositoryImpl$getInstrumentDetails$2$1$instrumentDeferred$1(this.this$0, this.$id, null), 3, null);
                async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1(this.this$0, this.$id, null), 3, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$2 = async$default2;
                this.label = 1;
                await = async$default.await(this);
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    DetailedInstrumentEntity detailedInstrumentEntity2 = (DetailedInstrumentEntity) this.L$3;
                    ResultKt.throwOnFailure(obj);
                    await2 = obj;
                    detailedInstrumentEntity = detailedInstrumentEntity2;
                    return DetailedInstrumentEntity.copy$default(detailedInstrumentEntity, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, (List) ((Either) await2).getOrNull(), null, null, 58720255, null);
                }
                async$default2 = (Deferred) this.L$2;
                Deferred deferred = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                async$default = deferred;
                await = obj;
            }
            DetailedInstrumentEntity detailedInstrumentEntity3 = (DetailedInstrumentEntity) await;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
            this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
            this.L$3 = detailedInstrumentEntity3;
            this.label = 2;
            await2 = async$default2.await(this);
            if (await2 != coroutine_suspended) {
                detailedInstrumentEntity = detailedInstrumentEntity3;
                return DetailedInstrumentEntity.copy$default(detailedInstrumentEntity, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, (List) ((Either) await2).getOrNull(), null, null, 58720255, null);
            }
            return coroutine_suspended;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        this.label = 1;
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.this$0, this.$id, null), this);
        return coroutineScope == coroutine_suspended ? coroutine_suspended : coroutineScope;
    }
}
