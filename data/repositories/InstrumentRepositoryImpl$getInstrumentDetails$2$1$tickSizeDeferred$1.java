package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1", f = "InstrumentRepositoryImpl.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends InstrumentTickSize>>>, Object> {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ InstrumentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1(InstrumentRepositoryImpl instrumentRepositoryImpl, String str, Continuation<? super InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentRepositoryImpl;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends InstrumentTickSize>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentTickSize>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentTickSize>>> continuation) {
        return ((InstrumentRepositoryImpl$getInstrumentDetails$2$1$tickSizeDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object instrumentTickSize;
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
        instrumentTickSize = this.this$0.getInstrumentTickSize(this.$id, this);
        return instrumentTickSize == coroutine_suspended ? coroutine_suspended : instrumentTickSize;
    }
}
