package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProvider;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOSearchProviderViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderViewModel$loadProviders$1", f = "TOSearchProviderViewModel.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOSearchProviderViewModel$loadProviders$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TOSearchProviderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOSearchProviderViewModel$loadProviders$1(TOSearchProviderViewModel tOSearchProviderViewModel, Continuation<? super TOSearchProviderViewModel$loadProviders$1> continuation) {
        super(2, continuation);
        this.this$0 = tOSearchProviderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSearchProviderViewModel$loadProviders$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSearchProviderViewModel$loadProviders$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        SippRepository sippRepository;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            mutableStateFlow.setValue(TOSearchProvider.State.copy$default((TOSearchProvider.State) mutableStateFlow2.getValue(), null, true, false, 5, null));
            sippRepository = this.this$0.sippRepository;
            this.label = 1;
            obj = SippRepository.getProviders$default(sippRepository, null, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        TOSearchProviderViewModel tOSearchProviderViewModel = this.this$0;
        if (either instanceof Either.Right) {
            tOSearchProviderViewModel.allProviders = CollectionsKt.sortedWith((List) ((Either.Right) either).getValue(), new Comparator() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderViewModel$loadProviders$1$invokeSuspend$lambda$2$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((ProviderEntity) t).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((ProviderEntity) t2).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
            mutableStateFlow5 = tOSearchProviderViewModel._state;
            mutableStateFlow6 = tOSearchProviderViewModel._state;
            TOSearchProvider.State state = (TOSearchProvider.State) mutableStateFlow6.getValue();
            list = tOSearchProviderViewModel.allProviders;
            mutableStateFlow5.setValue(TOSearchProvider.State.copy$default(state, list, false, false, 4, null));
        } else if (either instanceof Either.Left) {
            mutableStateFlow3 = tOSearchProviderViewModel._state;
            mutableStateFlow4 = tOSearchProviderViewModel._state;
            mutableStateFlow3.setValue(TOSearchProvider.State.copy$default((TOSearchProvider.State) mutableStateFlow4.getValue(), null, false, true, 1, null));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
