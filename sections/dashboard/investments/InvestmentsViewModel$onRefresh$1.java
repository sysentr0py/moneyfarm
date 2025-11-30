package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$onRefresh$1", f = "InvestmentsViewModel.kt", i = {}, l = {1996}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$onRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onEnd;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InvestmentsViewModel$onRefresh$1(InvestmentsViewModel investmentsViewModel, Function1<? super Boolean, Unit> function1, Continuation<? super InvestmentsViewModel$onRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$onEnd = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$onRefresh$1(this.this$0, this.$onEnd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$onRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        UserDataSource userDataSource2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            userDataSource.clearAll();
            userDataSource2 = this.this$0.userDataSource;
            this.label = 1;
            obj = userDataSource2.getUser(this);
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
        final Function1<Boolean, Unit> function1 = this.$onEnd;
        final InvestmentsViewModel investmentsViewModel = this.this$0;
        if (either instanceof Either.Right) {
            final UserEntity userEntity = (UserEntity) ((Either.Right) either).getValue();
            FeatureProviders.INSTANCE.setUser(userEntity, new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$onRefresh$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$2$lambda$1;
                    invokeSuspend$lambda$2$lambda$1 = InvestmentsViewModel$onRefresh$1.invokeSuspend$lambda$2$lambda$1(UserEntity.this, investmentsViewModel, function1);
                    return invokeSuspend$lambda$2$lambda$1;
                }
            });
        } else if (either instanceof Either.Left) {
            function1.invoke(Boxing.boxBoolean(false));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1(UserEntity userEntity, InvestmentsViewModel investmentsViewModel, Function1 function1) {
        Datamanager datamanager;
        MutableStateFlow mutableStateFlow;
        Trackers.INSTANCE.trackUser(userEntity, false);
        datamanager = investmentsViewModel.dataManager;
        datamanager.initializePlatform(userEntity.getPlatform());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(investmentsViewModel), null, null, new InvestmentsViewModel$onRefresh$1$2$1$1(investmentsViewModel, null), 3, null);
        function1.invoke(true);
        mutableStateFlow = investmentsViewModel._userPackageFlow;
        mutableStateFlow.tryEmit(userEntity.getCustomerPackage());
        return Unit.INSTANCE;
    }
}
