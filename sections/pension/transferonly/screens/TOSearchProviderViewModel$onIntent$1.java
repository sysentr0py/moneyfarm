package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOSearchProviderViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderViewModel$onIntent$1", f = "TOSearchProviderViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOSearchProviderViewModel$onIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TOSearchProvider.UserIntent $intent;
    int label;
    final /* synthetic */ TOSearchProviderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOSearchProviderViewModel$onIntent$1(TOSearchProvider.UserIntent userIntent, TOSearchProviderViewModel tOSearchProviderViewModel, Continuation<? super TOSearchProviderViewModel$onIntent$1> continuation) {
        super(2, continuation);
        this.$intent = userIntent;
        this.this$0 = tOSearchProviderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSearchProviderViewModel$onIntent$1(this.$intent, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSearchProviderViewModel$onIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        List list;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        List list2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((TOSearchProvider.UserIntent.Search) this.$intent).getQuery().length() > 0) {
            mutableStateFlow3 = this.this$0._state;
            mutableStateFlow4 = this.this$0._state;
            TOSearchProvider.State state = (TOSearchProvider.State) mutableStateFlow4.getValue();
            list2 = this.this$0.allProviders;
            TOSearchProvider.UserIntent userIntent = this.$intent;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (StringsKt.contains((CharSequence) ((ProviderEntity) obj2).getName(), (CharSequence) ((TOSearchProvider.UserIntent.Search) userIntent).getQuery(), true)) {
                    arrayList.add(obj2);
                }
            }
            mutableStateFlow3.setValue(TOSearchProvider.State.copy$default(state, arrayList, false, false, 6, null));
        } else {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            TOSearchProvider.State state2 = (TOSearchProvider.State) mutableStateFlow2.getValue();
            list = this.this$0.allProviders;
            mutableStateFlow.setValue(TOSearchProvider.State.copy$default(state2, list, false, false, 6, null));
        }
        return Unit.INSTANCE;
    }
}
